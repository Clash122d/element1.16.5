// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.util.List;

public interface JdbcOperation
{
    String getSqlString();
    
    List<JdbcParameterBinder> getParameterBinders();
}
