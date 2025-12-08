package academy.maze;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MazeParser {

    public Maze readFromFile(Path filePath) throws IOException {
        List<String> lines = Files.readAllLines(filePath);

        if (lines.isEmpty()) {
            throw new IllegalArgumentException("Файл пуст");
        }

        int height = lines.size();
        int maxWidth = 0;

        for (String line : lines) {
            maxWidth = Math.max(maxWidth, line.length());
        }

        CellType[][] grid = new CellType[height][maxWidth];

        for (int y = 0; y < height; y++) {
            String line = lines.get(y);
            for (int x = 0; x < maxWidth; x++) {
                char c = (x < line.length()) ? line.charAt(x) : '#';

                if (c == '#') {
                    grid[y][x] = CellType.WALL;
                } else {
                    grid[y][x] = CellType.PATH;
                }
            }
        }


        return new Maze(grid);
    }
}
