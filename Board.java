import java.util.*;


public class Board {

	final int[][] GOAL_STATE;

	int[][] activeState;

	Board parentState;


	public Board(int[][] activeState, Board parentState) {

		GOAL_STATE = new int[][] {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 0}
		};

		this.activeState = new int[3][3];
		for (int i = 0; i < 3; i++) {
			System.arraycopy(activeState[i], 0, this.activeState[i], 0, 3);
		}
		this.parentState = parentState;
	}

	Board moveBlank(String direction) {

		int[][] newState = new int[3][3];
		int pieceValue; 

		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				newState[i][j] = activeState[i][j];
			}
		}

		if(direction.equals("Up") && getBlankIndexRow() != 0) {

			pieceValue = newState[getBlankIndexRow()-1][getBlankIndexCol()];

			newState[getBlankIndexRow()-1][getBlankIndexCol()]
				= newState[getBlankIndexRow()][getBlankIndexCol()];
			newState[getBlankIndexRow()][getBlankIndexCol()] = pieceValue;
		}
		else if(direction.equals("Down")  && getBlankIndexRow() != 2) {

			pieceValue = newState[getBlankIndexRow()+1][getBlankIndexCol()];

			newState[getBlankIndexRow()+1][getBlankIndexCol()]
				= newState[getBlankIndexRow()][getBlankIndexCol()];
			newState[getBlankIndexRow()][getBlankIndexCol()] = pieceValue;
		}
		else if(direction.equals("Left") && getBlankIndexCol() != 0) {

			pieceValue = newState[getBlankIndexRow()][getBlankIndexCol()-1];

			newState[getBlankIndexRow()][getBlankIndexCol()-1]
				= newState[getBlankIndexRow()][getBlankIndexCol()];
			newState[getBlankIndexRow()][getBlankIndexCol()] = pieceValue;
		}
		else if(direction.equals("Right")  && getBlankIndexCol() != 2) {

			pieceValue = newState[getBlankIndexRow()][getBlankIndexCol()+1];

			newState[getBlankIndexRow()][getBlankIndexCol()+1]
				= newState[getBlankIndexRow()][getBlankIndexCol()];
			newState[getBlankIndexRow()][getBlankIndexCol()] = pieceValue;
		}

		return new Board(newState, this);
	}

	
	int getBlankIndexRow() {

		int index = 0;

		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {

				if(activeState[i][j] == 0) {
					index = i;
				}
			}
		}
		return index;
	}

	int getBlankIndexCol() {

		int index = 0;

		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {

				if(activeState[i][j] == 0) {
					index = j;
				}
			}
		}
		return index;
	}

	String convertToString() {

		StringBuilder stateLabel = new StringBuilder();

		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
            			stateLabel.append(activeState[i][j]);
        		}
    		}
		return stateLabel.toString();
	}


	boolean isPuzzleFinished() {

		return Arrays.deepEquals(activeState, GOAL_STATE);
	}
}
