// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;

public interface EmbeddableInitializer<Data extends InitializerData> extends InitializerParent<Data>
{
    EmbeddableValuedModelPart getInitializedPart();
    
    InitializerParent<?> getParent();
    
    default boolean isEmbeddableInitializer() {
        return true;
    }
    
    default EmbeddableInitializer<?> asEmbeddableInitializer() {
        return this;
    }
    
    void resetResolvedEntityRegistrations(final RowProcessingState p0);
}
