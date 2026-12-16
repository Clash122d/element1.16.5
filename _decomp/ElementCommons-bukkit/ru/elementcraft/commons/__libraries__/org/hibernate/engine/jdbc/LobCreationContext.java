// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.sql.SQLException;
import java.sql.Connection;

public interface LobCreationContext
{
     <T> T execute(final Callback<T> p0);
    
    default <T> T fromContext(final Callback<T> callback) {
        return (T)this.execute((Callback<Object>)callback);
    }
    
    @FunctionalInterface
    public interface Callback<T>
    {
        T executeOnConnection(final Connection p0) throws SQLException;
        
        default T from(final Connection connection) throws SQLException {
            return this.executeOnConnection(connection);
        }
    }
}
