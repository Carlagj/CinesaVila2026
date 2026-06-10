package edu.iesam.features.films.presentation;

import edu.iesam.features.films.data.FilmDataRepository;
import edu.iesam.features.films.data.FilmMemLocalDataSource;
import edu.iesam.features.films.domain.DeleteFilmUseCase;
import edu.iesam.features.films.domain.Film;
import edu.iesam.features.films.domain.GetFilmUseCase;
import edu.iesam.features.films.domain.SaveFilmUseCase;

import java.util.ArrayList;

public class FilmView {


    public static  void printFilms (){

        GetFilmUseCase getFilmUseCase = new GetFilmUseCase(new FilmDataRepository(FilmMemLocalDataSource.newInstance()));

        ArrayList<Film> films = getFilmUseCase.execute();

        System.out.println(films);

    }


    public static void saveFilm(){

        SaveFilmUseCase saveFilmUseCase = new SaveFilmUseCase(new FilmDataRepository(FilmMemLocalDataSource.newInstance()));

        Film film = new Film("tt0000001","three meters above the sky","1:30horas","love","2011");

        printFilms();

    }


    public static void deleteFilm(){

        DeleteFilmUseCase deleteFilmUseCase = new DeleteFilmUseCase(new FilmDataRepository(FilmMemLocalDataSource.newInstance()));

        printFilms();

        deleteFilmUseCase.execute("tt0000001");

        printFilms();

    }





}
