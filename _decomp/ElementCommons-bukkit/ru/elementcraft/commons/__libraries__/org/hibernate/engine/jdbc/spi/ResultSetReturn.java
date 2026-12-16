// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public interface ResultSetReturn
{
    ResultSet extract(final PreparedStatement p0, final String p1);
    
    ResultSet extract(final Statement p0, final String p1);
    
    ResultSet execute(final PreparedStatement p0, final String p1);
    
    ResultSet execute(final Statement p0, final String p1);
    
    int executeUpdate(final PreparedStatement p0, final String p1);
    
    int executeUpdate(final Statement p0, final String p1);
}
