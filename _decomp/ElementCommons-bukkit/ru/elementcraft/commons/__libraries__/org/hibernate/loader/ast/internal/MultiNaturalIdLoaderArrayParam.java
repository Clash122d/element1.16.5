// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.BasicAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SimpleNaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SqlArrayMultiKeyLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoader;

public class MultiNaturalIdLoaderArrayParam<E> implements MultiNaturalIdLoader<E>, SqlArrayMultiKeyLoader
{
    private final EntityMappingType entityDescriptor;
    private final Class<?> keyArrayClass;
    
    public MultiNaturalIdLoaderArrayParam(final EntityMappingType entityDescriptor) {
        assert entityDescriptor.getNaturalIdMapping() instanceof SimpleNaturalIdMapping;
        this.entityDescriptor = entityDescriptor;
        final Class<?> keyClass = entityDescriptor.getNaturalIdMapping().getJavaType().getJavaTypeClass();
        this.keyArrayClass = LoaderHelper.createTypedArray(keyClass, 0).getClass();
    }
    
    @Override
    public EntityMappingType getLoadable() {
        return this.entityDescriptor;
    }
    
    protected SimpleNaturalIdMapping getNaturalIdMapping() {
        return (SimpleNaturalIdMapping)this.entityDescriptor.getNaturalIdMapping();
    }
    
    protected BasicAttributeMapping getNaturalIdAttribute() {
        return (BasicAttributeMapping)this.getNaturalIdMapping().asAttributeMapping();
    }
    
    @Override
    public <K> List<E> multiLoad(K[] naturalIds, final MultiNaturalIdLoadOptions loadOptions, final SharedSessionContractImplementor session) {
        if (naturalIds == null) {
            throw new IllegalArgumentException("`naturalIds` is null");
        }
        if (naturalIds.length == 0) {
            return Collections.emptyList();
        }
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isTraceEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.tracef("MultiNaturalIdLoaderArrayParam#multiLoadStarting - `%s`", this.entityDescriptor.getEntityName());
        }
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        naturalIds = LoaderHelper.normalizeKeys(naturalIds, this.getNaturalIdAttribute(), session, sessionFactory);
        final LockOptions lockOptions = (loadOptions.getLockOptions() == null) ? new LockOptions(LockMode.NONE) : loadOptions.getLockOptions();
        final BasicTypeRegistry basicTypeRegistry = sessionFactory.getTypeConfiguration().getBasicTypeRegistry();
        final BasicType<?> arrayBasicType = basicTypeRegistry.getRegisteredType(this.keyArrayClass);
        final JdbcMapping arrayJdbcMapping = MultiKeyLoadHelper.resolveArrayJdbcMapping(arrayBasicType, this.getNaturalIdMapping().getSingleJdbcMapping(), this.keyArrayClass, sessionFactory);
        final JdbcParameter jdbcParameter = new JdbcParameterImpl(arrayJdbcMapping);
        final SelectStatement sqlAst = LoaderSelectBuilder.createSelectBySingleArrayParameter(this.getLoadable(), this.getNaturalIdAttribute(), session.getLoadQueryInfluencers(), lockOptions, jdbcParameter, sessionFactory);
        final JdbcOperationQuerySelect jdbcSelectOperation = sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(sessionFactory, sqlAst).translate(JdbcParameterBindings.NO_BINDINGS, QueryOptions.NONE);
        return LoaderHelper.loadByArrayParameter(naturalIds, sqlAst, jdbcSelectOperation, jdbcParameter, arrayJdbcMapping, null, null, null, lockOptions, session.isDefaultReadOnly(), session);
    }
}
