// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElements;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BasicAttributeType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "columnOrFormula", "type" })
public class JaxbHbmBasicAttributeType extends JaxbHbmToolingHintContainer implements Serializable, SimpleValueTypeInfo, SingularAttributeInfo, ToolingHintContainer, TypeContainer
{
    @XmlElements({ @XmlElement(name = "column", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmColumnType.class), @XmlElement(name = "formula", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = String.class) })
    protected List<Serializable> columnOrFormula;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmTypeSpecificationType type;
    @XmlAttribute(name = "access")
    protected String access;
    @XmlAttribute(name = "column")
    protected String columnAttribute;
    @XmlAttribute(name = "formula")
    protected String formulaAttribute;
    @XmlAttribute(name = "generated")
    @XmlJavaTypeAdapter(Adapter6.class)
    protected GenerationTiming generated;
    @XmlAttribute(name = "index")
    protected String index;
    @XmlAttribute(name = "insert")
    protected Boolean insert;
    @XmlAttribute(name = "lazy")
    protected Boolean lazy;
    @XmlAttribute(name = "length")
    protected Integer length;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "node")
    protected String node;
    @XmlAttribute(name = "not-null")
    protected Boolean notNull;
    @XmlAttribute(name = "optimistic-lock")
    protected Boolean optimisticLock;
    @XmlAttribute(name = "precision")
    protected String precision;
    @XmlAttribute(name = "scale")
    protected String scale;
    @XmlAttribute(name = "type")
    protected String typeAttribute;
    @XmlAttribute(name = "unique")
    protected Boolean unique;
    @XmlAttribute(name = "unique-key")
    protected String uniqueKey;
    @XmlAttribute(name = "update")
    protected Boolean update;
    
    public List<Serializable> getColumnOrFormula() {
        if (this.columnOrFormula == null) {
            this.columnOrFormula = new ArrayList<Serializable>();
        }
        return this.columnOrFormula;
    }
    
    @Override
    public JaxbHbmTypeSpecificationType getType() {
        return this.type;
    }
    
    public void setType(final JaxbHbmTypeSpecificationType value) {
        this.type = value;
    }
    
    @Override
    public String getAccess() {
        return this.access;
    }
    
    public void setAccess(final String value) {
        this.access = value;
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
    
    public GenerationTiming getGenerated() {
        if (this.generated == null) {
            return new Adapter6().unmarshal("never");
        }
        return this.generated;
    }
    
    public void setGenerated(final GenerationTiming value) {
        this.generated = value;
    }
    
    public String getIndex() {
        return this.index;
    }
    
    public void setIndex(final String value) {
        this.index = value;
    }
    
    public Boolean isInsert() {
        return this.insert;
    }
    
    public void setInsert(final Boolean value) {
        this.insert = value;
    }
    
    public boolean isLazy() {
        return this.lazy != null && this.lazy;
    }
    
    public void setLazy(final Boolean value) {
        this.lazy = value;
    }
    
    public Integer getLength() {
        return this.length;
    }
    
    public void setLength(final Integer value) {
        this.length = value;
    }
    
    @Override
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
    
    public Boolean isNotNull() {
        return this.notNull;
    }
    
    public void setNotNull(final Boolean value) {
        this.notNull = value;
    }
    
    public boolean isOptimisticLock() {
        return this.optimisticLock == null || this.optimisticLock;
    }
    
    public void setOptimisticLock(final Boolean value) {
        this.optimisticLock = value;
    }
    
    public String getPrecision() {
        return this.precision;
    }
    
    public void setPrecision(final String value) {
        this.precision = value;
    }
    
    public String getScale() {
        return this.scale;
    }
    
    public void setScale(final String value) {
        this.scale = value;
    }
    
    @Override
    public String getTypeAttribute() {
        return this.typeAttribute;
    }
    
    public void setTypeAttribute(final String value) {
        this.typeAttribute = value;
    }
    
    public boolean isUnique() {
        return this.unique != null && this.unique;
    }
    
    public void setUnique(final Boolean value) {
        this.unique = value;
    }
    
    public String getUniqueKey() {
        return this.uniqueKey;
    }
    
    public void setUniqueKey(final String value) {
        this.uniqueKey = value;
    }
    
    public Boolean isUpdate() {
        return this.update;
    }
    
    public void setUpdate(final Boolean value) {
        this.update = value;
    }
}
