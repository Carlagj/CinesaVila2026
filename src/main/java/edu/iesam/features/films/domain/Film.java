package edu.iesam.features.films.domain;

public class Film {
    private String id;
    private String name;
    private String duration;
    private String gender;
    private String year;

    public Film(String id, String name, String duration, String gender, String year) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.gender = gender;
        this.year = year;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Film{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", duration='" + duration + '\'' +
                ", gender='" + gender + '\'' +
                ", year='" + year + '\'' +
                '}';
    }
}
