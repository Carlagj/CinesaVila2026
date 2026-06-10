package edu.iesam.features.films.data; //cambiar por la ruta correcta

import edu.iesam.features.films.domain.Film;

import java.util.ArrayList;
import java.util.Objects;

public class FilmMemLocalDataSource {

    private ArrayList<Film> storage = new ArrayList<>();

    public ArrayList<Film> findAll() {
        return storage;
    }

    public void save(Film film) {
        storage.add(film);
    }

    public void delete(String filmId) {
        storage.removeIf(film -> Objects.equals(film.getId(), filmId));
    }

    private static FilmMemLocalDataSource instance = null;

    public static FilmMemLocalDataSource newInstance(){
        if (instance == null){
            instance = new FilmMemLocalDataSource();
        }
        return instance;
    }


}
