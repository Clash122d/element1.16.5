// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOnDeleteEnum;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmEntityBaseDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntitySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmJoinedSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ColumnSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmKeyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.JoinedSubclassEntitySource;

public class JoinedSubclassEntitySourceImpl extends SubclassEntitySourceImpl implements JoinedSubclassEntitySource
{
    private final JaxbHbmKeyType jaxbKeyMapping;
    private final List<ColumnSource> primaryKeyJoinColumnSources;
    
    public JoinedSubclassEntitySourceImpl(final MappingDocument sourceMappingDocument, final JaxbHbmJoinedSubclassEntityType jaxbJoinedSubclassMapping, final EntitySource container) {
        super(sourceMappingDocument, jaxbJoinedSubclassMapping, container);
        this.jaxbKeyMapping = jaxbJoinedSubclassMapping.getKey();
        final List<RelationalValueSource> valueSources = RelationalValueSourceHelper.buildValueSources(this.sourceMappingDocument(), null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return null;
            }
            
            @Override
            public String getSourceName() {
                return null;
            }
            
            @Override
            public String getColumnAttribute() {
                return JoinedSubclassEntitySourceImpl.this.jaxbKeyMapping.getColumnAttribute();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return JoinedSubclassEntitySourceImpl.this.jaxbKeyMapping.getColumn();
            }
            
            @Override
            public Boolean isNullable() {
                return false;
            }
        });
        this.primaryKeyJoinColumnSources = new ArrayList<ColumnSource>(valueSources.size());
        for (final RelationalValueSource valueSource : valueSources) {
            this.primaryKeyJoinColumnSources.add(ColumnSource.class.cast(valueSource));
        }
    }
    
    @Override
    public boolean isCascadeDeleteEnabled() {
        return this.jaxbKeyMapping.getOnDelete() == JaxbHbmOnDeleteEnum.CASCADE;
    }
    
    @Override
    public String getExplicitForeignKeyName() {
        return this.jaxbKeyMapping.getForeignKey();
    }
    
    @Override
    public boolean createForeignKeyConstraint() {
        return true;
    }
    
    @Override
    public List<ColumnSource> getPrimaryKeyColumnSources() {
        return this.primaryKeyJoinColumnSources;
    }
    
    @Override
    public String getDiscriminatorMatchValue() {
        return (this.jaxbEntityMapping() instanceof JaxbHbmJoinedSubclassEntityType) ? ((JaxbHbmJoinedSubclassEntityType)this.jaxbEntityMapping()).getDiscriminatorValue() : null;
    }
}
