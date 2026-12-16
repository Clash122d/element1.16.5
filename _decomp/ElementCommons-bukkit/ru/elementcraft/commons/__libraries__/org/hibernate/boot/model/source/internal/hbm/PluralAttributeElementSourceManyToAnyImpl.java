// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmAnyValueMappingType;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import java.util.Locale;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmManyToAnyCollectionElementType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AnyKeySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AnyDiscriminatorSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementSourceManyToAny;

public class PluralAttributeElementSourceManyToAnyImpl implements PluralAttributeElementSourceManyToAny
{
    private final String cascade;
    private final AnyDiscriminatorSource discriminatorSource;
    private final AnyKeySource keySource;
    
    public PluralAttributeElementSourceManyToAnyImpl(final MappingDocument mappingDocument, final AbstractPluralAttributeSourceImpl pluralAttributeSource, final JaxbHbmManyToAnyCollectionElementType jaxbManyToAnyMapping, final String cascade) {
        this.cascade = cascade;
        final List<RelationalValueSource> relationalValueSources = RelationalValueSourceHelper.buildValueSources(mappingDocument, null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.MANY_TO_ANY;
            }
            
            @Override
            public String getSourceName() {
                return null;
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return jaxbManyToAnyMapping.getColumn();
            }
        });
        if (relationalValueSources.size() < 2) {
            throw new MappingException(String.format(Locale.ENGLISH, "<many-to-any /> mapping [%s] needs to specify 2 or more columns", pluralAttributeSource.getAttributeRole().getFullPath()), mappingDocument.getOrigin());
        }
        this.discriminatorSource = new AnyDiscriminatorSource() {
            private final HibernateTypeSource discriminatorTypeSource = new HibernateTypeSourceImpl(jaxbManyToAnyMapping.getMetaType());
            private final RelationalValueSource discriminatorRelationalValueSource = relationalValueSources.get(0);
            private final Map<String, String> discriminatorValueMapping = new HashMap<String, String>();
            
            {
                for (final JaxbHbmAnyValueMappingType valueMapping : jaxbManyToAnyMapping.getMetaValue()) {
                    this.discriminatorValueMapping.put(valueMapping.getValue(), mappingDocument.qualifyClassName(valueMapping.getClazz()));
                }
            }
            
            @Override
            public HibernateTypeSource getTypeSource() {
                return this.discriminatorTypeSource;
            }
            
            @Override
            public RelationalValueSource getRelationalValueSource() {
                return this.discriminatorRelationalValueSource;
            }
            
            @Override
            public Map<String, String> getValueMappings() {
                return this.discriminatorValueMapping;
            }
            
            @Override
            public AttributePath getAttributePath() {
                return pluralAttributeSource.getAttributePath();
            }
            
            @Override
            public MetadataBuildingContext getBuildingContext() {
                return mappingDocument;
            }
        };
        this.keySource = new AnyKeySource() {
            private final HibernateTypeSource fkTypeSource = new HibernateTypeSourceImpl(jaxbManyToAnyMapping.getIdType());
            private final List<RelationalValueSource> fkRelationalValueSources = relationalValueSources.subList(1, relationalValueSources.size());
            
            @Override
            public HibernateTypeSource getTypeSource() {
                return this.fkTypeSource;
            }
            
            @Override
            public List<RelationalValueSource> getRelationalValueSources() {
                return this.fkRelationalValueSources;
            }
            
            @Override
            public AttributePath getAttributePath() {
                return pluralAttributeSource.getAttributePath();
            }
            
            @Override
            public MetadataBuildingContext getBuildingContext() {
                return mappingDocument;
            }
        };
    }
    
    @Override
    public AnyDiscriminatorSource getDiscriminatorSource() {
        return this.discriminatorSource;
    }
    
    @Override
    public AnyKeySource getKeySource() {
        return this.keySource;
    }
    
    @Override
    public PluralAttributeElementNature getNature() {
        return PluralAttributeElementNature.MANY_TO_ANY;
    }
}
