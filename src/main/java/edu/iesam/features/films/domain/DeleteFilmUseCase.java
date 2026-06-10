package edu.iesam.features.films.domain;

public class DeleteFilmUseCase {
    private FilmRepository filmRepository;

    public DeleteFilmUseCase(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public void execute (String id){
        filmRepository.deleteFilm(id);
    }
}
