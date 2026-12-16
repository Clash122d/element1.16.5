// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import java.sql.PreparedStatement;
import java.sql.Statement;

public interface StatementPreparer
{
    Statement createStatement();
    
    PreparedStatement prepareStatement(final String p0);
    
    PreparedStatement prepareStatement(final String p0, final boolean p1);
    
    PreparedStatement prepareStatement(final String p0, final int p1);
    
    PreparedStatement prepareStatement(final String p0, final String[] p1);
    
    PreparedStatement prepareQueryStatement(final String p0, final boolean p1, final ScrollMode p2);
}
