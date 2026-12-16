// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.TranslationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.Set;

public class FkDomainPathContinuation extends DomainPathContinuation
{
    private final Set<String> possiblePaths;
    
    public FkDomainPathContinuation(final NavigablePath navigablePath, final DomainPath lhs, final ToOneAttributeMapping referencedModelPart) {
        super(navigablePath, lhs, referencedModelPart);
        this.possiblePaths = referencedModelPart.getTargetKeyPropertyNames();
    }
    
    public FkDomainPathContinuation(final NavigablePath navigablePath, final DomainPath lhs, final ModelPart referencedModelPart, final Set<String> possiblePaths) {
        super(navigablePath, lhs, referencedModelPart);
        this.possiblePaths = possiblePaths;
    }
    
    @Override
    public SequencePart resolvePathPart(final String name, final String identifier, final boolean isTerminal, final TranslationContext translationContext) {
        if (!this.possiblePaths.contains(name)) {
            throw new PathResolutionException("Domain path of type `" + this.referencedModelPart.getPartMappingType() + "` -> `" + name);
        }
        final HashSet<String> furtherPaths = new HashSet<String>();
        for (final String possiblePath : this.possiblePaths) {
            if (possiblePath.startsWith(name) && possiblePath.length() > name.length() && possiblePath.charAt(name.length()) == '.') {
                furtherPaths.add(possiblePath.substring(name.length() + 2));
            }
        }
        return new FkDomainPathContinuation(this.navigablePath.append(name), this, ((ModelPartContainer)this.referencedModelPart).findSubPart(name, null), furtherPaths);
    }
}
