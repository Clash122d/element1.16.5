// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;

public interface JdbcParameterBinding
{
    JdbcMapping getBindType();
    
    Object getBindValue();
}
