// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.TranslationContext;

public interface SequencePart
{
    SequencePart resolvePathPart(final String p0, final String p1, final boolean p2, final TranslationContext p3);
}
