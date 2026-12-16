// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import java.util.Date;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface MutationQuery extends CommonQueryContract
{
    int executeUpdate();
    
    MutationQuery setFlushMode(final FlushModeType p0);
    
    MutationQuery setHibernateFlushMode(final FlushMode p0);
    
    MutationQuery setTimeout(final int p0);
    
    MutationQuery setComment(final String p0);
    
    MutationQuery setHint(final String p0, final Object p1);
    
    MutationQuery setParameter(final String p0, final Object p1);
    
     <P> MutationQuery setParameter(final String p0, final P p1, final Class<P> p2);
    
     <P> MutationQuery setParameter(final String p0, final P p1, final BindableType<P> p2);
    
    MutationQuery setParameter(final String p0, final Instant p1, final TemporalType p2);
    
    MutationQuery setParameter(final String p0, final Calendar p1, final TemporalType p2);
    
    MutationQuery setParameter(final String p0, final Date p1, final TemporalType p2);
    
    MutationQuery setParameter(final int p0, final Object p1);
    
     <P> MutationQuery setParameter(final int p0, final P p1, final Class<P> p2);
    
     <P> MutationQuery setParameter(final int p0, final P p1, final BindableType<P> p2);
    
    MutationQuery setParameter(final int p0, final Instant p1, final TemporalType p2);
    
    MutationQuery setParameter(final int p0, final Date p1, final TemporalType p2);
    
    MutationQuery setParameter(final int p0, final Calendar p1, final TemporalType p2);
    
     <T> MutationQuery setParameter(final QueryParameter<T> p0, final T p1);
    
     <P> MutationQuery setParameter(final QueryParameter<P> p0, final P p1, final Class<P> p2);
    
     <P> MutationQuery setParameter(final QueryParameter<P> p0, final P p1, final BindableType<P> p2);
    
     <T> MutationQuery setParameter(final Parameter<T> p0, final T p1);
    
    MutationQuery setParameter(final Parameter<Calendar> p0, final Calendar p1, final TemporalType p2);
    
    MutationQuery setParameter(final Parameter<Date> p0, final Date p1, final TemporalType p2);
    
    MutationQuery setParameterList(final String p0, final Collection p1);
    
     <P> MutationQuery setParameterList(final String p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> MutationQuery setParameterList(final String p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    MutationQuery setParameterList(final String p0, final Object[] p1);
    
     <P> MutationQuery setParameterList(final String p0, final P[] p1, final Class<P> p2);
    
     <P> MutationQuery setParameterList(final String p0, final P[] p1, final BindableType<P> p2);
    
    MutationQuery setParameterList(final int p0, final Collection p1);
    
     <P> MutationQuery setParameterList(final int p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> MutationQuery setParameterList(final int p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
    MutationQuery setParameterList(final int p0, final Object[] p1);
    
     <P> MutationQuery setParameterList(final int p0, final P[] p1, final Class<P> p2);
    
     <P> MutationQuery setParameterList(final int p0, final P[] p1, final BindableType<P> p2);
    
     <P> MutationQuery setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1);
    
     <P> MutationQuery setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final Class<P> p2);
    
     <P> MutationQuery setParameterList(final QueryParameter<P> p0, final Collection<? extends P> p1, final BindableType<P> p2);
    
     <P> MutationQuery setParameterList(final QueryParameter<P> p0, final P[] p1);
    
     <P> MutationQuery setParameterList(final QueryParameter<P> p0, final P[] p1, final Class<P> p2);
    
     <P> MutationQuery setParameterList(final QueryParameter<P> p0, final P[] p1, final BindableType<P> p2);
    
    MutationQuery setProperties(final Object p0);
    
    MutationQuery setProperties(final Map p0);
}
