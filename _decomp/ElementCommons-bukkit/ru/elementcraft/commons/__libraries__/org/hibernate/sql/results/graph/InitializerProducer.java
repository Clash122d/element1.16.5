// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

public interface InitializerProducer<P extends FetchParent>
{
    Initializer<?> createInitializer(final P p0, final InitializerParent<?> p1, final AssemblerCreationState p2);
}
