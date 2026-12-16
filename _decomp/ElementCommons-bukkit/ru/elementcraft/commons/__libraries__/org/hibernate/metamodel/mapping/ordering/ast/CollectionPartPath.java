// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.TranslationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.AbstractDomainPath;

public class CollectionPartPath extends AbstractDomainPath
{
    private final NavigablePath navigablePath;
    private final PluralAttributePath lhs;
    private final CollectionPart referencedPart;
    
    CollectionPartPath(final PluralAttributePath lhs, final CollectionPart referencedPart) {
        this.lhs = lhs;
        this.referencedPart = referencedPart;
        this.navigablePath = lhs.getNavigablePath().append(referencedPart.getPartName());
    }
    
    @Override
    public PluralAttributeMapping getPluralAttribute() {
        return this.lhs.getPluralAttribute();
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public PluralAttributePath getLhs() {
        return this.lhs;
    }
    
    @Override
    public CollectionPart getReferenceModelPart() {
        return this.referencedPart;
    }
    
    @Override
    public SequencePart resolvePathPart(final String name, final String identifier, final boolean isTerminal, final TranslationContext translationContext) {
        if (this.referencedPart instanceof ModelPartContainer) {
            final ModelPart subPart = ((ModelPartContainer)this.referencedPart).findSubPart(name, null);
            return new DomainPathContinuation(this.navigablePath.append(name), this, subPart);
        }
        throw new PathResolutionException("Could not resolve order-by path : " + this.navigablePath + " -> " + name);
    }
}
