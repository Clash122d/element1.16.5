// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.IdentifiableTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmDiscriminatorSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.TableInformationContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmEntityBaseDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.TableSpecificationSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntitySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SubclassEntitySource;

public class SubclassEntitySourceImpl extends AbstractEntitySourceImpl implements SubclassEntitySource
{
    private final EntitySource container;
    private final TableSpecificationSource primaryTable;
    
    protected SubclassEntitySourceImpl(final MappingDocument sourceMappingDocument, final JaxbHbmEntityBaseDefinition entityElement, final EntitySource container) {
        super(sourceMappingDocument, entityElement);
        this.container = container;
        this.primaryTable = ((entityElement instanceof TableInformationContainer) ? Helper.createTableSource(this.sourceMappingDocument(), (TableInformationContainer)entityElement, this) : null);
        this.afterInstantiation();
    }
    
    @Override
    public TableSpecificationSource getPrimaryTable() {
        return this.primaryTable;
    }
    
    @Override
    public String getDiscriminatorMatchValue() {
        return JaxbHbmDiscriminatorSubclassEntityType.class.isInstance(this.jaxbEntityMapping()) ? ((JaxbHbmDiscriminatorSubclassEntityType)this.jaxbEntityMapping()).getDiscriminatorValue() : null;
    }
    
    @Override
    public IdentifiableTypeSource getSuperType() {
        return this.container;
    }
}
