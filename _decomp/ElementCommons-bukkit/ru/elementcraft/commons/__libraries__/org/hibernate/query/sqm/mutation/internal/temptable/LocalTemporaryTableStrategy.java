// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;

public class LocalTemporaryTableStrategy
{
    public static final String SHORT_NAME = "local_temporary";
    public static final String DROP_ID_TABLES = "hibernate.query.mutation_strategy.local_temporary.drop_tables";
    private final TemporaryTable temporaryTable;
    private final SessionFactoryImplementor sessionFactory;
    private boolean dropIdTables;
    
    public LocalTemporaryTableStrategy(final TemporaryTable temporaryTable, final SessionFactoryImplementor sessionFactory) {
        this.temporaryTable = temporaryTable;
        this.sessionFactory = sessionFactory;
    }
    
    public void prepare(final MappingModelCreationProcess mappingModelCreationProcess, final JdbcConnectionAccess connectionAccess) {
        final ConfigurationService configService = mappingModelCreationProcess.getCreationContext().getBootstrapContext().getServiceRegistry().requireService(ConfigurationService.class);
        this.dropIdTables = configService.getSetting("hibernate.query.mutation_strategy.local_temporary.drop_tables", StandardConverters.BOOLEAN, false);
    }
    
    public void release(final SessionFactoryImplementor sessionFactory, final JdbcConnectionAccess connectionAccess) {
    }
    
    public TemporaryTable getTemporaryTable() {
        return this.temporaryTable;
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.getTemporaryTable().getEntityDescriptor();
    }
    
    public boolean isDropIdTables() {
        return this.dropIdTables;
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
}
