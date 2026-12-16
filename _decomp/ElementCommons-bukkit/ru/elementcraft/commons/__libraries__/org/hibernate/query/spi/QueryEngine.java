// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedObjectRepository;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi.NativeQueryInterpreter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface QueryEngine
{
    public static final int DEFAULT_QUERY_PLAN_MAX_COUNT = 2048;
    
    NativeQueryInterpreter getNativeQueryInterpreter();
    
    QueryInterpretationCache getInterpretationCache();
    
    SqmFunctionRegistry getSqmFunctionRegistry();
    
    TypeConfiguration getTypeConfiguration();
    
    NodeBuilder getCriteriaBuilder();
    
    void close();
    
    void validateNamedQueries();
    
    NamedObjectRepository getNamedObjectRepository();
    
    HqlTranslator getHqlTranslator();
    
    SqmTranslatorFactory getSqmTranslatorFactory();
    
    default <R> HqlInterpretation<R> interpretHql(final String hql, final Class<R> resultType) {
        return this.getInterpretationCache().resolveHqlInterpretation(hql, resultType, this.getHqlTranslator());
    }
}
