// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.JavaTypeDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeIndexNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeMapKeySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import java.util.Locale;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmIndexManyToAnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AnyKeySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AnyDiscriminatorSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeMapKeyManyToAnySource;

public class PluralAttributeMapKeyManyToAnySourceImpl implements PluralAttributeMapKeyManyToAnySource
{
    private static final HibernateTypeSource UNKNOWN;
    private final AnyDiscriminatorSource discriminatorSource;
    private final AnyKeySource keySource;
    
    public PluralAttributeMapKeyManyToAnySourceImpl(final MappingDocument mappingDocument, final PluralAttributeSourceMapImpl pluralAttributeSource, final JaxbHbmIndexManyToAnyType jaxbMapKeyManyToAnyMapping) {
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
                return jaxbMapKeyManyToAnyMapping.getColumn();
            }
        });
        if (relationalValueSources.size() < 2) {
            throw new MappingException(String.format(Locale.ENGLISH, "<many-to-any /> mapping [%s] needs to specify 2 or more columns", pluralAttributeSource.getAttributeRole().getFullPath()), mappingDocument.getOrigin());
        }
        this.discriminatorSource = new AnyDiscriminatorSource() {
            private final HibernateTypeSource discriminatorTypeSource = new HibernateTypeSourceImpl(jaxbMapKeyManyToAnyMapping.getMetaType());
            private final RelationalValueSource discriminatorRelationalValueSource = relationalValueSources.get(0);
            private final Map<String, String> discriminatorValueMapping = Collections.emptyMap();
            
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
            private final HibernateTypeSource fkTypeSource = new HibernateTypeSourceImpl(jaxbMapKeyManyToAnyMapping.getIdType());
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
    public PluralAttributeMapKeySource.Nature getMapKeyNature() {
        return PluralAttributeMapKeySource.Nature.ANY;
    }
    
    @Override
    public boolean isReferencedEntityAttribute() {
        return false;
    }
    
    @Override
    public PluralAttributeIndexNature getNature() {
        return PluralAttributeIndexNature.MANY_TO_ANY;
    }
    
    @Override
    public HibernateTypeSource getTypeInformation() {
        return PluralAttributeMapKeyManyToAnySourceImpl.UNKNOWN;
    }
    
    @Override
    public String getXmlNodeName() {
        return null;
    }
    
    static {
        UNKNOWN = new HibernateTypeSource() {
            @Override
            public String getName() {
                return null;
            }
            
            @Override
            public Map<String, String> getParameters() {
                return null;
            }
            
            @Override
            public JavaTypeDescriptor getJavaType() {
                return null;
            }
        };
    }
}
