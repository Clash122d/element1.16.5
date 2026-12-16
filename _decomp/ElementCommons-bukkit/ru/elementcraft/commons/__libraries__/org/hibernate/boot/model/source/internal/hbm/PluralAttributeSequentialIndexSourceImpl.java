// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeIndexNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmIndexType;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmColumnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmListIndexType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSequentialIndexSource;

public class PluralAttributeSequentialIndexSourceImpl extends AbstractHbmSourceNode implements PluralAttributeSequentialIndexSource
{
    private final int base;
    private final String xmlNodeName;
    private final HibernateTypeSourceImpl typeSource;
    private final List<RelationalValueSource> valueSources;
    
    public PluralAttributeSequentialIndexSourceImpl(final MappingDocument sourceMappingDocument, final JaxbHbmListIndexType jaxbListIndex) {
        super(sourceMappingDocument);
        this.base = Integer.parseInt(jaxbListIndex.getBase());
        this.xmlNodeName = null;
        this.typeSource = new HibernateTypeSourceImpl("integer");
        this.valueSources = RelationalValueSourceHelper.buildValueSources(sourceMappingDocument, null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            final List<JaxbHbmColumnType> columnElements = (jaxbListIndex.getColumn() == null) ? Collections.emptyList() : Collections.singletonList(jaxbListIndex.getColumn());
            
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.LIST_INDEX;
            }
            
            @Override
            public String getSourceName() {
                return null;
            }
            
            @Override
            public String getColumnAttribute() {
                return jaxbListIndex.getColumnAttribute();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return this.columnElements;
            }
        });
    }
    
    public PluralAttributeSequentialIndexSourceImpl(final MappingDocument sourceMappingDocument, final JaxbHbmIndexType jaxbIndex) {
        super(sourceMappingDocument);
        this.base = 0;
        this.xmlNodeName = null;
        if (StringHelper.isEmpty(jaxbIndex.getType())) {
            this.typeSource = new HibernateTypeSourceImpl("integer");
        }
        else {
            this.typeSource = new HibernateTypeSourceImpl(jaxbIndex.getType());
        }
        this.valueSources = RelationalValueSourceHelper.buildValueSources(sourceMappingDocument, null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.INDEX;
            }
            
            @Override
            public String getSourceName() {
                return null;
            }
            
            @Override
            public String getColumnAttribute() {
                return jaxbIndex.getColumnAttribute();
            }
            
            @Override
            public SizeSource getSizeSource() {
                return Helper.interpretSizeSource(jaxbIndex.getLength(), null, (Integer)null);
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return jaxbIndex.getColumn();
            }
        });
    }
    
    @Override
    public boolean areValuesIncludedInInsertByDefault() {
        return true;
    }
    
    @Override
    public boolean areValuesIncludedInUpdateByDefault() {
        return false;
    }
    
    @Override
    public boolean areValuesNullableByDefault() {
        return false;
    }
    
    @Override
    public int getBase() {
        return this.base;
    }
    
    @Override
    public PluralAttributeIndexNature getNature() {
        return PluralAttributeIndexNature.SEQUENTIAL;
    }
    
    @Override
    public HibernateTypeSourceImpl getTypeInformation() {
        return this.typeSource;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.xmlNodeName;
    }
    
    @Override
    public List<RelationalValueSource> getRelationalValueSources() {
        return this.valueSources;
    }
}
