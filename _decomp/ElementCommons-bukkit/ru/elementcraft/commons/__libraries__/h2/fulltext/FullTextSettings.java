// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.fulltext;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Iterator;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.h2.util.SoftValuesHashMap;
import java.sql.Connection;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import java.util.HashMap;

final class FullTextSettings
{
    private static final HashMap<String, FullTextSettings> SETTINGS;
    private boolean initialized;
    private final HashSet<String> ignoreList;
    private final HashMap<String, Integer> words;
    private final ConcurrentHashMap<Integer, IndexInfo> indexes;
    private final WeakHashMap<Connection, SoftValuesHashMap<String, PreparedStatement>> cache;
    private String whitespaceChars;
    
    private FullTextSettings() {
        this.ignoreList = new HashSet<String>();
        this.words = new HashMap<String, Integer>();
        this.indexes = new ConcurrentHashMap<Integer, IndexInfo>();
        this.cache = new WeakHashMap<Connection, SoftValuesHashMap<String, PreparedStatement>>();
        this.whitespaceChars = " \t\n\r\f+\"*%&/()=?'!,.;:-_#@|^~`{}[]<>\\";
    }
    
    public void clearIgnored() {
        synchronized (this.ignoreList) {
            this.ignoreList.clear();
        }
    }
    
    public void addIgnored(final Iterable<String> iterable) {
        synchronized (this.ignoreList) {
            final Iterator<String> iterator = iterable.iterator();
            while (iterator.hasNext()) {
                this.ignoreList.add(normalizeWord(iterator.next()));
            }
        }
    }
    
    public void clearWordList() {
        synchronized (this.words) {
            this.words.clear();
        }
    }
    
    public Integer getWordId(final String key) {
        synchronized (this.words) {
            return this.words.get(key);
        }
    }
    
    public void addWord(final String key, final Integer value) {
        synchronized (this.words) {
            this.words.putIfAbsent(key, value);
        }
    }
    
    IndexInfo getIndexInfo(final int i) {
        return this.indexes.get(i);
    }
    
    void addIndexInfo(final IndexInfo value) {
        this.indexes.put(value.id, value);
    }
    
    String convertWord(String normalizeWord) {
        normalizeWord = normalizeWord(normalizeWord);
        synchronized (this.ignoreList) {
            if (this.ignoreList.contains(normalizeWord)) {
                return null;
            }
        }
        return normalizeWord;
    }
    
    static FullTextSettings getInstance(final Connection connection) throws SQLException {
        final String indexPath = getIndexPath(connection);
        FullTextSettings value;
        synchronized (FullTextSettings.SETTINGS) {
            value = FullTextSettings.SETTINGS.get(indexPath);
            if (value == null) {
                value = new FullTextSettings();
                FullTextSettings.SETTINGS.put(indexPath, value);
            }
        }
        return value;
    }
    
    private static String getIndexPath(final Connection connection) throws SQLException {
        final ResultSet executeQuery = connection.createStatement().executeQuery("CALL COALESCE(DATABASE_PATH(), 'MEM:' || DATABASE())");
        executeQuery.next();
        final String string = executeQuery.getString(1);
        if ("MEM:UNNAMED".equals(string)) {
            throw FullText.throwException("Fulltext search for private (unnamed) in-memory databases is not supported.");
        }
        executeQuery.close();
        return string;
    }
    
    synchronized PreparedStatement prepare(final Connection connection, final String s) throws SQLException {
        SoftValuesHashMap value = this.cache.get(connection);
        if (value == null) {
            value = new SoftValuesHashMap();
            this.cache.put(connection, value);
        }
        PreparedStatement prepareStatement = (PreparedStatement)value.get(s);
        if (prepareStatement != null && prepareStatement.getConnection().isClosed()) {
            prepareStatement = null;
        }
        if (prepareStatement == null) {
            prepareStatement = connection.prepareStatement(s);
            value.put(s, prepareStatement);
        }
        return prepareStatement;
    }
    
    void removeAllIndexes() {
        this.indexes.clear();
    }
    
    void removeIndexInfo(final IndexInfo indexInfo) {
        this.indexes.remove(indexInfo.id);
    }
    
    void setInitialized(final boolean initialized) {
        this.initialized = initialized;
    }
    
    boolean isInitialized() {
        return this.initialized;
    }
    
    static void closeAll() {
        synchronized (FullTextSettings.SETTINGS) {
            FullTextSettings.SETTINGS.clear();
        }
    }
    
    void setWhitespaceChars(final String whitespaceChars) {
        this.whitespaceChars = whitespaceChars;
    }
    
    String getWhitespaceChars() {
        return this.whitespaceChars;
    }
    
    private static String normalizeWord(final String s) {
        return s.toUpperCase();
    }
    
    static {
        SETTINGS = new HashMap<String, FullTextSettings>();
    }
}
