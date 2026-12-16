// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.HashMap;

public class ParserUtil
{
    public static final int KEYWORD = 1;
    public static final int IDENTIFIER = 2;
    public static final int ALL = 3;
    public static final int AND = 4;
    public static final int ANY = 5;
    public static final int ARRAY = 6;
    public static final int AS = 7;
    public static final int ASYMMETRIC = 8;
    public static final int AUTHORIZATION = 9;
    public static final int BETWEEN = 10;
    public static final int CASE = 11;
    public static final int CAST = 12;
    public static final int CHECK = 13;
    public static final int CONSTRAINT = 14;
    public static final int CROSS = 15;
    public static final int CURRENT_CATALOG = 16;
    public static final int CURRENT_DATE = 17;
    public static final int CURRENT_PATH = 18;
    public static final int CURRENT_ROLE = 19;
    public static final int CURRENT_SCHEMA = 20;
    public static final int CURRENT_TIME = 21;
    public static final int CURRENT_TIMESTAMP = 22;
    public static final int CURRENT_USER = 23;
    public static final int DAY = 24;
    public static final int DEFAULT = 25;
    public static final int DISTINCT = 26;
    public static final int ELSE = 27;
    public static final int END = 28;
    public static final int EXCEPT = 29;
    public static final int EXISTS = 30;
    public static final int FALSE = 31;
    public static final int FETCH = 32;
    public static final int FOR = 33;
    public static final int FOREIGN = 34;
    public static final int FROM = 35;
    public static final int FULL = 36;
    public static final int GROUP = 37;
    public static final int HAVING = 38;
    public static final int HOUR = 39;
    public static final int IF = 40;
    public static final int IN = 41;
    public static final int INNER = 42;
    public static final int INTERSECT = 43;
    public static final int INTERVAL = 44;
    public static final int IS = 45;
    public static final int JOIN = 46;
    public static final int KEY = 47;
    public static final int LEFT = 48;
    public static final int LIKE = 49;
    public static final int LIMIT = 50;
    public static final int LOCALTIME = 51;
    public static final int LOCALTIMESTAMP = 52;
    public static final int MINUS = 53;
    public static final int MINUTE = 54;
    public static final int MONTH = 55;
    public static final int NATURAL = 56;
    public static final int NOT = 57;
    public static final int NULL = 58;
    public static final int OFFSET = 59;
    public static final int ON = 60;
    public static final int OR = 61;
    public static final int ORDER = 62;
    public static final int PRIMARY = 63;
    public static final int QUALIFY = 64;
    public static final int RIGHT = 65;
    public static final int ROW = 66;
    public static final int ROWNUM = 67;
    public static final int SECOND = 68;
    public static final int SELECT = 69;
    public static final int SESSION_USER = 70;
    public static final int SET = 71;
    public static final int SOME = 72;
    public static final int SYMMETRIC = 73;
    public static final int SYSTEM_USER = 74;
    public static final int TABLE = 75;
    public static final int TO = 76;
    public static final int TRUE = 77;
    public static final int UESCAPE = 78;
    public static final int UNION = 79;
    public static final int UNIQUE = 80;
    public static final int UNKNOWN = 81;
    public static final int USER = 82;
    public static final int USING = 83;
    public static final int VALUE = 84;
    public static final int VALUES = 85;
    public static final int WHEN = 86;
    public static final int WHERE = 87;
    public static final int WINDOW = 88;
    public static final int WITH = 89;
    public static final int YEAR = 90;
    public static final int _ROWID_ = 91;
    public static final int FIRST_KEYWORD = 3;
    public static final int LAST_KEYWORD = 91;
    private static final HashMap<String, Integer> KEYWORDS;
    
    private ParserUtil() {
    }
    
    public static StringBuilder quoteIdentifier(final StringBuilder sb, final String str, final int n) {
        if (str == null) {
            return sb.append("\"\"");
        }
        if ((n & 0x1) != 0x0 && isSimpleIdentifier(str, false, false)) {
            return sb.append(str);
        }
        return StringUtils.quoteIdentifier(sb, str);
    }
    
    public static boolean isKeyword(final String s, final boolean b) {
        return getTokenType(s, b, false) != 2;
    }
    
    public static boolean isSimpleIdentifier(final String s, final boolean b, final boolean b2) {
        if (b && b2) {
            throw new IllegalArgumentException("databaseToUpper && databaseToLower");
        }
        final int length = s.length();
        if (length == 0 || !checkLetter(b, b2, s.charAt(0))) {
            return false;
        }
        for (int i = 1; i < length; ++i) {
            final char char1 = s.charAt(i);
            if (char1 != '_' && (char1 < '0' || char1 > '9') && !checkLetter(b, b2, char1)) {
                return false;
            }
        }
        return getTokenType(s, !b, true) == 2;
    }
    
    private static boolean checkLetter(final boolean b, final boolean b2, final char c) {
        if (b) {
            if (c < 'A' || c > 'Z') {
                return false;
            }
        }
        else if (b2) {
            if (c < 'a' || c > 'z') {
                return false;
            }
        }
        else if ((c < 'A' || c > 'Z') && (c < 'a' || c > 'z')) {
            return false;
        }
        return true;
    }
    
