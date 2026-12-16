// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.NaturalIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSourceToOne;

public abstract class AbstractToOneAttributeSourceImpl extends AbstractHbmSourceNode implements SingularAttributeSourceToOne
{
    private final NaturalIdMutability naturalIdMutability;
    
    AbstractToOneAttributeSourceImpl(final MappingDocument sourceMappingDocument, final NaturalIdMutability naturalIdMutability) {
        super(sourceMappingDocument);
        this.naturalIdMutability = naturalIdMutability;
    }
    
    @Override
    public NaturalIdMutability getNaturalIdMutability() {
        return this.naturalIdMutability;
    }
    
    @Override
    public boolean isSingular() {
        return true;
    }
    
    @Override
    public boolean isVirtualAttribute() {
        return false;
    }
    
    @Override
    public GenerationTiming getGenerationTiming() {
        return GenerationTiming.NEVER;
    }
    
    @Override
    public boolean isIgnoreNotFound() {
        return false;
    }
    
    @Override
    public boolean isMappedBy() {
        return false;
    }
    
    @Override
    public AttributeSource getAttributeSource() {
        return this;
    }
    
    @Override
    public boolean createForeignKeyConstraint() {
        return true;
    }
}
