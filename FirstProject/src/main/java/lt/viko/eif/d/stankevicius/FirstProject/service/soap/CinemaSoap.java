package lt.viko.eif.d.stankevicius.FirstProject.service.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import lt.viko.eif.d.stankevicius.FirstProject.model.Cinema;

@WebService(serviceName = "CinemaService", portName = "CinemaPort")
public interface CinemaSoap {
    @WebMethod
    Cinema getCinemaById(String id);
}
