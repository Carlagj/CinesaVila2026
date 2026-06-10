package edu.iesam.features.films.domain;

import edu.iesam.features.films.mocks.EmptyFilmMockRepository;
import edu.iesam.features.films.mocks.FilmMockRepository;
import edu.iesam.features.films.mocks.NullFilmMockRepository;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class GetFilmsUseCaseTest {
    GetFilmUseCase getFilmUseCase;
    FilmMockRepository filmMockRepository;
    EmptyFilmMockRepository emptyFilmMockRepository;
    NullFilmMockRepository nullFilmMockRepository;



    @Test
    public void getALL(){

        filmMockRepository = new FilmMockRepository();
        getFilmUseCase = new GetFilmUseCase(filmMockRepository);


        ArrayList<Film> films = getFilmUseCase.execute();
        assertEquals(1,films.size());
    }


    @Test
    public void empty(){

        emptyFilmMockRepository = new EmptyFilmMockRepository();
        getFilmUseCase = new GetFilmUseCase(emptyFilmMockRepository);

        ArrayList<Film> films = getFilmUseCase.execute();
        assertEquals(0,films.size());

    }



    @Test
    public void returnNull(){

        nullFilmMockRepository = new NullFilmMockRepository();
        getFilmUseCase = new GetFilmUseCase(nullFilmMockRepository);

        ArrayList<Film> films = getFilmUseCase.execute();
        assertNull(films);
    }




}
