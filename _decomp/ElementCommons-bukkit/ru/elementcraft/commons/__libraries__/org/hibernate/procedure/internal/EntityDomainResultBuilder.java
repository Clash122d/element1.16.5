// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.EntityResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitFetchBuilderBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.BasicValuedFetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;

public class EntityDomainResultBuilder implements ResultBuilder
{
    private final NavigablePath navigablePath;
    private final EntityMappingType entityDescriptor;
    private final BasicValuedFetchBuilder discriminatorFetchBuilder;
    
    public EntityDomainResultBuilder(final EntityMappingType entityDescriptor) {
        this.entityDescriptor = entityDescriptor;
        this.navigablePath = new NavigablePath(entityDescriptor.getEntityName());
        final EntityDiscriminatorMapping discriminatorMapping = entityDescriptor.getDiscriminatorMapping();
        if (discriminatorMapping == null) {
            this.discriminatorFetchBuilder = null;
        }
        else {
            this.discriminatorFetchBuilder = new ImplicitFetchBuilderBasic(this.navigablePath, discriminatorMapping);
        }
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.entityDescriptor.getJavaType().getJavaTypeClass();
    }
    
    @Override
    public ResultBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public EntityResult buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        return new EntityResultImpl(this.navigablePath, this.entityDescriptor, null, LockMode.NONE, entityResult -> {
            if (this.discriminatorFetchBuilder == null) {
                return null;
            }
            else {
                return this.discriminatorFetchBuilder.buildFetch((FetchParent)entityResult, this.navigablePath.append("{discriminator}"), jdbcResultsMetadata, (BiFunction<String, String, DynamicFetchBuilderLegacy>)legacyFetchResolver, domainResultCreationState);
            }
        }, domainResultCreationState);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EntityDomainResultBuilder that = (EntityDomainResultBuilder)o;
        return this.entityDescriptor.equals(that.entityDescriptor);
    }
    
    @Override
    public int hashCode() {
        return this.entityDescriptor.hashCode();
    }
}
