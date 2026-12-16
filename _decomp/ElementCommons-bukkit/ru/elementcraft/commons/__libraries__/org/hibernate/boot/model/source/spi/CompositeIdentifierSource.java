// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;

public interface CompositeIdentifierSource extends IdentifierSource, EmbeddableSourceContributor
{
    IdentifierGeneratorDefinition getIndividualAttributeIdGenerator(final String p0);
}
