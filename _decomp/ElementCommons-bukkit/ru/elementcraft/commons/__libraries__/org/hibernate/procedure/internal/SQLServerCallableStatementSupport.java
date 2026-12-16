// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;

public class SQLServerCallableStatementSupport extends StandardCallableStatementSupport
{
    public static final StandardCallableStatementSupport INSTANCE;
    
    private SQLServerCallableStatementSupport() {
        super(false);
    }
    
    @Override
    protected void appendNameParameter(final StringBuilder buffer, final ProcedureParameterImplementor parameter, final JdbcCallParameterRegistration registration) {
        buffer.append('@').append(parameter.getName()).append(" = ?");
    }
    
    static {
        INSTANCE = new SQLServerCallableStatementSupport();
    }
}
