// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import java.sql.RowIdLifetime;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.VersionFactory;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ServerVersion;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result.CompleteResult;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.constants.CatalogTerm;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Locale;
import java.util.List;
import java.text.ParseException;

public class DatabaseMetaData implements java.sql.DatabaseMetaData
{
    public static final String DRIVER_NAME = "MariaDB Connector/J";
    private final Connection connection;
    private final Configuration conf;
    
    public DatabaseMetaData(final Connection connection, final Configuration conf) {
        this.connection = connection;
        this.conf = conf;
    }
    
    private static String DataTypeClause(final Configuration conf) {
        String upperCaseWithoutSize = " UCASE(IF( COLUMN_TYPE LIKE '%(%)%', CONCAT(SUBSTRING( COLUMN_TYPE,1, LOCATE('(',COLUMN_TYPE) - 1 ), SUBSTRING(COLUMN_TYPE ,1+locate(')', COLUMN_TYPE))), COLUMN_TYPE))";
        if (conf.tinyInt1isBit()) {
            upperCaseWithoutSize = " IF(COLUMN_TYPE like 'tinyint(1)%', '" + (conf.transformedBitIsBoolean() ? "BOOLEAN" : "BIT") + "', " + upperCaseWithoutSize + ")";
        }
        if (!conf.yearIsDateType()) {
            return " IF(COLUMN_TYPE IN ('year(2)', 'year(4)'), 'SMALLINT', " + upperCaseWithoutSize + ")";
        }
        return upperCaseWithoutSize;
    }
    
    private static int skipWhiteSpace(final char[] part, final int startPos) {
        for (int i = startPos; i < part.length; ++i) {
            if (!Character.isWhitespace(part[i])) {
                return i;
            }
        }
        return part.length;
    }
    
    private static int parseIdentifier(final char[] part, final int startPos, final Identifier identifier) throws ParseException {
        int pos = skipWhiteSpace(part, startPos);
        if (part[pos] != '`') {
            throw new ParseException(new String(part), pos);
        }
        ++pos;
        final StringBuilder sb = new StringBuilder();
        int quotes = 0;
        while (pos < part.length) {
            final char ch = part[pos];
            if (ch == '`') {
                ++quotes;
            }
            else {
                for (int j = 0; j < quotes / 2; ++j) {
                    sb.append('`');
                }
                if (quotes % 2 == 1) {
                    if (ch != '.') {
                        identifier.name = sb.toString();
                        return pos;
                    }
                    if (identifier.schema != null) {
                        throw new ParseException(new String(part), pos);
                    }
                    identifier.schema = sb.toString();
                    return parseIdentifier(part, pos + 1, identifier);
                }
                else {
                    quotes = 0;
                    sb.append(ch);
                }
            }
            ++pos;
        }
        throw new ParseException(new String(part), startPos);
    }
    
    private static int skipKeyword(final char[] part, final int startPos, final String keyword) throws ParseException {
        int pos = skipWhiteSpace(part, startPos);
        for (int i = 0; i < keyword.length(); ++i, ++pos) {
            if (part[pos] != keyword.charAt(i)) {
                throw new ParseException(new String(part), pos);
            }
        }
        return pos;
    }
    
    private static int getImportedKeyAction(final String actionKey) {
        if (actionKey == null) {
            return 1;
        }
        switch (actionKey) {
            case "NO ACTION": {
                return 3;
            }
            case "CASCADE": {
                return 0;
            }
            case "SET NULL": {
                return 2;
            }
            case "SET DEFAULT": {
                return 4;
            }
            case "RESTRICT": {
                return 1;
            }
            default: {
                throw new IllegalArgumentException("Illegal key action '" + actionKey + "' specified.");
            }
        }
    }
    
    private static String quoteIdentifier(final String string) {
        return "`" + string.replaceAll("`", "``") + "`";
    }
    
    public static String escapeString(final String value, final boolean noBackslashEscapes) {
        if (noBackslashEscapes) {
            return value.replace("'", "''");
        }
        return value.replace("\\", "\\\\").replace("'", "\\'").replace("\u0000", "\\0").replace("\"", "\\\"");
    }
    
    private int parseIdentifierList(final char[] part, final int startPos, final List<Identifier> list) throws ParseException {
        int pos = skipWhiteSpace(part, startPos);
        if (part[pos] != '(') {
            throw new ParseException(new String(part), pos);
        }
        ++pos;
        while (true) {
            pos = skipWhiteSpace(part, pos);
            final char ch = part[pos];
            switch (ch) {
                case ')': {
                    return pos + 1;
                }
                case '`': {
                    final Identifier id = new Identifier();
                    pos = parseIdentifier(part, pos, id);
                    list.add(id);
                    continue;
                }
                case ',': {
                    ++pos;
                    continue;
                }
                default: {
                    throw new ParseException(new String(part, startPos, part.length - startPos), startPos);
                }
            }
        }
    }
    
