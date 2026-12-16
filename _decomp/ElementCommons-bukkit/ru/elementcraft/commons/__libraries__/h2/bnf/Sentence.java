// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.Objects;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.bnf.context.DbTableOrView;
import ru.elementcraft.commons.__libraries__.h2.bnf.context.DbSchema;
import java.util.HashMap;

public class Sentence
{
    public static final int CONTEXT = 0;
    public static final int KEYWORD = 1;
    public static final int FUNCTION = 2;
    private static final int MAX_PROCESSING_TIME = 100;
    private final HashMap<String, String> next;
    private String query;
    private String queryUpper;
    private long stopAtNs;
    private DbSchema lastMatchedSchema;
    private DbTableOrView lastMatchedTable;
    private DbTableOrView lastTable;
    private HashSet<DbTableOrView> tables;
    private HashMap<String, DbTableOrView> aliases;
    
    public Sentence() {
        this.next = new HashMap<String, String>();
    }
    
    public void start() {
        this.stopAtNs = System.nanoTime() + 100000000L;
    }
    
    public void stopIfRequired() {
        if (System.nanoTime() - this.stopAtNs > 0L) {
            throw new IllegalStateException();
        }
    }
    
    public void add(final String str, final String value, final int i) {
        this.next.put(i + "#" + str, value);
    }
    
    public void addAlias(final String key, final DbTableOrView value) {
        if (this.aliases == null) {
            this.aliases = new HashMap<String, DbTableOrView>();
        }
        this.aliases.put(key, value);
    }
    
    public void addTable(final DbTableOrView dbTableOrView) {
        this.lastTable = dbTableOrView;
        if (this.tables == null) {
            this.tables = new HashSet<DbTableOrView>();
        }
        this.tables.add(dbTableOrView);
    }
    
    public HashSet<DbTableOrView> getTables() {
        return this.tables;
    }
    
    public HashMap<String, DbTableOrView> getAliases() {
        return this.aliases;
    }
    
    public DbTableOrView getLastTable() {
        return this.lastTable;
    }
    
    public DbSchema getLastMatchedSchema() {
        return this.lastMatchedSchema;
    }
    
    public void setLastMatchedSchema(final DbSchema lastMatchedSchema) {
        this.lastMatchedSchema = lastMatchedSchema;
    }
    
    public void setLastMatchedTable(final DbTableOrView lastMatchedTable) {
        this.lastMatchedTable = lastMatchedTable;
    }
    
    public DbTableOrView getLastMatchedTable() {
        return this.lastMatchedTable;
    }
    
    public void setQuery(final String s) {
        if (!Objects.equals(this.query, s)) {
            this.query = s;
            this.queryUpper = StringUtils.toUpperEnglish(s);
        }
    }
    
    public String getQuery() {
        return this.query;
    }
    
    public String getQueryUpper() {
        return this.queryUpper;
    }
    
    public HashMap<String, String> getNext() {
        return this.next;
    }
}
