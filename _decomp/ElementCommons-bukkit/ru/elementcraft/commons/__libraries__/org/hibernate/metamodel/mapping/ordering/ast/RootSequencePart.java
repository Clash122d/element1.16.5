// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.TranslationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;

public class RootSequencePart implements SequencePart
{
    private final PluralAttributePath pluralAttributePath;
    
    public RootSequencePart(final PluralAttributeMapping pluralAttributeMapping) {
        this.pluralAttributePath = new PluralAttributePath(pluralAttributeMapping);
    }
    
    @Override
    public SequencePart resolvePathPart(final String name, final String identifier, final boolean isTerminal, final TranslationContext translationContext) {
        final DomainPath subDomainPath = this.pluralAttributePath.resolvePathPart(name, identifier, isTerminal, translationContext);
        if (subDomainPath != null) {
            return subDomainPath;
        }
        if (isTerminal) {
            return new ColumnReference(translationContext.getFactory().getJdbcServices().getDialect().quote(identifier), false);
        }
        throw new PathResolutionException("Could not resolve order-by path : " + this.pluralAttributePath.getReferenceModelPart().getCollectionDescriptor().getRole() + " -> " + name);
    }
}
