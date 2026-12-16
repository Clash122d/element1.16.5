// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.AutoApplicableConverterDescriptor;

public class AutoApplicableConverterDescriptorBypassedImpl implements AutoApplicableConverterDescriptor
{
    public static final AutoApplicableConverterDescriptorBypassedImpl INSTANCE;
    
    private AutoApplicableConverterDescriptorBypassedImpl() {
    }
    
    @Override
    public ConverterDescriptor getAutoAppliedConverterDescriptorForAttribute(final XProperty xProperty, final MetadataBuildingContext context) {
        return null;
    }
    
    @Override
    public ConverterDescriptor getAutoAppliedConverterDescriptorForCollectionElement(final XProperty xProperty, final MetadataBuildingContext context) {
        return null;
    }
    
    @Override
    public ConverterDescriptor getAutoAppliedConverterDescriptorForMapKey(final XProperty xProperty, final MetadataBuildingContext context) {
        return null;
    }
    
    static {
        INSTANCE = new AutoApplicableConverterDescriptorBypassedImpl();
    }
}
