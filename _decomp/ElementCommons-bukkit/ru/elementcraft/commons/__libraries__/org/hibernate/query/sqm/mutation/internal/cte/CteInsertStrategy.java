// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;

public class CteInsertStrategy implements SqmMultiTableInsertStrategy
{
    public static final String SHORT_NAME = "cte";
    private final EntityPersister rootDescriptor;
    private final SessionFactoryImplementor sessionFactory;
    private final CteTable entityCteTable;
    
    public CteInsertStrategy(final EntityMappingType rootEntityType, final RuntimeModelCreationContext runtimeModelCreationContext) {
        this(rootEntityType.getEntityPersister(), runtimeModelCreationContext);
    }
    
    public CteInsertStrategy(final EntityPersister rootDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        this.rootDescriptor = rootDescriptor;
        this.sessionFactory = runtimeModelCreationContext.getSessionFactory();
        final Dialect dialect = runtimeModelCreationContext.getDialect();
        if (!dialect.supportsNonQueryWithCTE()) {
            throw new UnsupportedOperationException(this.getClass().getSimpleName() + " can only be used with Dialects that support CTE that can take UPDATE or DELETE statements as well");
        }
        if (!dialect.supportsValuesList()) {
            throw new UnsupportedOperationException(this.getClass().getSimpleName() + " can only be used with Dialects that support VALUES lists");
        }
        final String originalTableName = rootDescriptor.getEntityPersister().getSynchronizedQuerySpaces()[0];
        String name;
        if (Identifier.isQuoted(originalTableName)) {
            name = dialect.quote("HTE_" + Identifier.unQuote(originalTableName));
        }
        else {
            name = "HTE_" + originalTableName;
        }
        String qualifiedTableName;
        if (name.length() > dialect.getMaxIdentifierLength()) {
            qualifiedTableName = name.substring(0, dialect.getMaxIdentifierLength());
        }
        else {
            qualifiedTableName = name;
        }
        this.entityCteTable = CteTable.createEntityTable(qualifiedTableName, rootDescriptor);
    }
    
    @Override
    public int executeInsert(final SqmInsertStatement<?> sqmInsertStatement, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext context) {
        return new CteInsertHandler(this.entityCteTable, sqmInsertStatement, domainParameterXref, this.sessionFactory).execute(context);
    }
    
    protected EntityPersister getRootDescriptor() {
        return this.rootDescriptor;
    }
    
    protected SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    protected CteTable getEntityCteTable() {
        return this.entityCteTable;
    }
}
