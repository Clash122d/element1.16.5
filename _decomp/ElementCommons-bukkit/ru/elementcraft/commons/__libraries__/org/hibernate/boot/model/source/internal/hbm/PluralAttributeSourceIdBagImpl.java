// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ColumnSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmColumnType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.PluralAttributeInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.CollectionIdSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmIdBagCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.Orderable;

public class PluralAttributeSourceIdBagImpl extends AbstractPluralAttributeSourceImpl implements Orderable
{
    private final JaxbHbmIdBagCollectionType idBagMapping;
    private final CollectionIdSource collectionIdSource;
    
    public PluralAttributeSourceIdBagImpl(final MappingDocument mappingDocument, final JaxbHbmIdBagCollectionType idBagMapping, final AttributeSourceContainer container) {
        super(mappingDocument, idBagMapping, container);
        this.idBagMapping = idBagMapping;
        final RelationalValueSource collectionIdRelationalValueSource = RelationalValueSourceHelper.buildValueSource(this.sourceMappingDocument(), null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.COLLECTION_ID;
            }
            
            @Override
            public String getSourceName() {
                return null;
            }
            
            @Override
            public String getColumnAttribute() {
                return idBagMapping.getCollectionId().getColumnAttribute();
            }
            
            @Override
            public SizeSource getSizeSource() {
                return Helper.interpretSizeSource(idBagMapping.getCollectionId().getLength(), null, (Integer)null);
            }
            
            @Override
            public List<JaxbHbmColumnType> getColumnOrFormulaElements() {
                return idBagMapping.getCollectionId().getColumn();
            }
        });
        if (!(collectionIdRelationalValueSource instanceof ColumnSource)) {
            throw new MappingException(String.format(Locale.ENGLISH, "Expecting column for collection id (idbag), but found formula [%s.%s]", container.getAttributeRoleBase().getFullPath(), idBagMapping.getName()), this.sourceMappingDocument().getOrigin());
        }
        this.collectionIdSource = new CollectionIdSourceImpl((ColumnSource)collectionIdRelationalValueSource, new HibernateTypeSourceImpl(idBagMapping.getCollectionId().getType()), idBagMapping.getCollectionId().getGenerator().getClazz(), Helper.extractParameters(idBagMapping.getCollectionId().getGenerator().getConfigParameters()));
    }
    
    @Override
    public PluralAttributeNature getNature() {
        return PluralAttributeNature.ID_BAG;
    }
    
    @Override
    public CollectionIdSource getCollectionIdSource() {
        return this.collectionIdSource;
    }
    
    @Override
    public boolean isOrdered() {
        return StringHelper.isNotEmpty(this.getOrder());
    }
    
    @Override
    public String getOrder() {
        return this.idBagMapping.getOrderBy();
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.ID_BAG;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.idBagMapping.getNode();
    }
    
    private static class CollectionIdSourceImpl implements CollectionIdSource
    {
        private final ColumnSource columnSource;
        private final HibernateTypeSourceImpl typeSource;
        private final String generator;
        private final Map<String, String> parameters;
        
        public CollectionIdSourceImpl(final ColumnSource columnSource, final HibernateTypeSourceImpl typeSource, final String generator, final Map<String, String> parameters) {
            this.columnSource = columnSource;
            this.typeSource = typeSource;
            this.generator = generator;
            if (CollectionHelper.isEmpty(parameters)) {
                this.parameters = Collections.emptyMap();
            }
            else {
                this.parameters = Collections.unmodifiableMap((Map<? extends String, ? extends String>)parameters);
            }
        }
        
        @Override
        public ColumnSource getColumnSource() {
            return this.columnSource;
        }
        
        @Override
        public HibernateTypeSourceImpl getTypeInformation() {
            return this.typeSource;
        }
        
        @Override
        public String getGeneratorName() {
            return this.generator;
        }
        
        @Override
        public Map<String, String> getParameters() {
            return this.parameters;
        }
    }
}
