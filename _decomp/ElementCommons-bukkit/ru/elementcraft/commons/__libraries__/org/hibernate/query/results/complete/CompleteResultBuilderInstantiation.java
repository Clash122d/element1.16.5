// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal.DynamicInstantiationResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.DynamicInstantiationNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal.ArgumentDomainResult;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilderInstantiationValued;

public class CompleteResultBuilderInstantiation implements CompleteResultBuilder, ResultBuilderInstantiationValued
{
    private final JavaType<?> javaType;
    private final List<ResultBuilder> argumentResultBuilders;
    
    public CompleteResultBuilderInstantiation(final JavaType<?> javaType, final List<ResultBuilder> argumentResultBuilders) {
        this.javaType = javaType;
        this.argumentResultBuilders = argumentResultBuilders;
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.javaType.getJavaTypeClass();
    }
    
    @Override
    public ResultBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public DomainResult<?> buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final List<ArgumentDomainResult<?>> argumentDomainResults = new ArrayList<ArgumentDomainResult<?>>(this.argumentResultBuilders.size());
        for (int i = 0; i < this.argumentResultBuilders.size(); ++i) {
            final ResultBuilder argumentResultBuilder = this.argumentResultBuilders.get(i);
            final ArgumentDomainResult<?> argumentDomainResult = new ArgumentDomainResult<Object>(argumentResultBuilder.buildResult(jdbcResultsMetadata, i, legacyFetchResolver, domainResultCreationState));
            argumentDomainResults.add(argumentDomainResult);
        }
        return new DynamicInstantiationResultImpl<Object>(null, DynamicInstantiationNature.CLASS, this.javaType, argumentDomainResults);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompleteResultBuilderInstantiation that = (CompleteResultBuilderInstantiation)o;
        return this.javaType.equals(that.javaType) && this.argumentResultBuilders.equals(that.argumentResultBuilders);
    }
    
    @Override
    public int hashCode() {
        int result = this.javaType.hashCode();
        result = 31 * result + this.argumentResultBuilders.hashCode();
        return result;
    }
}
