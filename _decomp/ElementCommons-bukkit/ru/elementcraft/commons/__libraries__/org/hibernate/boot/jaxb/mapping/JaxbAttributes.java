// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "attributes", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "id", "embeddedId", "naturalId", "basicAttributes", "version", "manyToOneAttributes", "oneToManyAttributes", "oneToOneAttributes", "manyToManyAttributes", "elementCollectionAttributes", "embeddedAttributes", "transients", "discriminatedAssociations", "pluralDiscriminatedAssociations" })
public class JaxbAttributes implements Serializable, AttributesContainer
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbId> id;
    @XmlElement(name = "embedded-id", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmbeddedId embeddedId;
    @XmlElement(name = "natural-id", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbNaturalId naturalId;
    @XmlElement(name = "basic", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbBasic> basicAttributes;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbVersion> version;
    @XmlElement(name = "many-to-one", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbManyToOne> manyToOneAttributes;
    @XmlElement(name = "one-to-many", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbOneToMany> oneToManyAttributes;
    @XmlElement(name = "one-to-one", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbOneToOne> oneToOneAttributes;
    @XmlElement(name = "many-to-many", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbManyToMany> manyToManyAttributes;
    @XmlElement(name = "element-collection", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbElementCollection> elementCollectionAttributes;
    @XmlElement(name = "embedded", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbEmbedded> embeddedAttributes;
    @XmlElement(name = "transient", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbTransient> transients;
    @XmlElement(name = "any", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbHbmAnyMapping> discriminatedAssociations;
    @XmlElement(name = "many-to-any", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbHbmManyToAny> pluralDiscriminatedAssociations;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public List<JaxbId> getId() {
        if (this.id == null) {
            this.id = new ArrayList<JaxbId>();
        }
        return this.id;
    }
    
    public JaxbEmbeddedId getEmbeddedId() {
        return this.embeddedId;
    }
    
    public void setEmbeddedId(final JaxbEmbeddedId value) {
        this.embeddedId = value;
    }
    
    public JaxbNaturalId getNaturalId() {
        return this.naturalId;
    }
    
    public void setNaturalId(final JaxbNaturalId value) {
        this.naturalId = value;
    }
    
    @Override
    public List<JaxbBasic> getBasicAttributes() {
        if (this.basicAttributes == null) {
            this.basicAttributes = new ArrayList<JaxbBasic>();
        }
        return this.basicAttributes;
    }
    
    public List<JaxbVersion> getVersion() {
        if (this.version == null) {
            this.version = new ArrayList<JaxbVersion>();
        }
        return this.version;
    }
    
    @Override
    public List<JaxbManyToOne> getManyToOneAttributes() {
        if (this.manyToOneAttributes == null) {
            this.manyToOneAttributes = new ArrayList<JaxbManyToOne>();
        }
        return this.manyToOneAttributes;
    }
    
    @Override
    public List<JaxbOneToMany> getOneToManyAttributes() {
        if (this.oneToManyAttributes == null) {
            this.oneToManyAttributes = new ArrayList<JaxbOneToMany>();
        }
        return this.oneToManyAttributes;
    }
    
    @Override
    public List<JaxbOneToOne> getOneToOneAttributes() {
        if (this.oneToOneAttributes == null) {
            this.oneToOneAttributes = new ArrayList<JaxbOneToOne>();
        }
        return this.oneToOneAttributes;
    }
    
    @Override
    public List<JaxbManyToMany> getManyToManyAttributes() {
        if (this.manyToManyAttributes == null) {
            this.manyToManyAttributes = new ArrayList<JaxbManyToMany>();
        }
        return this.manyToManyAttributes;
    }
    
    @Override
    public List<JaxbElementCollection> getElementCollectionAttributes() {
        if (this.elementCollectionAttributes == null) {
            this.elementCollectionAttributes = new ArrayList<JaxbElementCollection>();
        }
        return this.elementCollectionAttributes;
    }
    
    @Override
    public List<JaxbEmbedded> getEmbeddedAttributes() {
        if (this.embeddedAttributes == null) {
            this.embeddedAttributes = new ArrayList<JaxbEmbedded>();
        }
        return this.embeddedAttributes;
    }
    
    @Override
    public List<JaxbTransient> getTransients() {
        if (this.transients == null) {
            this.transients = new ArrayList<JaxbTransient>();
        }
        return this.transients;
    }
    
    @Override
    public List<JaxbHbmAnyMapping> getDiscriminatedAssociations() {
        if (this.discriminatedAssociations == null) {
            this.discriminatedAssociations = new ArrayList<JaxbHbmAnyMapping>();
        }
        return this.discriminatedAssociations;
    }
    
    @Override
    public List<JaxbHbmManyToAny> getPluralDiscriminatedAssociations() {
        if (this.pluralDiscriminatedAssociations == null) {
            this.pluralDiscriminatedAssociations = new ArrayList<JaxbHbmManyToAny>();
        }
        return this.pluralDiscriminatedAssociations;
    }
}
