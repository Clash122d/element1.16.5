// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public interface AssemblerCreationState
{
    default boolean isDynamicInstantiation() {
        return false;
    }
    
    default boolean containsMultipleCollectionFetches() {
        return true;
    }
    
    int acquireInitializerId();
    
    Initializer<?> resolveInitializer(final NavigablePath p0, final ModelPart p1, final Supplier<Initializer<?>> p2);
    
     <P extends FetchParent> Initializer<?> resolveInitializer(final P p0, final InitializerParent<?> p1, final InitializerProducer<P> p2);
    
    SqlAstCreationContext getSqlAstCreationContext();
}
