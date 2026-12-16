// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.IdentifiableTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNaturalIdType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.TableInformationContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmEntityBaseDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmRootEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.TableSpecificationSource;

public class RootEntitySourceImpl extends AbstractEntitySourceImpl
{
    private final TableSpecificationSource primaryTable;
    
    protected RootEntitySourceImpl(final MappingDocument sourceMappingDocument, final JaxbHbmRootEntityType entityElement) {
        super(sourceMappingDocument, entityElement);
        this.primaryTable = Helper.createTableSource(this.sourceMappingDocument(), entityElement, this, entityElement.getRowid(), entityElement.getComment(), entityElement.getCheck());
        this.afterInstantiation();
    }
    
    @Override
    protected void buildAttributeSources(final AttributesHelper.Callback attributeBuildingCallback) {
        final JaxbHbmNaturalIdType naturalId = this.jaxbEntityMapping().getNaturalId();
        if (naturalId != null) {
            final NaturalIdMutability naturalIdMutability = naturalId.isMutable() ? NaturalIdMutability.MUTABLE : NaturalIdMutability.IMMUTABLE;
            AttributesHelper.processAttributes(this.sourceMappingDocument(), attributeBuildingCallback, naturalId.getAttributes(), null, naturalIdMutability);
        }
        super.buildAttributeSources(attributeBuildingCallback);
    }
    
    @Override
    protected JaxbHbmRootEntityType jaxbEntityMapping() {
        return (JaxbHbmRootEntityType)super.jaxbEntityMapping();
    }
    
    @Override
    public TableSpecificationSource getPrimaryTable() {
        return this.primaryTable;
    }
    
    @Override
    public String getDiscriminatorMatchValue() {
        return this.jaxbEntityMapping().getDiscriminatorValue();
    }
    
    @Override
    public IdentifiableTypeSource getSuperType() {
        return null;
    }
}
