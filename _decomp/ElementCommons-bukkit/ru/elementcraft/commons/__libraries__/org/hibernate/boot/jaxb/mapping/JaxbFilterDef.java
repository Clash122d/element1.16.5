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
@XmlType(name = "filter-def", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "filterParam", "condition", "applyToLoadByKey" })
public class JaxbFilterDef implements Serializable
{
    @XmlElement(name = "filter-param", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbFilterParam> filterParam;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String condition;
    @XmlElement(name = "apply-to-load-by-key", namespace = "http://www.hibernate.org/xsd/orm/mapping", defaultValue = "false")
    protected boolean applyToLoadByKey;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    
    public List<JaxbFilterParam> getFilterParam() {
        if (this.filterParam == null) {
            this.filterParam = new ArrayList<JaxbFilterParam>();
        }
        return this.filterParam;
    }
    
    public String getCondition() {
        return this.condition;
    }
    
    public void setCondition(final String value) {
        this.condition = value;
    }
    
    public boolean isApplyToLoadByKey() {
        return this.applyToLoadByKey;
    }
    
    public void setApplyToLoadByKey(final boolean value) {
        this.applyToLoadByKey = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class JaxbFilterParam implements Serializable
    {
        @XmlAttribute(name = "name", required = true)
        protected String name;
        @XmlAttribute(name = "type", required = true)
        protected String type;
        @XmlAttribute(name = "resolver")
        protected String resolver;
        
        public String getName() {
            return this.name;
        }
        
        public void setName(final String value) {
            this.name = value;
        }
        
        public String getType() {
            return this.type;
        }
        
        public void setType(final String value) {
            this.type = value;
        }
        
        public String getResolver() {
            return this.resolver;
        }
        
        public void setResolver(final String value) {
            this.resolver = value;
        }
    }
}
