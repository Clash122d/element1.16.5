// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;

public class EmbeddedForeignKeyDescriptorSide implements ForeignKeyDescriptor.Side
{
    private final ForeignKeyDescriptor.Nature nature;
    private final EmbeddableValuedModelPart modelPart;
    
    public EmbeddedForeignKeyDescriptorSide(final ForeignKeyDescriptor.Nature nature, final EmbeddableValuedModelPart modelPart) {
        this.nature = nature;
        this.modelPart = modelPart;
    }
    
    @Override
    public ForeignKeyDescriptor.Nature getNature() {
        return this.nature;
    }
    
    @Override
    public EmbeddableValuedModelPart getModelPart() {
        return this.modelPart;
    }
}
