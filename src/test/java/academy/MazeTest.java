package academy;

import academy.maze.MazeParser;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.generators.DFSGenerator;
import academy.maze.generators.PrimGenerator;
import academy.maze.solvers.AStarSolver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MazeTest {

    @Test
    void testPrimGeneratorReturnsCorrectSize() {
        PrimGenerator generator = new PrimGenerator();
        Maze maze = generator.generate(21, 21);

        Assertions.assertEquals(21, maze.cells().length);
        Assertions.assertEquals(21, maze.cells()[0].length);
    }

    @Test
    void testDFSGeneratorReturnsCorrectSize() {
        DFSGenerator generator = new DFSGenerator();
        Maze maze = generator.generate(15, 15);

        Assertions.assertEquals(15, maze.cells().length);
        Assertions.assertEquals(15, maze.cells()[0].length);
    }

    @Test
    void testAStarSolverFindsPath() {
        MazeParser parser = new MazeParser();

        DFSGenerator generator = new DFSGenerator();
        Maze maze = generator.generate(15, 15);

        AStarSolver solver = new AStarSolver();

        Path path = solver.solve(maze, new Point(1, 1), new Point(1, 1));
        Assertions.assertNotNull(path);
    }
}

