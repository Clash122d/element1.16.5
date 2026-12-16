// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterBindingImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryParameterBindingImpl;

public class ProcedureParameterBindingImpl<T> extends QueryParameterBindingImpl<T> implements ProcedureParameterBindingImplementor<T>
{
    public ProcedureParameterBindingImpl(final ProcedureParameterImplementor<T> queryParameter, final SessionFactoryImplementor sessionFactory) {
        super(queryParameter, sessionFactory);
    }
}
