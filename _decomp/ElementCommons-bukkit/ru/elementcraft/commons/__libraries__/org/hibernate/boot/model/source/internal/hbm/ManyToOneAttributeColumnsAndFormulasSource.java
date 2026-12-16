// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmManyToOneType;

public class ManyToOneAttributeColumnsAndFormulasSource extends RelationalValueSourceHelper.AbstractColumnsAndFormulasSource
{
    private final JaxbHbmManyToOneType manyToOneMapping;
    
    public ManyToOneAttributeColumnsAndFormulasSource(final JaxbHbmManyToOneType manyToOneMapping) {
        this.manyToOneMapping = manyToOneMapping;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.MANY_TO_ONE;
    }
    
    @Override
    public String getSourceName() {
        return this.manyToOneMapping.getName();
    }
    
    @Override
    public String getFormulaAttribute() {
        return this.manyToOneMapping.getFormulaAttribute();
    }
    
    @Override
    public String getColumnAttribute() {
        return this.manyToOneMapping.getColumnAttribute();
    }
    
    @Override
    public List getColumnOrFormulaElements() {
        return this.manyToOneMapping.getColumnOrFormula();
    }
    
    @Override
    public Boolean isNullable() {
        return (this.manyToOneMapping.isNotNull() == null) ? null : (!this.manyToOneMapping.isNotNull());
    }
    
    @Override
    public Set<String> getIndexConstraintNames() {
        return CommaSeparatedStringHelper.split(this.manyToOneMapping.getIndex());
    }
    
    @Override
    public boolean isUnique() {
        return this.manyToOneMapping.isUnique();
    }
    
    @Override
    public Set<String> getUniqueKeyConstraintNames() {
        return CommaSeparatedStringHelper.split(this.manyToOneMapping.getUniqueKey());
    }
}
