package lt.viko.eif.d.stankevicius.FirstProject.model;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "cinema")
@XmlAccessorType(XmlAccessType.FIELD)
@Entity
@Table(name = "cinema")
public class Cinema {

    @Id
    @Column(name = "id", length = 20)
    private String id;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "address", length = 200)
    private String address;

    @Column(name = "screens")
    private int screens;

    @Column(name = "rating")
    private float rating;

    @Column(name = "open")
    private boolean open;

    @Column(name = "category", length = 1)
    private char category;

    @XmlElementWrapper(name = "movies")
    @XmlElement(name = "movie")
    @OneToMany(mappedBy = "cinema", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Movie> movies = new ArrayList<>();

    public Cinema() {}

    // --- Getteriai ir Setteriai ---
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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getScreens() {
        return screens;
    }

    public void setScreens(int screens) {
        this.screens = screens;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public char getCategory() {
        return category;
    }

    public void setCategory(char category) {
        this.category = category;
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public void setMovies(List<Movie> movies) {
        this.movies = movies;
    }

    // --- Helper metodai ---
    public void addMovie(Movie m) {
        movies.add(m);
        m.setCinema(this);
    }

    public void removeMovie(Movie m) {
        movies.remove(m);
        m.setCinema(null);
    }

    @Override
    public String toString() {
        return "Cinema{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", address='" + address + '\'' +
                ", screens=" + screens +
                ", rating=" + rating +
                ", open=" + open +
                ", category=" + category +
                ", moviesCount=" + (movies != null ? movies.size() : 0) +
                '}';
    }
}
