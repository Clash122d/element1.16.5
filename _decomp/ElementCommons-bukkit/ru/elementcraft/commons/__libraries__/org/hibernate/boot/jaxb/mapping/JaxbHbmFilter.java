// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlValue;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlMixed;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElementRef;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElementRefs;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "hbm-filter", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "content" })
public class JaxbHbmFilter implements Serializable
{
    @XmlElementRefs({ @XmlElementRef(name = "aliases", namespace = "http://www.hibernate.org/xsd/orm/mapping", type = JAXBElement.class), @XmlElementRef(name = "condition", namespace = "http://www.hibernate.org/xsd/orm/mapping", type = JAXBElement.class) })
    @XmlMixed
    protected List<Serializable> content;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "autoAliasInjection")
    protected Boolean autoAliasInjection;
    @XmlAttribute(name = "condition")
    protected String condition;
    
    public List<Serializable> getContent() {
        if (this.content == null) {
            this.content = new ArrayList<Serializable>();
        }
        return this.content;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public Boolean isAutoAliasInjection() {
        return this.autoAliasInjection;
    }
    
    public void setAutoAliasInjection(final Boolean value) {
        this.autoAliasInjection = value;
    }
    
    public String getCondition() {
        return this.condition;
    }
    
    public void setCondition(final String value) {
        this.condition = value;
    }
    
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = { "value" })
    public static class JaxbAliases implements Serializable
    {
        @XmlValue
        protected String value;
        @XmlAttribute(name = "alias", required = true)
        protected String alias;
        @XmlAttribute(name = "table")
        protected String table;
        @XmlAttribute(name = "entity")
        protected String entity;
        
        public String getValue() {
            return this.value;
        }
        
        public void setValue(final String value) {
            this.value = value;
        }
        
        public String getAlias() {
            return this.alias;
        }
        
        public void setAlias(final String value) {
            this.alias = value;
        }
        
        public String getTable() {
            return this.table;
        }
        
        public void setTable(final String value) {
            this.table = value;
        }
        
        public String getEntity() {
            return this.entity;
        }
        
        public void setEntity(final String value) {
            this.entity = value;
        }
    }
}
