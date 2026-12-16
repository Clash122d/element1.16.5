// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FetchCharacteristics;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmManyToManyCollectionElementType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FilterSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementSourceManyToMany;

public class PluralAttributeElementSourceManyToManyImpl extends AbstractPluralAssociationElementSourceImpl implements PluralAttributeElementSourceManyToMany
{
    private static final FilterSource[] NO_FILTER_SOURCES;
    private final JaxbHbmManyToManyCollectionElementType jaxbManyToManyElement;
    private final String referencedEntityName;
    private final FetchCharacteristics fetchCharacteristics;
    private final List<RelationalValueSource> valueSources;
    private final FilterSource[] filterSources;
    
    public PluralAttributeElementSourceManyToManyImpl(final MappingDocument mappingDocument, final PluralAttributeSource pluralAttributeSource, final JaxbHbmManyToManyCollectionElementType jaxbManyToManyElement) {
        super(mappingDocument, pluralAttributeSource);
        this.jaxbManyToManyElement = jaxbManyToManyElement;
        this.referencedEntityName = (StringHelper.isNotEmpty(jaxbManyToManyElement.getEntityName()) ? jaxbManyToManyElement.getEntityName() : mappingDocument.qualifyClassName(jaxbManyToManyElement.getClazz()));
        this.fetchCharacteristics = FetchCharacteristicsSingularAssociationImpl.interpretManyToManyElement(mappingDocument.getMappingDefaults(), jaxbManyToManyElement.getFetch(), jaxbManyToManyElement.getOuterJoin(), jaxbManyToManyElement.getLazy());
        this.valueSources = RelationalValueSourceHelper.buildValueSources(this.sourceMappingDocument(), null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.MANY_TO_MANY;
            }
            
            @Override
            public String getSourceName() {
                return null;
            }
            
            @Override
            public boolean isUnique() {
                return jaxbManyToManyElement.isUnique();
            }
            
            @Override
            public String getFormulaAttribute() {
                return jaxbManyToManyElement.getFormulaAttribute();
            }
            
            @Override
            public String getColumnAttribute() {
                return jaxbManyToManyElement.getColumnAttribute();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return jaxbManyToManyElement.getColumnOrFormula();
            }
        });
        this.filterSources = this.buildFilterSources();
    }
    
    private FilterSource[] buildFilterSources() {
        final int size = this.jaxbManyToManyElement.getFilter().size();
        if (size == 0) {
            return PluralAttributeElementSourceManyToManyImpl.NO_FILTER_SOURCES;
        }
        final FilterSource[] results = new FilterSource[size];
        for (int i = 0; i < size; ++i) {
            final JaxbHbmFilterType element = this.jaxbManyToManyElement.getFilter().get(i);
            results[i] = new FilterSourceImpl(this.sourceMappingDocument(), element);
        }
        return results;
    }
    
    @Override
    public PluralAttributeElementNature getNature() {
        return PluralAttributeElementNature.MANY_TO_MANY;
    }
    
    @Override
    public String getReferencedEntityName() {
        return this.referencedEntityName;
    }
    
    @Override
    public FilterSource[] getFilterSources() {
        return this.filterSources;
    }
    
    @Override
    public String getReferencedEntityAttributeName() {
        return this.jaxbManyToManyElement.getPropertyRef();
    }
    
    @Override
    public List<RelationalValueSource> getRelationalValueSources() {
        return this.valueSources;
    }
    
    @Override
    public boolean isIgnoreNotFound() {
        return this.jaxbManyToManyElement.getNotFound() != null && "ignore".equalsIgnoreCase(this.jaxbManyToManyElement.getNotFound().value());
    }
    
    @Override
    public String getExplicitForeignKeyName() {
        return this.jaxbManyToManyElement.getForeignKey();
    }
    
    @Override
    public boolean isCascadeDeleteEnabled() {
        return false;
    }
    
    @Override
    public boolean isUnique() {
        return this.jaxbManyToManyElement.isUnique();
    }
    
    @Override
    public String getWhere() {
        return this.jaxbManyToManyElement.getWhere();
    }
    
    @Override
    public FetchCharacteristics getFetchCharacteristics() {
        return this.fetchCharacteristics;
    }
    
    @Override
    public boolean areValuesIncludedInInsertByDefault() {
        return true;
    }
    
    @Override
    public boolean areValuesIncludedInUpdateByDefault() {
        return true;
    }
    
    @Override
    public boolean areValuesNullableByDefault() {
        return false;
    }
    
    @Override
    public boolean isOrdered() {
        return StringHelper.isNotEmpty(this.getOrder());
    }
    
    @Override
    public String getOrder() {
        return this.jaxbManyToManyElement.getOrderBy();
    }
    
    @Override
    public boolean createForeignKeyConstraint() {
        return true;
    }
    
    static {
        NO_FILTER_SOURCES = new FilterSource[0];
    }
}
