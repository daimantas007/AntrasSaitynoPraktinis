package lt.viko.eif.d.stankevicius.FirstProject.service.soap;

import jakarta.jws.WebService;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import lt.viko.eif.d.stankevicius.FirstProject.model.Cinema;
import lt.viko.eif.d.stankevicius.FirstProject.service.XmlTransformer;

@WebService(endpointInterface = "lt.viko.eif.d.stankevicius.FirstProject.service.soap.CinemaSoap")
public class CinemaSoapImpl implements CinemaSoap {

    private final Cinema cached;

    public CinemaSoapImpl() {
        try {
            // skaitom iš to paties failo, kurį sugeneruoja DemoRunner
            Path xmlPath = Path.of("build/output.xml");
            if (!Files.exists(xmlPath) || Files.size(xmlPath) == 0) {
                throw new IllegalStateException("build/output.xml missing or empty. Run FirstProjectApplication first.");
            }
            String xml = Files.readString(xmlPath, StandardCharsets.UTF_8);
            this.cached = new XmlTransformer().fromXml(xml, "cinema.xsd"); // XSD validacija
        } catch (Exception e) {
            throw new RuntimeException("Failed to load cinema from output.xml", e);
        }
    }

    @Override
    public Cinema getCinemaById(String id) {
        // demo: vienas kino teatras; jei ID sutampa – grąžinam, jei ne – vis tiek grąžinam vienintelį
        return cached;
    }
}
