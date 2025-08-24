package lt.viko.eif.d.stankevicius.FirstProject.service;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import lt.viko.eif.d.stankevicius.FirstProject.model.Cinema;
import lt.viko.eif.d.stankevicius.FirstProject.model.Movie;
import lt.viko.eif.d.stankevicius.FirstProject.repository.CinemaRepository;
import lt.viko.eif.d.stankevicius.FirstProject.repository.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DemoRunner implements CommandLineRunner {
    private final CinemaRepository cinemaRepo;
    private final MovieRepository movieRepo;
    private final XmlTransformer xml = new XmlTransformer();

    public DemoRunner(CinemaRepository cinemaRepo, MovieRepository movieRepo) {
        this.cinemaRepo = cinemaRepo;
        this.movieRepo = movieRepo;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // 1) Pasiimam kiną
        Cinema c = cinemaRepo.findById("CIN001").orElseThrow();

        // 2) Pririšam ≥10 filmų
        var ms = movieRepo.findByCinema_Id("CIN001");
        System.out.println("Movies found for CIN001: " + ms.size());
        if (ms.size() < 10) {
            throw new IllegalStateException("XSD reikalauja ≥10 filmų, DB rasta: " + ms.size());
        }
        c.getMovies().clear();
        ms.forEach(c::addMovie); // nustato m.setCinema(this)

        // 3) POJO -> XML (į failą)
        String xmlStr = xml.toXml(c);
        Path out = Path.of("build/output.xml");
        Files.createDirectories(out.getParent());
        Files.writeString(out, xmlStr, StandardCharsets.UTF_8);
        System.out.println("XML saved to: " + out.toAbsolutePath());

        // 4) XML -> POJO su XSD validacija
        Cinema back = xml.fromXml(xmlStr, "cinema.xsd");
        System.out.println("OK ✅ JAXB roundtrip + XSD validation passed. movies=" + back.getMovies().size());
    }
}