// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;

public class CteMutationStrategy implements SqmMultiTableMutationStrategy
{
    public static final String SHORT_NAME = "cte";
    public static final String ID_TABLE_NAME = "id_cte";
    private final EntityPersister rootDescriptor;
    private final SessionFactoryImplementor sessionFactory;
    private final CteTable idCteTable;
    
    public CteMutationStrategy(final EntityMappingType rootEntityType, final RuntimeModelCreationContext runtimeModelCreationContext) {
        this(rootEntityType.getEntityPersister(), runtimeModelCreationContext);
    }
    
    public CteMutationStrategy(final EntityPersister rootDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        this.rootDescriptor = rootDescriptor;
        this.sessionFactory = runtimeModelCreationContext.getSessionFactory();
        final Dialect dialect = runtimeModelCreationContext.getDialect();
        if (!dialect.supportsNonQueryWithCTE()) {
            throw new UnsupportedOperationException(this.getClass().getSimpleName() + " can only be used with Dialects that support CTE that can take UPDATE or DELETE statements as well");
        }
        if (!dialect.supportsValuesList()) {
            throw new UnsupportedOperationException(this.getClass().getSimpleName() + " can only be used with Dialects that support VALUES lists");
        }
        this.idCteTable = CteTable.createIdTable("id_cte", rootDescriptor);
    }
    
    @Override
    public int executeDelete(final SqmDeleteStatement<?> sqmDelete, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext context) {
        this.checkMatch(sqmDelete);
        CteDeleteHandler deleteHandler;
        if (this.rootDescriptor.getSoftDeleteMapping() != null) {
            deleteHandler = new CteSoftDeleteHandler(this.idCteTable, sqmDelete, domainParameterXref, this, this.sessionFactory);
        }
        else {
            deleteHandler = new CteDeleteHandler(this.idCteTable, sqmDelete, domainParameterXref, this, this.sessionFactory);
        }
        return deleteHandler.execute(context);
    }
    
    @Override
    public int executeUpdate(final SqmUpdateStatement<?> sqmUpdate, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext context) {
        this.checkMatch(sqmUpdate);
        return new CteUpdateHandler(this.idCteTable, sqmUpdate, domainParameterXref, this, this.sessionFactory).execute(context);
    }
    
    protected void checkMatch(final SqmDeleteOrUpdateStatement<?> sqmStatement) {
        final String targetEntityName = sqmStatement.getTarget().getEntityName();
        final EntityPersister targetEntityDescriptor = this.sessionFactory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(targetEntityName);
        if (targetEntityDescriptor != this.rootDescriptor && !this.rootDescriptor.isSubclassEntityName(targetEntityDescriptor.getEntityName())) {
            throw new IllegalArgumentException(String.format(Locale.ROOT, "Target of query [%s] did not match configured entity [%s]", targetEntityName, this.rootDescriptor.getEntityName()));
        }
    }
    
    protected EntityPersister getRootDescriptor() {
        return this.rootDescriptor;
    }
    
    protected SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    protected CteTable getIdCteTable() {
        return this.idCteTable;
    }
}
