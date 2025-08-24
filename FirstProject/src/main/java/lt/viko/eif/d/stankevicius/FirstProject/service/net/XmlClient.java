package lt.viko.eif.d.stankevicius.FirstProject.service.net;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

import lt.viko.eif.d.stankevicius.FirstProject.model.Cinema;
import lt.viko.eif.d.stankevicius.FirstProject.service.XmlTransformer;

public class XmlClient {

    public static void main(String[] args) throws Exception {
        String host = "localhost";
        int port = 9090;

        // 1) Prisijungiam ir perskaitom visą XML
        StringBuilder sb = new StringBuilder();
        try (Socket s = new Socket(host, port);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                sb.append(line).append('\n');
            }
        }
        String receivedXml = sb.toString();
        System.out.println("Gauta iš serverio: " + receivedXml.length() + " simbolių.");

        // 2) Validuojam prieš XSD ir unmarshallinam į POJO
        XmlTransformer tr = new XmlTransformer();
        Cinema c = tr.fromXml(receivedXml, "cinema.xsd"); // XSD turi būti resources
        System.out.println("OK: klientas validavo prieš XSD ir unmarshallino.");
        System.out.println("Cinema: " + c.getName() + " (" + c.getCity() + "), movies=" + c.getMovies().size());

        // 3) (1.2.6) Atgal į XML ir atspausdinam į konsolę
        String roundtrip = tr.toXml(c);
        System.out.println("POJO -> XML (fragmentas):\n" +
                roundtrip.substring(0, Math.min(roundtrip.length(), 600)));
    }
}
