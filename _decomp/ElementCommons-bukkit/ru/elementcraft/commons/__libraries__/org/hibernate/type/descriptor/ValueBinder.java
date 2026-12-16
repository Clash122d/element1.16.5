// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public interface ValueBinder<X>
{
    void bind(final PreparedStatement p0, final X p1, final int p2, final WrapperOptions p3) throws SQLException;
    
    void bind(final CallableStatement p0, final X p1, final String p2, final WrapperOptions p3) throws SQLException;
    
    default Object getBindValue(final X value, final WrapperOptions options) throws SQLException {
        return value;
    }
}
