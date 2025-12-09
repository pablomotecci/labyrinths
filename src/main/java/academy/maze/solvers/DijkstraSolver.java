package academy.maze.solvers;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.*;

public class DijkstraSolver extends AbstractSolver {

    @Override
    public Path solve(Maze maze, Point start, Point end) {
        if (!isValid(maze, start) || !isValid(maze, end)) {
            return new Path(new Point[0]);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.cost));

        Map<Point, Integer> dist = new HashMap<>();

        Map<Point, Point> cameFrom = new HashMap<>();

        pq.add(new Node(start, 0));
        dist.put(start, 0);
        cameFrom.put(start, null);

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            Point p = current.point;

            if (p.equals(end)) {
                return reconstructPath(cameFrom, end);
            }

            if (current.cost > dist.getOrDefault(p, Integer.MAX_VALUE)) {
                continue;
            }

            for (Point neighbor : getNeighbors(maze, p)) {
                int newCost = dist.get(p) + 1;

                if (newCost < dist.getOrDefault(neighbor, Integer.MAX_VALUE)) {
                    dist.put(neighbor, newCost);
                    cameFrom.put(neighbor, p);
                    pq.add(new Node(neighbor, newCost));
                }
            }
        }

        return new Path(new Point[0]);
    }

    private record Node(Point point, int cost) {}
}
