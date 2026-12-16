# Write your MySQL query statement below
SELECT c.name, c.population, c.area
from World as c
WHERE c.area > 2999999 
OR c.population > 24999999;