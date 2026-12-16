// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "named-attribute-node", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbNamedAttributeNode implements Serializable
{
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "subgraph")
    protected String subgraph;
    @XmlAttribute(name = "key-subgraph")
    protected String keySubgraph;
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getSubgraph() {
        return this.subgraph;
    }
    
    public void setSubgraph(final String value) {
        this.subgraph = value;
    }
    
    public String getKeySubgraph() {
        return this.keySubgraph;
    }
    
    public void setKeySubgraph(final String value) {
        this.keySubgraph = value;
    }
}
