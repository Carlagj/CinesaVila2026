package edu.iesam.features.films.mocks;

import edu.iesam.features.films.domain.Film;
import edu.iesam.features.films.domain.FilmRepository;

import java.util.ArrayList;

public class EmptyFilmMockRepository implements FilmRepository {
    @Override
    public void saveFilm(Film film) {

    }

    @Override
    public ArrayList<Film> getFilms() {

        ArrayList<Film> films = new ArrayList<>();

        return films;
    }

    @Override
    public void deleteFilm(String id) {

    }
}
