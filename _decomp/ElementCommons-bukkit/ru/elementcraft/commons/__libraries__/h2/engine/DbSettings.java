// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.HashMap;

public class DbSettings extends SettingsBase
{
    static final int TABLE_SIZE = 64;
    public static final DbSettings DEFAULT;
    public final int analyzeAuto;
    public final int analyzeSample;
    public final int autoCompactFillRate;
    public final boolean databaseToLower;
    public final boolean databaseToUpper;
    public final boolean caseInsensitiveIdentifiers;
    public final boolean dbCloseOnExit;
    public final boolean defaultConnection;
    public final String defaultEscape;
    public final boolean defragAlways;
    public final boolean dropRestrict;
    public final int estimatedFunctionTableRows;
    public final int lobTimeout;
    public final int maxCompactTime;
    public final int maxQueryTimeout;
    public final boolean optimizeDistinct;
    public final boolean optimizeEvaluatableSubqueries;
    public final boolean optimizeInsertFromSelect;
    public final boolean optimizeInList;
    public final boolean optimizeInSelect;
    public final boolean optimizeOr;
    public final boolean optimizeTwoEquals;
    public final boolean optimizeSimpleSingleRowSubqueries;
    public final int queryCacheSize;
    public final boolean recompileAlways;
    public final boolean reuseSpace;
    public final boolean shareLinkedConnections;
    public final String defaultTableEngine;
    public final boolean mvStore;
    public final boolean compressData;
    public final boolean ignoreCatalogs;
    public final boolean zeroBasedEnums;
    
    private DbSettings(final HashMap<String, String> hashMap) {
        super(hashMap);
        this.analyzeAuto = this.get("ANALYZE_AUTO", 2000);
        this.analyzeSample = this.get("ANALYZE_SAMPLE", 10000);
        this.autoCompactFillRate = this.get("AUTO_COMPACT_FILL_RATE", 90);
        this.caseInsensitiveIdentifiers = this.get("CASE_INSENSITIVE_IDENTIFIERS", false);
        this.dbCloseOnExit = this.get("DB_CLOSE_ON_EXIT", true);
        this.defaultConnection = this.get("DEFAULT_CONNECTION", false);
        this.defaultEscape = this.get("DEFAULT_ESCAPE", "\\");
        this.defragAlways = this.get("DEFRAG_ALWAYS", false);
        this.dropRestrict = this.get("DROP_RESTRICT", true);
        this.estimatedFunctionTableRows = this.get("ESTIMATED_FUNCTION_TABLE_ROWS", 1000);
        this.lobTimeout = this.get("LOB_TIMEOUT", 300000);
        this.maxCompactTime = this.get("MAX_COMPACT_TIME", 200);
        this.maxQueryTimeout = this.get("MAX_QUERY_TIMEOUT", 0);
        this.optimizeDistinct = this.get("OPTIMIZE_DISTINCT", true);
        this.optimizeEvaluatableSubqueries = this.get("OPTIMIZE_EVALUATABLE_SUBQUERIES", true);
        this.optimizeInsertFromSelect = this.get("OPTIMIZE_INSERT_FROM_SELECT", true);
        this.optimizeInList = this.get("OPTIMIZE_IN_LIST", true);
        this.optimizeInSelect = this.get("OPTIMIZE_IN_SELECT", true);
        this.optimizeOr = this.get("OPTIMIZE_OR", true);
        this.optimizeTwoEquals = this.get("OPTIMIZE_TWO_EQUALS", true);
        this.optimizeSimpleSingleRowSubqueries = this.get("OPTIMIZE_SIMPLE_SINGLE_ROW_SUBQUERIES", true);
        this.queryCacheSize = this.get("QUERY_CACHE_SIZE", 8);
        this.recompileAlways = this.get("RECOMPILE_ALWAYS", false);
        this.reuseSpace = this.get("REUSE_SPACE", true);
        this.shareLinkedConnections = this.get("SHARE_LINKED_CONNECTIONS", true);
        this.defaultTableEngine = this.get("DEFAULT_TABLE_ENGINE", null);
        this.mvStore = this.get("MV_STORE", true);
        this.compressData = this.get("COMPRESS", false);
        this.ignoreCatalogs = this.get("IGNORE_CATALOGS", false);
        this.zeroBasedEnums = this.get("ZERO_BASED_ENUMS", false);
        final boolean value = this.get("DATABASE_TO_LOWER", false);
        final boolean containsKey = this.containsKey("DATABASE_TO_UPPER");
        boolean value2 = this.get("DATABASE_TO_UPPER", true);
        if (value && value2) {
            if (containsKey) {
                throw DbException.get(90021, "DATABASE_TO_LOWER & DATABASE_TO_UPPER");
            }
            value2 = false;
        }
        this.databaseToLower = value;
        this.databaseToUpper = value2;
        final HashMap<String, String> settings = this.getSettings();
        settings.put("DATABASE_TO_LOWER", Boolean.toString(value));
        settings.put("DATABASE_TO_UPPER", Boolean.toString(value2));
    }
    
    static DbSettings getInstance(final HashMap<String, String> hashMap) {
        return new DbSettings(hashMap);
    }
    
    static {
        DEFAULT = new DbSettings(new HashMap<String, String>(64));
    }
}
