// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "named-entity-graph", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "namedAttributeNode", "subgraph", "subclassSubgraph" })
public class JaxbNamedEntityGraph implements Serializable
{
    @XmlElement(name = "named-attribute-node", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedAttributeNode> namedAttributeNode;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedSubgraph> subgraph;
    @XmlElement(name = "subclass-subgraph", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedSubgraph> subclassSubgraph;
    @XmlAttribute(name = "name")
    protected String name;
    @XmlAttribute(name = "include-all-attributes")
    protected Boolean includeAllAttributes;
    
    public List<JaxbNamedAttributeNode> getNamedAttributeNode() {
        if (this.namedAttributeNode == null) {
            this.namedAttributeNode = new ArrayList<JaxbNamedAttributeNode>();
        }
        return this.namedAttributeNode;
    }
    
    public List<JaxbNamedSubgraph> getSubgraph() {
        if (this.subgraph == null) {
            this.subgraph = new ArrayList<JaxbNamedSubgraph>();
        }
        return this.subgraph;
    }
    
    public List<JaxbNamedSubgraph> getSubclassSubgraph() {
        if (this.subclassSubgraph == null) {
            this.subclassSubgraph = new ArrayList<JaxbNamedSubgraph>();
        }
        return this.subclassSubgraph;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public Boolean isIncludeAllAttributes() {
        return this.includeAllAttributes;
    }
    
    public void setIncludeAllAttributes(final Boolean value) {
        this.includeAllAttributes = value;
    }
}
