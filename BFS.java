import java.util.*;


public class BFS {

	private Processor processor;
	private Board initialBoard;


	public BFS(Processor processor) {
		
		this.processor = processor;
		this.initialBoard = processor.board;

		run();
	}

	private Board run() {

		Queue<Board> queue = new LinkedList<>();
		Set<String> visitedStates = new HashSet<>();

		queue.add(initialBoard);
		visitedStates.add(initialBoard.convertToString());

		while (!queue.isEmpty()) {
			
			Board current = queue.poll();
			if (current.isPuzzleFinished()) {

				List<Board> path = reconstructPath(current);

				for (Board step : path) {
					processor.generatePuzzleDisplay(step, "BFS");
				}
				return current;
			}

			for (Board child : processor.generateChildren(current)) {

				String key = child.convertToString();
				if (!visitedStates.contains(key)) {

					visitedStates.add(key);
					queue.add(child);
				}
			}
		}
		return null;
	}

	private List<Board> reconstructPath(Board goal) {

		List<Board> path = new ArrayList<>();
		Board current = goal;

		while (current != null) {
			path.add(current);
			current = current.parentState;
		}

		Collections.reverse(path);
		return path;
	}
}

