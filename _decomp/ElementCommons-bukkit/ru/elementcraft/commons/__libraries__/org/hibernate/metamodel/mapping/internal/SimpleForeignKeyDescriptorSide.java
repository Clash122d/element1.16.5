// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;

public class SimpleForeignKeyDescriptorSide implements ForeignKeyDescriptor.Side
{
    private final ForeignKeyDescriptor.Nature nature;
    private final BasicValuedModelPart modelPart;
    
    public SimpleForeignKeyDescriptorSide(final ForeignKeyDescriptor.Nature nature, final BasicValuedModelPart modelPart) {
        this.nature = nature;
        this.modelPart = modelPart;
    }
    
    @Override
    public ForeignKeyDescriptor.Nature getNature() {
        return this.nature;
    }
    
    @Override
    public BasicValuedModelPart getModelPart() {
        return this.modelPart;
    }
}
