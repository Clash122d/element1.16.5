// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf.context;

import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.sql.SQLSyntaxErrorException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.util.ArrayList;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;

public class DbSchema
{
    private static final String COLUMNS_QUERY_H2_197 = "SELECT COLUMN_NAME, ORDINAL_POSITION, COLUMN_TYPE FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = ?1 AND TABLE_NAME = ?2";
    private static final String COLUMNS_QUERY_H2_202 = "SELECT COLUMN_NAME, ORDINAL_POSITION, DATA_TYPE_SQL(?1, ?2, 'TABLE', ORDINAL_POSITION) COLUMN_TYPE FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = ?1 AND TABLE_NAME = ?2";
    public final String name;
    public final boolean isDefault;
    public final boolean isSystem;
    public final String quotedName;
    private final DbContents contents;
    private DbTableOrView[] tables;
    private DbProcedure[] procedures;
    
    DbSchema(final DbContents contents, final String s, final boolean isDefault) {
        this.contents = contents;
        this.name = s;
        this.quotedName = contents.quoteIdentifier(s);
        this.isDefault = isDefault;
        if (s == null) {
            this.isSystem = true;
        }
        else if ("INFORMATION_SCHEMA".equalsIgnoreCase(s)) {
            this.isSystem = true;
        }
        else if (!contents.isH2() && StringUtils.toUpperEnglish(s).startsWith("INFO")) {
            this.isSystem = true;
        }
        else if (contents.isPostgreSQL() && StringUtils.toUpperEnglish(s).startsWith("PG_")) {
            this.isSystem = true;
        }
        else if (contents.isDerby() && s.startsWith("SYS")) {
            this.isSystem = true;
        }
        else {
            this.isSystem = false;
        }
    }
    
    public DbContents getContents() {
        return this.contents;
    }
    
    public DbTableOrView[] getTables() {
        return this.tables;
    }
    
    public DbProcedure[] getProcedures() {
        return this.procedures;
    }
    
    public void readTables(final DatabaseMetaData databaseMetaData, final String[] array) throws SQLException {
        final ResultSet tables = databaseMetaData.getTables(null, this.name, null, array);
        final ArrayList list = new ArrayList();
        while (tables.next()) {
            final DbTableOrView e = new DbTableOrView(this, tables);
            if (this.contents.isOracle() && e.getName().indexOf(36) > 0) {
                continue;
            }
            list.add(e);
        }
        tables.close();
        this.tables = list.toArray(new DbTableOrView[0]);
        if (this.tables.length < SysProperties.CONSOLE_MAX_TABLES_LIST_COLUMNS) {
            try (final PreparedStatement preparedStatement = this.contents.isH2() ? prepareColumnsQueryH2(databaseMetaData.getConnection()) : null) {
                for (final DbTableOrView dbTableOrView : this.tables) {
                    try {
                        dbTableOrView.readColumns(databaseMetaData, preparedStatement);
                    }
                    catch (final SQLException ex) {}
                }
            }
        }
    }
    
    private static PreparedStatement prepareColumnsQueryH2(final Connection connection) throws SQLException {
        try {
            return connection.prepareStatement("SELECT COLUMN_NAME, ORDINAL_POSITION, DATA_TYPE_SQL(?1, ?2, 'TABLE', ORDINAL_POSITION) COLUMN_TYPE FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = ?1 AND TABLE_NAME = ?2");
        }
        catch (final SQLSyntaxErrorException ex) {
            return connection.prepareStatement("SELECT COLUMN_NAME, ORDINAL_POSITION, COLUMN_TYPE FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = ?1 AND TABLE_NAME = ?2");
        }
    }
    
    public void readProcedures(final DatabaseMetaData databaseMetaData) throws SQLException {
        final ResultSet procedures = databaseMetaData.getProcedures(null, this.name, null);
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        while (procedures.next()) {
            smallArrayList.add(new DbProcedure(this, procedures));
        }
        procedures.close();
        this.procedures = smallArrayList.toArray(new DbProcedure[0]);
        if (this.procedures.length < SysProperties.CONSOLE_MAX_PROCEDURES_LIST_COLUMNS) {
            final DbProcedure[] procedures2 = this.procedures;
            for (int length = procedures2.length, i = 0; i < length; ++i) {
                procedures2[i].readParameters(databaseMetaData);
            }
        }
    }
}
