package lt.viko.eif.d.stankevicius.cinemaserver;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class XmlServer {

    public static void main(String[] args) throws Exception {
        int port = 9090;
        Path xmlPath = Path.of("C:/Users/mylor/Desktop/FirstProject/build/output.xml"); // sugeneruoja DemoRunner

        // Patikrinam ar failas egzistuoja
        if (!Files.exists(xmlPath) || Files.size(xmlPath) == 0) {
            throw new IllegalStateException(
                    "XML failas nerastas arba tuščias: " + xmlPath.toAbsolutePath() +
                            "\n👉 Pirmiausia paleisk FirstProjectApplication, kad sugeneruotų failą.");
        }

        // Perskaitom XML turinį
        String xml = Files.readString(xmlPath, StandardCharsets.UTF_8);

        // Startuojam serverį
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("✅ XML Server listening on port " + port);

            try (Socket client = server.accept();
                 BufferedWriter out = new BufferedWriter(
                         new OutputStreamWriter(client.getOutputStream(), StandardCharsets.UTF_8))) {

                out.write(xml);
                out.flush();
                System.out.println("📤 Sent " + xml.length() + " characters to client. Server shutting down.");
            }
        }
    }
}