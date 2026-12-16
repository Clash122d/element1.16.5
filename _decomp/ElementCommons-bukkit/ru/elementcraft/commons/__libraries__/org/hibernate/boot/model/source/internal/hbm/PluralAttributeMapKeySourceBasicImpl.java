// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeIndexNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmIndexType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.TypeContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmMapKeyBasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeMapKeySourceBasic;

public class PluralAttributeMapKeySourceBasicImpl extends AbstractHbmSourceNode implements PluralAttributeMapKeySourceBasic
{
    private final HibernateTypeSourceImpl typeSource;
    private final List<RelationalValueSource> valueSources;
    private final String xmlNodeName;
    
    public PluralAttributeMapKeySourceBasicImpl(final MappingDocument sourceMappingDocument, final JaxbHbmMapKeyBasicType jaxbMapKey) {
        super(sourceMappingDocument);
        this.typeSource = new HibernateTypeSourceImpl(jaxbMapKey);
        this.valueSources = RelationalValueSourceHelper.buildValueSources(this.sourceMappingDocument(), null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.MAP_KEY;
            }
            
            @Override
            public String getSourceName() {
                return null;
            }
            
            @Override
            public String getFormulaAttribute() {
                return jaxbMapKey.getFormulaAttribute();
            }
            
            @Override
            public String getColumnAttribute() {
                return jaxbMapKey.getColumnAttribute();
            }
            
            @Override
            public List getColumnOrFormulaElements() {
                return jaxbMapKey.getColumnOrFormula();
            }
            
            @Override
            public SizeSource getSizeSource() {
                return Helper.interpretSizeSource(jaxbMapKey.getLength(), null, (Integer)null);
            }
        });
        this.xmlNodeName = jaxbMapKey.getNode();
    }
    
    public PluralAttributeMapKeySourceBasicImpl(final MappingDocument sourceMappingDocument, final JaxbHbmIndexType jaxbIndex) {
        super(sourceMappingDocument);
        this.typeSource = new HibernateTypeSourceImpl(jaxbIndex.getType());
        this.valueSources = RelationalValueSourceHelper.buildValueSources(this.sourceMappingDocument(), null, new RelationalValueSourceHelper.AbstractColumnsAndFormulasSource() {
            @Override
            public XmlElementMetadata getSourceType() {
                return XmlElementMetadata.MAP_KEY;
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
        this.xmlNodeName = null;
    }
    
    @Override
    public PluralAttributeIndexNature getNature() {
        return PluralAttributeIndexNature.BASIC;
    }
    
    @Override
    public List<RelationalValueSource> getRelationalValueSources() {
        return this.valueSources;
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
    public HibernateTypeSourceImpl getTypeInformation() {
        return this.typeSource;
    }
    
    @Override
    public String getXmlNodeName() {
        return this.xmlNodeName;
    }
}
