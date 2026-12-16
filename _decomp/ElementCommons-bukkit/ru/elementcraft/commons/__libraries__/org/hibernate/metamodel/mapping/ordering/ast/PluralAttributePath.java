// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.TranslationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.AbstractDomainPath;

public class PluralAttributePath extends AbstractDomainPath
{
    private final NavigablePath navigablePath;
    private final PluralAttributeMapping pluralAttributeMapping;
    
    PluralAttributePath(final PluralAttributeMapping pluralAttributeMapping) {
        this.navigablePath = new NavigablePath(pluralAttributeMapping.getRootPathName());
        this.pluralAttributeMapping = pluralAttributeMapping;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public DomainPath getLhs() {
        return null;
    }
    
    @Override
    public PluralAttributeMapping getReferenceModelPart() {
        return this.pluralAttributeMapping;
    }
    
    @Override
    public DomainPath resolvePathPart(final String name, final String identifier, final boolean isTerminal, final TranslationContext translationContext) {
        final ModelPart subPart = this.pluralAttributeMapping.findSubPart(name, null);
        if (subPart == null) {
            if (this.pluralAttributeMapping.getElementDescriptor() instanceof EmbeddableValuedModelPart) {
                final EmbeddableValuedModelPart elementDescriptor = (EmbeddableValuedModelPart)this.pluralAttributeMapping.getElementDescriptor();
                final ModelPart elementSubPart = elementDescriptor.findSubPart(name, null);
                if (elementSubPart != null) {
                    final CollectionPartPath elementPath = new CollectionPartPath(this, (CollectionPart)elementDescriptor);
                    return new DomainPathContinuation(elementPath.getNavigablePath().append(name), this, elementSubPart);
                }
            }
            if (this.pluralAttributeMapping.getIndexDescriptor() instanceof EmbeddableValuedModelPart) {
                final EmbeddableValuedModelPart indexDescriptor = (EmbeddableValuedModelPart)this.pluralAttributeMapping.getIndexDescriptor();
                final ModelPart indexSubPart = indexDescriptor.findSubPart(name, null);
                if (indexSubPart != null) {
                    final CollectionPartPath indexPath = new CollectionPartPath(this, (CollectionPart)indexDescriptor);
                    return new DomainPathContinuation(indexPath.getNavigablePath().append(name), this, indexSubPart);
                }
            }
            return null;
        }
        if (subPart instanceof CollectionPart) {
            return new CollectionPartPath(this, (CollectionPart)subPart);
        }
        if (subPart instanceof EmbeddableValuedModelPart) {
            return new DomainPathContinuation(this.navigablePath.append(name), this, subPart);
        }
        if (subPart instanceof ToOneAttributeMapping) {
            return new FkDomainPathContinuation(this.navigablePath.append(name), this, (ToOneAttributeMapping)subPart);
        }
        final CollectionPartPath elementPath2 = new CollectionPartPath(this, this.pluralAttributeMapping.getElementDescriptor());
        return (DomainPath)elementPath2.resolvePathPart(name, identifier, isTerminal, translationContext);
    }
}
