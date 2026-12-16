// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import java.sql.SQLException;
import java.sql.Connection;

public interface ConnectionValidator
{
    public static final ConnectionValidator ALWAYS_VALID = connection -> true;
    
    boolean isValid(final Connection p0) throws SQLException;
}
