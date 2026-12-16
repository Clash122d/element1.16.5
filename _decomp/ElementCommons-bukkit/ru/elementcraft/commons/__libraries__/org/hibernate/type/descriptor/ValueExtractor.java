// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public interface ValueExtractor<X>
{
    X extract(final ResultSet p0, final int p1, final WrapperOptions p2) throws SQLException;
    
    X extract(final CallableStatement p0, final int p1, final WrapperOptions p2) throws SQLException;
    
    X extract(final CallableStatement p0, final String p1, final WrapperOptions p2) throws SQLException;
}
