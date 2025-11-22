import java.util.*;


public class Processor {

	int[][] puzzle;

	Board board;
	BFS bfs;
	IncrementalDFS incremDfs;


	public Processor() {

		puzzle = new int[3][3];

		generatePuzzle();
	}

	private void generatePuzzle() {

		List<Integer> pieces = new ArrayList<>();

		for (int i = 0; i <= 8; i++) {
			pieces.add(i);
		}
		Collections.shuffle(pieces);

		int index = 0;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				puzzle[i][j] = pieces.get(index++);
			}
		}
		if(isSolvable(puzzle)) {

			board = new Board(puzzle, null);
			askForSearchType();
		} else {
			generatePuzzle();
		}
	}

	/* HELPER METHOD */
	private boolean isSolvable(int[][] tiles) {

		int[] flat = new int[9];
		int k = 0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				flat[k++] = tiles[i][j];
			}
		}
		int inversions = 0;

		for(int i=0;i<9;i++) {
			for(int j=i+1;j<9;j++) {
				if(flat[i] != 0 &&
				   flat[j] != 0 &&
				   flat[i] > flat[j]) {

					inversions++;
				}
			}
		}
		return inversions % 2 == 0;
	}

	/* HELPER METHOD */
	void askForSearchType() {

		Scanner sc = new Scanner(System.in);
		while (true) {

			System.out.println("Choose search algorithm:\n    (1) For BFS\n    (2) For Incremental DFS\n    Enter 1 or 2: ");
			String input = sc.nextLine().trim();

			if (input.equals("1")) {

				System.out.println(".------~~~[BREADTH-FIRST SEARCH]~~~-----.");
				bfs = new BFS(this);
				break;
			}
			else if (input.equals("2")) {

				System.out.println("\n.--~[INCREMENTAL DEPTH-FIRST SEARCH]~--.\n");
				incremDfs = new IncrementalDFS(this);
				break;
			}
			else {
				System.out.println("Invalid input! Please enter only 1 or 2.\n");
			}
		}
	}

	/* HELPER METHOD */
	String generateFillerSpaces(String searchType) {

		String spaces = "";

		if(searchType == "BFS") {
			for(int i = 0; i < 17; i++) {
				spaces = (spaces + " ");
			}
		} else {
			for(int i = 0; i < 14; i++) {
				spaces = (spaces + " ");
			}
		}
		return spaces;
	}

	void generatePuzzleDisplay(Board board, String searchType) {

		String boardToStr = board.convertToString();

		System.out.println(generateFillerSpaces(searchType) + "_______");
		for (int i = 0; i < 9; i+=3) {
			System.out.println(generateFillerSpaces(searchType) +
					   "|" + (boardToStr.charAt(i)) +
					   "|" + (boardToStr.charAt(i + 1)) +
					   "|" + (boardToStr.charAt(i + 2)) +
					   "|" );
		}
		System.out.println(generateFillerSpaces(searchType) + "‾‾‾‾‾‾‾");
	}

	List<Board> generateChildren(Board board) {

		List<Board> children = new ArrayList<>();

		if(board.getBlankIndexRow() != 0) {
			children.add(board.moveBlank("Up"));
		}
		if(board.getBlankIndexRow() != 2) {
			children.add(board.moveBlank("Down"));
		}
		if(board.getBlankIndexCol() != 0) {
			children.add(board.moveBlank("Left"));
		}
		if(board.getBlankIndexCol() != 2) {
			children.add(board.moveBlank("Right"));
		}

		return children;
	}

	public static void main(String[] args) {

		Processor processor = new Processor();
	}
}
