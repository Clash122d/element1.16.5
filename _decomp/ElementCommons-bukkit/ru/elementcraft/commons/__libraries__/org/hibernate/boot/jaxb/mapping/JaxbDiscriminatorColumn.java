// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "discriminator-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbDiscriminatorColumn implements Serializable
{
    @XmlAttribute(name = "name")
    protected String name;
    @XmlAttribute(name = "discriminator-type")
    @XmlJavaTypeAdapter(Adapter7.class)
    protected DiscriminatorType discriminatorType;
    @XmlAttribute(name = "column-definition")
    protected String columnDefinition;
    @XmlAttribute(name = "length")
    protected Integer length;
    @XmlAttribute(name = "force-selection")
    protected Boolean forceSelection;
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public DiscriminatorType getDiscriminatorType() {
        return this.discriminatorType;
    }
    
    public void setDiscriminatorType(final DiscriminatorType value) {
        this.discriminatorType = value;
    }
    
    public String getColumnDefinition() {
        return this.columnDefinition;
    }
    
    public void setColumnDefinition(final String value) {
        this.columnDefinition = value;
    }
    
    public Integer getLength() {
        return this.length;
    }
    
    public void setLength(final Integer value) {
        this.length = value;
    }
    
    public boolean isForceSelection() {
        return this.forceSelection != null && this.forceSelection;
    }
    
    public void setForceSelection(final Boolean value) {
        this.forceSelection = value;
    }
}
