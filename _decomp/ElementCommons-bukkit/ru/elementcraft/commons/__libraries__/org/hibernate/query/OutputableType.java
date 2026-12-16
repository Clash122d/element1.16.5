// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface OutputableType<J> extends BindableType<J>
{
    boolean canDoExtraction();
    
    JdbcType getJdbcType();
    
    J extract(final CallableStatement p0, final int p1, final SharedSessionContractImplementor p2) throws SQLException;
    
    J extract(final CallableStatement p0, final String p1, final SharedSessionContractImplementor p2) throws SQLException;
}
