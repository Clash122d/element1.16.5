// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;

public interface ProcedureParameterNamedBinder<J>
{
    boolean canDoSetting();
    
    void nullSafeSet(final CallableStatement p0, final J p1, final String p2, final SharedSessionContractImplementor p3) throws SQLException;
}
