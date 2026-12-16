// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface DomainResultGraphNode
{
    default boolean containsAnyNonScalarResults() {
        return false;
    }
    
    @Incubating
    void collectValueIndexesToCache(final BitSet p0);
    
    JavaType<?> getResultJavaType();
    
    default NavigablePath getNavigablePath() {
        return null;
    }
    
    default boolean appliesTo(final GraphImplementor<?> graphImplementor, final JpaMetamodel metamodel) {
        return false;
    }
}
