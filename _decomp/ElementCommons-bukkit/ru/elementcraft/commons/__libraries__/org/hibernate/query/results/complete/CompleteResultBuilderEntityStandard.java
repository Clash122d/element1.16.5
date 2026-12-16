// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseConstant;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.BasicValuedFetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;

public class CompleteResultBuilderEntityStandard implements CompleteResultBuilderEntityValued, NativeQuery.RootReturn
{
    private final String tableAlias;
    private final NavigablePath navigablePath;
    private final EntityMappingType entityDescriptor;
    private final LockMode lockMode;
    private final BasicValuedFetchBuilder discriminatorFetchBuilder;
    private final HashMap<String, FetchBuilder> explicitFetchBuilderMap;
    
    public CompleteResultBuilderEntityStandard(final String tableAlias, final NavigablePath navigablePath, final EntityMappingType entityDescriptor, final LockMode lockMode, final BasicValuedFetchBuilder discriminatorFetchBuilder, final HashMap<String, FetchBuilder> explicitFetchBuilderMap) {
        this.tableAlias = tableAlias;
        this.navigablePath = navigablePath;
        this.entityDescriptor = entityDescriptor;
        this.lockMode = lockMode;
        this.discriminatorFetchBuilder = discriminatorFetchBuilder;
        this.explicitFetchBuilderMap = explicitFetchBuilderMap;
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.entityDescriptor.getJavaType().getJavaTypeClass();
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public EntityMappingType getReferencedPart() {
        return this.entityDescriptor;
    }
    
    @Override
    public String getTableAlias() {
        return this.tableAlias;
    }
    
    @Override
    public String getDiscriminatorAlias() {
        return null;
    }
    
    @Override
    public EntityMappingType getEntityMapping() {
        return this.entityDescriptor;
    }
    
    @Override
    public LockMode getLockMode() {
        return this.lockMode;
    }
    
    @Override
    public NativeQuery.RootReturn setLockMode(final LockMode lockMode) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public NativeQuery.RootReturn addIdColumnAliases(final String... aliases) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public NativeQuery.RootReturn setDiscriminatorAlias(final String columnAlias) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public NativeQuery.RootReturn addProperty(final String propertyName, final String columnAlias) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public NativeQuery.ReturnProperty addProperty(final String propertyName) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public ResultBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public EntityResult buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl impl = ResultsHelper.impl(domainResultCreationState);
        impl.disallowPositionalSelections();
        final DomainResultCreationStateImpl domainResultCreationStateImpl = impl;
        final HashMap<String, FetchBuilder> explicitFetchBuilderMap = this.explicitFetchBuilderMap;
        Objects.requireNonNull(explicitFetchBuilderMap);
        domainResultCreationStateImpl.pushExplicitFetchMementoResolver((Function<String, FetchBuilder>)explicitFetchBuilderMap::get);
        try {
            impl.getFromClauseAccess().resolveTableGroup(this.navigablePath, np -> this.entityDescriptor.createRootTableGroup(true, this.navigablePath, this.tableAlias, new SqlAliasBaseConstant(this.tableAlias), null, impl));
            return new EntityResultImpl(this.navigablePath, this.entityDescriptor, this.tableAlias, this.lockMode, entityResult -> {
                if (this.discriminatorFetchBuilder == null) {
                    return null;
                }
                else {
                    return this.discriminatorFetchBuilder.buildFetch((FetchParent)entityResult, this.navigablePath.append("{discriminator}"), jdbcResultsMetadata, (BiFunction<String, String, DynamicFetchBuilderLegacy>)legacyFetchResolver, domainResultCreationState);
                }
            }, domainResultCreationState);
        }
        finally {
            impl.popExplicitFetchMementoResolver();
        }
    }
    
    @Override
    public void visitFetchBuilders(final BiConsumer<String, FetchBuilder> consumer) {
        this.explicitFetchBuilderMap.forEach(consumer);
    }
    
    @Override
    public int hashCode() {
        int result = this.navigablePath.hashCode();
        result = 31 * result + this.entityDescriptor.hashCode();
        result = 31 * result + this.lockMode.hashCode();
        result = 31 * result + ((this.discriminatorFetchBuilder != null) ? this.discriminatorFetchBuilder.hashCode() : 0);
        result = 31 * result + this.explicitFetchBuilderMap.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompleteResultBuilderEntityStandard that = (CompleteResultBuilderEntityStandard)o;
        return this.navigablePath.equals(that.navigablePath) && this.entityDescriptor.equals(that.entityDescriptor) && this.lockMode == that.lockMode && Objects.equals(this.discriminatorFetchBuilder, that.discriminatorFetchBuilder) && this.explicitFetchBuilderMap.equals(that.explicitFetchBuilderMap);
    }
}
