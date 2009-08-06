
package org.oasis_open.docs.ns.cmis.messaging._200908;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAnyElement;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import org.oasis_open.docs.ns.cmis.core._200908.CmisObjectType;
import org.w3c.dom.Element;


/**
 * <p>Java class for cmisObjectInFolderType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="cmisObjectInFolderType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="object" type="{http://docs.oasis-open.org/ns/cmis/core/200908/}cmisObjectType"/>
 *         &lt;element name="pathSegment" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;any/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "cmisObjectInFolderType", propOrder = {
    "object",
    "pathSegment",
    "any"
})
public class CmisObjectInFolderType {

    @XmlElement(required = true)
    protected CmisObjectType object;
    protected String pathSegment;
    @XmlAnyElement(lax = true)
    protected List<Object> any;

    /**
     * Gets the value of the object property.
     * 
     * @return
     *     possible object is
     *     {@link CmisObjectType }
     *     
     */
    public CmisObjectType getObject() {
        return object;
    }

    /**
     * Sets the value of the object property.
     * 
     * @param value
     *     allowed object is
     *     {@link CmisObjectType }
     *     
     */
    public void setObject(CmisObjectType value) {
        this.object = value;
    }

    /**
     * Gets the value of the pathSegment property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPathSegment() {
        return pathSegment;
    }

    /**
     * Sets the value of the pathSegment property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPathSegment(String value) {
        this.pathSegment = value;
    }

    /**
     * Gets the value of the any property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the any property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAny().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Element }
     * {@link Object }
     * 
     * 
     */
    public List<Object> getAny() {
        if (any == null) {
            any = new ArrayList<Object>();
        }
        return this.any;
    }

}
