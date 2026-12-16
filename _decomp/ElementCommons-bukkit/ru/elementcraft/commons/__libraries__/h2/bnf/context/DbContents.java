// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf.context;

import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.ArrayList;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.sql.SQLException;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import java.sql.Connection;

public class DbContents
{
    private DbSchema[] schemas;
    private DbSchema defaultSchema;
    private boolean isOracle;
    private boolean isH2;
    private boolean isPostgreSQL;
    private boolean isDerby;
    private boolean isSQLite;
    private boolean isMySQL;
    private boolean isFirebird;
    private boolean isMSSQLServer;
    private boolean isDB2;
    private boolean databaseToUpper;
    private boolean databaseToLower;
    private boolean mayHaveStandardViews;
    
    public DbContents() {
        this.mayHaveStandardViews = true;
    }
    
    public DbSchema getDefaultSchema() {
        return this.defaultSchema;
    }
    
    public boolean isDerby() {
        return this.isDerby;
    }
    
    public boolean isFirebird() {
        return this.isFirebird;
    }
    
    public boolean isH2() {
        return this.isH2;
    }
    
    public boolean isMSSQLServer() {
        return this.isMSSQLServer;
    }
    
    public boolean isMySQL() {
        return this.isMySQL;
    }
    
    public boolean isOracle() {
        return this.isOracle;
    }
    
    public boolean isPostgreSQL() {
        return this.isPostgreSQL;
    }
    
    public boolean isSQLite() {
        return this.isSQLite;
    }
    
    public boolean isDB2() {
        return this.isDB2;
    }
    
    public DbSchema[] getSchemas() {
        return this.schemas;
    }
    
    public boolean mayHaveStandardViews() {
        return this.mayHaveStandardViews;
    }
    
    public void setMayHaveStandardViews(final boolean mayHaveStandardViews) {
        this.mayHaveStandardViews = mayHaveStandardViews;
    }
    
    public synchronized void readContents(final String s, final Connection connection) throws SQLException {
        this.isH2 = s.startsWith("jdbc:h2:");
        this.isDB2 = s.startsWith("jdbc:db2:");
        this.isSQLite = s.startsWith("jdbc:sqlite:");
        this.isOracle = s.startsWith("jdbc:oracle:");
        this.isPostgreSQL = (s.startsWith("jdbc:postgresql:") || s.startsWith("jdbc:vertica:"));
        this.isMySQL = s.startsWith("jdbc:mysql:");
        this.isDerby = s.startsWith("jdbc:derby:");
        this.isFirebird = s.startsWith("jdbc:firebirdsql:");
        this.isMSSQLServer = s.startsWith("jdbc:sqlserver:");
        if (this.isH2) {
            final Session.StaticSettings staticSettings = ((JdbcConnection)connection).getStaticSettings();
            this.databaseToUpper = staticSettings.databaseToUpper;
            this.databaseToLower = staticSettings.databaseToLower;
        }
        else if (this.isMySQL || this.isPostgreSQL) {
            this.databaseToUpper = false;
            this.databaseToLower = true;
        }
        else {
            this.databaseToUpper = true;
            this.databaseToLower = false;
        }
        final DatabaseMetaData metaData = connection.getMetaData();
        final String defaultSchemaName = this.getDefaultSchemaName(metaData);
        final String[] schemaNames = this.getSchemaNames(metaData);
        this.schemas = new DbSchema[schemaNames.length];
        for (int i = 0; i < schemaNames.length; ++i) {
            final String anObject = schemaNames[i];
            final boolean b = defaultSchemaName == null || defaultSchemaName.equals(anObject);
            final DbSchema defaultSchema = new DbSchema(this, anObject, b);
            if (b) {
                this.defaultSchema = defaultSchema;
            }
            (this.schemas[i] = defaultSchema).readTables(metaData, new String[] { "TABLE", "SYSTEM TABLE", "VIEW", "SYSTEM VIEW", "TABLE LINK", "SYNONYM", "EXTERNAL" });
            if (!this.isPostgreSQL && !this.isDB2) {
                defaultSchema.readProcedures(metaData);
            }
        }
        if (this.defaultSchema == null) {
            String name = null;
            for (final DbSchema dbSchema : this.schemas) {
                if ("dbo".equals(dbSchema.name)) {
                    this.defaultSchema = dbSchema;
                    break;
                }
                if (this.defaultSchema == null || name == null || dbSchema.name.length() < name.length()) {
                    name = dbSchema.name;
                    this.defaultSchema = dbSchema;
                }
            }
        }
    }
    
    private String[] getSchemaNames(final DatabaseMetaData databaseMetaData) throws SQLException {
        if (this.isMySQL || this.isSQLite) {
            return new String[] { "" };
        }
        if (this.isFirebird) {
            return new String[] { null };
        }
        final ResultSet schemas = databaseMetaData.getSchemas();
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        while (schemas.next()) {
            String string = schemas.getString("TABLE_SCHEM");
            String[] array = null;
            if (this.isOracle) {
                array = new String[] { "CTXSYS", "DIP", "DBSNMP", "DMSYS", "EXFSYS", "FLOWS_020100", "FLOWS_FILES", "MDDATA", "MDSYS", "MGMT_VIEW", "OLAPSYS", "ORDSYS", "ORDPLUGINS", "OUTLN", "SI_INFORMTN_SCHEMA", "SYS", "SYSMAN", "SYSTEM", "TSMSYS", "WMSYS", "XDB" };
            }
            else if (this.isMSSQLServer) {
                array = new String[] { "sys", "db_accessadmin", "db_backupoperator", "db_datareader", "db_datawriter", "db_ddladmin", "db_denydatareader", "db_denydatawriter", "db_owner", "db_securityadmin" };
            }
            else if (this.isDB2) {
                array = new String[] { "NULLID", "SYSFUN", "SYSIBMINTERNAL", "SYSIBMTS", "SYSPROC", "SYSPUBLIC", "SYSCAT", "SYSIBM", "SYSIBMADM", "SYSSTAT", "SYSTOOLS" };
            }
            if (array != null) {
                final String[] array2 = array;
                for (int length = array2.length, i = 0; i < length; ++i) {
                    if (array2[i].equals(string)) {
                        string = null;
                        break;
                    }
                }
            }
            if (string == null) {
                continue;
            }
            smallArrayList.add(string);
        }
        schemas.close();
        return smallArrayList.toArray(new String[0]);
    }
    
    private String getDefaultSchemaName(final DatabaseMetaData databaseMetaData) {
        final String s = "";
        try {
            if (this.isH2) {
                return databaseMetaData.storesLowerCaseIdentifiers() ? "public" : "PUBLIC";
            }
            if (this.isOracle) {
                return databaseMetaData.getUserName();
            }
            if (this.isPostgreSQL) {
                return "public";
            }
            if (this.isMySQL) {
                return "";
            }
            if (this.isDerby) {
                return StringUtils.toUpperEnglish(databaseMetaData.getUserName());
            }
            if (this.isFirebird) {
                return null;
            }
        }
        catch (final SQLException ex) {}
        return s;
    }
    
    public String quoteIdentifier(final String s) {
        if (s == null) {
            return null;
        }
        if (ParserUtil.isSimpleIdentifier(s, this.databaseToUpper, this.databaseToLower)) {
            return s;
        }
        return StringUtils.quoteIdentifier(s);
    }
}
