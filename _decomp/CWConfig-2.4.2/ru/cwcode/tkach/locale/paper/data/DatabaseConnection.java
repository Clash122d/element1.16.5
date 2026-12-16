// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.data;

import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.util.Optional;
import java.io.Serializable;

@Deprecated(forRemoval = true)
public class DatabaseConnection implements Serializable
{
    private static final long serialVersionUID = 1L;
    String url;
    String user;
    String password;
    
    public DatabaseConnection() {
        this.url = "jdbc:mysql://localhost:3306/db_name?useSSL=false";
        this.user = "root";
        this.password = "root";
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public String getUser() {
        return this.user;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    public Optional<Connection> getConnection() {
        try {
            return Optional.ofNullable(DriverManager.getConnection(this.url, this.user, this.password));
        }
        catch (final SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
}
