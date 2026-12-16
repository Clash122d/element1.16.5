// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf.context;

import java.sql.SQLException;
import java.sql.ResultSet;

public class DbColumn
{
    private final String name;
    private final String quotedName;
    private final String dataType;
    private final int position;
    
    private DbColumn(final DbContents dbContents, final ResultSet set, final boolean b) throws SQLException {
        this.name = set.getString("COLUMN_NAME");
        this.quotedName = dbContents.quoteIdentifier(this.name);
        this.position = set.getInt("ORDINAL_POSITION");
        if (dbContents.isH2() && !b) {
            this.dataType = set.getString("COLUMN_TYPE");
            return;
        }
        String s = set.getString("TYPE_NAME");
        String s2;
        String s3;
        if (b) {
            s2 = "PRECISION";
            s3 = "SCALE";
        }
        else {
            s2 = "COLUMN_SIZE";
            s3 = "DECIMAL_DIGITS";
        }
        final int int1 = set.getInt(s2);
        if (int1 > 0 && !dbContents.isSQLite()) {
            final int int2 = set.getInt(s3);
            if (int2 > 0) {
                s = s + '(' + int1 + ", " + int2 + ')';
            }
            else {
                s = s + '(' + int1 + ')';
            }
        }
        if (set.getInt("NULLABLE") == 0) {
            s += " NOT NULL";
        }
        this.dataType = s;
    }
    
    public static DbColumn getProcedureColumn(final DbContents dbContents, final ResultSet set) throws SQLException {
        return new DbColumn(dbContents, set, true);
    }
    
    public static DbColumn getColumn(final DbContents dbContents, final ResultSet set) throws SQLException {
        return new DbColumn(dbContents, set, false);
    }
    
    public String getDataType() {
        return this.dataType;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getQuotedName() {
        return this.quotedName;
    }
    
    public int getPosition() {
        return this.position;
    }
}
