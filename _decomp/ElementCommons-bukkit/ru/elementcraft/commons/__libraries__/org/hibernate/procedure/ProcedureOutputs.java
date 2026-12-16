// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.procedure.ProcedureParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.Outputs;

public interface ProcedureOutputs extends Outputs
{
     <T> T getOutputParameterValue(final ProcedureParameter<T> p0);
    
    Object getOutputParameterValue(final String p0);
    
    Object getOutputParameterValue(final int p0);
}
