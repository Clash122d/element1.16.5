// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.CallbackImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.SimpleQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptionsAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public class SingleIdLoadPlan<T> implements SingleEntityLoadPlan
{
    private final EntityMappingType entityMappingType;
    private final ModelPart restrictivePart;
    private final LockOptions lockOptions;
    private final JdbcOperationQuerySelect jdbcSelect;
    private final JdbcParametersList jdbcParameters;
    
    public SingleIdLoadPlan(final EntityMappingType entityMappingType, final ModelPart restrictivePart, final SelectStatement sqlAst, final JdbcParametersList jdbcParameters, final LockOptions lockOptions, final SessionFactoryImplementor sessionFactory) {
        this.entityMappingType = entityMappingType;
        this.restrictivePart = restrictivePart;
        this.lockOptions = lockOptions.makeCopy();
        this.jdbcParameters = jdbcParameters;
        final JdbcServices jdbcServices = sessionFactory.getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = jdbcEnvironment.getSqlAstTranslatorFactory();
        this.jdbcSelect = sqlAstTranslatorFactory.buildSelectTranslator(sessionFactory, sqlAst).translate(null, new QueryOptionsAdapter() {
            @Override
            public LockOptions getLockOptions() {
                return lockOptions;
            }
        });
    }
    
    protected LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    protected JdbcParametersList getJdbcParameters() {
        return this.jdbcParameters;
    }
    
    @Override
    public Loadable getLoadable() {
        return this.entityMappingType;
    }
    
    @Override
    public ModelPart getRestrictivePart() {
        return this.restrictivePart;
    }
    
    @Override
    public JdbcOperationQuerySelect getJdbcSelect() {
        return this.jdbcSelect;
    }
    
    protected RowTransformer<T> getRowTransformer() {
        return RowTransformerStandardImpl.instance();
    }
    
    public T load(final Object restrictedValue, final SharedSessionContractImplementor session) {
        return this.load(restrictedValue, null, null, false, session);
    }
    
    public T load(final Object restrictedValue, final Boolean readOnly, final SharedSessionContractImplementor session) {
        return this.load(restrictedValue, null, readOnly, false, session);
    }
    
    public T load(final Object restrictedValue, final Boolean readOnly, final Boolean singleResultExpected, final SharedSessionContractImplementor session) {
        return this.load(restrictedValue, null, readOnly, singleResultExpected, session);
    }
    
    public T load(final Object restrictedValue, final Object entityInstance, final Boolean readOnly, final Boolean singleResultExpected, final SharedSessionContractImplementor session) {
        final int jdbcTypeCount = this.restrictivePart.getJdbcTypeCount();
        assert this.jdbcParameters.size() % jdbcTypeCount == 0;
        JdbcParameterBindings jdbcParameterBindings;
        int offset;
        for (jdbcParameterBindings = new JdbcParameterBindingsImpl(jdbcTypeCount), offset = 0; offset < this.jdbcParameters.size(); offset += jdbcParameterBindings.registerParametersForEachJdbcValue(restrictedValue, offset, this.restrictivePart, this.jdbcParameters, session)) {}
        assert offset == this.jdbcParameters.size();
        final QueryOptions queryOptions = new SimpleQueryOptions(this.lockOptions, readOnly);
        final Callback callback = new CallbackImpl();
        final List<T> list = session.getJdbcServices().getJdbcSelectExecutor().list(this.jdbcSelect, jdbcParameterBindings, new SingleIdExecutionContext(session, entityInstance, restrictedValue, this.entityMappingType.getRootEntityDescriptor(), queryOptions, callback), this.getRowTransformer(), null, ((boolean)singleResultExpected) ? ListResultsConsumer.UniqueSemantic.ASSERT : ListResultsConsumer.UniqueSemantic.FILTER, 1);
        if (list.isEmpty()) {
            return null;
        }
        final T entity = list.get(0);
        callback.invokeAfterLoadActions(entity, this.entityMappingType, session);
        return entity;
    }
    
    private static class SingleIdExecutionContext extends BaseExecutionContext
    {
        private final Object entityInstance;
        private final Object restrictedValue;
        private final EntityMappingType rootEntityDescriptor;
        private final QueryOptions queryOptions;
        private final Callback callback;
        
        public SingleIdExecutionContext(final SharedSessionContractImplementor session, final Object entityInstance, final Object restrictedValue, final EntityMappingType rootEntityDescriptor, final QueryOptions queryOptions, final Callback callback) {
            super(session);
            this.entityInstance = entityInstance;
            this.restrictedValue = restrictedValue;
            this.rootEntityDescriptor = rootEntityDescriptor;
            this.queryOptions = queryOptions;
            this.callback = callback;
        }
        
        @Override
        public Object getEntityInstance() {
            return this.entityInstance;
        }
        
        @Override
        public Object getEntityId() {
            return this.restrictedValue;
        }
        
        @Override
        public EntityMappingType getRootEntityDescriptor() {
            return this.rootEntityDescriptor;
        }
        
        @Override
        public QueryOptions getQueryOptions() {
            return this.queryOptions;
        }
        
        @Override
        public Callback getCallback() {
            return this.callback;
        }
    }
}
