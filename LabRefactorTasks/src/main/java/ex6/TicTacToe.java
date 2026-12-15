package ex6;
// Refactored element: TicTacToe class (improves readability, removes duplicated board-scanning loops,
// and clarifies winning-line evaluation while preserving public API and behavior)
//scanning board indices for empty slots ('-') was repeated twice in suggestMove(),
// and horizontal, vertical, and diagonal win checks repeated identical three-in-a-row checks.
//Long method & magic numbers
//Extract method
//Replace magic numbers / decompose conditional defined winning line index triples and empty-cell constants in one place
public class TicTacToe {
	private static final char EMPTY_CELL = '-';
	private static final int BOARD_SIZE = 9;
	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 }, // rows
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 }, // columns
			{ 0, 4, 8 }, { 2, 4, 6 }              // diagonals
	};

	public StringBuffer board;

	public TicTacToe(String s) {
		board = new StringBuffer(s);
	}

	public TicTacToe(String s, int position, char player) {
		board = new StringBuffer(s);
		board.setCharAt(position, player);
	}

	//Extract method (suggestMove).
	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		if (winningMove != -1) {
			return winningMove;
		}
		return findFirstEmptyCell();
	}

	public TicTacToe makeMove(int i, char player) {
		return new TicTacToe(board.toString(), i, player);
	}

	//Extract method / Replace duplicated loops (winner).
	public char winner() {
		for (int[] line : WINNING_LINES) {
			char first = board.charAt(line[0]);
			if (first != EMPTY_CELL && hasThreeInARow(line[0], line[1], line[2])) {
				return first;
			}
		}
		return EMPTY_CELL;
	}

	//Extract method (findWinningMove).
	private int findWinningMove(char player) {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (board.charAt(i) == EMPTY_CELL && makeMove(i, player).winner() == player) {
				return i;
			}
		}
		return -1;
	}

	// Extract method (findFirstEmptyCell).
	private int findFirstEmptyCell() {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (board.charAt(i) == EMPTY_CELL) {
				return i;
			}
		}
		return -1;
	}

	//Extract method (hasThreeInARow).
	private boolean hasThreeInARow(int firstIndex, int secondIndex, int thirdIndex) {
		char mark = board.charAt(firstIndex);
		return board.charAt(secondIndex) == mark && board.charAt(thirdIndex) == mark;
	}
}
