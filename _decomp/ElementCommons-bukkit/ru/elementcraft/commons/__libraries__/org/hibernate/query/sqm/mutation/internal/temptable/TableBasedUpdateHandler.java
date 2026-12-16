// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.PredicateCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MultiTableSqmMutationConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.UpdateHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.AbstractMutationHandler;

public class TableBasedUpdateHandler extends AbstractMutationHandler implements UpdateHandler
{
    private static final Logger log;
    private final TemporaryTable idTable;
    private final AfterUseAction afterUseAction;
    private final Function<SharedSessionContractImplementor, String> sessionUidAccess;
    private final DomainParameterXref domainParameterXref;
    private final EntityPersister entityDescriptor;
    
    public TableBasedUpdateHandler(final SqmUpdateStatement<?> sqmUpdate, final DomainParameterXref domainParameterXref, final TemporaryTable idTable, final AfterUseAction afterUseAction, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final SessionFactoryImplementor sessionFactory) {
        super(sqmUpdate, sessionFactory);
        this.idTable = idTable;
        this.afterUseAction = afterUseAction;
        this.sessionUidAccess = sessionUidAccess;
        this.domainParameterXref = domainParameterXref;
        final String targetEntityName = sqmUpdate.getTarget().getEntityName();
        this.entityDescriptor = sessionFactory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(targetEntityName);
    }
    
    protected SqmUpdateStatement<?> getSqmUpdate() {
        return this.getSqmDeleteOrUpdateStatement();
    }
    
    @Override
    public SqmUpdateStatement<?> getSqmDeleteOrUpdateStatement() {
        return (SqmUpdateStatement)super.getSqmDeleteOrUpdateStatement();
    }
    
    @Override
    public int execute(final DomainQueryExecutionContext executionContext) {
        if (TableBasedUpdateHandler.log.isTraceEnabled()) {
            TableBasedUpdateHandler.log.tracef("Starting multi-table update execution - %s", this.getSqmDeleteOrUpdateStatement().getRoot().getModel().getName());
        }
        final SqmJdbcExecutionContextAdapter executionContextAdapter = SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(executionContext);
        return this.resolveDelegate(executionContext).execute(executionContextAdapter);
    }
    
    protected ExecutionDelegate resolveDelegate(final DomainQueryExecutionContext executionContext) {
        final SessionFactoryImplementor sessionFactory = this.getSessionFactory();
        final MappingMetamodel domainModel = sessionFactory.getRuntimeMetamodels().getMappingMetamodel();
        final EntityPersister entityDescriptor = domainModel.getEntityDescriptor(this.getSqmDeleteOrUpdateStatement().getTarget().getEntityName());
        final String rootEntityName = entityDescriptor.getRootEntityName();
        final EntityPersister rootEntityDescriptor = domainModel.getEntityDescriptor(rootEntityName);
        final String hierarchyRootTableName = ((Joinable)rootEntityDescriptor).getTableName();
        final MultiTableSqmMutationConverter converterDelegate = new MultiTableSqmMutationConverter(entityDescriptor, this.getSqmDeleteOrUpdateStatement(), this.getSqmDeleteOrUpdateStatement().getTarget(), this.domainParameterXref, executionContext.getQueryOptions(), executionContext.getSession().getLoadQueryInfluencers(), executionContext.getQueryParameterBindings(), sessionFactory);
        final TableGroup updatingTableGroup = converterDelegate.getMutatingTableGroup();
        final TableReference hierarchyRootTableReference = updatingTableGroup.resolveTableReference(updatingTableGroup.getNavigablePath(), hierarchyRootTableName);
        assert hierarchyRootTableReference != null;
        final List<Assignment> assignments = converterDelegate.visitSetClause(this.getSqmDeleteOrUpdateStatement().getSetClause());
        final MultiTableSqmMutationConverter multiTableSqmMutationConverter = converterDelegate;
        final List<Assignment> obj = assignments;
        Objects.requireNonNull(obj);
        multiTableSqmMutationConverter.addVersionedAssignment((Consumer<Assignment>)obj::add, this.getSqmDeleteOrUpdateStatement());
        final PredicateCollector predicateCollector = new PredicateCollector(converterDelegate.visitWhereClause(this.getSqmUpdate().getWhereClause()));
        final EntityPersister entityPersister = entityDescriptor;
        final PredicateCollector obj2 = predicateCollector;
        Objects.requireNonNull(obj2);
        entityPersister.applyBaseRestrictions(obj2::applyPredicate, updatingTableGroup, true, executionContext.getSession().getLoadQueryInfluencers().getEnabledFilters(), false, null, converterDelegate);
        converterDelegate.pruneTableGroupJoins();
        final Map<String, TableReference> tableReferenceByAlias = (Map<String, TableReference>)CollectionHelper.mapOfSize(updatingTableGroup.getTableReferenceJoins().size() + 1);
        final TableReference primaryTableReference = updatingTableGroup.getPrimaryTableReference();
        final Map<String, TableReference> obj3 = tableReferenceByAlias;
        Objects.requireNonNull(obj3);
        this.collectTableReference(primaryTableReference, (BiConsumer<String, TableReference>)obj3::put);
        for (int i = 0; i < updatingTableGroup.getTableReferenceJoins().size(); ++i) {
            final TableReferenceJoin tableReferenceJoin = updatingTableGroup.getTableReferenceJoins().get(i);
            final Map<String, TableReference> obj4 = tableReferenceByAlias;
            Objects.requireNonNull(obj4);
            this.collectTableReference(tableReferenceJoin, (BiConsumer<String, TableReference>)obj4::put);
        }
        return this.buildExecutionDelegate(converterDelegate, this.idTable, this.afterUseAction, this.sessionUidAccess, this.domainParameterXref, updatingTableGroup, tableReferenceByAlias, assignments, predicateCollector.getPredicate(), executionContext);
    }
    
    protected UpdateExecutionDelegate buildExecutionDelegate(final MultiTableSqmMutationConverter sqmConverter, final TemporaryTable idTable, final AfterUseAction afterUseAction, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final DomainParameterXref domainParameterXref, final TableGroup updatingTableGroup, final Map<String, TableReference> tableReferenceByAlias, final List<Assignment> assignments, final Predicate suppliedPredicate, final DomainQueryExecutionContext executionContext) {
        return new UpdateExecutionDelegate(sqmConverter, idTable, afterUseAction, sessionUidAccess, domainParameterXref, updatingTableGroup, tableReferenceByAlias, assignments, suppliedPredicate, executionContext);
    }
    
    protected void collectTableReference(final TableReference tableReference, final BiConsumer<String, TableReference> consumer) {
        consumer.accept(tableReference.getIdentificationVariable(), tableReference);
    }
    
    protected void collectTableReference(final TableReferenceJoin tableReferenceJoin, final BiConsumer<String, TableReference> consumer) {
        this.collectTableReference(tableReferenceJoin.getJoinedTableReference(), consumer);
    }
    
    static {
        log = Logger.getLogger(TableBasedUpdateHandler.class);
    }
    
    public interface ExecutionDelegate
    {
        int execute(final ExecutionContext p0);
    }
}
