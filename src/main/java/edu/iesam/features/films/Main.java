package edu.iesam.features.films;

import edu.iesam.features.films.domain.Film;
import edu.iesam.features.films.presentation.FilmView;

public class Main {
    public static void main(String[] args) {
        Film film = new Film("tt0000001","three meters above the sky","1:30horas","love","2011");

        FilmView.printFilms();

        FilmView.saveFilm();

        FilmView.deleteFilm();

    }
}
