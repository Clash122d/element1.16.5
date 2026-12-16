// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MultiTableSqmMutationConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public abstract class AbstractDeleteExecutionDelegate implements TableBasedDeleteHandler.ExecutionDelegate
{
    private final EntityMappingType entityDescriptor;
    private final TemporaryTable idTable;
    private final AfterUseAction afterUseAction;
    private final SqmDeleteStatement<?> sqmDelete;
    private final DomainParameterXref domainParameterXref;
    private final SessionFactoryImplementor sessionFactory;
    private final Function<SharedSessionContractImplementor, String> sessionUidAccess;
    private final MultiTableSqmMutationConverter converter;
    
    public AbstractDeleteExecutionDelegate(final EntityMappingType entityDescriptor, final TemporaryTable idTable, final AfterUseAction afterUseAction, final SqmDeleteStatement<?> sqmDelete, final DomainParameterXref domainParameterXref, final QueryOptions queryOptions, final LoadQueryInfluencers loadQueryInfluencers, final QueryParameterBindings queryParameterBindings, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final SessionFactoryImplementor sessionFactory) {
        this.entityDescriptor = entityDescriptor;
        this.idTable = idTable;
        this.afterUseAction = afterUseAction;
        this.sqmDelete = sqmDelete;
        this.domainParameterXref = domainParameterXref;
        this.sessionFactory = sessionFactory;
        this.sessionUidAccess = sessionUidAccess;
        this.converter = new MultiTableSqmMutationConverter(entityDescriptor, this.getSqmDelete(), this.getSqmDelete().getTarget(), this.getDomainParameterXref(), queryOptions, loadQueryInfluencers, queryParameterBindings, this.getSessionFactory());
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    public TemporaryTable getIdTable() {
        return this.idTable;
    }
    
    public AfterUseAction getAfterUseAction() {
        return this.afterUseAction;
    }
    
    public SqmDeleteStatement<?> getSqmDelete() {
        return this.sqmDelete;
    }
    
    public DomainParameterXref getDomainParameterXref() {
        return this.domainParameterXref;
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    public Function<SharedSessionContractImplementor, String> getSessionUidAccess() {
        return this.sessionUidAccess;
    }
    
    public MultiTableSqmMutationConverter getConverter() {
        return this.converter;
    }
}
