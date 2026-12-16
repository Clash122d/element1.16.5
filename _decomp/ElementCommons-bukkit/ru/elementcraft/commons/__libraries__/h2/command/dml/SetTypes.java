// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import java.util.ArrayList;

public class SetTypes
{
    public static final int IGNORECASE = 0;
    public static final int MAX_LOG_SIZE = 1;
    public static final int MODE = 2;
    public static final int READONLY = 3;
    public static final int LOCK_TIMEOUT = 4;
    public static final int DEFAULT_LOCK_TIMEOUT = 5;
    public static final int DEFAULT_TABLE_TYPE = 6;
    public static final int CACHE_SIZE = 7;
    public static final int TRACE_LEVEL_SYSTEM_OUT = 8;
    public static final int TRACE_LEVEL_FILE = 9;
    public static final int TRACE_MAX_FILE_SIZE = 10;
    public static final int COLLATION = 11;
    public static final int CLUSTER = 12;
    public static final int WRITE_DELAY = 13;
    public static final int DATABASE_EVENT_LISTENER = 14;
    public static final int MAX_MEMORY_ROWS = 15;
    public static final int LOCK_MODE = 16;
    public static final int DB_CLOSE_DELAY = 17;
    public static final int THROTTLE = 18;
    public static final int MAX_MEMORY_UNDO = 19;
    public static final int MAX_LENGTH_INPLACE_LOB = 20;
    public static final int ALLOW_LITERALS = 21;
    public static final int SCHEMA = 22;
    public static final int OPTIMIZE_REUSE_RESULTS = 23;
    public static final int SCHEMA_SEARCH_PATH = 24;
    public static final int REFERENTIAL_INTEGRITY = 25;
    public static final int MAX_OPERATION_MEMORY = 26;
    public static final int EXCLUSIVE = 27;
    public static final int CREATE_BUILD = 28;
    public static final int VARIABLE = 29;
    public static final int QUERY_TIMEOUT = 30;
    public static final int REDO_LOG_BINARY = 31;
    public static final int JAVA_OBJECT_SERIALIZER = 32;
    public static final int RETENTION_TIME = 33;
    public static final int QUERY_STATISTICS = 34;
    public static final int QUERY_STATISTICS_MAX_ENTRIES = 35;
    public static final int LAZY_QUERY_EXECUTION = 36;
    public static final int BUILTIN_ALIAS_OVERRIDE = 37;
    public static final int AUTHENTICATOR = 38;
    public static final int IGNORE_CATALOGS = 39;
    public static final int CATALOG = 40;
    public static final int NON_KEYWORDS = 41;
    public static final int TIME_ZONE = 42;
    public static final int VARIABLE_BINARY = 43;
    public static final int DEFAULT_NULL_ORDERING = 44;
    public static final int TRUNCATE_LARGE_LENGTH = 45;
    private static final int COUNT = 46;
    private static final ArrayList<String> TYPES;
    
    private SetTypes() {
    }
    
    public static int getType(final String o) {
        return SetTypes.TYPES.indexOf(o);
    }
    
    public static ArrayList<String> getTypes() {
        return SetTypes.TYPES;
    }
    
    public static String getTypeName(final int index) {
        return SetTypes.TYPES.get(index);
    }
    
    static {
        final ArrayList types = new ArrayList(46);
        types.add("IGNORECASE");
        types.add("MAX_LOG_SIZE");
        types.add("MODE");
        types.add("READONLY");
        types.add("LOCK_TIMEOUT");
        types.add("DEFAULT_LOCK_TIMEOUT");
        types.add("DEFAULT_TABLE_TYPE");
        types.add("CACHE_SIZE");
        types.add("TRACE_LEVEL_SYSTEM_OUT");
        types.add("TRACE_LEVEL_FILE");
        types.add("TRACE_MAX_FILE_SIZE");
        types.add("COLLATION");
        types.add("CLUSTER");
        types.add("WRITE_DELAY");
        types.add("DATABASE_EVENT_LISTENER");
        types.add("MAX_MEMORY_ROWS");
        types.add("LOCK_MODE");
        types.add("DB_CLOSE_DELAY");
        types.add("THROTTLE");
        types.add("MAX_MEMORY_UNDO");
        types.add("MAX_LENGTH_INPLACE_LOB");
        types.add("ALLOW_LITERALS");
        types.add("SCHEMA");
        types.add("OPTIMIZE_REUSE_RESULTS");
        types.add("SCHEMA_SEARCH_PATH");
        types.add("REFERENTIAL_INTEGRITY");
        types.add("MAX_OPERATION_MEMORY");
        types.add("EXCLUSIVE");
        types.add("CREATE_BUILD");
        types.add("@");
        types.add("QUERY_TIMEOUT");
        types.add("REDO_LOG_BINARY");
        types.add("JAVA_OBJECT_SERIALIZER");
        types.add("RETENTION_TIME");
        types.add("QUERY_STATISTICS");
        types.add("QUERY_STATISTICS_MAX_ENTRIES");
        types.add("LAZY_QUERY_EXECUTION");
        types.add("BUILTIN_ALIAS_OVERRIDE");
        types.add("AUTHENTICATOR");
        types.add("IGNORE_CATALOGS");
        types.add("CATALOG");
        types.add("NON_KEYWORDS");
        types.add("TIME ZONE");
        types.add("VARIABLE_BINARY");
        types.add("DEFAULT_NULL_ORDERING");
        types.add("TRUNCATE_LARGE_LENGTH");
        TYPES = types;
        assert types.size() == 46;
    }
}
