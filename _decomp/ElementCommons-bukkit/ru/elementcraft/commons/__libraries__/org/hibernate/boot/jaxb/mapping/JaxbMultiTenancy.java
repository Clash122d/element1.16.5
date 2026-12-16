// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "multi-tenancy", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "column", "formula" })
public class JaxbMultiTenancy implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbColumn column;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String formula;
    @XmlAttribute(name = "shared")
    protected Boolean shared;
    @XmlAttribute(name = "bind-as-param")
    protected Boolean bindAsParam;
    
    public JaxbColumn getColumn() {
        return this.column;
    }
    
    public void setColumn(final JaxbColumn value) {
        this.column = value;
    }
    
    public String getFormula() {
        return this.formula;
    }
    
    public void setFormula(final String value) {
        this.formula = value;
    }
    
    public boolean isShared() {
        return this.shared == null || this.shared;
    }
    
    public void setShared(final Boolean value) {
        this.shared = value;
    }
    
    public boolean isBindAsParam() {
        return this.bindAsParam == null || this.bindAsParam;
    }
    
    public void setBindAsParam(final Boolean value) {
        this.bindAsParam = value;
    }
}
