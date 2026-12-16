// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.NaturalIdHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.UniqueKeySelectingDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.InsertReturningDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.GetGeneratedKeysDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.InsertGeneratedIdentifierDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public interface OnExecutionGenerator extends Generator
{
    boolean referenceColumnsInSql(final Dialect p0);
    
    boolean writePropertyValue();
    
    String[] getReferencedColumnValues(final Dialect p0);
    
    @Incubating
    default InsertGeneratedIdentifierDelegate getGeneratedIdentifierDelegate(final PostInsertIdentityPersister persister) {
        final SessionFactoryImplementor factory = persister.getFactory();
        final Dialect dialect = factory.getJdbcServices().getDialect();
        if (dialect.supportsInsertReturningGeneratedKeys() && factory.getSessionFactoryOptions().isGetGeneratedKeysEnabled()) {
            return new GetGeneratedKeysDelegate(persister, false, EventType.INSERT);
        }
        if (dialect.supportsInsertReturning() && GeneratedValuesHelper.noCustomSql(persister, EventType.INSERT)) {
            return new InsertReturningDelegate(persister, EventType.INSERT);
        }
        return new UniqueKeySelectingDelegate(persister, this.getUniqueKeyPropertyNames(persister), EventType.INSERT);
    }
    
    @Incubating
    default String[] getUniqueKeyPropertyNames(final EntityPersister persister) {
        return NaturalIdHelper.getNaturalIdPropertyNames(persister);
    }
    
    default boolean generatedOnExecution() {
        return true;
    }
}
