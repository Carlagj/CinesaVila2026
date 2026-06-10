package edu.iesam.features.films.mocks;

import edu.iesam.features.films.domain.Film;
import edu.iesam.features.films.domain.FilmRepository;

import java.util.ArrayList;

public class FilmMockRepository implements FilmRepository {

    public Integer saveMethodCounter = 0;

    @Override
    public void saveFilm(Film film) {
        saveMethodCounter ++;
    }

    @Override
    public ArrayList<Film> getFilms() {

        ArrayList<Film> films = new ArrayList<>();
        Film film = new Film("tt0000001","three meters above the sky","1:30horas","love","2011");
        films.add(film);

        return films;
    }

    @Override
    public void deleteFilm(String id) {

    }
}
