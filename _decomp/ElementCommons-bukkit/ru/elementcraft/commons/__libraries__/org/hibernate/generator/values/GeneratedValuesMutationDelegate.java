// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.values;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;

public interface GeneratedValuesMutationDelegate
{
    TableMutationBuilder<?> createTableMutationBuilder(final Expectation p0, final SessionFactoryImplementor p1);
    
    PreparedStatement prepareStatement(final String p0, final SharedSessionContractImplementor p1);
    
    GeneratedValues performMutation(final PreparedStatementDetails p0, final JdbcValueBindings p1, final Object p2, final SharedSessionContractImplementor p3);
    
    EventType getTiming();
    
    boolean supportsArbitraryValues();
    
    boolean supportsRowId();
    
    JdbcValuesMappingProducer getGeneratedValuesMappingProducer();
}
