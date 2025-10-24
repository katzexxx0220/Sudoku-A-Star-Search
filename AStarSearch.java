import java.util.*;

public class AStarSearch {

    // implements comparable so can compare based on cost f(n)
    public static class SudokuBoard implements Comparable<SudokuBoard> {
        int[][] grid;
        int g; // g(n) = actual cost - filled cells
        int h; // h(n) = estimate cost - total number of valid numbers for empty cells
        int f; // f(n) = g(n) + h(n)
        SudokuBoard parent;
        int lastRow, lastCol, lastValue;

        // constructor
        public SudokuBoard(int[][] board){
            this.grid = new int[9][9];
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    this.grid[i][j] = board[i][j];
                }
            }
            this.parent = null;
            this.lastRow = -1;
            this.lastCol = -1;
            this.lastValue = -1;
            calculateCosts();
        }

        // constructor with parent info
        public SudokuBoard(int[][] board, SudokuBoard parent, int row, int col, int value) {
            this.grid = new int[9][9];
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    this.grid[i][j] = board[i][j];
                }
            }
            this.parent = parent;
            this.lastRow = row;
            this.lastCol = col;
            this.lastValue = value;
            calculateCosts();
        }

        // calculate f(n), g(n), h(n)
        private void calculateCosts() {
            int filledCells = 0;
            int emptyCells = 0;

            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    if (grid[i][j] != 0) {
                        filledCells++; // count filled cells
                    } else {
                        emptyCells++;
                        if(getValidNumbers(grid, i, j).isEmpty()){
                            this.h = Integer.MAX_VALUE; // invalid state
                            this.f = Integer.MAX_VALUE;
                            return;
                        }
                    }
                }
            }
            this.g = filledCells;
            this.h = emptyCells;
            this.f = this.g + this.h;
        }

        // compare and select with lowest f(n)
        @Override
        public int compareTo(SudokuBoard other) {
            return Integer.compare(this.f, other.f);
        }
    }

    public static void main(String[] args) {
        ArrayList<int[][]> cases = new ArrayList<>();

        int[][] case1 = {
                { 0, 0, 6, 7, 9, 0, 0, 3, 0 },
                { 3, 1, 5, 4, 0, 2, 9, 0, 8 },
                { 0, 8, 9, 3, 5, 1, 0, 4, 2 },
                { 0, 0, 2, 0, 3, 0, 8, 9, 7 },
                { 9, 0, 8, 0, 0, 4, 3, 6, 5 },
                { 0, 0, 3, 9, 8, 0, 0, 0, 4 },
                { 5, 0, 4, 0, 7, 9, 0, 2, 3 },
                { 2, 0, 0, 5, 4, 6, 7, 0, 9 },
                { 8, 9, 0, 2, 0, 3, 0, 0, 0 }
        };

        int[][] case2 = {
                { 0, 0, 0, 9, 7, 8, 3, 5, 0 },
                { 1, 0, 3, 6, 0, 0, 7, 0, 8 },
                { 8, 0, 0, 5, 3, 1, 0, 6, 2 },
                { 7, 0, 9, 0, 1, 4, 0, 3, 0 },
                { 0, 3, 6, 8, 0, 7, 1, 0, 4 },
                { 4, 2, 0, 0, 6, 0, 0, 8, 7 },
                { 0, 4, 5, 0, 8, 0, 2, 1, 0 },
                { 3, 0, 2, 0, 5, 6, 8, 0, 9 },
                { 9, 7, 0, 1, 2, 0, 0, 4, 6 }
        };

        int[][] case3 = {
                { 0, 1, 4, 3, 6, 5, 0, 9, 0 },
                { 0, 9, 0, 2, 0, 0, 5, 6, 3 },
                { 0, 0, 5, 8, 9, 7, 0, 1, 2 },
                { 7, 0, 0, 1, 0, 3, 6, 5, 0 },
                { 4, 0, 6, 0, 8, 9, 0, 0, 1 },
                { 1, 0, 0, 0, 5, 6, 9, 8, 7 },
                { 6, 4, 0, 0, 7, 8, 0, 3, 0 },
                { 5, 3, 1, 6, 4, 0, 8, 0, 9 },
                { 0, 0, 8, 5, 0, 0, 2, 0, 6 }
        };

        int[][] case4 = {
                { 7, 8, 9, 2, 4, 0, 1, 0, 5 },
                { 3, 1, 5, 0, 7, 9, 0, 0, 6 },
                { 4, 0, 6, 0, 3, 0, 8, 7, 0 },
                { 6, 5, 3, 4, 0, 0, 7, 9, 0 },
                { 9, 0, 8, 5, 6, 3, 4, 0, 0 },
                { 0, 4, 0, 7, 9, 8, 0, 6, 0 },
                { 0, 3, 1, 9, 0, 7, 0, 5, 0 },
                { 0, 0, 0, 6, 0, 0, 3, 2, 1 },
                { 0, 0, 4, 3, 2, 1, 9, 0, 0 }
        };

        int[][] case5 = {
                { 3, 0, 5, 0, 1, 0, 0, 9, 7 },
                { 2, 1, 0, 8, 9, 7, 0, 6, 0 },
                { 0, 0, 7, 0, 6, 5, 2, 1, 4 },
                { 0, 4, 2, 5, 0, 0, 9, 0, 0 },
                { 5, 3, 1, 9, 0, 8, 0, 0, 2 },
                { 9, 0, 8, 0, 4, 2, 5, 3, 1 },
                { 0, 0, 6, 1, 2, 0, 7, 0, 9 },
                { 0, 0, 3, 7, 0, 9, 4, 5, 0 },
                { 0, 8, 0, 4, 0, 0, 1, 2, 3 }
        };

        int[][] case6 = {
                { 7, 0, 9, 1, 0, 0, 0, 0, 6 },
                { 0, 0, 0, 0, 0, 8, 2, 4, 1 },
                { 4, 2, 1, 6, 5, 3, 0, 0, 0 },
                { 3, 1, 2, 5, 0, 0, 7, 0, 0 },
                { 6, 4, 0, 8, 9, 7, 0, 3, 0 },
                { 9, 7, 0, 0, 3, 0, 4, 6, 5 },
                { 0, 0, 7, 0, 0, 0, 0, 0, 0 },
                { 1, 0, 3, 0, 2, 6, 0, 8, 0 },
                { 2, 0, 4, 7, 8, 9, 5, 0, 0 }
        };

        int[][] case7 = {
                { 0, 6, 0, 7, 9, 0, 0, 0, 1 },
                { 0, 1, 0, 5, 6, 0, 8, 0, 0 },
                { 0, 9, 0, 0, 0, 2, 3, 5, 6 },
                { 7, 0, 9, 0, 2, 1, 0, 6, 0 },
                { 4, 0, 0, 9, 0, 7, 0, 0, 0 },
                { 0, 2, 3, 0, 0, 4, 0, 9, 8 },
                { 0, 0, 0, 8, 7, 0, 5, 1, 3 },
                { 0, 0, 8, 1, 0, 0, 0, 2, 0 },
                { 5, 3, 1, 0, 0, 0, 9, 0, 0 }
        };

        int[][] case8 = {
                { 0, 0, 1, 0, 8, 9, 3, 0, 0 },
                { 0, 0, 0, 4, 0, 0, 0, 9, 7 },
                { 0, 8, 9, 0, 0, 0, 0, 0, 0 },
                { 9, 7, 0, 6, 0, 0, 0, 2, 0 },
                { 0, 0, 0, 0, 0, 0, 4, 5, 0 },
                { 6, 0, 0, 3, 0, 2, 7, 0, 0 },
                { 8, 9, 0, 0, 6, 4, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 7, 6, 0, 2 },
                { 0, 0, 4, 1, 0, 0, 0, 7, 8 }
        };

        int[][] case9 = {
                { 0, 5, 0, 3, 0, 4, 0, 0, 0 },
                { 0, 1, 3, 0, 6, 0, 0, 7, 0 },
                { 0, 7, 0, 0, 5, 0, 0, 3, 6 },
                { 0, 0, 0, 0, 0, 8, 3, 0, 0 },
                { 7, 2, 0, 4, 0, 0, 0, 9, 1 },
                { 0, 3, 0, 7, 2, 0, 6, 8, 0 },
                { 6, 8, 0, 0, 4, 3, 7, 0, 9 },
                { 0, 0, 0, 0, 0, 7, 0, 0, 3 },
                { 0, 4, 0, 5, 0, 1, 0, 0, 2 }
        };

        int[][] case10 = {
                { 0, 3, 9, 0, 2, 1, 0, 0, 4 },
                { 0, 0, 2, 6, 0, 0, 9, 5, 0 },
                { 4, 5, 8, 3, 0, 0, 1, 0, 0 },
                { 9, 0, 0, 0, 1, 3, 5, 0, 8 },
                { 7, 0, 1, 0, 0, 0, 0, 3, 9 },
                { 0, 8, 0, 0, 6, 2, 4, 1, 0 },
                { 3, 9, 7, 2, 0, 8, 6, 0, 1 },
                { 0, 1, 0, 0, 0, 6, 0, 9, 2 },
                { 2, 0, 0, 0, 0, 0, 3, 0, 0 }
        };

        // store test cases in array list
        cases.add(case1);
        cases.add(case2);
        cases.add(case3);
        cases.add(case4);
        cases.add(case5);
        cases.add(case6);
        cases.add(case7);
        cases.add(case8);
        cases.add(case9);
        cases.add(case10);

        System.out.println("\nRun All Test Cases");
        System.out.println("==================");

        AStarSearch solver = new AStarSearch();

        for(int i = 0; i < cases.size(); i++){
            System.out.println("\n============");
            System.out.println("Test Case " + (i + 1));
            System.out.println("============");
            solver.solveSudoku(cases.get(i));     
        }     
    }

    // show the whole progress
    public void solveSudoku(int[][] startState) {

        // Measure start time
        long startTime = System.currentTimeMillis();

        // Measure memory before execution
        Runtime runtime = Runtime.getRuntime();
        runtime.gc(); // try to clean up unused objects
        long beforeUsed = runtime.totalMemory() - runtime.freeMemory();

        // Node that not yet explored
        PriorityQueue<SudokuBoard> openList = new PriorityQueue<>();

        // Explored set
        Set<String> closedList = new HashSet<>();

        // Start state
        SudokuBoard startBoard = new SudokuBoard(startState);
        openList.add(startBoard);

        int statesExplored = 0;
        SudokuBoard solutionBoard = null;

        while (!openList.isEmpty()) {
            SudokuBoard currentBoard = openList.poll();
            String boardString = boardToString(currentBoard.grid);

            if (closedList.contains(boardString)) {
                continue;
            }

            closedList.add(boardString);
            statesExplored++;

            if (currentBoard.h == 0) {
                solutionBoard = currentBoard;
                break;
            }

            int[] bestCell = findBestEmptyCell(currentBoard.grid);

            if (bestCell == null) {
                continue;
            }

            int row = bestCell[0];
            int col = bestCell[1];

            List<Integer> validNumbers = getValidNumbers(currentBoard.grid, row, col);

            for (int num : validNumbers) {
                int[][] newGrid = copyBoard(currentBoard.grid);
                newGrid[row][col] = num;
                SudokuBoard newBoard = new SudokuBoard(newGrid, currentBoard, row, col, num);
                String newBoardString = boardToString(newGrid);

                if (!closedList.contains(newBoardString)) {
                    openList.add(newBoard);
                }
            }
        }

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;
        double seconds = (double) executionTime / 1000.0;

        long afterUsed = runtime.totalMemory() - runtime.freeMemory();
        long actualUsed = afterUsed - beforeUsed;

        if (solutionBoard != null) {
            System.out.println("\nInitial State: ");
            printSudoku(startState);

             System.out.println("Goal State: ");
            printSudoku(solutionBoard.grid);

            System.out.println("\nPerformance");
            System.out.println("===========");
            System.out.println("Time taken to solve Sudoku: " + seconds + " seconds");
            System.out.println("Memory Usage: " + actualUsed + " bytes");
            System.out.println("Total States Explored: " + statesExplored);
            System.out.println("Status: Solution Found");

            List<SudokuBoard> solutionPath = getSolutionPath(solutionBoard);
            System.out.println("\nSolution Path with " + (solutionPath.size() - 1) + " moves:");
            System.out.println("-------------------------------------");

            if (solutionPath.size() <= 10) {
                for (int i = 1; i < solutionPath.size(); i++) {
                    SudokuBoard board = solutionPath.get(i);
                    System.out.printf("Step %2d: Place %d at position (%d, %d)\n", i, board.lastValue,
                            board.lastRow + 1, board.lastCol + 1);
                }
            } else {
                System.out.println("First 5 steps: ");
                for (int i = 1; i <= 5; i++) {
                    SudokuBoard board = solutionPath.get(i);
                    System.out.printf("Step %2d: Place %d at position (%d, %d)\n", i, board.lastValue,
                            board.lastRow + 1, board.lastCol + 1);
                }
                System.out.println("\nLast 5 steps:");
                int totalSteps = solutionPath.size() - 1;
                for (int i = totalSteps - 4; i <= totalSteps; i++) {
                    SudokuBoard board = solutionPath.get(i);
                    System.out.printf("Step %2d: Place %d at position (%d, %d)\n", i, board.lastValue,
                            board.lastRow + 1, board.lastCol + 1);
                }
            }

            System.out.println("-------------------------------------");
        } else {
            System.out.println("Performance");
            System.out.println("===========");
            System.out.println("Time taken to solve Sudoku: " + seconds + " s");
            System.out.println("Memory Usage: " + (actualUsed / 1024) + " bytes");
            System.out.println("Total States Explored: " + statesExplored);
            System.out.println("Status: Solution Not Found");
        }
    }

    private ArrayList<SudokuBoard> getSolutionPath(SudokuBoard goalBoard) {
        ArrayList<SudokuBoard> path = new ArrayList<>();
        SudokuBoard current = goalBoard;

        while (current != null) {
            path.add(current);
            current = current.parent;
        }

        Collections.reverse(path);
        return path;
    }

    // find the best cell
    private static int[] findBestEmptyCell(int[][] grid) {
        int minOptions = 10;
        int[] bestCell = null;

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (grid[row][col] == 0) {
                    List<Integer> validNumbers = getValidNumbers(grid, row, col);

                    if (validNumbers.size() == 0) {
                        return null;
                    }

                    if (validNumbers.size() < minOptions) {
                        minOptions = validNumbers.size();
                        bestCell = new int[] { row, col };
                    }
                }
            }
        }
        return bestCell;
    }

    // get the valid numbers for empty cells
    private static List<Integer> getValidNumbers(int[][] grid, int row, int col) {
        List<Integer> validNumbers = new ArrayList<>();

        for (int num = 1; num <= 9; num++) {
            if (isValidMove(grid, row, col, num)) {
                validNumbers.add(num);
            }
        }
        return validNumbers;
    }

    // check whether the move meet the constraints
    private static boolean isValidMove(int[][] grid, int row, int col, int num) {
        for (int j = 0; j < 9; j++) {
            if (grid[row][j] == num) {
                return false;
            }
        }

        for (int i = 0; i < 9; i++) {
            if (grid[i][col] == num) {
                return false;
            }
        }

        int boxStartRow = (row / 3) * 3;
        int boxStartCol = (col / 3) * 3;

        for (int i = boxStartRow; i < boxStartRow + 3; i++) {
            for (int j = boxStartCol; j < boxStartCol + 3; j++) {
                if (grid[i][j] == num) {
                    return false;
                }
            }
        }
        return true;
    }

    private int[][] copyBoard(int[][] original) {
        int[][] copy = new int[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                copy[i][j] = original[i][j];
            }
        }
        return copy;
    }

    // convert to string
    private String boardToString(int[][] grid) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                sb.append(grid[i][j]);
            }
        }
        return sb.toString();
    }

    private static void printSudoku(int[][] grid) {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+-------+------");
            }
            
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                
                if (grid[i][j] == 0) {
                    System.out.print("0 "); 
                } else {
                    System.out.print(grid[i][j] + " "); 
                }
            }
            System.out.println(); 
        }
        System.out.println();
    }
}
