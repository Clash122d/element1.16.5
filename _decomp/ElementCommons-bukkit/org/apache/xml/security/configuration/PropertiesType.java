// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.configuration;

import java.util.ArrayList;
import javax.xml.bind.annotation.XmlElement;
import java.util.List;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PropertiesType", namespace = "http://www.xmlsecurity.org/NS/configuration", propOrder = { "property" })
public class PropertiesType
{
    @XmlElement(name = "Property", namespace = "http://www.xmlsecurity.org/NS/configuration")
    protected List<PropertyType> property;
    
    public List<PropertyType> getProperty() {
        if (this.property == null) {
            this.property = new ArrayList<PropertyType>();
        }
        return this.property;
    }
}
