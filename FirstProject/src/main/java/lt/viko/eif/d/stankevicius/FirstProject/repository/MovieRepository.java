package lt.viko.eif.d.stankevicius.FirstProject.repository;

import java.util.List;
import lt.viko.eif.d.stankevicius.FirstProject.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, String> {
    List<Movie> findByCinema_Id(String cinemaId);
}