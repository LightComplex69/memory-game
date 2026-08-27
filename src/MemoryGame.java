import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class MemoryGame {
    private static final int GRID_SIZE = 4; // Change this value to modify grid size
    private static final char HIDDEN_CARD_SYMBOL = '*';

    private char[][] grid;
    private List<Character> cards;

    public MemoryGame() {
        grid = new char[GRID_SIZE][GRID_SIZE];
        cards = new ArrayList<>();

        initializeGrid();
        initializeCards();
        shuffleCards();
    }

    private void initializeGrid() {
        for (char[] row : grid) {
            Arrays.fill(row, HIDDEN_CARD_SYMBOL);
        }
    }

    private void initializeCards() {
        int numPairs = (GRID_SIZE * GRID_SIZE) / 2;
        for (char ch = 'A'; ch < 'A' + numPairs; ch++) {
            cards.add(ch);
            cards.add(ch);
        }
    }

    private void shuffleCards() {
        Collections.shuffle(cards);
    }

    public void play() {
        Scanner scanner = new Scanner(System.in);
        int matchedPairs = 0;
        int cardsRevealed = 0;
        int lastRow = 0;
        int lastColumn = 0;

        while (matchedPairs < cards.size() / 2) {
            displayGrid();
            System.out.print("Enter row and column (e.g., 1 2): ");
            int row = scanner.nextInt();
            int column = scanner.nextInt();

            if (isValidMove(row, column) && !isCardRevealed(row, column)) {
                revealCard(row, column);
                cardsRevealed++;
                if (cardsRevealed == 2) {
                    if (checkForMatch(row, column, lastRow, lastColumn) == 1) {
                        matchedPairs++;
                        cardsRevealed = 0;
                        System.out.println("Match found! Keep it up!");
                    } else {
                        // Show what card was before resetting
                        displayGrid();
                        System.out.println("Cards don't match. Try again.");

                        // Reset
                        hideCards(row, column);
                        hideCards(lastRow, lastColumn);
                        cardsRevealed = 0;
                    }
                }
            } else {
                System.out.println("Invalid move. Try again.");
            }

            lastRow = row;
            lastColumn = column;
        }
        displayGrid();
        System.out.println("Congratulations! You won the game.");
    }

    private void displayGrid() {
        for (char[] row : grid) {
            for (char card : row) {
                System.out.print(card + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private boolean isValidMove(int row, int column) {
        return row >= 0 && row < GRID_SIZE && column >= 0 && column < GRID_SIZE;
    }

    private boolean isCardRevealed(int row, int column) {
        return grid[row][column] != HIDDEN_CARD_SYMBOL;
    }

    private void revealCard(int row, int column) {
        grid[row][column] = cards.get(row * GRID_SIZE + column);
    }

    private int checkForMatch(int row, int column, int lastRow, int lastColumn) {
        return grid[row][column] == grid[lastRow][lastColumn] ? 1 : 0;
    }

    private void hideCards(int row, int column) {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                if (grid[i][j] == grid[row][column]) {
                    grid[i][j] = HIDDEN_CARD_SYMBOL;
                }
            }
        }
    }

    public static void main(String[] args) {
        MemoryGame game = new MemoryGame();
        game.play();
    }
}