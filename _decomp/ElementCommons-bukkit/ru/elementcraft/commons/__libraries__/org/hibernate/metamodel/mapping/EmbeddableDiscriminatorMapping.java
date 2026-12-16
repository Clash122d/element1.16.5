// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;

public interface EmbeddableDiscriminatorMapping extends DiscriminatorMapping, FetchOptions
{
    default Object getDiscriminatorValue(final String embeddableClassName) {
        return this.getValueConverter().getDetailsForEntityName(embeddableClassName).getValue();
    }
}
