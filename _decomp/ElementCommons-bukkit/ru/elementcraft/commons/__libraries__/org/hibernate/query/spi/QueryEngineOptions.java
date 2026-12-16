// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.ValueHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;

public interface QueryEngineOptions
{
    HqlTranslator getCustomHqlTranslator();
    
    SqmTranslatorFactory getCustomSqmTranslatorFactory();
    
    Map<String, SqmFunctionDescriptor> getCustomSqlFunctionMap();
    
    SqmFunctionRegistry getCustomSqmFunctionRegistry();
    
    SqmMultiTableMutationStrategy getCustomSqmMultiTableMutationStrategy();
    
    SqmMultiTableInsertStrategy getCustomSqmMultiTableInsertStrategy();
    
    JpaCompliance getJpaCompliance();
    
    ValueHandlingMode getCriteriaValueHandlingMode();
    
    boolean isPortableIntegerDivisionEnabled();
}
