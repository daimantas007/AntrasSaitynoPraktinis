
package lt.viko.eif.d.stankevicius.FirstProject.soapclient;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for movie complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="movie">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="title" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="genre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="durationMin" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="rating" type="{http://www.w3.org/2001/XMLSchema}float"/>
 *         <element name="ageRestricted" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "movie", propOrder = {
    "code",
    "title",
    "genre",
    "durationMin",
    "rating",
    "ageRestricted"
})
public class Movie {

    protected String code;
    protected String title;
    protected String genre;
    protected int durationMin;
    protected float rating;
    protected boolean ageRestricted;

    /**
     * Gets the value of the code property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the value of the code property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCode(String value) {
        this.code = value;
    }

    /**
     * Gets the value of the title property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the value of the title property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTitle(String value) {
        this.title = value;
    }

    /**
     * Gets the value of the genre property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGenre() {
        return genre;
    }

    /**
     * Sets the value of the genre property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGenre(String value) {
        this.genre = value;
    }

    /**
     * Gets the value of the durationMin property.
     * 
     */
    public int getDurationMin() {
        return durationMin;
    }

    /**
     * Sets the value of the durationMin property.
     * 
     */
    public void setDurationMin(int value) {
        this.durationMin = value;
    }

    /**
     * Gets the value of the rating property.
     * 
     */
    public float getRating() {
        return rating;
    }

    /**
     * Sets the value of the rating property.
     * 
     */
    public void setRating(float value) {
        this.rating = value;
    }

    /**
     * Gets the value of the ageRestricted property.
     * 
     */
    public boolean isAgeRestricted() {
        return ageRestricted;
    }

    /**
     * Sets the value of the ageRestricted property.
     * 
     */
    public void setAgeRestricted(boolean value) {
        this.ageRestricted = value;
    }

}