    private void parseShowCreateTable(final String tableDef, final String database, final String tableName, final boolean importedKeysWithConstraintNames, final List<String[]> data) throws ParseException, SQLException {
        final String[] split;
        final String[] parts = split = tableDef.split("\n");
        for (String part : split) {
            part = part.trim();
            if (part.toUpperCase(Locale.ROOT).startsWith("CONSTRAINT") || part.toUpperCase(Locale.ROOT).contains("FOREIGN KEY")) {
                final char[] partChar = part.toCharArray();
                final Identifier constraintName = new Identifier();
                int pos = skipKeyword(partChar, 0, "CONSTRAINT");
                pos = parseIdentifier(partChar, pos, constraintName);
                pos = skipKeyword(partChar, pos, "FOREIGN KEY");
                final List<Identifier> foreignKeyCols = new ArrayList<Identifier>();
                pos = this.parseIdentifierList(partChar, pos, foreignKeyCols);
                pos = skipKeyword(partChar, pos, "REFERENCES");
                final Identifier pkTable = new Identifier();
                pos = parseIdentifier(partChar, pos, pkTable);
                final List<Identifier> primaryKeyCols = new ArrayList<Identifier>();
                this.parseIdentifierList(partChar, pos, primaryKeyCols);
                int onUpdateReferenceAction = 1;
                int onDeleteReferenceAction = 1;
                for (final String referenceAction : new String[] { "RESTRICT", "CASCADE", "SET NULL", "NO ACTION", "SET DEFAULT" }) {
                    if (part.toUpperCase(Locale.ROOT).contains("ON UPDATE " + referenceAction)) {
                        onUpdateReferenceAction = getImportedKeyAction(referenceAction);
                    }
                    if (part.toUpperCase(Locale.ROOT).contains("ON DELETE " + referenceAction)) {
                        onDeleteReferenceAction = getImportedKeyAction(referenceAction);
                    }
                }
                final Map<String, Map<String[], String>> externalInfos = new HashMap<String, Map<String[], String>>();
                for (int i = 0; i < primaryKeyCols.size(); ++i) {
                    final String[] row = { (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? ((pkTable.schema == null) ? database : pkTable.schema) : "def", (this.conf.useCatalogTerm() == CatalogTerm.UseSchema) ? ((pkTable.schema == null) ? database : pkTable.schema) : null, pkTable.name, primaryKeyCols.get(i).name, (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? database : "def", (this.conf.useCatalogTerm() == CatalogTerm.UseSchema) ? database : null, tableName, foreignKeyCols.get(i).name, Integer.toString(i + 1), Integer.toString(onUpdateReferenceAction), Integer.toString(onDeleteReferenceAction), constraintName.name, null, null };
                    if (importedKeysWithConstraintNames) {
                        final String ext = quoteIdentifier((pkTable.schema == null) ? database : pkTable.schema) + "." + quoteIdentifier(pkTable.name);
                        if (!externalInfos.containsKey(ext)) {
                            externalInfos.put(ext, this.getExtImportedKeys(ext, this.connection));
                        }
                        row[12] = null;
                        final Map<String[], String> externalInfo = externalInfos.get(ext);
                        if (externalInfo != null) {
                            for (final Map.Entry<String[], String> entry : externalInfo.entrySet()) {
                                boolean foundAll = true;
                                final List<Identifier> pkKeysFound = new ArrayList<Identifier>();
                                for (final String keyPart : entry.getKey()) {
                                    boolean foundKey = false;
                                    for (final Identifier keyCol : primaryKeyCols) {
                                        if (keyCol.name.equals(keyPart)) {
                                            foundKey = true;
                                            pkKeysFound.add(keyCol);
                                            break;
                                        }
                                    }
                                    if (!foundKey) {
                                        foundAll = false;
                                        break;
                                    }
                                }
                                if (foundAll || pkKeysFound.size() == primaryKeyCols.size()) {
                                    row[12] = entry.getValue();
                                }
                            }
                        }
                    }
                    else {
                        row[12] = null;
                    }
                    row[13] = Integer.toString(7);
                    data.add(row);
                }
            }
        }
    }
    
    private Map<String[], String> getExtImportedKeys(final String tableName, final Connection connection) throws SQLException {
        final ResultSet rs = connection.createStatement().executeQuery("SHOW CREATE TABLE " + tableName);
        rs.next();
        final String refTableDef = rs.getString(2);
        final Map<String[], String> res = new HashMap<String[], String>();
        final String[] parts = refTableDef.split("\n");
        for (int i = 1; i < parts.length - 1; ++i) {
            final String part = parts[i].trim();
            if (!part.startsWith("`")) {
                if (part.startsWith("PRIMARY KEY") || part.startsWith("UNIQUE KEY") || part.startsWith("KEY")) {
                    String name = "PRIMARY";
                    if (part.indexOf("`") < part.indexOf("(")) {
                        final int offset = part.indexOf("`");
                        name = part.substring(offset + 1, part.indexOf("`", offset + 1));
                    }
                    final String subPart = part.substring(part.indexOf("(") + 1, part.lastIndexOf(")"));
                    final List<String> cols = new ArrayList<String>();
                    int endpos;
                    for (int pos = 0; pos < subPart.length(); pos = endpos + 1) {
                        pos = subPart.indexOf("`", pos);
                        endpos = subPart.indexOf("`", pos + 1);
                        cols.add(subPart.substring(pos + 1, endpos));
                    }
                    res.put(cols.toArray(new String[0]), name);
                }
            }
        }
        return res;
    }
    
    @Override
    public ResultSet getImportedKeys(final String catalog, final String schema, final String table) throws SQLException {
        if (table == null || table.isEmpty()) {
            throw new SQLException("'table' parameter in getImportedKeys cannot be null");
        }
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schema;
        final boolean getImportedKeysUsingIs = Boolean.parseBoolean(this.conf.nonMappedOptions().getProperty("getImportedKeysUsingIs", "false"));
        if (getImportedKeysUsingIs) {
            return this.getImportedKeysUsingInformationSchema(database, table);
        }
        try {
            return this.getImportedKeysUsingShowCreateTable(database, table);
        }
        catch (final Exception e) {
            return this.getImportedKeysUsingInformationSchema(database, table);
        }
    }
    
    private String dataTypeClause(final String fullTypeColumnName) {
        return " CASE data_type WHEN 'bit' THEN -7 WHEN 'tinyblob' THEN -3 WHEN 'mediumblob' THEN -4 WHEN 'longblob' THEN -4 WHEN 'blob' THEN -4 WHEN 'tinytext' THEN 12 WHEN 'mediumtext' THEN -1 WHEN 'longtext' THEN -1 WHEN 'text' THEN -1 WHEN 'date' THEN 91 WHEN 'datetime' THEN 93 WHEN 'decimal' THEN 3 WHEN 'double' THEN 8 WHEN 'enum' THEN 12 WHEN 'float' THEN 7 WHEN 'int' THEN IF( " + fullTypeColumnName + " like '%unsigned%', " + 4 + "," + 4 + ") WHEN 'bigint' THEN " + -5 + " WHEN 'mediumint' THEN " + 4 + " WHEN 'null' THEN " + 0 + " WHEN 'set' THEN " + 12 + " WHEN 'smallint' THEN IF( " + fullTypeColumnName + " like '%unsigned%', " + 5 + "," + 5 + ") WHEN 'varchar' THEN " + 12 + " WHEN 'varbinary' THEN " + -3 + " WHEN 'char' THEN " + 1 + " WHEN 'binary' THEN " + -2 + " WHEN 'time' THEN " + 92 + " WHEN 'timestamp' THEN " + 93 + " WHEN 'tinyint' THEN " + (this.conf.tinyInt1isBit() ? ("IF(" + fullTypeColumnName + " like 'tinyint(1)%'," + (this.conf.transformedBitIsBoolean() ? 16 : -7) + "," + -6 + ") ") : Integer.valueOf(-6)) + " WHEN 'year' THEN " + (this.conf.yearIsDateType() ? 91 : 5) + " ELSE " + 1111 + " END ";
    }
    
    private ResultSet executeQuery(final String sql) throws SQLException {
        final Statement stmt = this.connection.createStatement(1004, 1007);
        stmt.setFetchSize(0);
        final CompleteResult rs = (CompleteResult)stmt.executeQuery(sql);
        final CompleteResult newRes = rs.newResultsetWithUseAliasAsName();
        newRes.setStatement(null);
        return newRes;
    }
    
    private String escapeQuote(final String value) {
        return (value == null) ? "null" : ("'" + escapeString(value, (this.connection.getContext().getServerStatus() & 0x200) > 0) + "'");
    }
    
    private boolean databaseCond(final boolean firstCondition, final StringBuilder sb, final String columnName, final String database, final boolean usePattern) {
        if ((database == null && !this.conf.nullDatabaseMeansCurrent()) || ("%".equals(database) && usePattern)) {
            return firstCondition;
        }
        if ((database == null && this.conf.nullDatabaseMeansCurrent()) || database.isEmpty()) {
            sb.append(firstCondition ? " WHERE " : " AND ").append(columnName).append(" = database()");
            return false;
        }
        sb.append(firstCondition ? " WHERE " : " AND ").append(columnName).append((!usePattern || (database.indexOf(37) == -1 && database.indexOf(95) == -1)) ? "=" : " LIKE ").append(this.escapeQuote(database));
        return false;
    }
    
    private boolean patternCond(final boolean firstCondition, final StringBuilder sb, final String columnName, final String tableName) {
        if (tableName == null || "%".equals(tableName)) {
            return firstCondition;
        }
        sb.append(firstCondition ? " WHERE " : " AND ").append(columnName).append((tableName.indexOf(37) == -1 && tableName.indexOf(95) == -1) ? "=" : " LIKE ").append("'").append(escapeString(tableName, (this.connection.getContext().getServerStatus() & 0x200) != 0x0)).append("'");
        return false;
    }
    
    @Override
    public ResultSet getPrimaryKeys(final String catalog, final String schema, final String table) throws SQLException {
        if (table == null || table.isEmpty()) {
            throw new SQLException("'table' parameter is mandatory in getPrimaryKeys()");
        }
        final StringBuilder sb = new StringBuilder("SELECT ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "TABLE_SCHEMA TABLE_CAT, NULL TABLE_SCHEM" : "TABLE_CATALOG TABLE_CAT, TABLE_SCHEMA TABLE_SCHEM").append(", TABLE_NAME, COLUMN_NAME, SEQ_IN_INDEX KEY_SEQ, INDEX_NAME PK_NAME  FROM INFORMATION_SCHEMA.STATISTICS WHERE INDEX_NAME='PRIMARY'");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schema;
        this.databaseCond(false, sb, "TABLE_SCHEMA", database, false);
        sb.append(" AND TABLE_NAME = ").append(this.escapeQuote(table)).append(" ORDER BY COLUMN_NAME");
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public ResultSet getTables(final String catalog, final String schemaPattern, final String tableNamePattern, final String[] types) throws SQLException {
        final StringBuilder sb = new StringBuilder("SELECT " + ((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "TABLE_SCHEMA TABLE_CAT, NULL TABLE_SCHEM," : "TABLE_CATALOG TABLE_CAT, TABLE_SCHEMA TABLE_SCHEM,") + " TABLE_NAME,   IF(TABLE_SCHEMA IN ('mysql', 'performance_schema', 'sys'), IF(TABLE_TYPE='BASE TABLE', 'SYSTEM TABLE', IF(TABLE_TYPE='VIEW', 'SYSTEM VIEW', TABLE_TYPE)), IF(TABLE_TYPE='BASE TABLE' or TABLE_TYPE='SYSTEM VERSIONED', 'TABLE', IF(TABLE_TYPE='TEMPORARY', 'LOCAL TEMPORARY', TABLE_TYPE))) as TABLE_TYPE,  TABLE_COMMENT REMARKS, NULL TYPE_CAT, NULL TYPE_SCHEM, NULL TYPE_NAME, NULL SELF_REFERENCING_COL_NAME,  NULL REF_GENERATION FROM INFORMATION_SCHEMA.TABLES");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schemaPattern;
        boolean firstCondition = this.databaseCond(true, sb, "TABLE_SCHEMA", database, this.conf.useCatalogTerm() == CatalogTerm.UseSchema);
        firstCondition = this.patternCond(firstCondition, sb, "TABLE_NAME", tableNamePattern);
        if (types != null && types.length > 0) {
            boolean mustAddType = false;
            final StringBuilder sqlType = new StringBuilder((firstCondition ? " WHERE " : " AND ") + " TABLE_TYPE IN (");
            for (final String s : types) {
                if (s != null) {
                    if (mustAddType) {
                        sqlType.append(",");
                    }
                    mustAddType = true;
                    final String s2 = s;
                    switch (s2) {
                        case "TABLE": {
                            sqlType.append("'BASE TABLE','SYSTEM VERSIONED'");
                            break;
                        }
                        case "LOCAL TEMPORARY": {
                            sqlType.append("'TEMPORARY'");
                            break;
                        }
                        default: {
                            sqlType.append(this.escapeQuote(s));
                            break;
                        }
                    }
                }
            }
            sqlType.append(")");
            if (mustAddType) {
                sb.append((CharSequence)sqlType);
            }
        }
        sb.append(" ORDER BY TABLE_TYPE,TABLE_CAT,TABLE_SCHEMA,TABLE_NAME");
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public ResultSet getColumns(final String catalog, final String schemaPattern, final String tableNamePattern, final String columnNamePattern) throws SQLException {
        final ServerVersion version = this.connection.getContext().getVersion();
        final boolean supportsFractionalSeconds = version.isMariaDBServer() ? version.versionGreaterOrEqual(5, 3, 0) : version.versionGreaterOrEqual(5, 6, 4);
        final StringBuilder sb = new StringBuilder();
        sb.append("SELECT ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "TABLE_SCHEMA TABLE_CAT, NULL TABLE_SCHEM" : "TABLE_CATALOG TABLE_CAT, TABLE_SCHEMA TABLE_SCHEM").append(", TABLE_NAME, COLUMN_NAME,").append(this.dataTypeClause("COLUMN_TYPE")).append(" DATA_TYPE,").append(DataTypeClause(this.conf)).append(" TYPE_NAME, CASE DATA_TYPE WHEN 'date' THEN 10");
        if (supportsFractionalSeconds) {
            sb.append("  WHEN 'time' THEN IF(DATETIME_PRECISION = 0, 10, CAST(11 + DATETIME_PRECISION as signed integer))  WHEN 'datetime' THEN IF(DATETIME_PRECISION = 0, 19, CAST(20 + DATETIME_PRECISION as signed integer))  WHEN 'timestamp' THEN IF(DATETIME_PRECISION = 0, 19, CAST(20 + DATETIME_PRECISION as signed integer))");
        }
        else {
            sb.append(" WHEN 'time' THEN 10 WHEN 'datetime' THEN 19 WHEN 'timestamp' THEN 19");
        }
        sb.append(this.conf.yearIsDateType() ? "" : " WHEN 'year' THEN 5").append("  ELSE   IF(NUMERIC_PRECISION IS NULL, LEAST(CHARACTER_MAXIMUM_LENGTH,2147483647), NUMERIC_PRECISION)  END COLUMN_SIZE, 65535 BUFFER_LENGTH,  CONVERT (CASE DATA_TYPE WHEN 'year' THEN ").append(this.conf.yearIsDateType() ? "NUMERIC_SCALE" : "0").append(" WHEN 'tinyint' THEN ").append(this.conf.tinyInt1isBit() ? "0" : "NUMERIC_SCALE").append(" ELSE NUMERIC_SCALE END, UNSIGNED INTEGER) DECIMAL_DIGITS, 10 NUM_PREC_RADIX, IF(IS_NULLABLE = 'yes',1,0) NULLABLE,COLUMN_COMMENT REMARKS, COLUMN_DEFAULT COLUMN_DEF, 0 SQL_DATA_TYPE, 0 SQL_DATETIME_SUB,   LEAST(CHARACTER_OCTET_LENGTH,2147483647) CHAR_OCTET_LENGTH, ORDINAL_POSITION, IS_NULLABLE, NULL SCOPE_CATALOG, NULL SCOPE_SCHEMA, NULL SCOPE_TABLE, NULL SOURCE_DATA_TYPE, IF(EXTRA = 'auto_increment','YES','NO') IS_AUTOINCREMENT,  IF(EXTRA in ('VIRTUAL', 'PERSISTENT', 'VIRTUAL GENERATED', 'STORED GENERATED') ,'YES','NO') IS_GENERATEDCOLUMN  FROM INFORMATION_SCHEMA.COLUMNS");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schemaPattern;
        boolean firstCondition = this.databaseCond(true, sb, "TABLE_SCHEMA", database, this.conf.useCatalogTerm() == CatalogTerm.UseSchema);
        firstCondition = this.patternCond(firstCondition, sb, "TABLE_NAME", tableNamePattern);
        this.patternCond(firstCondition, sb, "COLUMN_NAME", columnNamePattern);
        sb.append(" ORDER BY TABLE_CAT, TABLE_SCHEM, TABLE_NAME, ORDINAL_POSITION");
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public ResultSet getExportedKeys(final String catalog, final String schema, final String table) throws SQLException {
        if (table == null || table.isEmpty()) {
            throw new SQLException("'table' parameter in getExportedKeys cannot be null");
        }
        final boolean getExportedKeysUsingIs = Boolean.parseBoolean(this.conf.nonMappedOptions().getProperty("getExportedKeysUsingIs", "false"));
        if (getExportedKeysUsingIs) {
            return this.getExportedKeysUsingInformationSchema(catalog, schema, table);
        }
        try {
            return this.getExportedKeysUsingShowCreateTable(catalog, schema, table);
        }
        catch (final Exception e) {
            return this.getExportedKeysUsingInformationSchema(catalog, schema, table);
        }
    }
    
    private ResultSet getExportedKeysUsingShowCreateTable(final String catalog, final String schema, final String table) throws Exception {
        final String[] columnNames = { "PKTABLE_CAT", "PKTABLE_SCHEM", "PKTABLE_NAME", "PKCOLUMN_NAME", "FKTABLE_CAT", "FKTABLE_SCHEM", "FKTABLE_NAME", "FKCOLUMN_NAME", "KEY_SEQ", "UPDATE_RULE", "DELETE_RULE", "FK_NAME", "PK_NAME", "DEFERRABILITY" };
        final DataType[] dataTypes = { DataType.VARCHAR, DataType.NULL, DataType.VARCHAR, DataType.VARCHAR, DataType.VARCHAR, DataType.NULL, DataType.VARCHAR, DataType.VARCHAR, DataType.SMALLINT, DataType.SMALLINT, DataType.SMALLINT, DataType.VARCHAR, DataType.VARCHAR, DataType.SMALLINT };
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schema;
        final List<String[]> data = new ArrayList<String[]>();
        final Statement stmt = this.connection.createStatement();
        final List<String> databases = new ArrayList<String>();
        ResultSet rs = stmt.executeQuery("SHOW DATABASES");
        while (rs.next()) {
            databases.add(rs.getString(1));
        }
        final String ext = ((database == null) ? "" : (quoteIdentifier(database) + ".")) + quoteIdentifier(table);
        final Map<String[], String> externalInfo = this.getExtImportedKeys(ext, this.connection);
        for (final String db : databases) {
            if (!db.equalsIgnoreCase("sys") && !db.equalsIgnoreCase("information_schema") && !db.equalsIgnoreCase("mysql")) {
                if (db.equalsIgnoreCase("performance_schema")) {
                    continue;
                }
                final List<String> tables = new ArrayList<String>();
                final ResultSet rsTables = stmt.executeQuery("SHOW TABLES FROM " + quoteIdentifier(db));
                while (rsTables.next()) {
                    tables.add(rsTables.getString(1));
                }
                for (final String tableName : tables) {
                    try {
                        rs = stmt.executeQuery("SHOW CREATE TABLE " + quoteIdentifier(db) + "." + quoteIdentifier(tableName));
                        rs.next();
                        final String tableDef = rs.getString(2);
                        final String[] split;
                        final String[] parts = split = tableDef.split("\n");
                        for (String part : split) {
                            part = part.trim();
                            if (part.toUpperCase(Locale.ROOT).startsWith("CONSTRAINT") || part.toUpperCase(Locale.ROOT).contains("FOREIGN KEY")) {
                                final char[] partChar = part.toCharArray();
                                final Identifier constraintName = new Identifier();
                                int pos = skipKeyword(partChar, 0, "CONSTRAINT");
                                pos = parseIdentifier(partChar, pos, constraintName);
                                pos = skipKeyword(partChar, pos, "FOREIGN KEY");
                                final List<Identifier> foreignKeyCols = new ArrayList<Identifier>();
                                pos = this.parseIdentifierList(partChar, pos, foreignKeyCols);
                                pos = skipKeyword(partChar, pos, "REFERENCES");
                                final Identifier pkTable = new Identifier();
                                pos = parseIdentifier(partChar, pos, pkTable);
                                final List<Identifier> primaryKeyCols = new ArrayList<Identifier>();
                                this.parseIdentifierList(partChar, pos, primaryKeyCols);
                                final String pkTableSchema = (pkTable.schema != null) ? pkTable.schema : db;
                                if (database == null || database.equals(pkTableSchema)) {
                                    if (pkTable.name.equals(table)) {
                                        int onUpdateReferenceAction = 1;
                                        int onDeleteReferenceAction = 1;
                                        for (final String referenceAction : new String[] { "RESTRICT", "CASCADE", "SET NULL", "NO ACTION", "SET DEFAULT" }) {
                                            if (part.toUpperCase(Locale.ROOT).contains("ON UPDATE " + referenceAction)) {
                                                onUpdateReferenceAction = getImportedKeyAction(referenceAction);
                                            }
                                            if (part.toUpperCase(Locale.ROOT).contains("ON DELETE " + referenceAction)) {
                                                onDeleteReferenceAction = getImportedKeyAction(referenceAction);
                                            }
                                        }
                                        for (int i = 0; i < primaryKeyCols.size(); ++i) {
                                            final String[] row = { (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? ((pkTable.schema == null) ? database : pkTable.schema) : "def", (this.conf.useCatalogTerm() == CatalogTerm.UseSchema) ? ((pkTable.schema == null) ? database : pkTable.schema) : null, pkTable.name, primaryKeyCols.get(i).name, (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? database : "def", (this.conf.useCatalogTerm() == CatalogTerm.UseSchema) ? database : null, tableName, foreignKeyCols.get(i).name, Integer.toString(i + 1), Integer.toString(onUpdateReferenceAction), Integer.toString(onDeleteReferenceAction), constraintName.name, null, null };
                                            for (final Map.Entry<String[], String> entry : externalInfo.entrySet()) {
                                                boolean foundAll = true;
                                                final List<Identifier> pkKeysFound = new ArrayList<Identifier>();
                                                for (final String keyPart : entry.getKey()) {
                                                    boolean foundKey = false;
                                                    for (final Identifier keyCol : primaryKeyCols) {
                                                        if (keyCol.name.equals(keyPart)) {
                                                            foundKey = true;
                                                            pkKeysFound.add(keyCol);
                                                            break;
                                                        }
                                                    }
                                                    if (!foundKey) {
                                                        foundAll = false;
                                                        break;
                                                    }
                                                }
                                                if (foundAll || pkKeysFound.size() == primaryKeyCols.size()) {
                                                    row[12] = entry.getValue();
                                                }
                                            }
                                            row[13] = Integer.toString(7);
                                            data.add(row);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    catch (final SQLException ex) {}
                }
            }
        }
        final String[][] arr = data.toArray(new String[0][]);
        Arrays.sort(arr, (row1, row2) -> {
            int result = 0;
            if (row1[4] != null) {
                result = row1[4].compareTo(row2[4]);
            }
            if (result == 0) {
                if (row1[5] != null) {
                    result = row1[5].compareTo(row2[5]);
                }
                if (result == 0) {
                    result = row1[6].compareTo(row2[6]);
                    if (result == 0) {
                        if (row1[12] != null) {
                            result = row1[12].compareTo(row2[12]);
                        }
                        if (result == 0) {
                            result = row1[8].length() - row2[8].length();
                            if (result == 0) {
                                result = row1[8].compareTo(row2[8]);
                            }
                        }
                    }
                }
            }
            return result;
        });
        return CompleteResult.createResultSet(columnNames, dataTypes, arr, this.connection.getContext(), 2, 1004);
    }
    
    private ResultSet getExportedKeysUsingInformationSchema(final String catalog, final String schema, final String table) throws SQLException {
        final StringBuilder sb = new StringBuilder("SELECT ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "KCU.REFERENCED_TABLE_SCHEMA PKTABLE_CAT, NULL PKTABLE_SCHEM" : "KCU.CONSTRAINT_CATALOG PKTABLE_CAT, KCU.REFERENCED_TABLE_SCHEMA PKTABLE_SCHEM").append(",  KCU.REFERENCED_TABLE_NAME PKTABLE_NAME, KCU.REFERENCED_COLUMN_NAME PKCOLUMN_NAME, ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "KCU.TABLE_SCHEMA FKTABLE_CAT, NULL FKTABLE_SCHEM" : " TABLE_CATALOG FKTABLE_CAT, KCU.TABLE_SCHEMA FKTABLE_SCHEM").append(", KCU.TABLE_NAME FKTABLE_NAME, KCU.COLUMN_NAME FKCOLUMN_NAME, KCU.POSITION_IN_UNIQUE_CONSTRAINT KEY_SEQ, CASE update_rule    WHEN 'RESTRICT' THEN 1   WHEN 'NO ACTION' THEN 3   WHEN 'CASCADE' THEN 0   WHEN 'SET NULL' THEN 2   WHEN 'SET DEFAULT' THEN 4 END UPDATE_RULE, CASE DELETE_RULE  WHEN 'RESTRICT' THEN 1  WHEN 'NO ACTION' THEN 3  WHEN 'CASCADE' THEN 0  WHEN 'SET NULL' THEN 2  WHEN 'SET DEFAULT' THEN 4 END DELETE_RULE, RC.CONSTRAINT_NAME FK_NAME, RC.UNIQUE_CONSTRAINT_NAME PK_NAME,7 DEFERRABILITY FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE KCU INNER JOIN INFORMATION_SCHEMA.REFERENTIAL_CONSTRAINTS RC ON KCU.CONSTRAINT_CATALOG = RC.CONSTRAINT_CATALOG AND KCU.CONSTRAINT_SCHEMA = RC.CONSTRAINT_SCHEMA AND KCU.CONSTRAINT_NAME = RC.CONSTRAINT_NAME");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schema;
        final boolean firstCondition = this.databaseCond(true, sb, "KCU.REFERENCED_TABLE_SCHEMA", database, this.conf.useCatalogTerm() == CatalogTerm.UseSchema);
        sb.append(firstCondition ? " WHERE " : " AND ").append("KCU.REFERENCED_TABLE_NAME = ").append(this.escapeQuote(table));
        sb.append(" ORDER BY FKTABLE_CAT, FKTABLE_SCHEM, FKTABLE_NAME, PK_NAME, KEY_SEQ");
        return this.executeQuery(sb.toString());
    }
    
    public ResultSet getImportedKeysUsingInformationSchema(final String database, final String table) throws SQLException {
        final StringBuilder sb = new StringBuilder("SELECT ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "KCU.REFERENCED_TABLE_SCHEMA PKTABLE_CAT, NULL PKTABLE_SCHEM" : "KCU.TABLE_CATALOG PKTABLE_CAT, KCU.REFERENCED_TABLE_SCHEMA PKTABLE_SCHEM").append(",  KCU.REFERENCED_TABLE_NAME PKTABLE_NAME, KCU.REFERENCED_COLUMN_NAME PKCOLUMN_NAME, ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "KCU.TABLE_SCHEMA FKTABLE_CAT, NULL FKTABLE_SCHEM" : "KCU.TABLE_CATALOG FKTABLE_CAT, KCU.TABLE_SCHEMA FKTABLE_SCHEM").append(", KCU.TABLE_NAME FKTABLE_NAME, KCU.COLUMN_NAME FKCOLUMN_NAME, KCU.POSITION_IN_UNIQUE_CONSTRAINT KEY_SEQ, CASE update_rule    WHEN 'RESTRICT' THEN 1   WHEN 'NO ACTION' THEN 3   WHEN 'CASCADE' THEN 0   WHEN 'SET NULL' THEN 2   WHEN 'SET DEFAULT' THEN 4 END UPDATE_RULE, CASE DELETE_RULE  WHEN 'RESTRICT' THEN 1  WHEN 'NO ACTION' THEN 3  WHEN 'CASCADE' THEN 0  WHEN 'SET NULL' THEN 2  WHEN 'SET DEFAULT' THEN 4 END DELETE_RULE, RC.CONSTRAINT_NAME FK_NAME, RC.UNIQUE_CONSTRAINT_NAME PK_NAME,7 DEFERRABILITY FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE KCU INNER JOIN INFORMATION_SCHEMA.REFERENTIAL_CONSTRAINTS RC ON KCU.CONSTRAINT_CATALOG = RC.CONSTRAINT_CATALOG AND KCU.CONSTRAINT_SCHEMA = RC.CONSTRAINT_SCHEMA AND KCU.CONSTRAINT_NAME = RC.CONSTRAINT_NAME ");
        final boolean firstCondition = this.databaseCond(true, sb, "KCU.TABLE_SCHEMA", database, false);
        sb.append(firstCondition ? " WHERE " : " AND ").append("KCU.TABLE_NAME = ").append(this.escapeQuote(table));
        sb.append(" ORDER BY PKTABLE_CAT, PKTABLE_SCHEM, PKTABLE_NAME, KEY_SEQ");
        return this.executeQuery(sb.toString());
    }
    
    public ResultSet getImportedKeysUsingShowCreateTable(final String database, final String table) throws Exception {
        final boolean importedKeysWithConstraintNames = Boolean.parseBoolean(this.conf.nonMappedOptions().getProperty("importedKeysWithConstraintNames", "true"));
        final String[] columnNames = { "PKTABLE_CAT", "PKTABLE_SCHEM", "PKTABLE_NAME", "PKCOLUMN_NAME", "FKTABLE_CAT", "FKTABLE_SCHEM", "FKTABLE_NAME", "FKCOLUMN_NAME", "KEY_SEQ", "UPDATE_RULE", "DELETE_RULE", "FK_NAME", "PK_NAME", "DEFERRABILITY" };
        final DataType[] dataTypes = { DataType.VARCHAR, DataType.NULL, DataType.VARCHAR, DataType.VARCHAR, DataType.VARCHAR, DataType.NULL, DataType.VARCHAR, DataType.VARCHAR, DataType.SMALLINT, DataType.SMALLINT, DataType.SMALLINT, DataType.VARCHAR, DataType.VARCHAR, DataType.SMALLINT };
        final List<String[]> data = new ArrayList<String[]>();
        final Statement stmt = this.connection.createStatement();
        if (database != null) {
            final ResultSet rs = stmt.executeQuery("SHOW CREATE TABLE " + quoteIdentifier(database) + "." + quoteIdentifier(table));
            rs.next();
            final String tableDef = rs.getString(2);
            this.parseShowCreateTable(tableDef, database, table, importedKeysWithConstraintNames, data);
        }
        else {
            final List<String> databases = new ArrayList<String>();
            ResultSet rs2 = stmt.executeQuery("SHOW DATABASES");
            while (rs2.next()) {
                databases.add(rs2.getString(1));
            }
            for (final String db : databases) {
                if (!db.equalsIgnoreCase("sys") && !db.equalsIgnoreCase("information_schema") && !db.equalsIgnoreCase("mysql")) {
                    if (db.equalsIgnoreCase("performance_schema")) {
                        continue;
                    }
                    try {
                        rs2 = stmt.executeQuery("SHOW CREATE TABLE " + quoteIdentifier(db) + "." + quoteIdentifier(table));
                        rs2.next();
                        final String tableDef2 = rs2.getString(2);
                        this.parseShowCreateTable(tableDef2, db, table, importedKeysWithConstraintNames, data);
                    }
                    catch (final SQLException ex) {}
                }
            }
        }
        final String[][] arr = data.toArray(new String[0][]);
        Arrays.sort(arr, (row1, row2) -> {
            int result = 0;
            if (row1[0] != null) {
                result = row1[0].compareTo(row2[0]);
            }
            if (result == 0) {
                if (row1[1] != null) {
                    result = row1[1].compareTo(row2[1]);
                }
                if (result == 0) {
                    result = row1[2].compareTo(row2[2]);
                    if (result == 0) {
                        if (row1[12] != null) {
                            result = row1[12].compareTo(row2[12]);
                        }
                        if (result == 0) {
                            result = row1[8].length() - row2[8].length();
                            if (result == 0) {
                                result = row1[8].compareTo(row2[8]);
                            }
                        }
                    }
                }
            }
            return result;
        });
        return CompleteResult.createResultSet(columnNames, dataTypes, arr, this.connection.getContext(), 2, 1004);
    }
    
    @Override
    public ResultSet getBestRowIdentifier(final String catalog, final String schema, final String table, final int scope, final boolean nullable) throws SQLException {
        if (table == null) {
            throw new SQLException("'table' parameter cannot be null in getBestRowIdentifier()");
        }
        final boolean hasIsGeneratedCol = this.connection.getContext().getVersion().isMariaDBServer() && this.connection.getContext().getVersion().versionGreaterOrEqual(10, 2, 0);
        final StringBuilder sbInner = new StringBuilder("SELECT * FROM INFORMATION_SCHEMA.COLUMNS WHERE COLUMN_KEY = 'PRI'");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schema;
        this.databaseCond(false, sbInner, "TABLE_SCHEMA", database, false);
        sbInner.append(" AND TABLE_NAME = ").append(this.escapeQuote(table));
        final StringBuilder sb = new StringBuilder("SELECT 2 SCOPE, COLUMN_NAME," + this.dataTypeClause("COLUMN_TYPE") + " DATA_TYPE, DATA_TYPE TYPE_NAME, IF(NUMERIC_PRECISION IS NULL, CHARACTER_MAXIMUM_LENGTH, NUMERIC_PRECISION) COLUMN_SIZE, 0 BUFFER_LENGTH, NUMERIC_SCALE DECIMAL_DIGITS," + (hasIsGeneratedCol ? "IF(IS_GENERATED='NEVER',1,2)" : Integer.valueOf(1)) + " PSEUDO_COLUMN FROM INFORMATION_SCHEMA.COLUMNS WHERE (COLUMN_KEY  = 'PRI' OR (COLUMN_KEY = 'UNI' AND NOT EXISTS (" + (Object)sbInner + " )))");
        this.databaseCond(false, sb, "TABLE_SCHEMA", database, false);
        sb.append(" AND TABLE_NAME = ").append(this.escapeQuote(table));
        if (!nullable) {
            sb.append(" AND IS_NULLABLE = 'NO'");
        }
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public boolean generatedKeyAlwaysReturned() {
        return true;
    }
    
    @Override
    public ResultSet getPseudoColumns(final String catalog, final String schemaPattern, final String tableNamePattern, final String columnNamePattern) throws SQLException {
        return this.connection.createStatement().executeQuery("SELECT ' ' TABLE_CAT, ' ' TABLE_SCHEM, ' ' TABLE_NAME, ' ' COLUMN_NAME, 0 DATA_TYPE, 0 COLUMN_SIZE, 0 DECIMAL_DIGITS, 10 NUM_PREC_RADIX, ' ' COLUMN_USAGE,  ' ' REMARKS, 0 CHAR_OCTET_LENGTH, 'YES' IS_NULLABLE FROM DUAL WHERE 1=0");
    }
    
    @Override
    public boolean allProceduresAreCallable() {
        return true;
    }
    
    @Override
    public boolean allTablesAreSelectable() {
        return true;
    }
    
    @Override
    public String getURL() {
        return this.conf.initialUrl();
    }
    
    @Override
    public String getUserName() {
        return this.conf.user();
    }
    
    @Override
    public boolean isReadOnly() throws SQLException {
        final Statement st = this.connection.createStatement();
        final ResultSet rs = st.executeQuery("SELECT @@READ_ONLY");
        rs.next();
        return rs.getInt(1) == 1;
    }
    
    @Override
    public boolean nullsAreSortedHigh() {
        return false;
    }
    
    @Override
    public boolean nullsAreSortedLow() {
        return true;
    }
    
    @Override
    public boolean nullsAreSortedAtStart() {
        return false;
    }
    
    @Override
    public boolean nullsAreSortedAtEnd() {
        return true;
    }
    
    @Override
    public String getDatabaseProductName() {
        if (!this.conf.useMysqlMetadata() && this.connection.getContext().getVersion().isMariaDBServer()) {
            return "MariaDB";
        }
        return "MySQL";
    }
    
    @Override
    public String getDatabaseProductVersion() {
        return this.connection.getContext().getVersion().getVersion();
    }
    
    @Override
    public String getDriverName() {
        return "MariaDB Connector/J";
    }
    
    @Override
    public String getDriverVersion() {
        return VersionFactory.getInstance().getVersion();
    }
    
    @Override
    public int getDriverMajorVersion() {
        return VersionFactory.getInstance().getMajorVersion();
    }
    
    @Override
    public int getDriverMinorVersion() {
        return VersionFactory.getInstance().getMinorVersion();
    }
    
    @Override
    public boolean usesLocalFiles() {
        return false;
    }
    
    @Override
    public boolean usesLocalFilePerTable() {
        return false;
    }
    
    @Override
    public boolean supportsMixedCaseIdentifiers() throws SQLException {
        return this.connection.getLowercaseTableNames() == 0;
    }
    
    @Override
    public boolean storesUpperCaseIdentifiers() {
        return false;
    }
    
    @Override
    public boolean storesLowerCaseIdentifiers() throws SQLException {
        return this.connection.getLowercaseTableNames() == 1;
    }
    
    @Override
    public boolean storesMixedCaseIdentifiers() throws SQLException {
        return this.connection.getLowercaseTableNames() == 2;
    }
    
    @Override
    public boolean supportsMixedCaseQuotedIdentifiers() throws SQLException {
        return this.supportsMixedCaseIdentifiers();
    }
    
    @Override
    public boolean storesUpperCaseQuotedIdentifiers() {
        return this.storesUpperCaseIdentifiers();
    }
    
    @Override
    public boolean storesLowerCaseQuotedIdentifiers() throws SQLException {
        return this.storesLowerCaseIdentifiers();
    }
    
    @Override
    public boolean storesMixedCaseQuotedIdentifiers() throws SQLException {
        return this.storesMixedCaseIdentifiers();
    }
    
    @Override
    public String getIdentifierQuoteString() {
        return "`";
    }
    
    @Override
    public String getSQLKeywords() {
        return "ACCESSIBLE,ADD,ALL,ALTER,ANALYZE,AND,AS,ASC,ASENSITIVE,BEFORE,BETWEEN,BIGINT,BINARY,BLOB,BOTH,BY,CALL,CASCADE,CASE,CHANGE,CHAR,CHARACTER,CHECK,COLLATE,COLUMN,CONDITION,CONSTRAINT,CONTINUE,CONVERT,CREATE,CROSS,CURRENT_DATE,CURRENT_ROLE,CURRENT_TIME,CURRENT_TIMESTAMP,CURRENT_USER,CURSOR,DATABASE,DATABASES,DAY_HOUR,DAY_MICROSECOND,DAY_MINUTE,DAY_SECOND,DEC,DECIMAL,DECLARE,DEFAULT,DELAYED,DELETE,DELETE_DOMAIN_ID,DESC,DESCRIBE,DETERMINISTIC,DISTINCT,DISTINCTROW,DIV,DO_DOMAIN_IDS,DOUBLE,DROP,DUAL,EACH,ELSE,ELSEIF,ENCLOSEDESCAPED,EXCEPTEXISTS,EXIT,EXPLAIN,FALSE,FETCH,FLOAT,FLOAT4,FLOAT8,FOR,FORCE,FOREIGN,FROMFULLTEXT,GENERAL,GRANT,GROUP,HAVING,HIGH_PRIORITY,HOUR_MICROSECOND,HOUR_MINUTE,HOUR_SECOND,IF,IGNORE,IGNORE_DOMAIN_IDS,IGNORE_SERVER_IDS,IN,INDEX,INFILE,INNER,INOUT,INSENSITIVE,INSERT,INT,INT1,INT2,INT3,INT4,INT8,INTEGER,INTERSECTINTERVAL,INTO,IS,ITERATE,JOIN,KEY,KEYS,KILL,LEADING,LEAVE,LEFT,LIKE,LIMIT,LINEAR,LINES,LOAD,LOCALTIME,LOCALTIMESTAMP,LOCK,LONG,LONGBLOB,LONGTEXT,LOOP,LOW_PRIORITY,MASTER_HEARTBEAT_PERIOD,MASTER_SSL_VERIFY_SERVER_CERT,MATCH,MAXVALUE,MEDIUMBLOB,MEDIUMINT,MEDIUMTEXT,MIDDLEINT,MINUTE_MICROSECOND,MINUTE_SECOND,MOD,MODIFIES,NATURAL,NOT,NO_WRITE_TO_BINLOG,NULL,NUMERIC,OFFSETON,OPTIMIZE,OPTION,OPTIONALLY,OR,ORDER,OUT,OUTER,OUTFILE,OVER,PAGE_CHECKSUM,PARSE_VCOL_EXPR,PARTITION,PRECISION,PRIMARY,PROCEDURE,PURGE,RANGE,READ,READS,READ_WRITE,REALRECURSIVE,REF_SYSTEM_ID,REFERENCES,REGEXP,RELEASE,RENAME,REPEAT,REPLACE,REQUIRE,RESIGNAL,RESTRICT,RETURN,RETURNING,REVOKE,RIGHT,RLIKE,ROW_NUMBERROWS,SCHEMA,SCHEMAS,SECOND_MICROSECOND,SELECT,SENSITIVE,SEPARATOR,SET,SHOW,SIGNAL,SLOW,SMALLINT,SPATIAL,SPECIFIC,SQL,SQLEXCEPTION,SQLSTATE,SQLWARNING,SQL_BIG_RESULT,SQL_CALC_FOUND_ROWS,SQL_SMALL_RESULT,SSL,STARTING,STATS_AUTO_RECALC,STATS_PERSISTENT,STATS_SAMPLE_PAGES,STRAIGHT_JOIN,TABLE,TERMINATED,THEN,TINYBLOB,TINYINT,TINYTEXT,TO,TRAILING,TRIGGER,TRUE,UNDO,UNION,UNIQUE,UNLOCK,UNSIGNED,UPDATE,USAGE,USE,USING,UTC_DATE,UTC_TIME,UTC_TIMESTAMP,VALUES,VARBINARY,VARCHAR,VARCHARACTER,VARYING,WHEN,WHERE,WHILE,WINDOWWITH,WRITE,XOR,YEAR_MONTH,ZEROFILL";
    }
    
    @Override
    public String getNumericFunctions() {
        return "DIV,ABS,ACOS,ASIN,ATAN,ATAN2,CEIL,CEILING,CONV,COS,COT,CRC32,DEGREES,EXP,FLOOR,GREATEST,LEAST,LN,LOG,LOG10,LOG2,MOD,OCT,PI,POW,POWER,RADIANS,RAND,ROUND,SIGN,SIN,SQRT,TAN,TRUNCATE";
    }
    
    @Override
    public String getStringFunctions() {
        return "ASCII,BIN,BIT_LENGTH,CAST,CHARACTER_LENGTH,CHAR_LENGTH,CONCAT,CONCAT_WS,CONVERT,ELT,EXPORT_SET,EXTRACTVALUE,FIELD,FIND_IN_SET,FORMAT,FROM_BASE64,HEX,INSTR,LCASE,LEFT,LENGTH,LIKE,LOAD_FILE,LOCATE,LOWER,LPAD,LTRIM,MAKE_SET,MATCH AGAINST,MID,NOT LIKE,NOT REGEXP,OCTET_LENGTH,ORD,POSITION,QUOTE,REPEAT,REPLACE,REVERSE,RIGHT,RPAD,RTRIM,SOUNDEX,SOUNDS LIKE,SPACE,STRCMP,SUBSTR,SUBSTRING,SUBSTRING_INDEX,TO_BASE64,TRIM,UCASE,UNHEX,UPDATEXML,UPPER,WEIGHT_STRING";
    }
    
    @Override
    public String getSystemFunctions() {
        return "DATABASE,USER,SYSTEM_USER,SESSION_USER,LAST_INSERT_ID,VERSION";
    }
    
    @Override
    public String getTimeDateFunctions() {
        return "ADDDATE,ADDTIME,CONVERT_TZ,CURDATE,CURRENT_DATE,CURRENT_TIME,CURRENT_TIMESTAMP,CURTIME,DATEDIFF,DATE_ADD,DATE_FORMAT,DATE_SUB,DAY,DAYNAME,DAYOFMONTH,DAYOFWEEK,DAYOFYEAR,EXTRACT,FROM_DAYS,FROM_UNIXTIME,GET_FORMAT,HOUR,LAST_DAY,LOCALTIME,LOCALTIMESTAMP,MAKEDATE,MAKETIME,MICROSECOND,MINUTE,MONTH,MONTHNAME,NOW,PERIOD_ADD,PERIOD_DIFF,QUARTER,SECOND,SEC_TO_TIME,STR_TO_DATE,SUBDATE,SUBTIME,SYSDATE,TIMEDIFF,TIMESTAMPADD,TIMESTAMPDIFF,TIME_FORMAT,TIME_TO_SEC,TO_DAYS,TO_SECONDS,UNIX_TIMESTAMP,UTC_DATE,UTC_TIME,UTC_TIMESTAMP,WEEK,WEEKDAY,WEEKOFYEAR,YEAR,YEARWEEK";
    }
    
    @Override
    public String getSearchStringEscape() {
        return "\\";
    }
    
    @Override
    public String getExtraNameCharacters() {
        return "#@";
    }
    
    @Override
    public boolean supportsAlterTableWithAddColumn() {
        return true;
    }
    
    @Override
    public boolean supportsAlterTableWithDropColumn() {
        return true;
    }
    
    @Override
    public boolean supportsColumnAliasing() {
        return true;
    }
    
    @Override
    public boolean nullPlusNonNullIsNull() {
        return true;
    }
    
    @Override
    public boolean supportsConvert() {
        return true;
    }
    
    @Override
    public boolean supportsConvert(final int fromType, final int toType) {
        switch (fromType) {
            case -7:
            case -6:
            case -5:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16: {
                switch (toType) {
                    case -7:
                    case -6:
                    case -5:
                    case -4:
                    case -3:
                    case -2:
                    case -1:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 12:
                    case 16: {
                        return true;
                    }
                    default: {
                        return false;
                    }
                }
                break;
            }
            case 2004: {
                switch (toType) {
                    case -7:
                    case -6:
                    case -5:
                    case -4:
                    case -3:
                    case -2:
                    case -1:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 12:
                    case 16: {
                        return true;
                    }
                    default: {
                        return false;
                    }
                }
                break;
            }
            case -4:
            case -3:
            case -2:
            case -1:
            case 1:
            case 12:
            case 2005: {
                switch (toType) {
                    case -16:
                    case -15:
                    case -7:
                    case -6:
                    case -5:
                    case -4:
                    case -3:
                    case -2:
                    case -1:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 12:
                    case 16:
                    case 91:
                    case 92:
                    case 93:
                    case 2004:
                    case 2005:
                    case 2011: {
                        return true;
                    }
                    default: {
                        return false;
                    }
                }
                break;
            }
            case 91: {
                switch (toType) {
                    case -4:
                    case -3:
                    case -2:
                    case -1:
                    case 1:
                    case 12:
                    case 91: {
                        return true;
                    }
                    default: {
                        return false;
                    }
                }
                break;
            }
            case 92: {
                switch (toType) {
                    case -4:
                    case -3:
                    case -2:
                    case -1:
                    case 1:
                    case 12:
                    case 92: {
                        return true;
                    }
                    default: {
                        return false;
                    }
                }
                break;
            }
            case 93: {
                switch (toType) {
                    case -4:
                    case -3:
                    case -2:
                    case -1:
                    case 1:
                    case 12:
                    case 91:
                    case 92:
                    case 93: {
                        return true;
                    }
                    default: {
                        return false;
                    }
                }
                break;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public boolean supportsTableCorrelationNames() {
        return true;
    }
    
    @Override
    public boolean supportsDifferentTableCorrelationNames() {
        return true;
    }
    
    @Override
    public boolean supportsExpressionsInOrderBy() {
        return true;
    }
    
    @Override
    public boolean supportsOrderByUnrelated() {
        return true;
    }
    
    @Override
    public boolean supportsGroupBy() {
        return true;
    }
    
    @Override
    public boolean supportsGroupByUnrelated() {
        return true;
    }
    
    @Override
    public boolean supportsGroupByBeyondSelect() {
        return true;
    }
    
    @Override
    public boolean supportsLikeEscapeClause() {
        return true;
    }
    
    @Override
    public boolean supportsMultipleResultSets() {
        return true;
    }
    
    @Override
    public boolean supportsMultipleTransactions() {
        return true;
    }
    
    @Override
    public boolean supportsNonNullableColumns() {
        return true;
    }
    
    @Override
    public boolean supportsMinimumSQLGrammar() {
        return true;
    }
    
    @Override
    public boolean supportsCoreSQLGrammar() {
        return true;
    }
    
    @Override
    public boolean supportsExtendedSQLGrammar() {
        return true;
    }
    
    @Override
    public boolean supportsANSI92EntryLevelSQL() {
        return true;
    }
    
    @Override
    public boolean supportsANSI92IntermediateSQL() {
        return true;
    }
    
    @Override
    public boolean supportsANSI92FullSQL() {
        return true;
    }
    
    @Override
    public boolean supportsIntegrityEnhancementFacility() {
        return true;
    }
    
    @Override
    public boolean supportsOuterJoins() {
        return true;
    }
    
    @Override
    public boolean supportsFullOuterJoins() {
        return true;
    }
    
    @Override
    public boolean supportsLimitedOuterJoins() {
        return true;
    }
    
    @Override
    public String getSchemaTerm() {
        return "schema";
    }
    
    @Override
    public String getProcedureTerm() {
        return "procedure";
    }
    
    @Override
    public String getCatalogTerm() {
        return "database";
    }
    
    @Override
    public boolean isCatalogAtStart() {
        return true;
    }
    
    @Override
    public String getCatalogSeparator() {
        return ".";
    }
    
    @Override
    public boolean supportsSchemasInDataManipulation() {
        return false;
    }
    
    @Override
    public boolean supportsSchemasInProcedureCalls() {
        return false;
    }
    
    @Override
    public boolean supportsSchemasInTableDefinitions() {
        return false;
    }
    
    @Override
    public boolean supportsSchemasInIndexDefinitions() {
        return false;
    }
    
    @Override
    public boolean supportsSchemasInPrivilegeDefinitions() {
        return false;
    }
    
    @Override
    public boolean supportsCatalogsInDataManipulation() {
        return true;
    }
    
    @Override
    public boolean supportsCatalogsInProcedureCalls() {
        return true;
    }
    
    @Override
    public boolean supportsCatalogsInTableDefinitions() {
        return true;
    }
    
    @Override
    public boolean supportsCatalogsInIndexDefinitions() {
        return true;
    }
    
    @Override
    public boolean supportsCatalogsInPrivilegeDefinitions() {
        return true;
    }
    
    @Override
    public boolean supportsPositionedDelete() {
        return false;
    }
    
    @Override
    public boolean supportsPositionedUpdate() {
        return false;
    }
    
    @Override
    public boolean supportsSelectForUpdate() {
        return true;
    }
    
    @Override
    public boolean supportsStoredProcedures() {
        return true;
    }
    
    @Override
    public boolean supportsSubqueriesInComparisons() {
        return true;
    }
    
    @Override
    public boolean supportsSubqueriesInExists() {
        return true;
    }
    
    @Override
    public boolean supportsSubqueriesInIns() {
        return true;
    }
    
    @Override
    public boolean supportsSubqueriesInQuantifieds() {
        return true;
    }
    
    @Override
    public boolean supportsCorrelatedSubqueries() {
        return true;
    }
    
    @Override
    public boolean supportsUnion() {
        return true;
    }
    
    @Override
    public boolean supportsUnionAll() {
        return true;
    }
    
    @Override
    public boolean supportsOpenCursorsAcrossCommit() {
        return true;
    }
    
    @Override
    public boolean supportsOpenCursorsAcrossRollback() {
        return true;
    }
    
    @Override
    public boolean supportsOpenStatementsAcrossCommit() {
        return true;
    }
    
    @Override
    public boolean supportsOpenStatementsAcrossRollback() {
        return true;
    }
    
    @Override
    public int getMaxBinaryLiteralLength() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public int getMaxCharLiteralLength() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public int getMaxColumnNameLength() {
        return 64;
    }
    
    @Override
    public int getMaxColumnsInGroupBy() {
        return 64;
    }
    
    @Override
    public int getMaxColumnsInIndex() {
        return 16;
    }
    
    @Override
    public int getMaxColumnsInOrderBy() {
        return 64;
    }
    
    @Override
    public int getMaxColumnsInSelect() {
        return 32767;
    }
    
    @Override
    public int getMaxColumnsInTable() {
        return 0;
    }
    
    @Override
    public int getMaxConnections() {
        return 0;
    }
    
    @Override
    public int getMaxCursorNameLength() {
        return 0;
    }
    
    @Override
    public int getMaxIndexLength() {
        return 256;
    }
    
    @Override
    public int getMaxSchemaNameLength() {
        return 0;
    }
    
    @Override
    public int getMaxProcedureNameLength() {
        return 64;
    }
    
    @Override
    public int getMaxCatalogNameLength() {
        return 0;
    }
    
    @Override
    public int getMaxRowSize() {
        return 0;
    }
    
    @Override
    public boolean doesMaxRowSizeIncludeBlobs() {
        return false;
    }
    
    @Override
    public int getMaxStatementLength() {
        return 0;
    }
    
    @Override
    public int getMaxStatements() {
        return 0;
    }
    
    @Override
    public int getMaxTableNameLength() {
        return 64;
    }
    
    @Override
    public int getMaxTablesInSelect() {
        return 256;
    }
    
    @Override
    public int getMaxUserNameLength() {
        return 0;
    }
    
    @Override
    public int getDefaultTransactionIsolation() {
        return 4;
    }
    
    @Override
    public boolean supportsTransactions() {
        return true;
    }
    
    @Override
    public boolean supportsTransactionIsolationLevel(final int level) {
        switch (level) {
            case 1:
            case 2:
            case 4:
            case 8: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public boolean supportsDataDefinitionAndDataManipulationTransactions() {
        return true;
    }
    
    @Override
    public boolean supportsDataManipulationTransactionsOnly() {
        return false;
    }
    
    @Override
    public boolean dataDefinitionCausesTransactionCommit() {
        return true;
    }
    
    @Override
    public boolean dataDefinitionIgnoredInTransactions() {
        return false;
    }
    
    @Override
    public ResultSet getProcedures(final String catalog, final String schemaPattern, final String procedureNamePattern) throws SQLException {
        final StringBuilder sb = new StringBuilder("SELECT ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "ROUTINE_SCHEMA PROCEDURE_CAT, NULL PROCEDURE_SCHEM" : "ROUTINE_CATALOG PROCEDURE_CAT, ROUTINE_SCHEMA PROCEDURE_SCHEM").append(", ROUTINE_NAME PROCEDURE_NAME, NULL RESERVED1, NULL RESERVED2, NULL RESERVED3, ROUTINE_COMMENT REMARKS, CASE ROUTINE_TYPE   WHEN 'FUNCTION' THEN 2  WHEN 'PROCEDURE' THEN 1  ELSE 0 END PROCEDURE_TYPE, SPECIFIC_NAME  FROM INFORMATION_SCHEMA.ROUTINES ");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schemaPattern;
        final boolean firstCondition = this.databaseCond(true, sb, "ROUTINE_SCHEMA", database, this.conf.useCatalogTerm() == CatalogTerm.UseSchema);
        this.patternCond(firstCondition, sb, "ROUTINE_NAME", procedureNamePattern);
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public ResultSet getProcedureColumns(final String catalog, final String schemaPattern, final String procedureNamePattern, final String columnNamePattern) throws SQLException {
        final StringBuilder sb = new StringBuilder("SELECT SPECIFIC_SCHEMA PROCEDURE_CAT, NULL PROCEDURE_SCHEM, SPECIFIC_NAME PROCEDURE_NAME, PARAMETER_NAME COLUMN_NAME,  CASE PARAMETER_MODE   WHEN 'IN' THEN 1  WHEN 'OUT' THEN 4  WHEN 'INOUT' THEN 2  ELSE IF(PARAMETER_MODE IS NULL,5,0) END COLUMN_TYPE," + this.dataTypeClause("DTD_IDENTIFIER") + " DATA_TYPE,DATA_TYPE TYPE_NAME, CASE DATA_TYPE  WHEN 'time' THEN IF(DATETIME_PRECISION = 0, 10, CAST(11 + DATETIME_PRECISION as signed integer))  WHEN 'date' THEN 10  WHEN 'datetime' THEN IF(DATETIME_PRECISION = 0, 19, CAST(20 + DATETIME_PRECISION as signed integer))  WHEN 'timestamp' THEN IF(DATETIME_PRECISION = 0, 19, CAST(20 + DATETIME_PRECISION as signed integer))  ELSE   IF(NUMERIC_PRECISION IS NULL, LEAST(CHARACTER_MAXIMUM_LENGTH," + Integer.MAX_VALUE + "), NUMERIC_PRECISION)  END `PRECISION`, CASE DATA_TYPE  WHEN 'time' THEN IF(DATETIME_PRECISION = 0, 10, CAST(11 + DATETIME_PRECISION as signed integer))  WHEN 'date' THEN 10  WHEN 'datetime' THEN IF(DATETIME_PRECISION = 0, 19, CAST(20 + DATETIME_PRECISION as signed integer))  WHEN 'timestamp' THEN IF(DATETIME_PRECISION = 0, 19, CAST(20 + DATETIME_PRECISION as signed integer))  ELSE   IF(NUMERIC_PRECISION IS NULL, LEAST(CHARACTER_MAXIMUM_LENGTH," + Integer.MAX_VALUE + "), NUMERIC_PRECISION)  END `LENGTH`, CASE DATA_TYPE  WHEN 'time' THEN CAST(DATETIME_PRECISION as signed integer)  WHEN 'datetime' THEN CAST(DATETIME_PRECISION as signed integer)  WHEN 'timestamp' THEN CAST(DATETIME_PRECISION as signed integer)  ELSE NUMERIC_SCALE  END `SCALE`,10 RADIX," + 2 + " NULLABLE,NULL REMARKS,NULL COLUMN_DEF,0 SQL_DATA_TYPE,0 SQL_DATETIME_SUB,CHARACTER_OCTET_LENGTH CHAR_OCTET_LENGTH ,ORDINAL_POSITION, '' IS_NULLABLE, SPECIFIC_NAME  FROM INFORMATION_SCHEMA.PARAMETERS");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schemaPattern;
        boolean firstCondition = this.databaseCond(true, sb, "SPECIFIC_SCHEMA", database, this.conf.useCatalogTerm() == CatalogTerm.UseCatalog);
        firstCondition = this.patternCond(firstCondition, sb, "SPECIFIC_NAME", procedureNamePattern);
        this.patternCond(firstCondition, sb, "PARAMETER_NAME", columnNamePattern);
        sb.append(" ORDER BY SPECIFIC_SCHEMA, SPECIFIC_NAME, ORDINAL_POSITION");
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public ResultSet getFunctionColumns(final String catalog, final String schemaPattern, final String functionNamePattern, final String columnNamePattern) throws SQLException {
        final StringBuilder sb = new StringBuilder("SELECT ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "SPECIFIC_SCHEMA `FUNCTION_CAT`, NULL `FUNCTION_SCHEM`" : "SPECIFIC_CATALOG `FUNCTION_CAT`, SPECIFIC_SCHEMA `FUNCTION_SCHEM`").append(", SPECIFIC_NAME FUNCTION_NAME, PARAMETER_NAME COLUMN_NAME,  CASE PARAMETER_MODE   WHEN 'IN' THEN 1  WHEN 'OUT' THEN 3  WHEN 'INOUT' THEN 2  ELSE 4 END COLUMN_TYPE,").append(this.dataTypeClause("DTD_IDENTIFIER")).append(" DATA_TYPE,DATA_TYPE TYPE_NAME,NUMERIC_PRECISION `PRECISION`,CHARACTER_MAXIMUM_LENGTH LENGTH,NUMERIC_SCALE SCALE,10 RADIX,2 NULLABLE,NULL REMARKS,CHARACTER_OCTET_LENGTH CHAR_OCTET_LENGTH ,ORDINAL_POSITION, '' IS_NULLABLE, SPECIFIC_NAME  FROM INFORMATION_SCHEMA.PARAMETERS");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schemaPattern;
        boolean firstCondition = this.databaseCond(true, sb, "SPECIFIC_SCHEMA", database, this.conf.useCatalogTerm() == CatalogTerm.UseSchema);
        firstCondition = this.patternCond(firstCondition, sb, "SPECIFIC_NAME", functionNamePattern);
        firstCondition = this.patternCond(firstCondition, sb, "PARAMETER_NAME", columnNamePattern);
        sb.append(firstCondition ? " WHERE " : " AND ").append(" ROUTINE_TYPE='FUNCTION' ORDER BY FUNCTION_CAT, SPECIFIC_NAME, ORDINAL_POSITION");
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public ResultSet getSchemas() throws SQLException {
        if (this.conf.useCatalogTerm() == CatalogTerm.UseSchema) {
            return this.executeQuery("SELECT SCHEMA_NAME as TABLE_SCHEM, CATALOG_NAME as TABLE_CATALOG FROM information_schema.SCHEMATA ORDER BY SCHEMA_NAME");
        }
        return this.executeQuery("SELECT '' TABLE_SCHEM, '' TABLE_CATALOG  FROM DUAL WHERE 1=0");
    }
    
    @Override
    public ResultSet getSchemas(final String catalog, final String schemaPattern) throws SQLException {
        if (this.conf.useCatalogTerm() == CatalogTerm.UseSchema) {
            final StringBuilder sb = new StringBuilder("SELECT SCHEMA_NAME as TABLE_SCHEM, CATALOG_NAME as TABLE_CATALOG FROM information_schema.SCHEMATA ");
            this.databaseCond(true, sb, "SCHEMA_NAME", schemaPattern, true);
            sb.append(" ORDER BY SCHEMA_NAME");
            return this.executeQuery(sb.toString());
        }
        return this.executeQuery("SELECT  '' table_schem, '' table_catalog FROM DUAL WHERE 1=0");
    }
    
    @Override
    public ResultSet getCatalogs() throws SQLException {
        if (this.conf.useCatalogTerm() == CatalogTerm.UseSchema) {
            return this.executeQuery("SELECT null TABLE_CAT FROM DUAL WHERE 1=0");
        }
        return this.executeQuery("SELECT SCHEMA_NAME TABLE_CAT FROM INFORMATION_SCHEMA.SCHEMATA  ORDER BY SCHEMA_NAME");
    }
    
    @Override
    public ResultSet getTableTypes() throws SQLException {
        return this.executeQuery("SELECT 'LOCAL TEMPORARY' TABLE_TYPE UNION SELECT 'SYSTEM TABLE' TABLE_TYPE UNION SELECT 'SYSTEM VIEW' TABLE_TYPE UNION SELECT 'TABLE' TABLE_TYPE UNION SELECT 'VIEW' TABLE_TYPE");
    }
    
    @Override
    public ResultSet getColumnPrivileges(final String catalog, final String schema, final String table, final String columnNamePattern) throws SQLException {
        if (table == null) {
            throw new SQLException("'table' parameter must not be null");
        }
        final StringBuilder sb = new StringBuilder("SELECT TABLE_SCHEMA TABLE_CAT, NULL TABLE_SCHEM, TABLE_NAME, COLUMN_NAME, NULL AS GRANTOR, GRANTEE, PRIVILEGE_TYPE AS PRIVILEGE, IS_GRANTABLE FROM INFORMATION_SCHEMA.COLUMN_PRIVILEGES");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schema;
        final boolean firstCondition = this.databaseCond(true, sb, "TABLE_SCHEMA", database, false);
        sb.append(firstCondition ? " WHERE " : " AND ").append(" TABLE_NAME = ").append(this.escapeQuote(table));
        this.patternCond(false, sb, "COLUMN_NAME", columnNamePattern);
        sb.append(" ORDER BY COLUMN_NAME, PRIVILEGE_TYPE");
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public ResultSet getTablePrivileges(final String catalog, final String schemaPattern, final String tableNamePattern) throws SQLException {
        final StringBuilder sb = new StringBuilder("SELECT TABLE_SCHEMA TABLE_CAT, NULL TABLE_SCHEM, TABLE_NAME, NULL GRANTOR,GRANTEE, PRIVILEGE_TYPE PRIVILEGE, IS_GRANTABLE FROM INFORMATION_SCHEMA.TABLE_PRIVILEGES");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schemaPattern;
        final boolean firstCondition = this.databaseCond(true, sb, "TABLE_SCHEMA", database, this.conf.useCatalogTerm() == CatalogTerm.UseSchema);
        this.patternCond(firstCondition, sb, "TABLE_NAME", tableNamePattern);
        sb.append(" ORDER BY TABLE_SCHEMA, TABLE_NAME,  PRIVILEGE_TYPE ");
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public ResultSet getVersionColumns(final String catalog, final String schema, final String table) throws SQLException {
        final String sql = "SELECT 0 SCOPE, ' ' COLUMN_NAME, 0 DATA_TYPE, ' ' TYPE_NAME, 0 COLUMN_SIZE, 0 BUFFER_LENGTH, 0 DECIMAL_DIGITS, 0 PSEUDO_COLUMN  FROM DUAL WHERE 1 = 0";
        return this.executeQuery(sql);
    }
    
    @Override
    public ResultSet getCrossReference(final String parentCatalog, final String parentSchema, final String parentTable, final String foreignCatalog, final String foreignSchema, final String foreignTable) throws SQLException {
        final StringBuilder sb = new StringBuilder("SELECT ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "KCU.REFERENCED_TABLE_SCHEMA PKTABLE_CAT, NULL PKTABLE_SCHEM" : "KCU.TABLE_CATALOG PKTABLE_CAT, KCU.REFERENCED_TABLE_SCHEMA PKTABLE_SCHEM").append(", KCU.REFERENCED_TABLE_NAME PKTABLE_NAME, KCU.REFERENCED_COLUMN_NAME PKCOLUMN_NAME, ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "KCU.TABLE_SCHEMA FKTABLE_CAT, NULL FKTABLE_SCHEM" : "KCU.TABLE_CATALOG FKTABLE_CAT, KCU.TABLE_SCHEMA FKTABLE_SCHEM").append(", KCU.TABLE_NAME FKTABLE_NAME, KCU.COLUMN_NAME FKCOLUMN_NAME, KCU.POSITION_IN_UNIQUE_CONSTRAINT KEY_SEQ, CASE update_rule    WHEN 'RESTRICT' THEN 1   WHEN 'NO ACTION' THEN 3   WHEN 'CASCADE' THEN 0   WHEN 'SET NULL' THEN 2   WHEN 'SET DEFAULT' THEN 4 END UPDATE_RULE, CASE DELETE_RULE  WHEN 'RESTRICT' THEN 1  WHEN 'NO ACTION' THEN 3  WHEN 'CASCADE' THEN 0  WHEN 'SET NULL' THEN 2  WHEN 'SET DEFAULT' THEN 4 END DELETE_RULE, RC.CONSTRAINT_NAME FK_NAME, RC.UNIQUE_CONSTRAINT_NAME PK_NAME,7 DEFERRABILITY FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE KCU INNER JOIN INFORMATION_SCHEMA.REFERENTIAL_CONSTRAINTS RC ON KCU.CONSTRAINT_CATALOG = RC.CONSTRAINT_CATALOG AND KCU.CONSTRAINT_SCHEMA = RC.CONSTRAINT_SCHEMA AND KCU.CONSTRAINT_NAME = RC.CONSTRAINT_NAME ");
        final String parentDatabase = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? parentCatalog : parentSchema;
        final String foreignDatabase = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? foreignCatalog : foreignSchema;
        boolean firstCondition = this.databaseCond(true, sb, "KCU.REFERENCED_TABLE_SCHEMA", parentDatabase, false);
        firstCondition = this.databaseCond(firstCondition, sb, "KCU.TABLE_SCHEMA", foreignDatabase, false);
        firstCondition = this.patternCond(firstCondition, sb, "KCU.REFERENCED_TABLE_NAME", parentTable);
        this.patternCond(firstCondition, sb, "KCU.TABLE_NAME", foreignTable);
        sb.append("ORDER BY FKTABLE_CAT, FKTABLE_SCHEM, FKTABLE_NAME, KEY_SEQ");
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public ResultSet getTypeInfo() {
        final String[] columnNames = { "TYPE_NAME", "DATA_TYPE", "PRECISION", "LITERAL_PREFIX", "LITERAL_SUFFIX", "CREATE_PARAMS", "NULLABLE", "CASE_SENSITIVE", "SEARCHABLE", "UNSIGNED_ATTRIBUTE", "FIXED_PREC_SCALE", "AUTO_INCREMENT", "LOCAL_TYPE_NAME", "MINIMUM_SCALE", "MAXIMUM_SCALE", "SQL_DATA_TYPE", "SQL_DATETIME_SUB", "NUM_PREC_RADIX" };
        final DataType[] dataTypes = { DataType.VARCHAR, DataType.INTEGER, DataType.INTEGER, DataType.VARCHAR, DataType.VARCHAR, DataType.VARCHAR, DataType.INTEGER, DataType.BIT, DataType.SMALLINT, DataType.BIT, DataType.BIT, DataType.BIT, DataType.VARCHAR, DataType.SMALLINT, DataType.SMALLINT, DataType.INTEGER, DataType.INTEGER, DataType.INTEGER };
        String[][] data;
        final String[][] baseData = data = new String[][] { { "BIT", "-7", "1", "", "", "", "1", "1", "3", "\u0000", "0", "0", "BIT", "0", "0", "0", "0", "10" }, { "BOOL", "-7", "1", "", "", "", "1", "1", "3", "\u0000", "0", "0", "BOOL", "0", "0", "0", "0", "10" }, { "TINYINT", "-6", "3", "", "", "[(M)] [UNSIGNED] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "TINYINT", "0", "0", "0", "0", "10" }, { "TINYINT UNSIGNED", "-6", "3", "", "", "[(M)] [UNSIGNED] [ZEROFILL]", "1", "0", "3", "\u0001", "0", "1", "TINYINT UNSIGNED", "0", "0", "0", "0", "10" }, { "BIGINT", "-5", "19", "", "", "[(M)] [UNSIGNED] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "BIGINT", "0", "0", "0", "0", "10" }, { "BIGINT UNSIGNED", "-5", "20", "", "", "[(M)] [ZEROFILL]", "1", "0", "3", "\u0001", "0", "1", "BIGINT UNSIGNED", "0", "0", "0", "0", "10" }, { "LONG VARBINARY", "-4", "16777215", "'", "'", "", "1", "1", "3", "\u0000", "0", "0", "LONG VARBINARY", "0", "0", "0", "0", "10" }, { "MEDIUMBLOB", "-4", "16777215", "'", "'", "", "1", "1", "3", "\u0000", "0", "0", "MEDIUMBLOB", "0", "0", "0", "0", "10" }, { "LONGBLOB", "-4", "2147483647", "'", "'", "", "1", "1", "3", "\u0000", "0", "0", "LONGBLOB", "0", "0", "0", "0", "10" }, { "BLOB", "-4", "65535", "'", "'", "", "1", "1", "3", "\u0000", "0", "0", "BLOB", "0", "0", "0", "0", "10" }, { "TINYBLOB", "-4", "255", "'", "'", "", "1", "1", "3", "\u0000", "0", "0", "TINYBLOB", "0", "0", "0", "0", "10" }, { "VARBINARY", "-3", "255", "'", "'", "(M)", "1", "1", "3", "\u0000", "0", "0", "VARBINARY", "0", "0", "0", "0", "10" }, { "BINARY", "-2", "255", "'", "'", "(M)", "1", "1", "3", "\u0000", "0", "0", "BINARY", "0", "0", "0", "0", "10" }, { "LONG VARCHAR", "-1", "16777215", "'", "'", "", "1", "0", "3", "\u0000", "0", "0", "LONG VARCHAR", "0", "0", "0", "0", "10" }, { "MEDIUMTEXT", "-1", "16777215", "'", "'", "", "1", "0", "3", "\u0000", "0", "0", "MEDIUMTEXT", "0", "0", "0", "0", "10" }, { "LONGTEXT", "-1", "2147483647", "'", "'", "", "1", "0", "3", "\u0000", "0", "0", "LONGTEXT", "0", "0", "0", "0", "10" }, { "TEXT", "-1", "65535", "'", "'", "", "1", "0", "3", "\u0000", "0", "0", "TEXT", "0", "0", "0", "0", "10" }, { "TINYTEXT", "-1", "255", "'", "'", "", "1", "0", "3", "\u0000", "0", "0", "TINYTEXT", "0", "0", "0", "0", "10" }, { "CHAR", "1", "255", "'", "'", "(M)", "1", "0", "3", "\u0000", "0", "0", "CHAR", "0", "0", "0", "0", "10" }, { "NUMERIC", "2", "65", "", "", "[(M,D])] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "NUMERIC", "-308", "308", "0", "0", "10" }, { "DECIMAL", "3", "65", "", "", "[(M,D])] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "DECIMAL", "-308", "308", "0", "0", "10" }, { "INTEGER", "4", "10", "", "", "[(M)] [UNSIGNED] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "INTEGER", "0", "0", "0", "0", "10" }, { "INTEGER UNSIGNED", "4", "10", "", "", "[(M)] [ZEROFILL]", "1", "0", "3", "\u0001", "0", "1", "INTEGER UNSIGNED", "0", "0", "0", "0", "10" }, { "INT", "4", "10", "", "", "[(M)] [UNSIGNED] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "INT", "0", "0", "0", "0", "10" }, { "INT UNSIGNED", "4", "10", "", "", "[(M)] [ZEROFILL]", "1", "0", "3", "\u0001", "0", "1", "INT UNSIGNED", "0", "0", "0", "0", "10" }, { "MEDIUMINT", "4", "7", "", "", "[(M)] [UNSIGNED] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "MEDIUMINT", "0", "0", "0", "0", "10" }, { "MEDIUMINT UNSIGNED", "4", "8", "", "", "[(M)] [ZEROFILL]", "1", "0", "3", "\u0001", "0", "1", "MEDIUMINT UNSIGNED", "0", "0", "0", "0", "10" }, { "SMALLINT", "5", "5", "", "", "[(M)] [UNSIGNED] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "SMALLINT", "0", "0", "0", "0", "10" }, { "SMALLINT UNSIGNED", "5", "5", "", "", "[(M)] [ZEROFILL]", "1", "0", "3", "\u0001", "0", "1", "SMALLINT UNSIGNED", "0", "0", "0", "0", "10" }, { "FLOAT", "7", "10", "", "", "[(M|D)] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "FLOAT", "-38", "38", "0", "0", "10" }, { "DOUBLE", "8", "17", "", "", "[(M|D)] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "DOUBLE", "-308", "308", "0", "0", "10" }, { "DOUBLE PRECISION", "8", "17", "", "", "[(M,D)] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "DOUBLE PRECISION", "-308", "308", "0", "0", "10" }, { "REAL", "8", "17", "", "", "[(M,D)] [ZEROFILL]", "1", "0", "3", "\u0000", "0", "1", "REAL", "-308", "308", "0", "0", "10" }, { "VARCHAR", "12", "255", "'", "'", "(M)", "1", "0", "3", "\u0000", "0", "0", "VARCHAR", "0", "0", "0", "0", "10" }, { "ENUM", "12", "65535", "'", "'", "", "1", "0", "3", "\u0000", "0", "0", "ENUM", "0", "0", "0", "0", "10" }, { "SET", "12", "64", "'", "'", "", "1", "0", "3", "\u0000", "0", "0", "SET", "0", "0", "0", "0", "10" }, { "DATE", "91", "10", "'", "'", "", "1", "0", "3", "\u0000", "0", "0", "DATE", "0", "0", "0", "0", "10" }, { "TIME", "92", "18", "'", "'", "[(M)]", "1", "0", "3", "\u0000", "0", "0", "TIME", "0", "0", "0", "0", "10" }, { "DATETIME", "93", "27", "'", "'", "[(M)]", "1", "0", "3", "\u0000", "0", "0", "DATETIME", "0", "0", "0", "0", "10" }, { "TIMESTAMP", "93", "27", "'", "'", "[(M)]", "1", "0", "3", "\u0000", "0", "0", "TIMESTAMP", "0", "0", "0", "0", "10" } };
        if (this.connection.getContext().getVersion().isMariaDBServer() && this.connection.getContext().getVersion().versionGreaterOrEqual(10, 7, 0)) {
            final List<String[]> datalist = new ArrayList<String[]>(Arrays.asList(baseData));
            datalist.add(new String[] { "UUID", "1111", "36", "'", "'", "", "1", "0", "3", "\u0001", "0", "0", "UUID", "0", "0", "0", "0", "10" });
            if (this.connection.getContext().getVersion().isMariaDBServer() && this.connection.getContext().getVersion().versionGreaterOrEqual(11, 7, 1)) {
                datalist.add(new String[] { "VECTOR", "-3", "65532", "_binary '", "'", "(M)", "1", "1", "3", "\u0000", "0", "0", "VECTOR", "0", "0", "0", "0", "10" });
            }
            data = new String[datalist.size()][];
            datalist.sort((m1, m2) -> Integer.parseInt(m1[1]) - Integer.parseInt(m2[1]));
            datalist.toArray(data);
        }
        return CompleteResult.createResultSet(columnNames, dataTypes, data, this.connection.getContext(), 0, 1004);
    }
    
    @Override
    public ResultSet getIndexInfo(final String catalog, final String schema, final String table, final boolean unique, final boolean approximate) throws SQLException {
        if (table == null) {
            throw new SQLException("'table' parameter must not be null");
        }
        final StringBuilder sb = new StringBuilder("SELECT ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "TABLE_SCHEMA TABLE_CAT, NULL TABLE_SCHEM" : "TABLE_CATALOG TABLE_CAT, TABLE_SCHEMA TABLE_SCHEM").append(", TABLE_NAME, NON_UNIQUE, ").append((this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? "TABLE_SCHEMA INDEX_QUALIFIER" : "TABLE_CATALOG INDEX_QUALIFIER").append(", INDEX_NAME, 3 TYPE, SEQ_IN_INDEX ORDINAL_POSITION, COLUMN_NAME, COLLATION ASC_OR_DESC, CARDINALITY, NULL PAGES, NULL FILTER_CONDITION FROM INFORMATION_SCHEMA.STATISTICS");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schema;
        final boolean firstCondition = this.databaseCond(true, sb, "TABLE_SCHEMA", database, false);
        sb.append(firstCondition ? " WHERE " : " AND ").append("TABLE_NAME = ").append(this.escapeQuote(table));
        if (unique) {
            sb.append(" AND NON_UNIQUE = 0");
        }
        sb.append(" ORDER BY NON_UNIQUE, TYPE, INDEX_NAME, ORDINAL_POSITION");
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public boolean supportsResultSetType(final int type) {
        return type == 1004 || type == 1003;
    }
    
    @Override
    public boolean supportsResultSetConcurrency(final int type, final int concurrency) {
        return type == 1004 || type == 1003;
    }
    
    @Override
    public boolean ownUpdatesAreVisible(final int type) {
        return this.supportsResultSetType(type);
    }
    
    @Override
    public boolean ownDeletesAreVisible(final int type) {
        return this.supportsResultSetType(type);
    }
    
    @Override
    public boolean ownInsertsAreVisible(final int type) {
        return this.supportsResultSetType(type);
    }
    
    @Override
    public boolean othersUpdatesAreVisible(final int type) {
        return false;
    }
    
    @Override
    public boolean othersDeletesAreVisible(final int type) {
        return false;
    }
    
    @Override
    public boolean othersInsertsAreVisible(final int type) {
        return false;
    }
    
    @Override
    public boolean updatesAreDetected(final int type) {
        return false;
    }
    
    @Override
    public boolean deletesAreDetected(final int type) {
        return false;
    }
    
    @Override
    public boolean insertsAreDetected(final int type) {
        return false;
    }
    
    @Override
    public boolean supportsBatchUpdates() {
        return true;
    }
    
    @Override
    public ResultSet getUDTs(final String catalog, final String schemaPattern, final String typeNamePattern, final int[] types) throws SQLException {
        final String sql = "SELECT ' ' TYPE_CAT, NULL TYPE_SCHEM, ' ' TYPE_NAME, ' ' CLASS_NAME, 0 DATA_TYPE, ' ' REMARKS, 0 BASE_TYPE FROM DUAL WHERE 1=0";
        return this.executeQuery(sql);
    }
    
    @Override
    public Connection getConnection() {
        return this.connection;
    }
    
    @Override
    public boolean supportsSavepoints() {
        return true;
    }
    
    @Override
    public boolean supportsNamedParameters() {
        return false;
    }
    
    @Override
    public boolean supportsMultipleOpenResults() {
        return false;
    }
    
    @Override
    public boolean supportsGetGeneratedKeys() {
        return true;
    }
    
    @Override
    public ResultSet getSuperTypes(final String catalog, final String schemaPattern, final String typeNamePattern) throws SQLException {
        final String sql = "SELECT  ' ' TYPE_CAT, NULL TYPE_SCHEM, ' ' TYPE_NAME, ' ' SUPERTYPE_CAT, ' ' SUPERTYPE_SCHEM, ' '  SUPERTYPE_NAME FROM DUAL WHERE 1=0";
        return this.executeQuery(sql);
    }
    
    @Override
    public ResultSet getSuperTables(final String catalog, final String schemaPattern, final String tableNamePattern) throws SQLException {
        final String sql = "SELECT  ' ' TABLE_CAT, ' ' TABLE_SCHEM, ' ' TABLE_NAME, ' ' SUPERTABLE_NAME FROM DUAL WHERE 1=0";
        return this.executeQuery(sql);
    }
    
    @Override
    public ResultSet getAttributes(final String catalog, final String schemaPattern, final String typeNamePattern, final String attributeNamePattern) throws SQLException {
        final String sql = "SELECT ' ' TYPE_CAT, ' ' TYPE_SCHEM, ' ' TYPE_NAME, ' ' ATTR_NAME, 0 DATA_TYPE, ' ' ATTR_TYPE_NAME, 0 ATTR_SIZE, 0 DECIMAL_DIGITS, 0 NUM_PREC_RADIX, 0 NULLABLE, ' ' REMARKS, ' ' ATTR_DEF,  0 SQL_DATA_TYPE, 0 SQL_DATETIME_SUB, 0 CHAR_OCTET_LENGTH, 0 ORDINAL_POSITION, ' ' IS_NULLABLE, ' ' SCOPE_CATALOG, ' ' SCOPE_SCHEMA, ' ' SCOPE_TABLE, 0 SOURCE_DATA_TYPE FROM DUAL  WHERE 1=0";
        return this.executeQuery(sql);
    }
    
    @Override
    public boolean supportsResultSetHoldability(final int holdability) {
        return holdability == 1;
    }
    
    @Override
    public int getResultSetHoldability() {
        return 1;
    }
    
    @Override
    public int getDatabaseMajorVersion() {
        return this.connection.getContext().getVersion().getMajorVersion();
    }
    
    @Override
    public int getDatabaseMinorVersion() {
        return this.connection.getContext().getVersion().getMinorVersion();
    }
    
    @Override
    public int getJDBCMajorVersion() {
        return 4;
    }
    
    @Override
    public int getJDBCMinorVersion() {
        return 2;
    }
    
    @Override
    public int getSQLStateType() {
        return 2;
    }
    
    @Override
    public boolean locatorsUpdateCopy() {
        return false;
    }
    
    @Override
    public boolean supportsStatementPooling() {
        return false;
    }
    
    @Override
    public RowIdLifetime getRowIdLifetime() {
        return RowIdLifetime.ROWID_UNSUPPORTED;
    }
    
    @Override
    public boolean supportsStoredFunctionsUsingCallSyntax() {
        return true;
    }
    
    @Override
    public boolean autoCommitFailureClosesAllResultSets() {
        return false;
    }
    
    @Override
    public ResultSet getClientInfoProperties() {
        final String[] columnNames = { "NAME", "MAX_LEN", "DEFAULT_VALUE", "DESCRIPTION" };
        final DataType[] types = { DataType.VARSTRING, DataType.INTEGER, DataType.VARSTRING, DataType.VARSTRING };
        final String[][] data = { { "ApplicationName", "16777215", "", "The name of the application currently utilizing the connection" }, { "ClientHostname", "16777215", "", "The hostname of the computer the application using the connection is running on" }, { "ClientUser", "16777215", "", "The name of the user that the application using the connection is performing work for. This may not be the same as the user name that was used in establishing the connection." } };
        return CompleteResult.createResultSet(columnNames, types, data, this.connection.getContext(), 0, 1004);
    }
    
    @Override
    public ResultSet getFunctions(final String catalog, final String schemaPattern, final String functionNamePattern) throws SQLException {
        final StringBuilder sb = new StringBuilder("SELECT ROUTINE_SCHEMA FUNCTION_CAT,NULL FUNCTION_SCHEM, ROUTINE_NAME FUNCTION_NAME, ROUTINE_COMMENT REMARKS, 1 FUNCTION_TYPE, SPECIFIC_NAME  FROM INFORMATION_SCHEMA.ROUTINES");
        final String database = (this.conf.useCatalogTerm() == CatalogTerm.UseCatalog) ? catalog : schemaPattern;
        boolean firstCondition = this.databaseCond(true, sb, "ROUTINE_SCHEMA", database, this.conf.useCatalogTerm() == CatalogTerm.UseSchema);
        firstCondition = this.patternCond(firstCondition, sb, "ROUTINE_NAME", functionNamePattern);
        sb.append(firstCondition ? " WHERE " : " AND ").append(" ROUTINE_TYPE='FUNCTION'");
        sb.append(" ORDER BY FUNCTION_CAT,FUNCTION_SCHEM,FUNCTION_NAME,SPECIFIC_NAME");
        return this.executeQuery(sb.toString());
    }
    
    @Override
    public <T> T unwrap(final Class<T> iface) throws SQLException {
        if (this.isWrapperFor(iface)) {
            return iface.cast(this);
        }
        throw new SQLException("The receiver is not a wrapper for " + iface.getName());
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> iface) {
        return iface.isInstance(this);
    }
    
    @Override
    public long getMaxLogicalLobSize() {
        return 4294967295L;
    }
    
    private static class Identifier
    {
        public String schema;
        public String name;
    }
}
