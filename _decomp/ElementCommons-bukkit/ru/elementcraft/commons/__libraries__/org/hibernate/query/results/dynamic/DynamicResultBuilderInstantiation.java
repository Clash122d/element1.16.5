// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal.DynamicInstantiationResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.DynamicInstantiationNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal.ArgumentDomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.Builders;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilderInstantiationValued;

public class DynamicResultBuilderInstantiation<J> implements DynamicResultBuilder, ResultBuilderInstantiationValued, NativeQuery.InstantiationResultNode<J>
{
    private final JavaType<J> javaType;
    private final List<InstantiationArgument> argumentResultBuilders;
    
    public DynamicResultBuilderInstantiation(final JavaType<J> javaType) {
        this.javaType = javaType;
        this.argumentResultBuilders = new ArrayList<InstantiationArgument>();
    }
    
    private DynamicResultBuilderInstantiation(final DynamicResultBuilderInstantiation<J> original) {
        this.javaType = original.javaType;
        final List<InstantiationArgument> arguments = new ArrayList<InstantiationArgument>(original.argumentResultBuilders.size());
        for (final InstantiationArgument argument : original.argumentResultBuilders) {
            arguments.add(new InstantiationArgument(argument.argumentBuilder.cacheKeyInstance(), argument.resultAlias));
        }
        this.argumentResultBuilders = arguments;
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.javaType.getJavaTypeClass();
    }
    
    @Override
    public NativeQuery.InstantiationResultNode<J> addBasicArgument(final String columnAlias, final String argumentAlias) {
        this.argumentResultBuilders.add(new InstantiationArgument(Builders.scalar(columnAlias), argumentAlias));
        return this;
    }
    
    @Override
    public DynamicResultBuilderInstantiation cacheKeyInstance() {
        return new DynamicResultBuilderInstantiation(this);
    }
    
    @Override
    public DomainResult<?> buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        if (this.argumentResultBuilders.isEmpty()) {
            throw new IllegalStateException("DynamicResultBuilderInstantiation defined no arguments");
        }
        final List<ArgumentDomainResult<?>> argumentDomainResults = new ArrayList<ArgumentDomainResult<?>>(this.argumentResultBuilders.size());
        for (int i = 0; i < this.argumentResultBuilders.size(); ++i) {
            final InstantiationArgument argument = this.argumentResultBuilders.get(i);
            final ArgumentDomainResult<?> argumentDomainResult = new ArgumentDomainResult<Object>(argument.argumentBuilder.buildResult(jdbcResultsMetadata, i, legacyFetchResolver, domainResultCreationState));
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
        final DynamicResultBuilderInstantiation<?> that = (DynamicResultBuilderInstantiation<?>)o;
        return this.javaType.equals(that.javaType) && this.argumentResultBuilders.equals(that.argumentResultBuilders);
    }
    
    @Override
    public int hashCode() {
        int result = this.javaType.hashCode();
        result = 31 * result + this.argumentResultBuilders.hashCode();
        return result;
    }
    
    private static class InstantiationArgument
    {
        private final DynamicResultBuilder argumentBuilder;
        private final String resultAlias;
        
        public InstantiationArgument(final DynamicResultBuilder argumentBuilder, final String resultAlias) {
            this.argumentBuilder = argumentBuilder;
            this.resultAlias = resultAlias;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final InstantiationArgument that = (InstantiationArgument)o;
            return this.argumentBuilder.equals(that.argumentBuilder) && this.resultAlias.equals(that.resultAlias);
        }
        
        @Override
        public int hashCode() {
            int result = this.argumentBuilder.hashCode();
            result = 31 * result + this.resultAlias.hashCode();
            return result;
        }
    }
}
