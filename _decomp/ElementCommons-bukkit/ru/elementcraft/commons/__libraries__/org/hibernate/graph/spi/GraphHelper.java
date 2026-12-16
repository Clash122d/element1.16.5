// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.Graph;

public class GraphHelper
{
    public static boolean appliesTo(final Graph<?> graph, final ManagedDomainType<?> managedType) {
        final ManagedDomainType<?> graphedType = graph.getGraphedType();
        for (ManagedDomainType<?> superType = managedType; superType != null; superType = superType.getSuperType()) {
            if (graphedType.equals(superType)) {
                return true;
            }
        }
        return false;
    }
}
