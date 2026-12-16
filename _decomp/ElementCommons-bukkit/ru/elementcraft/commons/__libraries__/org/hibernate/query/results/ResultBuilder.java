// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ResultBuilder
{
    DomainResult<?> buildResult(final JdbcValuesMetadata p0, final int p1, final BiFunction<String, String, DynamicFetchBuilderLegacy> p2, final DomainResultCreationState p3);
    
    Class<?> getJavaType();
    
    ResultBuilder cacheKeyInstance();
    
    default void visitFetchBuilders(final BiConsumer<String, FetchBuilder> consumer) {
    }
}
