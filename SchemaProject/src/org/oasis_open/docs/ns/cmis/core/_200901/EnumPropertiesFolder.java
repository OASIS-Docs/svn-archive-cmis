
package org.oasis_open.docs.ns.cmis.core._200901;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for enumPropertiesFolder.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="enumPropertiesFolder">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="cmis:ParentId"/>
 *     &lt;enumeration value="cmis:AllowedChildObjectTypeIds"/>
 *     &lt;enumeration value="cmis:Path"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "enumPropertiesFolder")
@XmlEnum
public enum EnumPropertiesFolder {

    @XmlEnumValue("cmis:ParentId")
    CMIS_PARENT_ID("cmis:ParentId"),
    @XmlEnumValue("cmis:AllowedChildObjectTypeIds")
    CMIS_ALLOWED_CHILD_OBJECT_TYPE_IDS("cmis:AllowedChildObjectTypeIds"),
    @XmlEnumValue("cmis:Path")
    CMIS_PATH("cmis:Path");
    private final String value;

    EnumPropertiesFolder(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static EnumPropertiesFolder fromValue(String v) {
        for (EnumPropertiesFolder c: EnumPropertiesFolder.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
