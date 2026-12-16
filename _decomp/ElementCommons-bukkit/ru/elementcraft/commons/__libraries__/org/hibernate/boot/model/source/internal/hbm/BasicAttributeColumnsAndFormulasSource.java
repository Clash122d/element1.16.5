// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmBasicAttributeType;

public class BasicAttributeColumnsAndFormulasSource extends RelationalValueSourceHelper.AbstractColumnsAndFormulasSource implements RelationalValueSourceHelper.ColumnsAndFormulasSource
{
    private final JaxbHbmBasicAttributeType basicAttributeMapping;
    
    public BasicAttributeColumnsAndFormulasSource(final JaxbHbmBasicAttributeType basicAttributeMapping) {
        this.basicAttributeMapping = basicAttributeMapping;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.PROPERTY;
    }
    
    @Override
    public String getSourceName() {
        return this.basicAttributeMapping.getName();
    }
    
    @Override
    public String getFormulaAttribute() {
        return this.basicAttributeMapping.getFormulaAttribute();
    }
    
    @Override
    public String getColumnAttribute() {
        return this.basicAttributeMapping.getColumnAttribute();
    }
    
    @Override
    public List getColumnOrFormulaElements() {
        return this.basicAttributeMapping.getColumnOrFormula();
    }
    
    @Override
    public SizeSource getSizeSource() {
        return Helper.interpretSizeSource(this.basicAttributeMapping.getLength(), this.basicAttributeMapping.getScale(), this.basicAttributeMapping.getPrecision());
    }
    
    @Override
    public Boolean isNullable() {
        return (this.basicAttributeMapping.isNotNull() == null) ? null : (!this.basicAttributeMapping.isNotNull());
    }
    
    @Override
    public Set<String> getIndexConstraintNames() {
        return CommaSeparatedStringHelper.split(this.basicAttributeMapping.getIndex());
    }
    
    @Override
    public boolean isUnique() {
        return this.basicAttributeMapping.isUnique();
    }
    
    @Override
    public Set<String> getUniqueKeyConstraintNames() {
        return CommaSeparatedStringHelper.split(this.basicAttributeMapping.getUniqueKey());
    }
}
