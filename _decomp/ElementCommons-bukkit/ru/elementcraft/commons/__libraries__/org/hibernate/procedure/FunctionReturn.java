// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.procedure.ProcedureParameter;

public interface FunctionReturn<T> extends ProcedureParameter<T>
{
    int getJdbcTypeCode();
}
