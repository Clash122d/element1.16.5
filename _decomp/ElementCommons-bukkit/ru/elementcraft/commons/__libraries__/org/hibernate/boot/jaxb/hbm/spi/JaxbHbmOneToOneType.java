// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OneToOneType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "formula" })
public class JaxbHbmOneToOneType extends JaxbHbmToolingHintContainer implements Serializable, ToolingHintContainer
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<String> formula;
    @XmlAttribute(name = "access")
    protected String access;
    @XmlAttribute(name = "cascade")
    protected String cascade;
    @XmlAttribute(name = "class")
    protected String clazz;
    @XmlAttribute(name = "constrained")
    protected Boolean constrained;
    @XmlAttribute(name = "embed-xml")
    protected Boolean embedXml;
    @XmlAttribute(name = "entity-name")
    protected String entityName;
    @XmlAttribute(name = "fetch")
    protected JaxbHbmFetchStyleEnum fetch;
    @XmlAttribute(name = "foreign-key")
    protected String foreignKey;
    @XmlAttribute(name = "formula")
    protected String formulaAttribute;
    @XmlAttribute(name = "lazy")
    protected JaxbHbmLazyWithNoProxyEnum lazy;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "node")
    protected String node;
    @XmlAttribute(name = "outer-join")
    protected JaxbHbmOuterJoinEnum outerJoin;
    @XmlAttribute(name = "property-ref")
    protected String propertyRef;
    @XmlAttribute(name = "on-delete")
    protected JaxbHbmOnDeleteEnum onDelete;
    
    public List<String> getFormula() {
        if (this.formula == null) {
            this.formula = new ArrayList<String>();
        }
        return this.formula;
    }
    
    public String getAccess() {
        return this.access;
    }
    
    public void setAccess(final String value) {
        this.access = value;
    }
    
    public String getCascade() {
        return this.cascade;
    }
    
    public void setCascade(final String value) {
        this.cascade = value;
    }
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public boolean isConstrained() {
        return this.constrained != null && this.constrained;
    }
    
    public void setConstrained(final Boolean value) {
        this.constrained = value;
    }
    
    public Boolean isEmbedXml() {
        return this.embedXml;
    }
    
    public void setEmbedXml(final Boolean value) {
        this.embedXml = value;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String value) {
        this.entityName = value;
    }
    
    public JaxbHbmFetchStyleEnum getFetch() {
        return this.fetch;
    }
    
    public void setFetch(final JaxbHbmFetchStyleEnum value) {
        this.fetch = value;
    }
    
    public String getForeignKey() {
        return this.foreignKey;
    }
    
    public void setForeignKey(final String value) {
        this.foreignKey = value;
    }
    
    public String getFormulaAttribute() {
        return this.formulaAttribute;
    }
    
    public void setFormulaAttribute(final String value) {
        this.formulaAttribute = value;
    }
    
    public JaxbHbmLazyWithNoProxyEnum getLazy() {
        return this.lazy;
    }
    
    public void setLazy(final JaxbHbmLazyWithNoProxyEnum value) {
        this.lazy = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getNode() {
        return this.node;
    }
    
    public void setNode(final String value) {
        this.node = value;
    }
    
    public JaxbHbmOuterJoinEnum getOuterJoin() {
        return this.outerJoin;
    }
    
    public void setOuterJoin(final JaxbHbmOuterJoinEnum value) {
        this.outerJoin = value;
    }
    
    public String getPropertyRef() {
        return this.propertyRef;
    }
    
    public void setPropertyRef(final String value) {
        this.propertyRef = value;
    }
    
    public JaxbHbmOnDeleteEnum getOnDelete() {
        if (this.onDelete == null) {
            return JaxbHbmOnDeleteEnum.NOACTION;
        }
        return this.onDelete;
    }
    
    public void setOnDelete(final JaxbHbmOnDeleteEnum value) {
        this.onDelete = value;
    }
}
