// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;

public interface SingularAttributeSource extends AttributeSource
{
    boolean isVirtualAttribute();
    
    SingularAttributeNature getSingularAttributeNature();
    
    GenerationTiming getGenerationTiming();
    
    Boolean isInsertable();
    
    Boolean isUpdatable();
    
    boolean isBytecodeLazy();
    
    NaturalIdMutability getNaturalIdMutability();
}
