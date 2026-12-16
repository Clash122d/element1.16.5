// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import java.util.Objects;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import java.sql.Connection;
import java.util.HashMap;

public class TableLinkConnection
{
    private final HashMap<TableLinkConnection, TableLinkConnection> map;
    private final String driver;
    private final String url;
    private final String user;
    private final String password;
    private Connection conn;
    private int useCounter;
    private boolean autocommit;
    
    private TableLinkConnection(final HashMap<TableLinkConnection, TableLinkConnection> map, final String driver, final String url, final String user, final String password) {
        this.autocommit = true;
        this.map = map;
        this.driver = driver;
        this.url = url;
        this.user = user;
        this.password = password;
    }
    
    public static TableLinkConnection open(final HashMap<TableLinkConnection, TableLinkConnection> hashMap, final String s, final String s2, final String s3, final String s4, final boolean b) {
        final TableLinkConnection tableLinkConnection = new TableLinkConnection(hashMap, s, s2, s3, s4);
        if (!b) {
            tableLinkConnection.open();
            return tableLinkConnection;
        }
        synchronized (hashMap) {
            TableLinkConnection tableLinkConnection2 = hashMap.get(tableLinkConnection);
            if (tableLinkConnection2 == null) {
                tableLinkConnection.open();
                hashMap.put(tableLinkConnection, tableLinkConnection);
                tableLinkConnection2 = tableLinkConnection;
            }
            final TableLinkConnection tableLinkConnection3 = tableLinkConnection2;
            ++tableLinkConnection3.useCounter;
            return tableLinkConnection2;
        }
    }
    
    private void open() {
        try {
            this.conn = JdbcUtils.getConnection(this.driver, this.url, this.user, this.password);
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.driver) ^ Objects.hashCode(this.url) ^ Objects.hashCode(this.user) ^ Objects.hashCode(this.password);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o instanceof TableLinkConnection) {
            final TableLinkConnection tableLinkConnection = (TableLinkConnection)o;
            return Objects.equals(this.driver, tableLinkConnection.driver) && Objects.equals(this.url, tableLinkConnection.url) && Objects.equals(this.user, tableLinkConnection.user) && Objects.equals(this.password, tableLinkConnection.password);
        }
        return false;
    }
    
    Connection getConnection() {
        return this.conn;
    }
    
    void close(final boolean b) {
        boolean b2 = false;
        synchronized (this.map) {
            final int useCounter = this.useCounter - 1;
            this.useCounter = useCounter;
            if (useCounter <= 0 || b) {
                b2 = true;
                this.map.remove(this);
            }
        }
        if (b2) {
            JdbcUtils.closeSilently(this.conn);
        }
    }
    
    public void setAutoCommit(final boolean autocommit) {
        this.autocommit = autocommit;
    }
    
    public boolean getAutocommit() {
        return this.autocommit;
    }
}
