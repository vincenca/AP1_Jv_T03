package ru.vincenca.tictactoe.web.controller;

import ru.vincenca.tictactoe.datasource.repository.GameRepository;
import ru.vincenca.tictactoe.domain.exception.InvalidGameStateException;
import ru.vincenca.tictactoe.domain.model.Game;
import ru.vincenca.tictactoe.domain.model.GameBoard;
import ru.vincenca.tictactoe.domain.model.GameStatus;
import ru.vincenca.tictactoe.domain.service.GameService;
import ru.vincenca.tictactoe.web.mapper.GameDtoMapper;
import ru.vincenca.tictactoe.web.model.GameDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/*
 Контроллер для игры «Крестики-Нолики».

 POST /game — создать новую игру (пустое поле).
 POST /game/{id} — отправить ход пользователя и получить ответный ход компьютера.
 */

@RestController
@RequestMapping("/game")
public class GameController {

    private final GameService gameService;
    private final GameRepository gameRepository;
    private final GameDtoMapper gameDtoMapper;

    public GameController(GameService gameService,
                          GameRepository gameRepository,
                          GameDtoMapper gameDtoMapper) {
        this.gameService = gameService;
        this.gameRepository = gameRepository;
        this.gameDtoMapper = gameDtoMapper;
    }

    @PostMapping
    public ResponseEntity<GameDto> createGame() {
        UUID id = UUID.randomUUID();
        Game game = new Game(id, new GameBoard());
        gameRepository.save(game);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDtoWithStatus(game));
    }

    @PostMapping("/{id}")
    public ResponseEntity<GameDto> makeMove(@PathVariable("id") UUID id,
                                            @RequestBody GameDto gameDto) {
        if (gameDto == null) {
            throw new InvalidGameStateException("Request body must not be empty");
        }

        if (gameDto.getId() == null || !id.equals(gameDto.getId())) {
            throw new InvalidGameStateException(
                "Path id and body id do not match: path=" + id + ", body=" + gameDto.getId());
        }

        Game current = gameDtoMapper.toDomain(gameDto);

        gameService.validate(current);

        Game next = gameService.getNextMove(current);

        gameRepository.save(next);

        return ResponseEntity.ok(toDtoWithStatus(next));
    }

    private GameDto toDtoWithStatus(Game game) {
        GameDto dto = gameDtoMapper.toDto(game);
        GameStatus status = gameService.getGameStatus(game.getBoard());
        dto.setStatus(status);

        return dto;
    }
}
