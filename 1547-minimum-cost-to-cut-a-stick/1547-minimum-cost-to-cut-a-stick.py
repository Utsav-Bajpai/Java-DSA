class Solution:
    def minCost(self, n: int, cuts: list[int]) -> int:
        cuts.append(n)
        cuts.append(0)
        cuts.sort()
        memo = {}

        def f(left: int, right: int) -> int:
            if right - left <= 1:
                return 0
            if (left, right) in memo:
                return memo[(left, right)]
            cur_len = cuts[right] - cuts[left]
            min_cost = float("inf")
            for i in range(left + 1, right):
                cost = cur_len + f(left, i) + f(i, right)
                if cost < min_cost:
                    min_cost = cost
            memo[(left, right)] = min_cost
            return min_cost

        return f(0, len(cuts) - 1)
