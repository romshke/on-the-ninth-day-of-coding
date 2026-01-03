import java.io.File;
import java.util.*;

public class Main {

    static int[][] parseGrid(File file) {
        List<int[]> list = new ArrayList<>();

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (line.isBlank()) {
                    break;
                }

                int[] arr = Arrays.stream(line.split(","))
                        .mapToInt(Integer::parseInt)
                        .toArray();

                list.add(arr);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return list.toArray(new int[list.size()][]);
    }

    static int shortestPath(int[][] grid) {
        int rowCount = grid.length;
        int colCount = grid[0].length;

        int INF = Integer.MAX_VALUE;
        int[][] minCost = new int[rowCount][colCount];

        for (int[] row : minCost) {
            Arrays.fill(row, INF);
        }

        PriorityQueue<Cell> priorityQueue =
                new PriorityQueue<>(Comparator.comparingInt(c -> c.totalCost));

        // стартовая клетка
        minCost[0][0] = grid[0][0];
        priorityQueue.add(new Cell(grid[0][0], 0, 0));

        // направления движения: вниз, вверх, вправо, влево
        int[][] directions = {
                {1, 0},   // down
                {-1, 0},  // up
                {0, 1},   // right
                {0, -1}   // left
        };

        while (!priorityQueue.isEmpty()) {
            Cell currentCell = priorityQueue.poll();

            int currentCost = currentCell.totalCost;
            int currentRow = currentCell.row;
            int currentCol = currentCell.column;

            // если это устаревшее состояние — пропускаем
            if (currentCost > minCost[currentRow][currentCol]) {
                continue;
            }

            // если дошли до финиша — ответ найден
            if (currentRow == rowCount - 1 && currentCol == colCount - 1) {
                return currentCost;
            }

            // рассматриваем соседние клетки
            for (int[] dir : directions) {
                int neighborRow = currentRow + dir[0];
                int neighborCol = currentCol + dir[1];

                if (neighborRow >= 0 && neighborRow < rowCount
                        && neighborCol >= 0 && neighborCol < colCount) {

                    int newCost = currentCost + grid[neighborRow][neighborCol];

                    if (newCost < minCost[neighborRow][neighborCol]) {
                        minCost[neighborRow][neighborCol] = newCost;
                        priorityQueue.add(
                                new Cell(newCost, neighborRow, neighborCol)
                        );
                    }
                }
            }
        }

        return minCost[rowCount - 1][colCount - 1];
    }

    public static void main(String[] args) {
        File file = new File("src/main/resources/hyperskill-dataset-119150687.txt");
        int[][] grid = parseGrid(file);
        System.out.println(shortestPath(grid));
    }
}
