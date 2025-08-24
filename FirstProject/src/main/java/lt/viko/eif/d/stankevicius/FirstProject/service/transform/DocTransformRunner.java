package lt.viko.eif.d.stankevicius.FirstProject.service.transform;

import javax.xml.transform.*;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.*;
import java.nio.file.*;

public class DocTransformRunner {
    public static void main(String[] args) throws Exception {
        Path xml = Path.of("build/output.xml"); // tavo sugeneruotas XML
        if (!Files.exists(xml)) {
            System.err.println("output.xml not found. Run FirstProjectApplication first.");
            return;
        }

        // Įkeliame XSL failą iš resources
        try (InputStream xsl = DocTransformRunner.class.getResourceAsStream("/xsl/to-html.xsl");
             Reader xmlReader = Files.newBufferedReader(xml);
             OutputStream htmlOut = Files.newOutputStream(Path.of("build/cinema.html"))) {

            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer(new StreamSource(xsl));

            transformer.transform(new StreamSource(xmlReader), new StreamResult(htmlOut));
            System.out.println("HTML generated: build/cinema.html");
        }

        try (InputStream xslFo = DocTransformRunner.class.getResourceAsStream("/xsl/to-fo.xsl");
             Reader xmlReader = Files.newBufferedReader(Path.of("build/output.xml"));
             OutputStream pdfOut = Files.newOutputStream(Path.of("build/cinema.pdf"))) {

            org.apache.fop.apps.FopFactory fopFactory =
                    org.apache.fop.apps.FopFactory.newInstance(new java.io.File(".").toURI());
            org.apache.fop.apps.FOUserAgent foUserAgent = fopFactory.newFOUserAgent();
            org.apache.fop.apps.Fop fop =
                    fopFactory.newFop(org.apache.xmlgraphics.util.MimeConstants.MIME_PDF, foUserAgent, pdfOut);

            javax.xml.transform.Transformer t =
                    javax.xml.transform.TransformerFactory.newInstance()
                            .newTransformer(new javax.xml.transform.stream.StreamSource(xslFo));

            javax.xml.transform.Result res =
                    new javax.xml.transform.sax.SAXResult(fop.getDefaultHandler());
            t.transform(new javax.xml.transform.stream.StreamSource(xmlReader), res);

            System.out.println("PDF generated: build/cinema.pdf");
        }
    }
}
