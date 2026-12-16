// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AuxiliaryDatabaseObjectType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "definition", "create", "drop", "dialectScope" })
public class JaxbHbmAuxiliaryDatabaseObjectType implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmDefinition definition;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected String create;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected String drop;
    @XmlElement(name = "dialect-scope", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmDialectScopeType> dialectScope;
    
    public JaxbHbmDefinition getDefinition() {
        return this.definition;
    }
    
    public void setDefinition(final JaxbHbmDefinition value) {
        this.definition = value;
    }
    
    public String getCreate() {
        return this.create;
    }
    
    public void setCreate(final String value) {
        this.create = value;
    }
    
    public String getDrop() {
        return this.drop;
    }
    
    public void setDrop(final String value) {
        this.drop = value;
    }
    
    public List<JaxbHbmDialectScopeType> getDialectScope() {
        if (this.dialectScope == null) {
            this.dialectScope = new ArrayList<JaxbHbmDialectScopeType>();
        }
        return this.dialectScope;
    }
    
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class JaxbHbmDefinition implements Serializable
    {
        @XmlAttribute(name = "class", required = true)
        protected String clazz;
        
        public String getClazz() {
            return this.clazz;
        }
        
        public void setClazz(final String value) {
            this.clazz = value;
        }
    }
}
