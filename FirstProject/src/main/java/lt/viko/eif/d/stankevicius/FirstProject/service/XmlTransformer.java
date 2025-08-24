package lt.viko.eif.d.stankevicius.FirstProject.service;

import jakarta.xml.bind.*;
import java.io.*;
import java.net.URL;
import javax.xml.XMLConstants;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.transform.stream.StreamSource;
import lt.viko.eif.d.stankevicius.FirstProject.model.Cinema;

public class XmlTransformer {
    private final JAXBContext ctx;

    public XmlTransformer() {
        try {

            this.ctx = JAXBContext.newInstance(Cinema.class);
        } catch (JAXBException e) {
            throw new IllegalStateException("JAXB init failed", e);
        }
    }

    public String toXml(Cinema pojo) {
        try {
            StringWriter sw = new StringWriter();
            Marshaller m = ctx.createMarshaller();
            m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            m.marshal(pojo, sw);
            return sw.toString();
        } catch (JAXBException e) {
            throw new RuntimeException("Marshal failed", e);
        }
    }

    public Cinema fromXml(String xml, String xsdResource) {
        try {
            Unmarshaller u = ctx.createUnmarshaller();
            if (xsdResource != null) {
                URL schemaUrl = getClass().getClassLoader().getResource(xsdResource);
                if (schemaUrl == null) {
                    throw new FileNotFoundException("XSD not found in classpath: " + xsdResource);
                }
                SchemaFactory sf = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
                Schema schema = sf.newSchema(schemaUrl);
                u.setSchema(schema);
            }
            try (Reader r = new StringReader(xml)) {
                return (Cinema) u.unmarshal(r);
            }
        } catch (Exception e) {
            throw new RuntimeException("Unmarshal failed", e);
        }
    }
}
