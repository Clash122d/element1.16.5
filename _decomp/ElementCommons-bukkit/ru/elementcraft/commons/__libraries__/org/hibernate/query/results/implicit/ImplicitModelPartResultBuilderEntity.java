// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilderEntityValued;

public class ImplicitModelPartResultBuilderEntity implements ImplicitModelPartResultBuilder, ResultBuilderEntityValued
{
    private final NavigablePath navigablePath;
    private final EntityValuedModelPart modelPart;
    
    public ImplicitModelPartResultBuilderEntity(final NavigablePath navigablePath, final EntityValuedModelPart modelPart) {
        this.navigablePath = navigablePath;
        this.modelPart = modelPart;
    }
    
    public ImplicitModelPartResultBuilderEntity(final EntityMappingType entityMappingType) {
        this(new NavigablePath(entityMappingType.getEntityName()), entityMappingType);
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.modelPart.getJavaType().getJavaTypeClass();
    }
    
    @Override
    public ResultBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public EntityResult buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        creationStateImpl.disallowPositionalSelections();
        final TableGroup tableGroup = creationStateImpl.getFromClauseAccess().resolveTableGroup(this.navigablePath, np -> {
            if (this.navigablePath.getParent() != null) {
                return creationStateImpl.getFromClauseAccess().getTableGroup(this.navigablePath.getParent());
            }
            else {
                return this.modelPart.getEntityMappingType().createRootTableGroup(true, this.navigablePath, null, null, null, creationStateImpl);
            }
        });
        return (EntityResult)this.modelPart.createDomainResult(this.navigablePath, tableGroup, null, domainResultCreationState);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ImplicitModelPartResultBuilderEntity that = (ImplicitModelPartResultBuilderEntity)o;
        return this.navigablePath.equals(that.navigablePath) && this.modelPart.equals(that.modelPart);
    }
    
    @Override
    public int hashCode() {
        int result = this.navigablePath.hashCode();
        result = 31 * result + this.modelPart.hashCode();
        return result;
    }
}