    public static int getTokenType(String upperEnglish, final boolean b, final boolean b2) {
        final int length = upperEnglish.length();
        if (length <= 1 || length > 17) {
            return 2;
        }
        if (b) {
            upperEnglish = StringUtils.toUpperEnglish(upperEnglish);
        }
        final Integer n = ParserUtil.KEYWORDS.get(upperEnglish);
        if (n == null) {
            return 2;
        }
        final int intValue = n;
        return (intValue == 1 && !b2) ? 2 : intValue;
    }
    
    static {
        final HashMap keywords = new HashMap(256);
        keywords.put("ALL", 3);
        keywords.put("AND", 4);
        keywords.put("ANY", 5);
        keywords.put("ARRAY", 6);
        keywords.put("AS", 7);
        keywords.put("ASYMMETRIC", 8);
        keywords.put("AUTHORIZATION", 9);
        keywords.put("BETWEEN", 10);
        keywords.put("CASE", 11);
        keywords.put("CAST", 12);
        keywords.put("CHECK", 13);
        keywords.put("CONSTRAINT", 14);
        keywords.put("CROSS", 15);
        keywords.put("CURRENT_CATALOG", 16);
        keywords.put("CURRENT_DATE", 17);
        keywords.put("CURRENT_PATH", 18);
        keywords.put("CURRENT_ROLE", 19);
        keywords.put("CURRENT_SCHEMA", 20);
        keywords.put("CURRENT_TIME", 21);
        keywords.put("CURRENT_TIMESTAMP", 22);
        keywords.put("CURRENT_USER", 23);
        keywords.put("DAY", 24);
        keywords.put("DEFAULT", 25);
        keywords.put("DISTINCT", 26);
        keywords.put("ELSE", 27);
        keywords.put("END", 28);
        keywords.put("EXCEPT", 29);
        keywords.put("EXISTS", 30);
        keywords.put("FALSE", 31);
        keywords.put("FETCH", 32);
        keywords.put("FOR", 33);
        keywords.put("FOREIGN", 34);
        keywords.put("FROM", 35);
        keywords.put("FULL", 36);
        keywords.put("GROUP", 37);
        keywords.put("HAVING", 38);
        keywords.put("HOUR", 39);
        keywords.put("IF", 40);
        keywords.put("IN", 41);
        keywords.put("INNER", 42);
        keywords.put("INTERSECT", 43);
        keywords.put("INTERVAL", 44);
        keywords.put("IS", 45);
        keywords.put("JOIN", 46);
        keywords.put("KEY", 47);
        keywords.put("LEFT", 48);
        keywords.put("LIKE", 49);
        keywords.put("LIMIT", 50);
        keywords.put("LOCALTIME", 51);
        keywords.put("LOCALTIMESTAMP", 52);
        keywords.put("MINUS", 53);
        keywords.put("MINUTE", 54);
        keywords.put("MONTH", 55);
        keywords.put("NATURAL", 56);
        keywords.put("NOT", 57);
        keywords.put("NULL", 58);
        keywords.put("OFFSET", 59);
        keywords.put("ON", 60);
        keywords.put("OR", 61);
        keywords.put("ORDER", 62);
        keywords.put("PRIMARY", 63);
        keywords.put("QUALIFY", 64);
        keywords.put("RIGHT", 65);
        keywords.put("ROW", 66);
        keywords.put("ROWNUM", 67);
        keywords.put("SECOND", 68);
        keywords.put("SELECT", 69);
        keywords.put("SESSION_USER", 70);
        keywords.put("SET", 71);
        keywords.put("SOME", 72);
        keywords.put("SYMMETRIC", 73);
        keywords.put("SYSTEM_USER", 74);
        keywords.put("TABLE", 75);
        keywords.put("TO", 76);
        keywords.put("TRUE", 77);
        keywords.put("UESCAPE", 78);
        keywords.put("UNION", 79);
        keywords.put("UNIQUE", 80);
        keywords.put("UNKNOWN", 81);
        keywords.put("USER", 82);
        keywords.put("USING", 83);
        keywords.put("VALUE", 84);
        keywords.put("VALUES", 85);
        keywords.put("WHEN", 86);
        keywords.put("WHERE", 87);
        keywords.put("WINDOW", 88);
        keywords.put("WITH", 89);
        keywords.put("YEAR", 90);
        keywords.put("_ROWID_", 91);
        keywords.put("BOTH", 1);
        keywords.put("GROUPS", 1);
        keywords.put("ILIKE", 1);
        keywords.put("LEADING", 1);
        keywords.put("OVER", 1);
        keywords.put("PARTITION", 1);
        keywords.put("RANGE", 1);
        keywords.put("REGEXP", 1);
        keywords.put("ROWS", 1);
        keywords.put("TOP", 1);
        keywords.put("TRAILING", 1);
        KEYWORDS = keywords;
    }
}
