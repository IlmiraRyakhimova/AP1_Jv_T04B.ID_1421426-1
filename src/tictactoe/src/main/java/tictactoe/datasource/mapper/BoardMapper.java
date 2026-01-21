package tictactoe.datasource.mapper;

import tictactoe.datasource.model.BoardEntity;
import tictactoe.domain.model.Board;

public class BoardMapper {
    public Board toDomain(BoardEntity boardEntity) {
        return new Board(boardEntity.getBoard());
    }

    public BoardEntity toEntity(Board board) {
        return new BoardEntity(board.getBoard());
    }
}
