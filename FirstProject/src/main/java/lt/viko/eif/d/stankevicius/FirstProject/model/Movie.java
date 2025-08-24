package lt.viko.eif.d.stankevicius.FirstProject.model;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;


@XmlAccessorType(XmlAccessType.FIELD)
@Entity
@Table(name = "movie")
public class Movie {

    @Id
    @Column(name = "code", length = 20)
    private String code;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "genre", length = 50)
    private String genre;

    @XmlElement(name = "durationMin")
    @Column(name = "duration_min")
    private int durationMin;

    @Column(name = "rating")
    private float rating;

    @XmlElement(name = "ageRestricted")
    @Column(name = "age_restricted")
    private boolean ageRestricted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cinema_id")
    @XmlTransient             // <-- PRIDĖK ŠITĄ
    private Cinema cinema;


    public Movie() {}

    // --- Getteriai ir Setteriai ---
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDurationMin() {
        return durationMin;
    }

    public void setDurationMin(int durationMin) {
        this.durationMin = durationMin;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public boolean isAgeRestricted() {
        return ageRestricted;
    }

    public void setAgeRestricted(boolean ageRestricted) {
        this.ageRestricted = ageRestricted;
    }

    public Cinema getCinema() {
        return cinema;
    }

    public void setCinema(Cinema cinema) {
        this.cinema = cinema;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "code='" + code + '\'' +
                ", title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", durationMin=" + durationMin +
                ", rating=" + rating +
                ", ageRestricted=" + ageRestricted +
                ", cinema=" + (cinema != null ? cinema.getId() : null) +
                '}';
    }
}