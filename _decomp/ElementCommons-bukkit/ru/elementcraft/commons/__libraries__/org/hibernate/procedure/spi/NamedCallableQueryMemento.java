// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;

@Incubating
public interface NamedCallableQueryMemento extends NamedQueryMemento
{
    String getCallableName();
    
    List<ParameterMemento> getParameterMementos();
    
    default ProcedureCall makeProcedureCall(final Session session) {
        return this.makeProcedureCall((SharedSessionContractImplementor)session);
    }
    
    default ProcedureCall makeProcedureCall(final SessionImplementor session) {
        return this.makeProcedureCall((SharedSessionContractImplementor)session);
    }
    
    ParameterStrategy getParameterStrategy();
    
    String[] getResultSetMappingNames();
    
    Class<?>[] getResultSetMappingClasses();
    
    Set<String> getQuerySpaces();
    
    ProcedureCall makeProcedureCall(final SharedSessionContractImplementor p0);
    
    ProcedureCall makeProcedureCall(final SharedSessionContractImplementor p0, final String... p1);
    
    ProcedureCall makeProcedureCall(final SharedSessionContractImplementor p0, final Class<?>... p1);
    
    public interface ParameterMemento extends NamedQueryMemento.ParameterMemento
    {
        ProcedureParameterImplementor<?> resolve(final SharedSessionContractImplementor p0);
    }
}
