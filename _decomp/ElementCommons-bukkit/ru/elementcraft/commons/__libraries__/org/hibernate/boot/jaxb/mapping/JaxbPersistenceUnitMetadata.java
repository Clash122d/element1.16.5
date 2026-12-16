// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "persistence-unit-metadata", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "xmlMappingMetadataComplete", "persistenceUnitDefaults" })
public class JaxbPersistenceUnitMetadata implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(name = "xml-mapping-metadata-complete", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType xmlMappingMetadataComplete;
    @XmlElement(name = "persistence-unit-defaults", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPersistenceUnitDefaults persistenceUnitDefaults;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public JaxbEmptyType getXmlMappingMetadataComplete() {
        return this.xmlMappingMetadataComplete;
    }
    
    public void setXmlMappingMetadataComplete(final JaxbEmptyType value) {
        this.xmlMappingMetadataComplete = value;
    }
    
    public JaxbPersistenceUnitDefaults getPersistenceUnitDefaults() {
        return this.persistenceUnitDefaults;
    }
    
    public void setPersistenceUnitDefaults(final JaxbPersistenceUnitDefaults value) {
        this.persistenceUnitDefaults = value;
    }
}
