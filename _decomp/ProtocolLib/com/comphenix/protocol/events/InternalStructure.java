// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.events;

import com.comphenix.protocol.wrappers.Converters;
import java.util.Optional;
import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.reflect.EquivalentConverter;

public class InternalStructure extends AbstractStructure
{
    protected static final EquivalentConverter<InternalStructure> CONVERTER;
    
    public InternalStructure(final Object handle, final StructureModifier<Object> structureModifier) {
        super(handle, structureModifier);
    }
    
    public static EquivalentConverter<InternalStructure> getConverter() {
        return InternalStructure.CONVERTER;
    }
    
    public StructureModifier<InternalStructure> getStructures() {
        return this.structureModifier.withType(Object.class, InternalStructure.CONVERTER);
    }
    
    public StructureModifier<Optional<InternalStructure>> getOptionalStructures() {
        return this.structureModifier.withType(Optional.class, Converters.optional(InternalStructure.CONVERTER));
    }
    
    @Override
    public String toString() {
        return "InternalStructure[handle=" + this.handle + " (" + this.handle.getClass().getSimpleName() + ")]";
    }
    
    static {
        CONVERTER = new EquivalentConverter<InternalStructure>() {
            @Override
            public Object getGeneric(final InternalStructure specific) {
                return specific.handle;
            }
            
            @Override
            public InternalStructure getSpecific(final Object generic) {
                return new InternalStructure(generic, new StructureModifier<Object>(generic.getClass()).withTarget(generic));
            }
            
            @Override
            public Class<InternalStructure> getSpecificType() {
                return InternalStructure.class;
            }
        };
    }
}
