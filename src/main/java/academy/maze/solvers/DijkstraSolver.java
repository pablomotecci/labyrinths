package academy.maze.solvers;

import academy.maze.Solver;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.*;

public class DijkstraSolver implements Solver {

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

    private Path reconstructPath(Map<Point, Point> cameFrom, Point current) {
        List<Point> path = new ArrayList<>();
        while (current != null) {
            path.add(current);
            current = cameFrom.get(current);
        }
        Collections.reverse(path);
        return new Path(path.toArray(new Point[0]));
    }

    private List<Point> getNeighbors(Maze maze, Point p) {
        List<Point> neighbors = new ArrayList<>();
        int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

        for (int[] d : directions) {
            Point next = new Point(p.x() + d[0], p.y() + d[1]);
            if (isValid(maze, next)) {
                neighbors.add(next);
            }
        }
        return neighbors;
    }

    private boolean isValid(Maze maze, Point p) {
        CellType[][] cells = maze.cells();
        return p.y() >= 0
                && p.y() < cells.length
                && p.x() >= 0
                && p.x() < cells[0].length
                && cells[p.y()][p.x()] != CellType.WALL;
    }
}
