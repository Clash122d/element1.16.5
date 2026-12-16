// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterInterpretation;
import java.util.function.Function;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface QueryInterpretationCache
{
    int getNumberOfCachedHqlInterpretations();
    
    int getNumberOfCachedQueryPlans();
    
     <R> HqlInterpretation<R> resolveHqlInterpretation(final String p0, final Class<R> p1, final HqlTranslator p2);
    
     <R> SelectQueryPlan<R> resolveSelectQueryPlan(final Key p0, final Supplier<SelectQueryPlan<R>> p1);
    
    NonSelectQueryPlan getNonSelectQueryPlan(final Key p0);
    
    void cacheNonSelectQueryPlan(final Key p0, final NonSelectQueryPlan p1);
    
    ParameterInterpretation resolveNativeQueryParameters(final String p0, final Function<String, ParameterInterpretation> p1);
    
    boolean isEnabled();
    
    void close();
    
    public interface Key
    {
        default Key prepareForStore() {
            return this;
        }
        
        String getQueryString();
    }
}
