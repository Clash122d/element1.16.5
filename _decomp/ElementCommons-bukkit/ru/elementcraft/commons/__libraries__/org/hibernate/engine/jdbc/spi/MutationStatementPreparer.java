// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

import java.sql.PreparedStatement;

public interface MutationStatementPreparer
{
    PreparedStatement prepareStatement(final String p0, final boolean p1);
    
    PreparedStatement prepareStatement(final String p0, final int p1);
    
    PreparedStatement prepareStatement(final String p0, final String[] p1);
}
