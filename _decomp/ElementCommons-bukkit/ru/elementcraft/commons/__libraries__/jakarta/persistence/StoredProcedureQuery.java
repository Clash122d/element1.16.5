// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.util.List;
import java.util.Date;
import java.util.Calendar;

public interface StoredProcedureQuery extends Query
{
    StoredProcedureQuery setHint(final String p0, final Object p1);
    
     <T> StoredProcedureQuery setParameter(final Parameter<T> p0, final T p1);
    
    StoredProcedureQuery setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    StoredProcedureQuery setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    StoredProcedureQuery setParameter(final String p0, final Object p1);
    
    StoredProcedureQuery setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    StoredProcedureQuery setParameter(final String p0, final Date p1, final TemporalType p2);
    
    StoredProcedureQuery setParameter(final int p0, final Object p1);
    
    StoredProcedureQuery setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
    StoredProcedureQuery setParameter(final int p0, final Date p1, final TemporalType p2);
    
    StoredProcedureQuery setFlushMode(final FlushModeType p0);
    
    StoredProcedureQuery registerStoredProcedureParameter(final int p0, final Class p1, final ParameterMode p2);
    
    StoredProcedureQuery registerStoredProcedureParameter(final String p0, final Class p1, final ParameterMode p2);
    
    Object getOutputParameterValue(final int p0);
    
    Object getOutputParameterValue(final String p0);
    
    boolean execute();
    
    int executeUpdate();
    
    List getResultList();
    
    Object getSingleResult();
    
    boolean hasMoreResults();
    
    int getUpdateCount();
}
