// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.CollapsedStringAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "fetch-profile", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "fetch" })
public class JaxbFetchProfile implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbFetch> fetch;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    
    public List<JaxbFetch> getFetch() {
        if (this.fetch == null) {
            this.fetch = new ArrayList<JaxbFetch>();
        }
        return this.fetch;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class JaxbFetch implements Serializable
    {
        @XmlAttribute(name = "association", required = true)
        protected String association;
        @XmlAttribute(name = "entity")
        protected String entity;
        @XmlAttribute(name = "style")
        @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
        protected String style;
        
        public String getAssociation() {
            return this.association;
        }
        
        public void setAssociation(final String value) {
            this.association = value;
        }
        
        public String getEntity() {
            return this.entity;
        }
        
        public void setEntity(final String value) {
            this.entity = value;
        }
        
        public String getStyle() {
            return this.style;
        }
        
        public void setStyle(final String value) {
            this.style = value;
        }
    }
}
