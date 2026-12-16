// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "natural-id", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "cache", "basic", "manyToOne", "embedded", "any" })
public class JaxbNaturalId implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbCaching cache;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbBasic> basic;
    @XmlElement(name = "many-to-one", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbManyToOne> manyToOne;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbEmbedded> embedded;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbHbmAnyMapping> any;
    @XmlAttribute(name = "mutable")
    protected Boolean mutable;
    
    public JaxbCaching getCache() {
        return this.cache;
    }
    
    public void setCache(final JaxbCaching value) {
        this.cache = value;
    }
    
    public List<JaxbBasic> getBasic() {
        if (this.basic == null) {
            this.basic = new ArrayList<JaxbBasic>();
        }
        return this.basic;
    }
    
    public List<JaxbManyToOne> getManyToOne() {
        if (this.manyToOne == null) {
            this.manyToOne = new ArrayList<JaxbManyToOne>();
        }
        return this.manyToOne;
    }
    
    public List<JaxbEmbedded> getEmbedded() {
        if (this.embedded == null) {
            this.embedded = new ArrayList<JaxbEmbedded>();
        }
        return this.embedded;
    }
    
    public List<JaxbHbmAnyMapping> getAny() {
        if (this.any == null) {
            this.any = new ArrayList<JaxbHbmAnyMapping>();
        }
        return this.any;
    }
    
    public boolean isMutable() {
        return this.mutable != null && this.mutable;
    }
    
    public void setMutable(final Boolean value) {
        this.mutable = value;
    }
}
