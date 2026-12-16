// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class ImplicitFetchBuilderPlural implements ImplicitFetchBuilder
{
    private final NavigablePath fetchPath;
    private final PluralAttributeMapping fetchable;
    
    public ImplicitFetchBuilderPlural(final NavigablePath fetchPath, final PluralAttributeMapping fetchable, final DomainResultCreationState creationState) {
        this.fetchPath = fetchPath;
        this.fetchable = fetchable;
    }
    
    @Override
    public FetchBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public Fetch buildFetch(final FetchParent parent, final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState creationState) {
        final Fetch fetch = parent.generateFetchableFetch(this.fetchable, fetchPath, this.fetchable.getMappedFetchOptions().getTiming(), false, null, creationState);
        return fetch;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ImplicitFetchBuilderPlural that = (ImplicitFetchBuilderPlural)o;
        return this.fetchPath.equals(that.fetchPath) && this.fetchable.equals(that.fetchable);
    }
    
    @Override
    public int hashCode() {
        int result = this.fetchPath.hashCode();
        result = 31 * result + this.fetchable.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "ImplicitFetchBuilderPlural(" + this.fetchPath;
    }
}
