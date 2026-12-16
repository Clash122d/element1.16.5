// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface DomainResultAssembler<J>
{
    J assemble(final RowProcessingState p0);
    
    JavaType<J> getAssembledJavaType();
    
    default void resolveState(final RowProcessingState rowProcessingState) {
        this.assemble(rowProcessingState);
    }
    
    default Initializer<?> getInitializer() {
        return null;
    }
    
    default <X> void forEachResultAssembler(final BiConsumer<Initializer<?>, X> consumer, final X arg) {
    }
}
