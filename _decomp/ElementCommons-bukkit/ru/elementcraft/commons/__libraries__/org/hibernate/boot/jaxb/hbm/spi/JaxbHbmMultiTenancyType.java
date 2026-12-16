// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "multi-tenancy-type", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "column", "formula" })
public class JaxbHbmMultiTenancyType implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmColumnType column;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected String formula;
    @XmlAttribute(name = "column")
    protected String columnAttribute;
    @XmlAttribute(name = "formula")
    protected String formulaAttribute;
    @XmlAttribute(name = "shared")
    protected Boolean shared;
    @XmlAttribute(name = "bind-as-param")
    protected Boolean bindAsParam;
    
    public JaxbHbmColumnType getColumn() {
        return this.column;
    }
    
    public void setColumn(final JaxbHbmColumnType value) {
        this.column = value;
    }
    
    public String getFormula() {
        return this.formula;
    }
    
    public void setFormula(final String value) {
        this.formula = value;
    }
    
    public String getColumnAttribute() {
        return this.columnAttribute;
    }
    
    public void setColumnAttribute(final String value) {
        this.columnAttribute = value;
    }
    
    public String getFormulaAttribute() {
        return this.formulaAttribute;
    }
    
    public void setFormulaAttribute(final String value) {
        this.formulaAttribute = value;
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
