// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.mode.ModeFunction;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import java.util.HashSet;

public final class BuiltinFunctions
{
    private static final HashSet<String> FUNCTIONS;
    
    public static boolean isBuiltinFunction(final Database database, final String o) {
        return BuiltinFunctions.FUNCTIONS.contains(o) || ModeFunction.getFunction(database, o) != null;
    }
    
    private BuiltinFunctions() {
    }
    
    static {
        final String[] array = { "ABS", "MOD", "FLOOR", "CEIL", "ROUND", "ROUNDMAGIC", "SIGN", "TRUNC", "TRUNCATE", "SIN", "COS", "TAN", "COT", "SINH", "COSH", "TANH", "ASIN", "ACOS", "ATAN", "LOG10", "LN", "EXP", "SQRT", "DEGREES", "RADIANS", "ATAN2", "LOG", "POWER", "BITAND", "BITOR", "BITXOR", "BITNOT", "BITNAND", "BITNOR", "BITXNOR", "BITGET", "BITCOUNT", "LSHIFT", "RSHIFT", "ULSHIFT", "URSHIFT", "ROTATELEFT", "ROTATERIGHT", "EXTRACT", "DATE_TRUNC", "DATEADD", "DATEDIFF", "TIMESTAMPADD", "TIMESTAMPDIFF", "FORMATDATETIME", "PARSEDATETIME", "DAYNAME", "MONTHNAME", "CARDINALITY", "ARRAY_MAX_CARDINALITY", "LOCATE", "INSERT", "REPLACE", "LPAD", "RPAD", "TRANSLATE", "UPPER", "LOWER", "ASCII", "CHAR", "CHR", "STRINGENCODE", "STRINGDECODE", "STRINGTOUTF8", "UTF8TOSTRING", "HEXTORAW", "RAWTOHEX", "SPACE", "QUOTE_IDENT", "REPEAT", "SUBSTRING", "TO_CHAR", "CHAR_LENGTH", "CHARACTER_LENGTH", "LENGTH", "OCTET_LENGTH", "BIT_LENGTH", "TRIM", "REGEXP_LIKE", "REGEXP_REPLACE", "REGEXP_SUBSTR", "XMLATTR", "XMLCDATA", "XMLCOMMENT", "XMLNODE", "XMLSTARTDOC", "XMLTEXT", "TRIM_ARRAY", "ARRAY_CONTAINS", "ARRAY_SLICE", "COMPRESS", "EXPAND", "SOUNDEX", "DIFFERENCE", "JSON_OBJECT", "JSON_ARRAY", "ENCRYPT", "DECRYPT", "COALESCE", "GREATEST", "LEAST", "NULLIF", "CONCAT", "CONCAT_WS", "HASH", "ORA_HASH", "RAND", "RANDOM", "SECURE_RAND", "RANDOM_UUID", "UUID", "ABORT_SESSION", "CANCEL_SESSION", "AUTOCOMMIT", "DATABASE_PATH", "H2VERSION", "LOCK_MODE", "LOCK_TIMEOUT", "MEMORY_FREE", "MEMORY_USED", "READONLY", "SESSION_ID", "TRANSACTION_ID", "DISK_SPACE_USED", "ESTIMATED_ENVELOPE", "FILE_READ", "FILE_WRITE", "DATA_TYPE_SQL", "DB_OBJECT_ID", "DB_OBJECT_SQL", "CSVWRITE", "SIGNAL", "TRUNCATE_VALUE", "CURRVAL", "NEXTVAL", "ZERO", "PI", "UNNEST", "TABLE_DISTINCT", "CSVREAD", "LINK_SCHEMA" };
        final HashSet functions = new HashSet(128);
        final String[] array2 = array;
        for (int length = array2.length, i = 0; i < length; ++i) {
            functions.add(array2[i]);
        }
        FUNCTIONS = functions;
    }
}
