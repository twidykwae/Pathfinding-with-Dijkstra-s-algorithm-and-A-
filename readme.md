# P04_Pathfinding
 
# Author
|                                   |              |
|-----------------------------------|--------------|
| Name                              | Twidy Kwae   |
| Operating system                  | Windows 11   |
| Lab computer or your own computer | Own Computer |
| Hours to complete assignment      | 15            |


# Implementations

## Pathfinder

I started by setting up the variables to store the start and end points, and then I worked on the main method -> computePath(). That’s where the A* and Dijkstra’s algorithms happen. The idea is that the program explores possible paths step by step, always keeping track of the total cost of getting somewhere and how close that place is to the goal.
Each PFNode represents a location on the map and stores how far it is from the start, what it costs to move there, and which spot it came from. That way, when the algorithm reaches the end, it can trace the whole path back to the start.
The pathfinder starts at the starting coordinate, then looks around in four directions (up, down, left, right). It adds all possible next spots into a priority queue and picks the one with the lowest cost to explore next. I also made sure to track which spots were already visited so it wouldn’t loop forever.
When the heuristic (h) is 0, the pathfinder behaves like Dijkstra’s algorithm. When I increased the heuristic, it became A*, which was faster because it used distance estimates to skip unnecessary areas.
After finishing that, I tested different maps and h values to make sure the pathfinder gave the right answers and didn’t get stuck.



## Walker
The Walker class was the part of the project that made the little agent actually move through the map. The class uses a list of coordinates (the path) that the Pathfinder already found, and it goes through them one by one.
In my code, I made the Walker take in the terrain and the path. I used an iterator to go through each point on the path step by step. When the walker starts, it sets its position to the first coordinate in the path. Then, every time the program calls advance, it moves to the next spot in the list.
The walker keeps doing this until it reaches the end of the path. Once there are no more coordinates left, it marks itself as “done,” meaning it finished walking. The doneWalking() method simply checks whether it’s finished, and getLocation() returns where it currently is on the map.

# Reflection

## Correctness

To make sure my code was correct, I ran different test maps that were given with the project and checked the outputs. Each time I ran it, I saw the lines for the heuristic value, the path cost, and the number of nodes searched. That’s how I verified that both Dijkstra’s and A* algorithms were working as expected.
When h = 0, I noticed the program searched a lot more nodes and took longer, which matches Dijkstra’s behavior. When I used higher values like 1, 2, or 16, it searched fewer nodes but still found the same path, showing that A* was working properly.
For the Walker, I used smaller maps to make sure it reached the goal correctly. The Walker ended at the right place and didn’t get stuck, which proved it was implemented correctly.


## Critical Thinking Skills
When something broke, I printed values and watched what the program did to find the bug.
I looked at edge cases like when the start and end points were the same, or when there was no valid path. When I couldn’t figure something out, I looked up how A* and Dijkstra are supposed to behave to make sure my logic matched that idea



## Progress/time management

I worked on this project in sections. First, I focused on understanding what the given code already did so I didn’t rewrite anything unnecessary. Then I worked on the Pathfinder logic, and finally, I implemented the Walker movement.

I tested my code often instead of waiting until the end, because sometimes one small fix could break another part. That helped me manage my time better and not get lost in debugging everything at once


# Analysis
![Pathfinder Result Dijkstra](images/maze32_Dijkstra.png)
![Pathfinder Result Dijkstra](images/maze32_A_star1.png)
![Pathfinder Result Dijkstra](images/maze32_A_star2.png)


For each of the following maps and given the default starting and ending locations, give the estimated travel cost and search size for different heuristic values ($h$).

| map filename | $h$ | cost        | search      |
|--------------|----:|-------------|-------------|
| `maze32_0`   |   0 | 204.55      | 446(43%)    |
| `maze32_0`   |   1 | 204.55      | 374(36%)    |  
| `maze32_0`   |   2 | 204.55      | 353(34%)    |
| `maze32_0`   | 128 | 204.55      | 318(31%)    | 
| `maze32_1`   |   0 | 47.80       | 448(43%)    |
| `maze32_1`   |  16 | 52.77       | 110(10%)    |
| `usa128`     |   0 | 1.06 * 10^7 | 9619(58%)   |
| `usa128`     |   1 | 1.06 * 10^7 | 7862(47%)   |
| `usa128`     |  16 | 1.06 * 10^7 | 7687(46%)   |
| `usa256`     |   0 | 1.07 * 10^7 | 41587(63%)  |
| `usa256`     |   2 | 1.07 * 10^7 | 41390(63%)  |
| `usa256`     |  16 | 1.07 * 10^7 | 41379(63%)  |
| `usa1024`    |   0 | 8926716.0   | 538774(51%) |
| `usa1024`    |   4 | 8926833     | 399415(38%) |
| `usa1024`    |  16 | 8926931     | 399215(38%) |

Looking at these numbers, I noticed a pattern. When the heuristic value (h) is zero, the search is much larger and slower, because it explores almost every possible path, that’s how Dijkstra’s algorithm works. When h is higher, the program searches fewer nodes but still finds about the same path cost. That’s A*.

From my results, values of h around 1 to 16 worked the best because they made the search faster while keeping the same cost


## Known bugs / limitations
if the map is very large, it can take a long time to finish.



## Assistance
I looked up small hints online when I didn’t understand an error message