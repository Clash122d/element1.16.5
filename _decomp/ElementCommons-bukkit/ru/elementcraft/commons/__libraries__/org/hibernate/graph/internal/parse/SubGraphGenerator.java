// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal.parse;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AttributeNodeImplementor;

@FunctionalInterface
public interface SubGraphGenerator
{
    SubGraphImplementor<?> createSubGraph(final AttributeNodeImplementor<?> p0, final String p1, final SessionFactoryImplementor p2);
}
