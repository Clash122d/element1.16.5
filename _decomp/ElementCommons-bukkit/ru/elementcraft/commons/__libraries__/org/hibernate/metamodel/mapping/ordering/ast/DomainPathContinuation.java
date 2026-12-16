// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.TranslationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.AbstractDomainPath;

public class DomainPathContinuation extends AbstractDomainPath
{
    protected final NavigablePath navigablePath;
    protected final ModelPart referencedModelPart;
    private final DomainPath lhs;
    
    public DomainPathContinuation(final NavigablePath navigablePath, final DomainPath lhs, final ModelPart referencedModelPart) {
        this.navigablePath = navigablePath;
        this.lhs = lhs;
        this.referencedModelPart = referencedModelPart;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public DomainPath getLhs() {
        return this.lhs;
    }
    
    @Override
    public ModelPart getReferenceModelPart() {
        return this.referencedModelPart;
    }
    
    @Override
    public SequencePart resolvePathPart(final String name, final String identifier, final boolean isTerminal, final TranslationContext translationContext) {
        if (!(this.referencedModelPart instanceof EmbeddableValuedModelPart)) {
            throw new PathResolutionException("Domain path of type `" + this.referencedModelPart.getPartMappingType() + "` -> `" + name);
        }
        final EmbeddableMappingType embeddableMappingType = (EmbeddableMappingType)this.referencedModelPart.getPartMappingType();
        final ModelPart subPart = embeddableMappingType.findSubPart(name, null);
        if (subPart == null) {
            throw new PathResolutionException("Could not resolve path token : " + this.referencedModelPart + " -> " + name);
        }
        return new DomainPathContinuation(this.navigablePath.append(name), this, subPart);
    }
}
