// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface FetchBuilder
{
    Fetch buildFetch(final FetchParent p0, final NavigablePath p1, final JdbcValuesMetadata p2, final BiFunction<String, String, DynamicFetchBuilderLegacy> p3, final DomainResultCreationState p4);
    
    default void visitFetchBuilders(final BiConsumer<String, FetchBuilder> consumer) {
    }
    
    FetchBuilder cacheKeyInstance();
}
