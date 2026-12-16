// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal.NativeSelectQueryPlanImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeSelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeSelectQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterRecognizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

@Incubating
public interface NativeQueryInterpreter extends Service
{
    void recognizeParameters(final String p0, final ParameterRecognizer p1);
    
    default <R> NativeSelectQueryPlan<R> createQueryPlan(final NativeSelectQueryDefinition<R> queryDefinition, final SessionFactoryImplementor sessionFactory) {
        return new NativeSelectQueryPlanImpl<R>(queryDefinition.getSqlString(), queryDefinition.getAffectedTableNames(), queryDefinition.getQueryParameterOccurrences(), queryDefinition.getResultSetMapping(), sessionFactory);
    }
}
