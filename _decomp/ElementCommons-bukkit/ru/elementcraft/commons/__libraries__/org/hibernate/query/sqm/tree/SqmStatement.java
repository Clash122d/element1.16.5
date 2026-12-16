// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmJpaCriteriaParameterWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.JpaCriteriaParameter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryableCriteria;

public interface SqmStatement<T> extends SqmQuery<T>, JpaQueryableCriteria<T>, SqmVisitableNode
{
    SqmQuerySource getQuerySource();
    
    Set<SqmParameter<?>> getSqmParameters();
    
    ParameterResolutions resolveParameters();
    
    SqmStatement<T> copy(final SqmCopyContext p0);
    
    public interface ParameterResolutions
    {
        public static final ParameterResolutions EMPTY = new ParameterResolutions() {
            @Override
            public Set<SqmParameter<?>> getSqmParameters() {
                return Collections.emptySet();
            }
            
            @Override
            public Map<JpaCriteriaParameter<?>, SqmJpaCriteriaParameterWrapper<?>> getJpaCriteriaParamResolutions() {
                return Collections.emptyMap();
            }
        };
        
        default ParameterResolutions empty() {
            return ParameterResolutions.EMPTY;
        }
        
        Set<SqmParameter<?>> getSqmParameters();
        
        Map<JpaCriteriaParameter<?>, SqmJpaCriteriaParameterWrapper<?>> getJpaCriteriaParamResolutions();
    }
}
