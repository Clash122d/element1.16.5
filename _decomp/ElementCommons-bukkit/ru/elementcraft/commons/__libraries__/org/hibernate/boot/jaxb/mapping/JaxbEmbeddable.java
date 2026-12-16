// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "embeddable", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "attributes" })
public class JaxbEmbeddable implements Serializable, ManagedType
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmbeddableAttributes attributes;
    @XmlAttribute(name = "class", required = true)
    protected String clazz;
    @XmlAttribute(name = "instantiator")
    protected String instantiator;
    @XmlAttribute(name = "access")
    @XmlJavaTypeAdapter(Adapter1.class)
    protected AccessType access;
    @XmlAttribute(name = "metadata-complete")
    protected Boolean metadataComplete;
    
    @Override
    public String getDescription() {
        return this.description;
    }
    
    @Override
    public void setDescription(final String value) {
        this.description = value;
    }
    
    @Override
    public JaxbEmbeddableAttributes getAttributes() {
        return this.attributes;
    }
    
    public void setAttributes(final JaxbEmbeddableAttributes value) {
        this.attributes = value;
    }
    
    @Override
    public String getClazz() {
        return this.clazz;
    }
    
    @Override
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public String getInstantiator() {
        return this.instantiator;
    }
    
    public void setInstantiator(final String value) {
        this.instantiator = value;
    }
    
    @Override
    public AccessType getAccess() {
        return this.access;
    }
    
    @Override
    public void setAccess(final AccessType value) {
        this.access = value;
    }
    
    @Override
    public Boolean isMetadataComplete() {
        return this.metadataComplete;
    }
    
    @Override
    public void setMetadataComplete(final Boolean value) {
        this.metadataComplete = value;
    }
}
