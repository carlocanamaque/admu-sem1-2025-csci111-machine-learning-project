import java.util.*;


public class IncrementalDFS {

	private Processor processor;
	private Board initialState;
	private int maxDepth;

	public IncrementalDFS(Processor processor) {
		
		this.processor = processor;
		this.initialState = processor.board;
		this.maxDepth = 0;

		run();
	}

	private Board run() {

		while (true) {
			Board result = recursiveSearch(
				initialState,
				0,
				maxDepth,new HashSet<>()
				);
			if (result != null) {

				List<Board> path = reconstructPath(result);

				for (Board step : path) {
					processor.generatePuzzleDisplay(step, "IncremDFS");
				}
				return result;
			}
			maxDepth++;
		}
	}

	/* HELPER METHOD */
	private Board recursiveSearch(Board activeState,
				      int currentDepth,
				      int maxDepth,
                		      Set<String> visitedStates) {

		if (currentDepth > maxDepth) {
			return null;
		}

		if (activeState.isPuzzleFinished()) {
			return activeState;
		}

		visitedStates.add(activeState.convertToString());
		List<Board> children = processor.generateChildren(activeState);

		for (Board child : children) {
			
			String label = child.convertToString();
			if (!visitedStates.contains(label)) {
				Set<String> nextVisited = new HashSet<>(visitedStates);
				Board result = recursiveSearch(
					child,
					(currentDepth + 1),
					maxDepth,
					nextVisited
				);
				if (result != null) {
					return result;
				}
			}
		}
		return null;
	}

	/* HELPER METHOD */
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

