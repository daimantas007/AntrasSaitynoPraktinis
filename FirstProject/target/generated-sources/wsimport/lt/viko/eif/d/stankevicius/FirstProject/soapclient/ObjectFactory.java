
package lt.viko.eif.d.stankevicius.FirstProject.soapclient;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the lt.viko.eif.d.stankevicius.FirstProject.soapclient package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _Cinema_QNAME = new QName("http://soap.service.FirstProject.stankevicius.d.eif.viko.lt/", "cinema");
    private static final QName _GetCinemaById_QNAME = new QName("http://soap.service.FirstProject.stankevicius.d.eif.viko.lt/", "getCinemaById");
    private static final QName _GetCinemaByIdResponse_QNAME = new QName("http://soap.service.FirstProject.stankevicius.d.eif.viko.lt/", "getCinemaByIdResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: lt.viko.eif.d.stankevicius.FirstProject.soapclient
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Cinema }
     * 
     * @return
     *     the new instance of {@link Cinema }
     */
    public Cinema createCinema() {
        return new Cinema();
    }

    /**
     * Create an instance of {@link GetCinemaById }
     * 
     * @return
     *     the new instance of {@link GetCinemaById }
     */
    public GetCinemaById createGetCinemaById() {
        return new GetCinemaById();
    }

    /**
     * Create an instance of {@link GetCinemaByIdResponse }
     * 
     * @return
     *     the new instance of {@link GetCinemaByIdResponse }
     */
    public GetCinemaByIdResponse createGetCinemaByIdResponse() {
        return new GetCinemaByIdResponse();
    }

    /**
     * Create an instance of {@link Movie }
     * 
     * @return
     *     the new instance of {@link Movie }
     */
    public Movie createMovie() {
        return new Movie();
    }

    /**
     * Create an instance of {@link Cinema.Movies }
     * 
     * @return
     *     the new instance of {@link Cinema.Movies }
     */
    public Cinema.Movies createCinemaMovies() {
        return new Cinema.Movies();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Cinema }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Cinema }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.service.FirstProject.stankevicius.d.eif.viko.lt/", name = "cinema")
    public JAXBElement<Cinema> createCinema(Cinema value) {
        return new JAXBElement<>(_Cinema_QNAME, Cinema.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetCinemaById }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetCinemaById }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.service.FirstProject.stankevicius.d.eif.viko.lt/", name = "getCinemaById")
    public JAXBElement<GetCinemaById> createGetCinemaById(GetCinemaById value) {
        return new JAXBElement<>(_GetCinemaById_QNAME, GetCinemaById.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetCinemaByIdResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetCinemaByIdResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.service.FirstProject.stankevicius.d.eif.viko.lt/", name = "getCinemaByIdResponse")
    public JAXBElement<GetCinemaByIdResponse> createGetCinemaByIdResponse(GetCinemaByIdResponse value) {
        return new JAXBElement<>(_GetCinemaByIdResponse_QNAME, GetCinemaByIdResponse.class, null, value);
    }

}
