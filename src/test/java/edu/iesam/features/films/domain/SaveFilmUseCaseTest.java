package edu.iesam.features.films.domain;

import edu.iesam.features.films.mocks.FilmMockRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SaveFilmUseCaseTest {

    SaveFilmUseCase saveFilmUseCase;
    FilmMockRepository filmMockRepository;


    @Test
    public void shouldCall(){

        filmMockRepository = new FilmMockRepository();
        saveFilmUseCase = new SaveFilmUseCase(filmMockRepository);
        Film film = new Film("tt0000001","three meters above the sky","1:30horas","love","2011");


        saveFilmUseCase.execute(film);

        assertEquals(1,filmMockRepository.saveMethodCounter);

    }



}
