package lt.viko.eif.d.stankevicius.FirstProject.service.net;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class XmlServer {

    // paprasta versija – vienam klientui, po to užsidaro
    public static void main(String[] args) throws Exception {
        int port = 9090;
        Path xmlPath = Path.of("build/output.xml"); // čia turi būti jau sugeneruotas XML

        if (!Files.exists(xmlPath)) {
            throw new FileNotFoundException("Neradau XML failo: " + xmlPath.toAbsolutePath()
                    + "\nPirmiausia paleisk FirstProjectApplication, kad sugeneruotų build/output.xml.");
        }

        String xml = Files.readString(xmlPath, StandardCharsets.UTF_8);

        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("XML serveris klauso porte " + port + " ...");
            try (Socket client = server.accept();
                 BufferedWriter out = new BufferedWriter(
                         new OutputStreamWriter(client.getOutputStream(), StandardCharsets.UTF_8))) {
                out.write(xml);
                out.flush();
                System.out.println("Išsiųsta " + xml.length() + " simbolių. Baigiam darbą.");
            }
        }
    }
}
