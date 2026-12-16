// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Query;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.procedure.ProcedureParameter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NameableQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.StoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SynchronizeableQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;

public interface ProcedureCall extends CommonQueryContract, SynchronizeableQuery, StoredProcedureQuery, NameableQuery, AutoCloseable
{
    public static final String FUNCTION_RETURN_TYPE_HINT = "hibernate.procedure.function_return_jdbc_type_code";
    
    String getProcedureName();
    
    boolean isFunctionCall();
    
    ProcedureCall markAsFunctionCall(final int p0);
    
    ProcedureCall markAsFunctionCall(final Class<?> p0);
    
    ProcedureCall markAsFunctionCall(final BasicTypeReference<?> p0);
    
     <T> ProcedureParameter<T> registerParameter(final int p0, final Class<T> p1, final ParameterMode p2);
    
     <T> ProcedureParameter<T> registerParameter(final int p0, final BasicTypeReference<T> p1, final ParameterMode p2);
    
    ProcedureCall registerStoredProcedureParameter(final int p0, final BasicTypeReference<?> p1, final ParameterMode p2);
    
    ProcedureParameter getParameterRegistration(final int p0);
    
     <T> ProcedureParameter<T> registerParameter(final String p0, final Class<T> p1, final ParameterMode p2) throws NamedParametersNotSupportedException;
    
     <T> ProcedureParameter<T> registerParameter(final String p0, final BasicTypeReference<T> p1, final ParameterMode p2) throws NamedParametersNotSupportedException;
    
    ProcedureCall registerStoredProcedureParameter(final String p0, final BasicTypeReference<?> p1, final ParameterMode p2);
    
    ProcedureParameter getParameterRegistration(final String p0);
    
    List<ProcedureParameter> getRegisteredParameters();
    
    ProcedureOutputs getOutputs();
    
    default void close() {
        this.getOutputs().release();
    }
    
    ProcedureCall addSynchronizedQuerySpace(final String p0);
    
    ProcedureCall addSynchronizedEntityName(final String p0) throws MappingException;
    
    ProcedureCall addSynchronizedEntityClass(final Class p0) throws MappingException;
    
    NamedCallableQueryMemento toMemento(final String p0);
    
    ProcedureCall setHint(final String p0, final Object p1);
    
     <T> ProcedureCall setParameter(final Parameter<T> p0, final T p1);
    
    ProcedureCall setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    ProcedureCall setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    ProcedureCall setParameter(final String p0, final Object p1);
    
    ProcedureCall setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    ProcedureCall setParameter(final String p0, final Date p1, final TemporalType p2);
    
    ProcedureCall setParameter(final int p0, final Object p1);
    
    ProcedureCall setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
    ProcedureCall setParameter(final int p0, final Date p1, final TemporalType p2);
    
    ProcedureCall setFlushMode(final FlushModeType p0);
    
    ProcedureCall registerStoredProcedureParameter(final int p0, final Class p1, final ParameterMode p2);
    
    ProcedureCall registerStoredProcedureParameter(final String p0, final Class p1, final ParameterMode p2);
}
