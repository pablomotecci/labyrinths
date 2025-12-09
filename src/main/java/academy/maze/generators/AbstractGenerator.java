package academy.maze.generators;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.util.Arrays;

public abstract class AbstractGenerator implements Generator {

    @Override
    public abstract Maze generate(int width, int height);

    protected CellType[][] createGrid(int height, int width) {
        CellType[][] cells = new CellType[height][width];
        for (int i = 0; i < height; i++) {
            Arrays.fill(cells[i], CellType.WALL);
        }
        return cells;
    }
}
