package edu.iesam.features.films.domain;

import java.util.ArrayList;

public interface FilmRepository {
    void saveFilm (Film film);
    ArrayList<Film> getFilms();
    void deleteFilm (String id);
}
