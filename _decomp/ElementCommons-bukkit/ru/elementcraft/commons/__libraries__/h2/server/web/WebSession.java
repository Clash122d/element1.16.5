// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server.web;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.Timestamp;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.bnf.context.DbContextRule;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.bnf.Bnf;
import ru.elementcraft.commons.__libraries__.h2.bnf.context.DbContents;
import java.sql.DatabaseMetaData;
import java.sql.Connection;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Locale;
import java.util.HashMap;

class WebSession
{
    private static final int MAX_HISTORY = 1000;
    long lastAccess;
    final HashMap<String, Object> map;
    Locale locale;
    Statement executingStatement;
    ResultSet result;
    private final WebServer server;
    private final ArrayList<String> commandHistory;
    private Connection conn;
    private DatabaseMetaData meta;
    private DbContents contents;
    private Bnf bnf;
    private boolean shutdownServerOnDisconnect;
    
    WebSession(final WebServer server) {
        this.map = new HashMap<String, Object>();
        this.contents = new DbContents();
        this.server = server;
        this.commandHistory = server.getCommandHistoryList();
    }
    
    void put(final String key, final Object value) {
        this.map.put(key, value);
    }
    
    Object get(final String s) {
        if ("sessions".equals(s)) {
            return this.server.getSessions();
        }
        return this.map.get(s);
    }
    
    Object remove(final String key) {
        return this.map.remove(key);
    }
    
    Bnf getBnf() {
        return this.bnf;
    }
    
    void loadBnf() {
        try {
            final Bnf instance = Bnf.getInstance(null);
            final DbContextRule dbContextRule = new DbContextRule(this.contents, 0);
            final DbContextRule dbContextRule2 = new DbContextRule(this.contents, 3);
            final DbContextRule dbContextRule3 = new DbContextRule(this.contents, 2);
            final DbContextRule dbContextRule4 = new DbContextRule(this.contents, 1);
            final DbContextRule dbContextRule5 = new DbContextRule(this.contents, 5);
            final DbContextRule dbContextRule6 = new DbContextRule(this.contents, 4);
            instance.updateTopic("procedure", new DbContextRule(this.contents, 6));
            instance.updateTopic("column_name", dbContextRule);
            instance.updateTopic("new_table_alias", dbContextRule2);
            instance.updateTopic("table_alias", dbContextRule3);
            instance.updateTopic("column_alias", dbContextRule6);
            instance.updateTopic("table_name", dbContextRule4);
            instance.updateTopic("schema_name", dbContextRule5);
            instance.linkStatements();
            this.bnf = instance;
        }
        catch (final Exception ex) {
            this.server.traceError(ex);
        }
    }
    
    String getCommand(final int index) {
        return this.commandHistory.get(index);
    }
    
    void addCommand(String trim) {
        if (trim == null) {
            return;
        }
        trim = trim.trim();
        if (trim.isEmpty()) {
            return;
        }
        if (this.commandHistory.size() > 1000) {
            this.commandHistory.remove(0);
        }
        final int index = this.commandHistory.indexOf(trim);
        if (index >= 0) {
            this.commandHistory.remove(index);
        }
        this.commandHistory.add(trim);
        if (this.server.isCommandHistoryAllowed()) {
            this.server.saveCommandHistoryList(this.commandHistory);
        }
    }
    
    ArrayList<String> getCommandHistory() {
        return this.commandHistory;
    }
    
    HashMap<String, Object> getInfo() {
        final HashMap hashMap = new HashMap();
        hashMap.putAll(this.map);
        hashMap.put("lastAccess", new Timestamp(this.lastAccess).toString());
        try {
            hashMap.put("url", (this.conn == null) ? "${text.admin.notConnected}" : this.conn.getMetaData().getURL());
            hashMap.put("user", (this.conn == null) ? "-" : this.conn.getMetaData().getUserName());
            hashMap.put("lastQuery", this.commandHistory.isEmpty() ? "" : this.commandHistory.get(0));
            hashMap.put("executing", (this.executingStatement == null) ? "${text.admin.no}" : "${text.admin.yes}");
        }
        catch (final SQLException ex) {
            DbException.traceThrowable(ex);
        }
        return hashMap;
    }
    
    void setConnection(final Connection conn) throws SQLException {
        this.conn = conn;
        if (conn == null) {
            this.meta = null;
        }
        else {
            this.meta = conn.getMetaData();
        }
        this.contents = new DbContents();
    }
    
    DatabaseMetaData getMetaData() {
        return this.meta;
    }
    
    Connection getConnection() {
        return this.conn;
    }
    
    DbContents getContents() {
        return this.contents;
    }
    
    void setShutdownServerOnDisconnect() {
        this.shutdownServerOnDisconnect = true;
    }
    
    boolean getShutdownServerOnDisconnect() {
        return this.shutdownServerOnDisconnect;
    }
    
    void close() {
        if (this.executingStatement != null) {
            try {
                this.executingStatement.cancel();
            }
            catch (final Exception ex) {}
        }
        if (this.conn != null) {
            try {
                this.conn.close();
            }
            catch (final Exception ex2) {}
        }
    }
}
