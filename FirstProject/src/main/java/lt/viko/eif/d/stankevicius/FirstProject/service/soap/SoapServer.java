package lt.viko.eif.d.stankevicius.FirstProject.service.soap;

import jakarta.xml.ws.Endpoint;

public class SoapServer {
    public static void main(String[] args) {
        String url = "http://localhost:8081/cinema";
        Endpoint.publish(url, new CinemaSoapImpl());
        System.out.println("SOAP endpoint published at " + url + "?wsdl");
        System.out.println("Press Ctrl+C to stop.");
    }
}
