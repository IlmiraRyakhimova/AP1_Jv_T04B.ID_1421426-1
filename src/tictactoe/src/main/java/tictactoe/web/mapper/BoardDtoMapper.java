package tictactoe.web.mapper;

import tictactoe.domain.model.Board;
import tictactoe.web.model.BoardDto;

public class BoardDtoMapper {

    public Board toDomain(BoardDto boardDto) {
        return new Board(boardDto.getBoard());
    }

    public BoardDto toDto(Board board) {
        return new BoardDto(board.getBoard());
    }
}
