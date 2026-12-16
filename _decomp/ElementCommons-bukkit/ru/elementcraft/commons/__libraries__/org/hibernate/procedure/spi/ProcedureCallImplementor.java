// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterMetadata;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Query;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.StoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ProcedureParameterMetadataImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureCall;

public interface ProcedureCallImplementor<R> extends ProcedureCall, QueryImplementor<R>
{
    default List<R> getResultList() {
        return this.list();
    }
    
    ParameterStrategy getParameterStrategy();
    
    FunctionReturnImplementor getFunctionReturn();
    
    ProcedureParameterMetadataImplementor getParameterMetadata();
    
    R getSingleResult();
    
    ProcedureCallImplementor<R> registerStoredProcedureParameter(final int p0, final BasicTypeReference<?> p1, final ParameterMode p2);
    
    ProcedureCallImplementor<R> registerStoredProcedureParameter(final String p0, final BasicTypeReference<?> p1, final ParameterMode p2);
    
    ProcedureCallImplementor<R> setHint(final String p0, final Object p1);
    
     <T> ProcedureCallImplementor<R> setParameter(final Parameter<T> p0, final T p1);
    
    ProcedureCallImplementor<R> setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    ProcedureCallImplementor<R> setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    ProcedureCallImplementor<R> setParameter(final String p0, final Object p1);
    
    ProcedureCallImplementor<R> setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    ProcedureCallImplementor<R> setParameter(final String p0, final Date p1, final TemporalType p2);
    
    ProcedureCallImplementor<R> setParameter(final int p0, final Object p1);
    
    ProcedureCallImplementor<R> setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
    ProcedureCallImplementor<R> setParameter(final int p0, final Date p1, final TemporalType p2);
    
    ProcedureCallImplementor<R> setFlushMode(final FlushModeType p0);
    
    ProcedureCallImplementor<R> registerStoredProcedureParameter(final int p0, final Class p1, final ParameterMode p2);
    
    ProcedureCallImplementor<R> registerStoredProcedureParameter(final String p0, final Class p1, final ParameterMode p2);
}
