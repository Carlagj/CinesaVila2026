package edu.iesam.features.films.data;

import edu.iesam.features.films.domain.Film;
import edu.iesam.features.films.domain.FilmRepository;

import java.util.ArrayList;

public class FilmDataRepository implements FilmRepository {

    private FilmMemLocalDataSource filmMemLocalDataSource;

    public FilmDataRepository(FilmMemLocalDataSource filmMemLocalDataSource) {
        this.filmMemLocalDataSource = filmMemLocalDataSource;
    }

    @Override
    public void saveFilm(Film film) {
        filmMemLocalDataSource.save(film);

    }

    @Override
    public ArrayList<Film> getFilms() {
        return filmMemLocalDataSource.findAll();
    }

    @Override
    public void deleteFilm(String id) {
        filmMemLocalDataSource.delete(id);
    }
}
