// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import java.sql.SQLException;
import java.sql.PreparedStatement;

public interface Binder
{
    void bindValues(final PreparedStatement p0) throws SQLException;
    
    Object getEntity();
}
