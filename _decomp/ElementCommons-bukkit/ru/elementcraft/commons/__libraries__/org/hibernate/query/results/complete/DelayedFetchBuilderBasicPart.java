// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.BasicValuedFetchBuilder;

public class DelayedFetchBuilderBasicPart implements CompleteFetchBuilder, BasicValuedFetchBuilder, ModelPartReferenceBasic
{
    private final NavigablePath navigablePath;
    private final BasicValuedModelPart referencedModelPart;
    private final boolean isEnhancedForLazyLoading;
    
    public DelayedFetchBuilderBasicPart(final NavigablePath navigablePath, final BasicValuedModelPart referencedModelPart, final boolean isEnhancedForLazyLoading) {
        this.navigablePath = navigablePath;
        this.referencedModelPart = referencedModelPart;
        this.isEnhancedForLazyLoading = isEnhancedForLazyLoading;
    }
    
    @Override
    public FetchBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public BasicValuedModelPart getReferencedPart() {
        return this.referencedModelPart;
    }
    
    @Override
    public BasicFetch<?> buildFetch(final FetchParent parent, final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        return new BasicFetch<Object>(-1, parent, fetchPath, this.referencedModelPart, null, FetchTiming.DELAYED, this.isEnhancedForLazyLoading, domainResultCreationState, false, false);
    }
    
    @Override
    public List<String> getColumnAliases() {
        return Collections.emptyList();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DelayedFetchBuilderBasicPart that = (DelayedFetchBuilderBasicPart)o;
        return this.isEnhancedForLazyLoading == that.isEnhancedForLazyLoading && this.navigablePath.equals(that.navigablePath) && this.referencedModelPart.equals(that.referencedModelPart);
    }
    
    @Override
    public int hashCode() {
        int result = this.navigablePath.hashCode();
        result = 31 * result + this.referencedModelPart.hashCode();
        result = 31 * result + (this.isEnhancedForLazyLoading ? 1 : 0);
        return result;
    }
}
