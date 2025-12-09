package academy.maze.solvers;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.*;

public class AStarSolver extends AbstractSolver {

    @Override
    public Path solve(Maze maze, Point start, Point end) {
        if (!isValid(maze, start) || !isValid(maze, end)) {
            return new Path(new Point[0]);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.fScore));

        Map<Point, Integer> gScore = new HashMap<>();
        Map<Point, Point> cameFrom = new HashMap<>();

        gScore.put(start, 0);
        pq.add(new Node(start, heuristic(start, end)));
        cameFrom.put(start, null);

        while (!pq.isEmpty()) {
            Point current = pq.poll().point;

            if (current.equals(end)) {
                return reconstructPath(cameFrom, end);
            }

            for (Point neighbor : getNeighbors(maze, current)) {
                int tentativeGScore = gScore.get(current) + 1;

                if (tentativeGScore < gScore.getOrDefault(neighbor, Integer.MAX_VALUE)) {
                    cameFrom.put(neighbor, current);
                    gScore.put(neighbor, tentativeGScore);
                    int fScore = tentativeGScore + heuristic(neighbor, end);
                    pq.add(new Node(neighbor, fScore));
                }
            }
        }

        return new Path(new Point[0]);
    }

    private int heuristic(Point a, Point b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }

    private record Node(Point point, int fScore) {}
}
