// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseConstant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;

public class DynamicResultBuilderEntityCalculated implements DynamicResultBuilderEntity, NativeQuery.RootReturn
{
    private final NavigablePath navigablePath;
    private final EntityMappingType entityMapping;
    private final String tableAlias;
    private final LockMode explicitLockMode;
    
    public DynamicResultBuilderEntityCalculated(final EntityMappingType entityMapping, final String tableAlias, final LockMode explicitLockMode) {
        this.entityMapping = entityMapping;
        this.navigablePath = new NavigablePath(entityMapping.getEntityName());
        this.tableAlias = tableAlias;
        this.explicitLockMode = explicitLockMode;
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.entityMapping.getJavaType().getJavaTypeClass();
    }
    
    @Override
    public EntityMappingType getEntityMapping() {
        return this.entityMapping;
    }
    
    @Override
    public String getTableAlias() {
        return this.tableAlias;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public LockMode getLockMode() {
        return this.explicitLockMode;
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
    public String getDiscriminatorAlias() {
        return null;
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
    public DynamicResultBuilderEntityCalculated cacheKeyInstance() {
        return this;
    }
    
    @Override
    public EntityResult buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final TableGroup tableGroup = this.entityMapping.createRootTableGroup(true, this.navigablePath, this.tableAlias, new SqlAliasBaseConstant(this.tableAlias), null, creationStateImpl);
        creationStateImpl.getFromClauseAccess().registerTableGroup(this.navigablePath, tableGroup);
        if (this.explicitLockMode != null) {
            domainResultCreationState.getSqlAstCreationState().registerLockMode(this.tableAlias, this.explicitLockMode);
        }
        return (EntityResult)this.entityMapping.createDomainResult(this.navigablePath, tableGroup, this.tableAlias, domainResultCreationState);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DynamicResultBuilderEntityCalculated that = (DynamicResultBuilderEntityCalculated)o;
        return this.navigablePath.equals(that.navigablePath) && this.entityMapping.equals(that.entityMapping) && this.tableAlias.equals(that.tableAlias) && this.explicitLockMode == that.explicitLockMode;
    }
    
    @Override
    public int hashCode() {
        int result = this.navigablePath.hashCode();
        result = 31 * result + this.entityMapping.hashCode();
        result = 31 * result + this.tableAlias.hashCode();
        result = 31 * result + ((this.explicitLockMode != null) ? this.explicitLockMode.hashCode() : 0);
        return result;
    }
}
