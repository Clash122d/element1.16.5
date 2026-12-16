// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.IdClassEmbeddable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.VirtualIdEmbeddable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableValuedFetchable;

public interface NonAggregatedIdentifierMapping extends CompositeIdentifierMapping, EmbeddableValuedFetchable, FetchOptions, VirtualModelPart
{
    VirtualIdEmbeddable getVirtualIdEmbeddable();
    
    IdClassEmbeddable getIdClassEmbeddable();
    
    IdentifierValueMapper getIdentifierValueMapper();
    
    default int getFetchableKey() {
        return -1;
    }
    
    public interface IdentifierValueMapper extends EmbeddableMappingType
    {
        EmbeddableValuedModelPart getEmbeddedPart();
        
        Object getIdentifier(final Object p0, final SharedSessionContractImplementor p1);
        
        void setIdentifier(final Object p0, final Object p1, final SharedSessionContractImplementor p2);
        
        default void forEachAttribute(final IndexedConsumer<SingularAttributeMapping> consumer) {
            this.getEmbeddedPart().getEmbeddableTypeDescriptor().forEachAttributeMapping((IndexedConsumer<? super AttributeMapping>)consumer);
        }
    }
}
