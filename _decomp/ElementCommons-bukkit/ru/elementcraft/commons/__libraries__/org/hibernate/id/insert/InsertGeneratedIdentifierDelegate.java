// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableInsertBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;

@Deprecated(forRemoval = true, since = "6.5")
public interface InsertGeneratedIdentifierDelegate extends GeneratedValuesMutationDelegate
{
    default TableInsertBuilder createTableInsertBuilder(final BasicEntityIdentifierMapping identifierMapping, final Expectation expectation, final SessionFactoryImplementor sessionFactory) {
        return (TableInsertBuilder)this.createTableMutationBuilder(expectation, sessionFactory);
    }
    
    PreparedStatement prepareStatement(final String p0, final SharedSessionContractImplementor p1);
    
    default Object performInsert(final PreparedStatementDetails insertStatementDetails, final JdbcValueBindings valueBindings, final Object entity, final SharedSessionContractImplementor session) {
        final EntityPersister entityPersister = session.getEntityPersister(null, entity);
        final GeneratedValues generatedValues = this.performMutation(insertStatementDetails, valueBindings, entity, session);
        return generatedValues.getGeneratedValue(entityPersister.getIdentifierMapping());
    }
    
    default String prepareIdentifierGeneratingInsert(final String insertSQL) {
        return insertSQL;
    }
    
    default Object performInsert(final String insertSQL, final SharedSessionContractImplementor session, final Binder binder) {
        final EntityPersister entityPersister = session.getEntityPersister(null, binder.getEntity());
        final GeneratedValues generatedValues = this.performInsertReturning(insertSQL, session, binder);
        return generatedValues.getGeneratedValue(entityPersister.getIdentifierMapping());
    }
    
    GeneratedValues performInsertReturning(final String p0, final SharedSessionContractImplementor p1, final Binder p2);
}
