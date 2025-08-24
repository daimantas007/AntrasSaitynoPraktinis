package lt.viko.eif.d.stankevicius.FirstProject.service.soapclient;

import lt.viko.eif.d.stankevicius.FirstProject.soapclient.Cinema;
import lt.viko.eif.d.stankevicius.FirstProject.soapclient.CinemaSoap;
import lt.viko.eif.d.stankevicius.FirstProject.soapclient.CinemaSoapImplService;

public class SoapClientMain {
    public static void main(String[] args) {
        // Service ir Port klasės sugeneruotos wsimport pagal tavo WSDL
        CinemaSoapImplService service = new CinemaSoapImplService(); // <service name="CinemaSoapImplService">
        CinemaSoap port = service.getCinemaSoapImplPort();           // <port name="CinemaSoapImplPort">

        Cinema c = port.getCinemaById("CIN001");

        int movieCount = (c.getMovies() == null) ? 0 : c.getMovies().getMovie().size();

        System.out.println(
                "Cinema: " + c.getName() +
                        ", city=" + c.getCity() +
                        ", movies=" + movieCount
        );
    }
}