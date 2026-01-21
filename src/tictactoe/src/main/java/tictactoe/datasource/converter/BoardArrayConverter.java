package tictactoe.datasource.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class BoardArrayConverter implements AttributeConverter<int[][], String> {

    @Override
    public String convertToDatabaseColumn(int[][] board) {
        StringBuilder boardString = new StringBuilder();
        for (int[] row : board) {
            for (int cell : row) {
                boardString.append(cell);

            }
        }
        return boardString.toString();
    }

    @Override
    public int[][] convertToEntityAttribute(String dbData) {
        int[][] board = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = Character.getNumericValue(dbData.charAt(i * 3 + j));
            }
        }
        return board;
    }
}
