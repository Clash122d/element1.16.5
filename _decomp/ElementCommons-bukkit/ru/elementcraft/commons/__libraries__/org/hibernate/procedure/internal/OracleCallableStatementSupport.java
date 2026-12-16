// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;

public class OracleCallableStatementSupport extends StandardCallableStatementSupport
{
    public static final StandardCallableStatementSupport REF_CURSOR_INSTANCE;
    
    public OracleCallableStatementSupport(final boolean supportsRefCursors) {
        super(supportsRefCursors);
    }
    
    @Override
    protected void appendNameParameter(final StringBuilder buffer, final ProcedureParameterImplementor parameter, final JdbcCallParameterRegistration registration) {
        buffer.append(parameter.getName()).append(" => ?");
    }
    
    static {
        REF_CURSOR_INSTANCE = new OracleCallableStatementSupport(true);
    }
}
