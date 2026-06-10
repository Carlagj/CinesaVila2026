package edu.iesam.features.films.domain;

public class SaveFilmUseCase {
    private FilmRepository filmRepository;

    public SaveFilmUseCase(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public void execute (Film film){
        filmRepository.saveFilm(film);
    }

}
