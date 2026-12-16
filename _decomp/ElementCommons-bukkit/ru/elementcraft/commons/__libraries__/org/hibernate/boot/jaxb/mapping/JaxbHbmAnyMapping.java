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
@XmlType(name = "hbm-any-mapping", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "discriminator", "key", "cascade", "optimisticLock" })
public class JaxbHbmAnyMapping implements Serializable, DiscriminatedAssociation
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping", required = true)
    protected JaxbHbmAnyDiscriminator discriminator;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping", required = true)
    protected JaxbHbmAnyKey key;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbCascadeType cascade;
    @XmlElement(name = "optimistic-lock", namespace = "http://www.hibernate.org/xsd/orm/mapping", defaultValue = "true")
    protected Boolean optimisticLock;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "access")
    @XmlJavaTypeAdapter(Adapter1.class)
    protected AccessType access;
    @XmlAttribute(name = "attribute-accessor")
    protected String attributeAccessor;
    
    @Override
    public JaxbHbmAnyDiscriminator getDiscriminator() {
        return this.discriminator;
    }
    
    public void setDiscriminator(final JaxbHbmAnyDiscriminator value) {
        this.discriminator = value;
    }
    
    @Override
    public JaxbHbmAnyKey getKey() {
        return this.key;
    }
    
    public void setKey(final JaxbHbmAnyKey value) {
        this.key = value;
    }
    
    public JaxbCascadeType getCascade() {
        return this.cascade;
    }
    
    public void setCascade(final JaxbCascadeType value) {
        this.cascade = value;
    }
    
    public Boolean isOptimisticLock() {
        return this.optimisticLock;
    }
    
    public void setOptimisticLock(final Boolean value) {
        this.optimisticLock = value;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public void setName(final String value) {
        this.name = value;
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
    public String getAttributeAccessor() {
        return this.attributeAccessor;
    }
    
    @Override
    public void setAttributeAccessor(final String value) {
        this.attributeAccessor = value;
    }
}
