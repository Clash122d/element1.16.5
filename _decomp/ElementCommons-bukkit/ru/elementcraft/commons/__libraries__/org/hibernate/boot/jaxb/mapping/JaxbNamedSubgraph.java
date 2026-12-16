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
@XmlType(name = "named-subgraph", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "namedAttributeNode" })
public class JaxbNamedSubgraph implements Serializable
{
    @XmlElement(name = "named-attribute-node", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedAttributeNode> namedAttributeNode;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "class")
    protected String clazz;
    
    public List<JaxbNamedAttributeNode> getNamedAttributeNode() {
        if (this.namedAttributeNode == null) {
            this.namedAttributeNode = new ArrayList<JaxbNamedAttributeNode>();
        }
        return this.namedAttributeNode;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
}
