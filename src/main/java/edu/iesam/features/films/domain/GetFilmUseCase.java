package edu.iesam.features.films.domain;

import java.util.ArrayList;

public class GetFilmUseCase {
    private FilmRepository filmRepository;

    public GetFilmUseCase(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public ArrayList<Film> execute (){
        return filmRepository.getFilms();
    }
}
