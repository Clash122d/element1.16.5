// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintActionType;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.command.Command;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.mvstore.FileStore;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import java.util.Map;
import java.util.BitSet;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintDomain;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.engine.QueryStatisticsData;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.schema.TriggerObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.schema.Constant;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintUnique;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintCheck;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintReferential;
import ru.elementcraft.commons.__libraries__.h2.store.InDoubtTransaction;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter2;
import ru.elementcraft.commons.__libraries__.h2.schema.FunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.schema.UserDefinedFunction;
import ru.elementcraft.commons.__libraries__.h2.engine.Right;
import ru.elementcraft.commons.__libraries__.h2.engine.Role;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Help;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.tools.Csv;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.engine.Constants;
import ru.elementcraft.commons.__libraries__.h2.engine.Setting;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueSmallint;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.index.MetaIndex;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;

public final class InformationSchemaTableLegacy extends MetaTable
{
    private static final String CHARACTER_SET_NAME = "Unicode";
    private static final int TABLES = 0;
    private static final int COLUMNS = 1;
    private static final int INDEXES = 2;
    private static final int TABLE_TYPES = 3;
    private static final int TYPE_INFO = 4;
    private static final int CATALOGS = 5;
    private static final int SETTINGS = 6;
    private static final int HELP = 7;
    private static final int SEQUENCES = 8;
    private static final int USERS = 9;
    private static final int ROLES = 10;
    private static final int RIGHTS = 11;
    private static final int FUNCTION_ALIASES = 12;
    private static final int SCHEMATA = 13;
    private static final int TABLE_PRIVILEGES = 14;
    private static final int COLUMN_PRIVILEGES = 15;
    private static final int COLLATIONS = 16;
    private static final int VIEWS = 17;
    private static final int IN_DOUBT = 18;
    private static final int CROSS_REFERENCES = 19;
    private static final int FUNCTION_COLUMNS = 20;
    private static final int CONSTRAINTS = 21;
    private static final int CONSTANTS = 22;
    private static final int DOMAINS = 23;
    private static final int TRIGGERS = 24;
    private static final int SESSIONS = 25;
    private static final int LOCKS = 26;
    private static final int SESSION_STATE = 27;
    private static final int QUERY_STATISTICS = 28;
    private static final int SYNONYMS = 29;
    private static final int TABLE_CONSTRAINTS = 30;
    private static final int DOMAIN_CONSTRAINTS = 31;
    private static final int KEY_COLUMN_USAGE = 32;
    private static final int REFERENTIAL_CONSTRAINTS = 33;
    private static final int CHECK_CONSTRAINTS = 34;
    private static final int CONSTRAINT_COLUMN_USAGE = 35;
    public static final int META_TABLE_TYPE_COUNT = 36;
    
    public InformationSchemaTableLegacy(final Schema schema, final int n, final int i) {
        super(schema, n, i);
        String s = null;
        Column[] columns = null;
        switch (i) {
            case 0: {
                this.setMetaTableName("TABLES");
                columns = new Column[] { this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("TABLE_TYPE"), this.column("STORAGE_TYPE"), this.column("SQL"), this.column("REMARKS"), this.column("LAST_MODIFICATION", TypeInfo.TYPE_BIGINT), this.column("ID", TypeInfo.TYPE_INTEGER), this.column("TYPE_NAME"), this.column("TABLE_CLASS"), this.column("ROW_COUNT_ESTIMATE", TypeInfo.TYPE_BIGINT) };
                s = "TABLE_NAME";
                break;
            }
            case 1: {
                this.setMetaTableName("COLUMNS");
                columns = new Column[] { this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("COLUMN_NAME"), this.column("ORDINAL_POSITION", TypeInfo.TYPE_INTEGER), this.column("COLUMN_DEFAULT"), this.column("IS_NULLABLE"), this.column("DATA_TYPE", TypeInfo.TYPE_INTEGER), this.column("CHARACTER_MAXIMUM_LENGTH", TypeInfo.TYPE_INTEGER), this.column("CHARACTER_OCTET_LENGTH", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION_RADIX", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("DATETIME_PRECISION", TypeInfo.TYPE_INTEGER), this.column("INTERVAL_TYPE"), this.column("INTERVAL_PRECISION", TypeInfo.TYPE_INTEGER), this.column("CHARACTER_SET_NAME"), this.column("COLLATION_NAME"), this.column("DOMAIN_CATALOG"), this.column("DOMAIN_SCHEMA"), this.column("DOMAIN_NAME"), this.column("IS_GENERATED"), this.column("GENERATION_EXPRESSION"), this.column("TYPE_NAME"), this.column("NULLABLE", TypeInfo.TYPE_INTEGER), this.column("IS_COMPUTED", TypeInfo.TYPE_BOOLEAN), this.column("SELECTIVITY", TypeInfo.TYPE_INTEGER), this.column("SEQUENCE_NAME"), this.column("REMARKS"), this.column("SOURCE_DATA_TYPE", TypeInfo.TYPE_SMALLINT), this.column("COLUMN_TYPE"), this.column("COLUMN_ON_UPDATE"), this.column("IS_VISIBLE"), this.column("CHECK_CONSTRAINT") };
                s = "TABLE_NAME";
                break;
            }
            case 2: {
                this.setMetaTableName("INDEXES");
                columns = new Column[] { this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("NON_UNIQUE", TypeInfo.TYPE_BOOLEAN), this.column("INDEX_NAME"), this.column("ORDINAL_POSITION", TypeInfo.TYPE_SMALLINT), this.column("COLUMN_NAME"), this.column("CARDINALITY", TypeInfo.TYPE_INTEGER), this.column("PRIMARY_KEY", TypeInfo.TYPE_BOOLEAN), this.column("INDEX_TYPE_NAME"), this.column("IS_GENERATED", TypeInfo.TYPE_BOOLEAN), this.column("INDEX_TYPE", TypeInfo.TYPE_SMALLINT), this.column("ASC_OR_DESC"), this.column("PAGES", TypeInfo.TYPE_INTEGER), this.column("FILTER_CONDITION"), this.column("REMARKS"), this.column("SQL"), this.column("ID", TypeInfo.TYPE_INTEGER), this.column("SORT_TYPE", TypeInfo.TYPE_INTEGER), this.column("CONSTRAINT_NAME"), this.column("INDEX_CLASS") };
                s = "TABLE_NAME";
                break;
            }
            case 3: {
                this.setMetaTableName("TABLE_TYPES");
                columns = new Column[] { this.column("TYPE") };
                break;
            }
            case 4: {
                this.setMetaTableName("TYPE_INFO");
                columns = new Column[] { this.column("TYPE_NAME"), this.column("DATA_TYPE", TypeInfo.TYPE_INTEGER), this.column("PRECISION", TypeInfo.TYPE_INTEGER), this.column("PREFIX"), this.column("SUFFIX"), this.column("PARAMS"), this.column("AUTO_INCREMENT", TypeInfo.TYPE_BOOLEAN), this.column("MINIMUM_SCALE", TypeInfo.TYPE_SMALLINT), this.column("MAXIMUM_SCALE", TypeInfo.TYPE_SMALLINT), this.column("RADIX", TypeInfo.TYPE_INTEGER), this.column("POS", TypeInfo.TYPE_INTEGER), this.column("CASE_SENSITIVE", TypeInfo.TYPE_BOOLEAN), this.column("NULLABLE", TypeInfo.TYPE_SMALLINT), this.column("SEARCHABLE", TypeInfo.TYPE_SMALLINT) };
                break;
            }
            case 5: {
                this.setMetaTableName("CATALOGS");
                columns = new Column[] { this.column("CATALOG_NAME") };
                break;
            }
            case 6: {
                this.setMetaTableName("SETTINGS");
                columns = new Column[] { this.column("NAME"), this.column("VALUE") };
                break;
            }
            case 7: {
                this.setMetaTableName("HELP");
                columns = new Column[] { this.column("ID", TypeInfo.TYPE_INTEGER), this.column("SECTION"), this.column("TOPIC"), this.column("SYNTAX"), this.column("TEXT") };
                break;
            }
            case 8: {
                this.setMetaTableName("SEQUENCES");
                columns = new Column[] { this.column("SEQUENCE_CATALOG"), this.column("SEQUENCE_SCHEMA"), this.column("SEQUENCE_NAME"), this.column("DATA_TYPE"), this.column("NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION_RADIX", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("START_VALUE", TypeInfo.TYPE_BIGINT), this.column("MINIMUM_VALUE", TypeInfo.TYPE_BIGINT), this.column("MAXIMUM_VALUE", TypeInfo.TYPE_BIGINT), this.column("INCREMENT", TypeInfo.TYPE_BIGINT), this.column("CYCLE_OPTION"), this.column("DECLARED_DATA_TYPE"), this.column("DECLARED_NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("DECLARED_NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("CURRENT_VALUE", TypeInfo.TYPE_BIGINT), this.column("IS_GENERATED", TypeInfo.TYPE_BOOLEAN), this.column("REMARKS"), this.column("CACHE", TypeInfo.TYPE_BIGINT), this.column("ID", TypeInfo.TYPE_INTEGER), this.column("MIN_VALUE", TypeInfo.TYPE_BIGINT), this.column("MAX_VALUE", TypeInfo.TYPE_BIGINT), this.column("IS_CYCLE", TypeInfo.TYPE_BOOLEAN) };
                break;
            }
            case 9: {
                this.setMetaTableName("USERS");
                columns = new Column[] { this.column("NAME"), this.column("ADMIN"), this.column("REMARKS"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 10: {
                this.setMetaTableName("ROLES");
                columns = new Column[] { this.column("NAME"), this.column("REMARKS"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 11: {
                this.setMetaTableName("RIGHTS");
                columns = new Column[] { this.column("GRANTEE"), this.column("GRANTEETYPE"), this.column("GRANTEDROLE"), this.column("RIGHTS"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                s = "TABLE_NAME";
                break;
            }
            case 12: {
                this.setMetaTableName("FUNCTION_ALIASES");
                columns = new Column[] { this.column("ALIAS_CATALOG"), this.column("ALIAS_SCHEMA"), this.column("ALIAS_NAME"), this.column("JAVA_CLASS"), this.column("JAVA_METHOD"), this.column("DATA_TYPE", TypeInfo.TYPE_INTEGER), this.column("TYPE_NAME"), this.column("COLUMN_COUNT", TypeInfo.TYPE_INTEGER), this.column("RETURNS_RESULT", TypeInfo.TYPE_SMALLINT), this.column("REMARKS"), this.column("ID", TypeInfo.TYPE_INTEGER), this.column("SOURCE") };
                break;
            }
            case 20: {
                this.setMetaTableName("FUNCTION_COLUMNS");
                columns = new Column[] { this.column("ALIAS_CATALOG"), this.column("ALIAS_SCHEMA"), this.column("ALIAS_NAME"), this.column("JAVA_CLASS"), this.column("JAVA_METHOD"), this.column("COLUMN_COUNT", TypeInfo.TYPE_INTEGER), this.column("POS", TypeInfo.TYPE_INTEGER), this.column("COLUMN_NAME"), this.column("DATA_TYPE", TypeInfo.TYPE_INTEGER), this.column("TYPE_NAME"), this.column("PRECISION", TypeInfo.TYPE_INTEGER), this.column("SCALE", TypeInfo.TYPE_SMALLINT), this.column("RADIX", TypeInfo.TYPE_SMALLINT), this.column("NULLABLE", TypeInfo.TYPE_SMALLINT), this.column("COLUMN_TYPE", TypeInfo.TYPE_SMALLINT), this.column("REMARKS"), this.column("COLUMN_DEFAULT") };
                break;
            }
            case 13: {
                this.setMetaTableName("SCHEMATA");
                columns = new Column[] { this.column("CATALOG_NAME"), this.column("SCHEMA_NAME"), this.column("SCHEMA_OWNER"), this.column("DEFAULT_CHARACTER_SET_NAME"), this.column("DEFAULT_COLLATION_NAME"), this.column("IS_DEFAULT", TypeInfo.TYPE_BOOLEAN), this.column("REMARKS"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 14: {
                this.setMetaTableName("TABLE_PRIVILEGES");
                columns = new Column[] { this.column("GRANTOR"), this.column("GRANTEE"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("PRIVILEGE_TYPE"), this.column("IS_GRANTABLE") };
                s = "TABLE_NAME";
                break;
            }
            case 15: {
                this.setMetaTableName("COLUMN_PRIVILEGES");
                columns = new Column[] { this.column("GRANTOR"), this.column("GRANTEE"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("COLUMN_NAME"), this.column("PRIVILEGE_TYPE"), this.column("IS_GRANTABLE") };
                s = "TABLE_NAME";
                break;
            }
            case 16: {
                this.setMetaTableName("COLLATIONS");
                columns = new Column[] { this.column("NAME"), this.column("KEY") };
                break;
            }
            case 17: {
                this.setMetaTableName("VIEWS");
                columns = new Column[] { this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("VIEW_DEFINITION"), this.column("CHECK_OPTION"), this.column("IS_UPDATABLE"), this.column("STATUS"), this.column("REMARKS"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                s = "TABLE_NAME";
                break;
            }
            case 18: {
                this.setMetaTableName("IN_DOUBT");
                columns = new Column[] { this.column("TRANSACTION"), this.column("STATE") };
                break;
            }
            case 19: {
                this.setMetaTableName("CROSS_REFERENCES");
                columns = new Column[] { this.column("PKTABLE_CATALOG"), this.column("PKTABLE_SCHEMA"), this.column("PKTABLE_NAME"), this.column("PKCOLUMN_NAME"), this.column("FKTABLE_CATALOG"), this.column("FKTABLE_SCHEMA"), this.column("FKTABLE_NAME"), this.column("FKCOLUMN_NAME"), this.column("ORDINAL_POSITION", TypeInfo.TYPE_SMALLINT), this.column("UPDATE_RULE", TypeInfo.TYPE_SMALLINT), this.column("DELETE_RULE", TypeInfo.TYPE_SMALLINT), this.column("FK_NAME"), this.column("PK_NAME"), this.column("DEFERRABILITY", TypeInfo.TYPE_SMALLINT) };
                s = "PKTABLE_NAME";
                break;
            }
            case 21: {
                this.setMetaTableName("CONSTRAINTS");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("CONSTRAINT_TYPE"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("UNIQUE_INDEX_NAME"), this.column("CHECK_EXPRESSION"), this.column("COLUMN_LIST"), this.column("REMARKS"), this.column("SQL"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                s = "TABLE_NAME";
                break;
            }
            case 22: {
                this.setMetaTableName("CONSTANTS");
                columns = new Column[] { this.column("CONSTANT_CATALOG"), this.column("CONSTANT_SCHEMA"), this.column("CONSTANT_NAME"), this.column("DATA_TYPE", TypeInfo.TYPE_INTEGER), this.column("REMARKS"), this.column("SQL"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 23: {
                this.setMetaTableName("DOMAINS");
                columns = new Column[] { this.column("DOMAIN_CATALOG"), this.column("DOMAIN_SCHEMA"), this.column("DOMAIN_NAME"), this.column("DOMAIN_DEFAULT"), this.column("DOMAIN_ON_UPDATE"), this.column("DATA_TYPE", TypeInfo.TYPE_INTEGER), this.column("PRECISION", TypeInfo.TYPE_INTEGER), this.column("SCALE", TypeInfo.TYPE_INTEGER), this.column("TYPE_NAME"), this.column("PARENT_DOMAIN_CATALOG"), this.column("PARENT_DOMAIN_SCHEMA"), this.column("PARENT_DOMAIN_NAME"), this.column("SELECTIVITY", TypeInfo.TYPE_INTEGER), this.column("REMARKS"), this.column("SQL"), this.column("ID", TypeInfo.TYPE_INTEGER), this.column("COLUMN_DEFAULT"), this.column("IS_NULLABLE"), this.column("CHECK_CONSTRAINT") };
                break;
            }
            case 24: {
                this.setMetaTableName("TRIGGERS");
                columns = new Column[] { this.column("TRIGGER_CATALOG"), this.column("TRIGGER_SCHEMA"), this.column("TRIGGER_NAME"), this.column("TRIGGER_TYPE"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("BEFORE", TypeInfo.TYPE_BOOLEAN), this.column("JAVA_CLASS"), this.column("QUEUE_SIZE", TypeInfo.TYPE_INTEGER), this.column("NO_WAIT", TypeInfo.TYPE_BOOLEAN), this.column("REMARKS"), this.column("SQL"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 25: {
                this.setMetaTableName("SESSIONS");
                columns = new Column[] { this.column("ID", TypeInfo.TYPE_INTEGER), this.column("USER_NAME"), this.column("SERVER"), this.column("CLIENT_ADDR"), this.column("CLIENT_INFO"), this.column("SESSION_START", TypeInfo.TYPE_TIMESTAMP_TZ), this.column("ISOLATION_LEVEL"), this.column("STATEMENT"), this.column("STATEMENT_START", TypeInfo.TYPE_TIMESTAMP_TZ), this.column("CONTAINS_UNCOMMITTED", TypeInfo.TYPE_BOOLEAN), this.column("STATE"), this.column("BLOCKER_ID", TypeInfo.TYPE_INTEGER), this.column("SLEEP_SINCE", TypeInfo.TYPE_TIMESTAMP_TZ) };
                break;
            }
            case 26: {
                this.setMetaTableName("LOCKS");
                columns = new Column[] { this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("SESSION_ID", TypeInfo.TYPE_INTEGER), this.column("LOCK_TYPE") };
                break;
            }
            case 27: {
                this.setMetaTableName("SESSION_STATE");
                columns = new Column[] { this.column("KEY"), this.column("SQL") };
                break;
            }
            case 28: {
                this.setMetaTableName("QUERY_STATISTICS");
                columns = new Column[] { this.column("SQL_STATEMENT"), this.column("EXECUTION_COUNT", TypeInfo.TYPE_INTEGER), this.column("MIN_EXECUTION_TIME", TypeInfo.TYPE_DOUBLE), this.column("MAX_EXECUTION_TIME", TypeInfo.TYPE_DOUBLE), this.column("CUMULATIVE_EXECUTION_TIME", TypeInfo.TYPE_DOUBLE), this.column("AVERAGE_EXECUTION_TIME", TypeInfo.TYPE_DOUBLE), this.column("STD_DEV_EXECUTION_TIME", TypeInfo.TYPE_DOUBLE), this.column("MIN_ROW_COUNT", TypeInfo.TYPE_BIGINT), this.column("MAX_ROW_COUNT", TypeInfo.TYPE_BIGINT), this.column("CUMULATIVE_ROW_COUNT", TypeInfo.TYPE_BIGINT), this.column("AVERAGE_ROW_COUNT", TypeInfo.TYPE_DOUBLE), this.column("STD_DEV_ROW_COUNT", TypeInfo.TYPE_DOUBLE) };
                break;
            }
            case 29: {
                this.setMetaTableName("SYNONYMS");
                columns = new Column[] { this.column("SYNONYM_CATALOG"), this.column("SYNONYM_SCHEMA"), this.column("SYNONYM_NAME"), this.column("SYNONYM_FOR"), this.column("SYNONYM_FOR_SCHEMA"), this.column("TYPE_NAME"), this.column("STATUS"), this.column("REMARKS"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                s = "SYNONYM_NAME";
                break;
            }
            case 30: {
                this.setMetaTableName("TABLE_CONSTRAINTS");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("CONSTRAINT_TYPE"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("IS_DEFERRABLE"), this.column("INITIALLY_DEFERRED"), this.column("REMARKS"), this.column("SQL"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                s = "TABLE_NAME";
                break;
            }
            case 31: {
                this.setMetaTableName("DOMAIN_CONSTRAINTS");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("DOMAIN_CATALOG"), this.column("DOMAIN_SCHEMA"), this.column("DOMAIN_NAME"), this.column("IS_DEFERRABLE"), this.column("INITIALLY_DEFERRED"), this.column("REMARKS"), this.column("SQL"), this.column("ID", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 32: {
                this.setMetaTableName("KEY_COLUMN_USAGE");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("COLUMN_NAME"), this.column("ORDINAL_POSITION", TypeInfo.TYPE_INTEGER), this.column("POSITION_IN_UNIQUE_CONSTRAINT", TypeInfo.TYPE_INTEGER), this.column("INDEX_CATALOG"), this.column("INDEX_SCHEMA"), this.column("INDEX_NAME") };
                s = "TABLE_NAME";
                break;
            }
            case 33: {
                this.setMetaTableName("REFERENTIAL_CONSTRAINTS");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("UNIQUE_CONSTRAINT_CATALOG"), this.column("UNIQUE_CONSTRAINT_SCHEMA"), this.column("UNIQUE_CONSTRAINT_NAME"), this.column("MATCH_OPTION"), this.column("UPDATE_RULE"), this.column("DELETE_RULE") };
                break;
            }
            case 34: {
                this.setMetaTableName("CHECK_CONSTRAINTS");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("CHECK_CLAUSE") };
                break;
            }
            case 35: {
                this.setMetaTableName("CONSTRAINT_COLUMN_USAGE");
                columns = new Column[] { this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("COLUMN_NAME"), this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME") };
                s = "TABLE_NAME";
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + i);
            }
        }
        this.setColumns(columns);
        if (s == null) {
            this.indexColumn = -1;
            this.metaIndex = null;
        }
        else {
            this.indexColumn = this.getColumn(this.database.sysIdentifier(s)).getColumnId();
            this.metaIndex = new MetaIndex(this, IndexColumn.wrap(new Column[] { columns[this.indexColumn] }), false);
        }
    }
    
    private static String replaceNullWithEmpty(final String s) {
        return (s == null) ? "" : s;
    }
    
    @Override
    public ArrayList<Row> generateRows(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        Value value = null;
        Value value2 = null;
        if (this.indexColumn >= 0) {
            if (searchRow != null) {
                value = searchRow.getValue(this.indexColumn);
            }
            if (searchRow2 != null) {
                value2 = searchRow2.getValue(this.indexColumn);
            }
        }
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final String shortName = this.database.getShortName();
        final boolean admin = sessionLocal.getUser().isAdmin();
        switch (this.type) {
            case 0: {
                for (final Table table : this.getAllTables(sessionLocal)) {
                    final String name = table.getName();
                    if (!this.checkIndex(sessionLocal, name, value, value2)) {
                        continue;
                    }
                    if (this.hideTable(table, sessionLocal)) {
                        continue;
                    }
                    String s;
                    if (table.isTemporary()) {
                        if (table.isGlobalTemporary()) {
                            s = "GLOBAL TEMPORARY";
                        }
                        else {
                            s = "LOCAL TEMPORARY";
                        }
                    }
                    else {
                        s = (table.isPersistIndexes() ? "CACHED" : "MEMORY");
                    }
                    String createSQL = table.getCreateSQL();
                    if (!admin && createSQL != null && createSQL.contains("--hide--")) {
                        createSQL = "-";
                    }
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, table.getSchema().getName(), name, table.getTableType().toString(), s, createSQL, replaceNullWithEmpty(table.getComment()), ValueBigint.get(table.getMaxDataModificationId()), ValueInteger.get(table.getId()), null, table.getClass().getName(), ValueBigint.get(table.getRowCountApproximation(sessionLocal)));
                }
                break;
            }
            case 1: {
                ArrayList<Table> list;
                if (value != null && value.equals(value2)) {
                    final String string = value.getString();
                    if (string == null) {
                        break;
                    }
                    list = this.getTablesByName(sessionLocal, string);
                }
                else {
                    list = this.getAllTables(sessionLocal);
                }
                for (final Table table2 : list) {
                    final String name2 = table2.getName();
                    if (!this.checkIndex(sessionLocal, name2, value, value2)) {
                        continue;
                    }
                    if (this.hideTable(table2, sessionLocal)) {
                        continue;
                    }
                    final Column[] columns = table2.getColumns();
                    final String name3 = this.database.getCompareMode().getName();
                    for (int i = 0; i < columns.length; ++i) {
                        final Column column = columns[i];
                        final Domain domain = column.getDomain();
                        final TypeInfo type = column.getType();
                        final ValueInteger value3 = ValueInteger.get(MathUtils.convertLongToInt(type.getPrecision()));
                        final ValueInteger value4 = ValueInteger.get(type.getScale());
                        final Sequence sequence = column.getSequence();
                        final int valueType = type.getValueType();
                        boolean b = false;
                        switch (valueType) {
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 27:
                            case 31:
                            case 33:
                            case 34: {
                                b = true;
                                break;
                            }
                            default: {
                                b = false;
                                break;
                            }
                        }
                        final boolean generated = column.isGenerated();
                        final boolean intervalType = DataType.isIntervalType(valueType);
                        final String createSQLWithoutName = column.getCreateSQLWithoutName();
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, table2.getSchema().getName(), name2, column.getName(), ValueInteger.get(i + 1), generated ? null : column.getDefaultSQL(), column.isNullable() ? "YES" : "NO", ValueInteger.get(DataType.convertTypeToSQLType(type)), value3, value3, value3, ValueInteger.get(10), value4, b ? value4 : null, intervalType ? createSQLWithoutName.substring(9) : null, intervalType ? value3 : null, "Unicode", name3, (domain != null) ? shortName : null, (domain != null) ? domain.getSchema().getName() : null, (domain != null) ? domain.getName() : null, generated ? "ALWAYS" : "NEVER", generated ? column.getDefaultSQL() : null, this.identifier(intervalType ? "INTERVAL" : type.getDeclaredTypeName()), ValueInteger.get(column.isNullable() ? 1 : 0), ValueBoolean.get(generated), ValueInteger.get(column.getSelectivity()), (sequence == null) ? null : sequence.getName(), replaceNullWithEmpty(column.getComment()), null, createSQLWithoutName, column.getOnUpdateSQL(), ValueBoolean.get(column.getVisible()), null);
                    }
                }
                break;
            }
            case 2: {
                ArrayList<Table> list2;
                if (value != null && value.equals(value2)) {
                    final String string2 = value.getString();
                    if (string2 == null) {
                        break;
                    }
                    list2 = this.getTablesByName(sessionLocal, string2);
                }
                else {
                    list2 = this.getAllTables(sessionLocal);
                }
                for (final Table table3 : list2) {
                    final String name4 = table3.getName();
                    if (!this.checkIndex(sessionLocal, name4, value, value2)) {
                        continue;
                    }
                    if (this.hideTable(table3, sessionLocal)) {
                        continue;
                    }
                    final ArrayList<Index> indexes = table3.getIndexes();
                    final ArrayList<Constraint> constraints = table3.getConstraints();
                    for (int index = 0; indexes != null && index < indexes.size(); ++index) {
                        final Index index2 = indexes.get(index);
                        if (index2.getCreateSQL() != null) {
                            Object o = null;
                            for (int index3 = 0; constraints != null && index3 < constraints.size(); ++index3) {
                                final Constraint constraint = constraints.get(index3);
                                if (constraint.usesIndex(index2)) {
                                    if (index2.getIndexType().isPrimaryKey()) {
                                        if (constraint.getConstraintType() == Constraint.Type.PRIMARY_KEY) {
                                            o = constraint.getName();
                                        }
                                    }
                                    else {
                                        o = constraint.getName();
                                    }
                                }
                            }
                            final IndexColumn[] indexColumns = index2.getIndexColumns();
                            final int uniqueColumnCount = index2.getUniqueColumnCount();
                            final String name5 = index2.getClass().getName();
                            for (int j = 0; j < indexColumns.length; ++j) {
                                final IndexColumn indexColumn = indexColumns[j];
                                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, table3.getSchema().getName(), name4, ValueBoolean.get(j >= uniqueColumnCount), index2.getName(), ValueSmallint.get((short)(j + 1)), indexColumn.column.getName(), ValueInteger.get(0), ValueBoolean.get(index2.getIndexType().isPrimaryKey()), index2.getIndexType().getSQL(), ValueBoolean.get(index2.getIndexType().getBelongsToConstraint()), ValueSmallint.get((short)3), ((indexColumn.sortType & 0x1) != 0x0) ? "D" : "A", ValueInteger.get(0), "", replaceNullWithEmpty(index2.getComment()), index2.getCreateSQL(), ValueInteger.get(index2.getId()), ValueInteger.get(indexColumn.sortType), o, name5);
                            }
                        }
                    }
                }
                break;
            }
            case 3: {
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, TableType.TABLE.toString());
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, TableType.TABLE_LINK.toString());
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, TableType.SYSTEM_TABLE.toString());
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, TableType.VIEW.toString());
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, TableType.EXTERNAL_TABLE_ENGINE.toString());
                break;
            }
            case 4: {
                for (int k = 1; k < 42; ++k) {
                    final DataType dataType = DataType.getDataType(k);
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, Value.getTypeName(dataType.type), ValueInteger.get(dataType.sqlType), ValueInteger.get(MathUtils.convertLongToInt(dataType.maxPrecision)), dataType.prefix, dataType.suffix, dataType.params, ValueBoolean.FALSE, ValueSmallint.get(MathUtils.convertIntToShort(dataType.minScale)), ValueSmallint.get(MathUtils.convertIntToShort(dataType.maxScale)), DataType.isNumericType(k) ? ValueInteger.get(10) : null, ValueInteger.get(dataType.type), ValueBoolean.get(dataType.caseSensitive), ValueSmallint.get((short)1), ValueSmallint.get((short)3));
                }
                break;
            }
            case 5: {
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 6: {
                for (final Setting setting : this.database.getAllSettings()) {
                    String s2 = setting.getStringValue();
                    if (s2 == null) {
                        s2 = Integer.toString(setting.getIntValue());
                    }
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, this.identifier(setting.getName()), s2);
                }
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.BUILD_ID", "214");
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.VERSION_MAJOR", "2");
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.VERSION_MINOR", "1");
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.VERSION", Constants.FULL_VERSION);
                if (admin) {
                    for (final String str : new String[] { "java.runtime.version", "java.vm.name", "java.vendor", "os.name", "os.arch", "os.version", "sun.os.patch.level", "file.separator", "path.separator", "line.separator", "user.country", "user.language", "user.variant", "file.encoding" }) {
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "property." + str, Utils.getProperty(str, ""));
                    }
                }
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "DEFAULT_NULL_ORDERING", this.database.getDefaultNullOrdering().name());
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "EXCLUSIVE", (this.database.getExclusiveSession() == null) ? "FALSE" : "TRUE");
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "MODE", this.database.getMode().getName());
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "QUERY_TIMEOUT", Integer.toString(sessionLocal.getQueryTimeout()));
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "TIME ZONE", sessionLocal.currentTimeZone().getId());
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "TRUNCATE_LARGE_LENGTH", sessionLocal.isTruncateLargeLength() ? "TRUE" : "FALSE");
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "VARIABLE_BINARY", sessionLocal.isVariableBinary() ? "TRUE" : "FALSE");
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "OLD_INFORMATION_SCHEMA", sessionLocal.isOldInformationSchema() ? "TRUE" : "FALSE");
                final BitSet nonKeywords = sessionLocal.getNonKeywords();
                if (nonKeywords != null) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "NON_KEYWORDS", Parser.formatNonKeywords(nonKeywords));
                }
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "RETENTION_TIME", Integer.toString(this.database.getRetentionTime()));
                for (final Map.Entry<String, String> entry : this.database.getSettings().getSortedSettings()) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, entry.getKey(), entry.getValue());
                }
                final MVStore mvStore = this.database.getStore().getMvStore();
                final FileStore fileStore = mvStore.getFileStore();
                if (fileStore != null) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.FILE_WRITE", Long.toString(fileStore.getWriteCount()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.FILE_WRITE_BYTES", Long.toString(fileStore.getWriteBytes()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.FILE_READ", Long.toString(fileStore.getReadCount()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.FILE_READ_BYTES", Long.toString(fileStore.getReadBytes()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.UPDATE_FAILURE_PERCENT", String.format(Locale.ENGLISH, "%.2f%%", 100.0 * mvStore.getUpdateFailureRatio()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.FILL_RATE", Integer.toString(mvStore.getFillRate()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.CHUNKS_FILL_RATE", Integer.toString(mvStore.getChunksFillRate()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.CHUNKS_FILL_RATE_RW", Integer.toString(mvStore.getRewritableChunksFillRate()));
                    try {
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.FILE_SIZE", Long.toString(fileStore.getFile().size()));
                    }
                    catch (final IOException ex) {}
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.CHUNK_COUNT", Long.toString(mvStore.getChunkCount()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.PAGE_COUNT", Long.toString(mvStore.getPageCount()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.PAGE_COUNT_LIVE", Long.toString(mvStore.getLivePageCount()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.PAGE_SIZE", Integer.toString(mvStore.getPageSplitSize()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.CACHE_MAX_SIZE", Integer.toString(mvStore.getCacheSize()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.CACHE_SIZE", Integer.toString(mvStore.getCacheSizeUsed()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.CACHE_HIT_RATIO", Integer.toString(mvStore.getCacheHitRatio()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.TOC_CACHE_HIT_RATIO", Integer.toString(mvStore.getTocCacheHitRatio()));
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "info.LEAF_RATIO", Integer.toString(mvStore.getLeafRatio()));
                    break;
                }
                break;
            }
            case 7: {
                final String s3 = "/ru/elementcraft/commons/__libraries__/h2/res/help.csv";
                try {
                    final InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(Utils.getResource(s3)), StandardCharsets.UTF_8);
                    final Csv csv = new Csv();
                    csv.setLineCommentCharacter('#');
                    final ResultSet read = csv.read(inputStreamReader, null);
                    final int n2 = read.getMetaData().getColumnCount() - 1;
                    final String[] array2 = new String[5];
                    int n3 = 0;
                    while (read.next()) {
                        for (int n4 = 0; n4 < n2; ++n4) {
                            String s4 = read.getString(1 + n4);
                            switch (n4) {
                                case 2: {
                                    s4 = Help.stripAnnotationsFromSyntax(s4);
                                    break;
                                }
                                case 3: {
                                    s4 = Help.processHelpText(s4);
                                    break;
                                }
                            }
                            array2[n4] = s4.trim();
                        }
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(n3), array2[0], array2[1], array2[2], array2[3]);
                        ++n3;
                    }
                    break;
                }
                catch (final Exception ex2) {
                    throw DbException.convert(ex2);
                }
            }
            case 8: {
                for (final Sequence sequence2 : this.getAllSchemaObjects(3)) {
                    final TypeInfo dataType2 = sequence2.getDataType();
                    final String typeName = Value.getTypeName(dataType2.getValueType());
                    final ValueInteger value5 = ValueInteger.get(dataType2.getScale());
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, sequence2.getSchema().getName(), sequence2.getName(), typeName, ValueInteger.get(sequence2.getEffectivePrecision()), ValueInteger.get(10), value5, ValueBigint.get(sequence2.getStartValue()), ValueBigint.get(sequence2.getMinValue()), ValueBigint.get(sequence2.getMaxValue()), ValueBigint.get(sequence2.getIncrement()), sequence2.getCycle().isCycle() ? "YES" : "NO", typeName, ValueInteger.get((int)dataType2.getPrecision()), value5, ValueBigint.get(sequence2.getCurrentValue()), ValueBoolean.get(sequence2.getBelongsToTable()), replaceNullWithEmpty(sequence2.getComment()), ValueBigint.get(sequence2.getCacheSize()), ValueInteger.get(sequence2.getId()), ValueBigint.get(sequence2.getMinValue()), ValueBigint.get(sequence2.getMaxValue()), ValueBoolean.get(sequence2.getCycle().isCycle()));
                }
                break;
            }
            case 9: {
                for (final RightOwner rightOwner : this.database.getAllUsersAndRoles()) {
                    if (rightOwner instanceof User) {
                        final User user = (User)rightOwner;
                        if (!admin && sessionLocal.getUser() != user) {
                            continue;
                        }
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, this.identifier(user.getName()), String.valueOf(user.isAdmin()), replaceNullWithEmpty(user.getComment()), ValueInteger.get(user.getId()));
                    }
                }
                break;
            }
            case 10: {
                for (final RightOwner rightOwner2 : this.database.getAllUsersAndRoles()) {
                    if (rightOwner2 instanceof Role) {
                        final Role role = (Role)rightOwner2;
                        if (!admin && !sessionLocal.getUser().isRoleGranted(role)) {
                            continue;
                        }
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, this.identifier(role.getName()), replaceNullWithEmpty(role.getComment()), ValueInteger.get(role.getId()));
                    }
                }
                break;
            }
            case 11: {
                if (admin) {
                    for (final Right right : this.database.getAllRights()) {
                        final Role grantedRole = right.getGrantedRole();
                        final DbObject grantee = right.getGrantee();
                        final String s5 = (grantee.getType() == 2) ? "USER" : "ROLE";
                        if (grantedRole == null) {
                            final DbObject grantedObject = right.getGrantedObject();
                            DbObject schema = null;
                            SchemaObject schemaObject = null;
                            if (grantedObject != null) {
                                if (grantedObject instanceof Schema) {
                                    schema = grantedObject;
                                }
                                else if (grantedObject instanceof Table) {
                                    schemaObject = (Table)grantedObject;
                                    schema = schemaObject.getSchema();
                                }
                            }
                            final String s6 = (schemaObject != null) ? schemaObject.getName() : "";
                            final String s7 = (schema != null) ? schema.getName() : "";
                            if (!this.checkIndex(sessionLocal, s6, value, value2)) {
                                continue;
                            }
                            this.add(sessionLocal, (ArrayList<Row>)smallArrayList, this.identifier(grantee.getName()), s5, "", right.getRights(), s7, s6, ValueInteger.get(right.getId()));
                        }
                        else {
                            this.add(sessionLocal, (ArrayList<Row>)smallArrayList, this.identifier(grantee.getName()), s5, this.identifier(grantedRole.getName()), "", "", "", ValueInteger.get(right.getId()));
                        }
                    }
                    break;
                }
                break;
            }
            case 12: {
                final Iterator<Schema> iterator9 = this.database.getAllSchemas().iterator();
                while (iterator9.hasNext()) {
                    for (final UserDefinedFunction userDefinedFunction : iterator9.next().getAllFunctionsAndAggregates()) {
                        if (userDefinedFunction instanceof FunctionAlias) {
                            final FunctionAlias functionAlias = (FunctionAlias)userDefinedFunction;
                            FunctionAlias.JavaMethod[] javaMethods;
                            try {
                                javaMethods = functionAlias.getJavaMethods();
                            }
                            catch (final DbException ex3) {
                                continue;
                            }
                            for (final FunctionAlias.JavaMethod javaMethod : javaMethods) {
                                TypeInfo typeInfo = javaMethod.getDataType();
                                if (typeInfo == null) {
                                    typeInfo = TypeInfo.TYPE_NULL;
                                }
                                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, functionAlias.getSchema().getName(), functionAlias.getName(), functionAlias.getJavaClassName(), functionAlias.getJavaMethodName(), ValueInteger.get(DataType.convertTypeToSQLType(typeInfo)), typeInfo.getDeclaredTypeName(), ValueInteger.get(javaMethod.getParameterCount()), ValueSmallint.get((short)((typeInfo.getValueType() == 0) ? 1 : 2)), replaceNullWithEmpty(functionAlias.getComment()), ValueInteger.get(functionAlias.getId()), functionAlias.getSource());
                            }
                        }
                        else {
                            this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, this.database.getMainSchema().getName(), userDefinedFunction.getName(), userDefinedFunction.getJavaClassName(), "", ValueInteger.get(0), "NULL", ValueInteger.get(1), ValueSmallint.get((short)2), replaceNullWithEmpty(userDefinedFunction.getComment()), ValueInteger.get(userDefinedFunction.getId()), "");
                        }
                    }
                }
                break;
            }
            case 20: {
                final Iterator<Schema> iterator11 = this.database.getAllSchemas().iterator();
                while (iterator11.hasNext()) {
                    for (final UserDefinedFunction userDefinedFunction2 : iterator11.next().getAllFunctionsAndAggregates()) {
                        if (userDefinedFunction2 instanceof FunctionAlias) {
                            final FunctionAlias functionAlias2 = (FunctionAlias)userDefinedFunction2;
                            FunctionAlias.JavaMethod[] javaMethods2;
                            try {
                                javaMethods2 = functionAlias2.getJavaMethods();
                            }
                            catch (final DbException ex4) {
                                continue;
                            }
                            for (final FunctionAlias.JavaMethod javaMethod2 : javaMethods2) {
                                final TypeInfo dataType3 = javaMethod2.getDataType();
                                if (dataType3 != null && dataType3.getValueType() != 0) {
                                    final DataType dataType4 = DataType.getDataType(dataType3.getValueType());
                                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, functionAlias2.getSchema().getName(), functionAlias2.getName(), functionAlias2.getJavaClassName(), functionAlias2.getJavaMethodName(), ValueInteger.get(javaMethod2.getParameterCount()), ValueInteger.get(0), "P0", ValueInteger.get(DataType.convertTypeToSQLType(dataType3)), dataType3.getDeclaredTypeName(), ValueInteger.get(MathUtils.convertLongToInt(dataType4.defaultPrecision)), ValueSmallint.get(MathUtils.convertIntToShort(dataType4.defaultScale)), ValueSmallint.get((short)10), ValueSmallint.get((short)2), ValueSmallint.get((short)5), "", null);
                                }
                                final Class<?>[] columnClasses = javaMethod2.getColumnClasses();
                                for (int n7 = 0; n7 < columnClasses.length; ++n7) {
                                    if (!javaMethod2.hasConnectionParam() || n7 != 0) {
                                        final Class<?> clazz = columnClasses[n7];
                                        final TypeInfo classToType = ValueToObjectConverter2.classToType(clazz);
                                        final DataType dataType5 = DataType.getDataType(classToType.getValueType());
                                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, functionAlias2.getSchema().getName(), functionAlias2.getName(), functionAlias2.getJavaClassName(), functionAlias2.getJavaMethodName(), ValueInteger.get(javaMethod2.getParameterCount()), ValueInteger.get(n7 + (javaMethod2.hasConnectionParam() ? 0 : 1)), "P" + (n7 + 1), ValueInteger.get(DataType.convertTypeToSQLType(classToType)), classToType.getDeclaredTypeName(), ValueInteger.get(MathUtils.convertLongToInt(dataType5.defaultPrecision)), ValueSmallint.get(MathUtils.convertIntToShort(dataType5.defaultScale)), ValueSmallint.get((short)10), ValueSmallint.get((short)(clazz.isPrimitive() ? 0 : 1)), ValueSmallint.get((short)1), "", null);
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            }
            case 13: {
                final String name6 = this.database.getCompareMode().getName();
                for (final Schema schema2 : this.database.getAllSchemas()) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, schema2.getName(), this.identifier(schema2.getOwner().getName()), "Unicode", name6, ValueBoolean.get(schema2.getId() == 0), replaceNullWithEmpty(schema2.getComment()), ValueInteger.get(schema2.getId()));
                }
                break;
            }
            case 14: {
                for (final Right right2 : this.database.getAllRights()) {
                    final DbObject grantedObject2 = right2.getGrantedObject();
                    if (!(grantedObject2 instanceof Table)) {
                        continue;
                    }
                    final Table table4 = (Table)grantedObject2;
                    if (this.hideTable(table4, sessionLocal)) {
                        continue;
                    }
                    if (!this.checkIndex(sessionLocal, table4.getName(), value, value2)) {
                        continue;
                    }
                    this.addPrivileges(sessionLocal, (ArrayList<Row>)smallArrayList, right2.getGrantee(), shortName, table4, null, right2.getRightMask());
                }
                break;
            }
            case 15: {
                for (final Right right3 : this.database.getAllRights()) {
                    final DbObject grantedObject3 = right3.getGrantedObject();
                    if (!(grantedObject3 instanceof Table)) {
                        continue;
                    }
                    final Table table5 = (Table)grantedObject3;
                    if (this.hideTable(table5, sessionLocal)) {
                        continue;
                    }
                    if (!this.checkIndex(sessionLocal, table5.getName(), value, value2)) {
                        continue;
                    }
                    final DbObject grantee2 = right3.getGrantee();
                    final int rightMask = right3.getRightMask();
                    final Column[] columns2 = table5.getColumns();
                    for (int length5 = columns2.length, n8 = 0; n8 < length5; ++n8) {
                        this.addPrivileges(sessionLocal, (ArrayList<Row>)smallArrayList, grantee2, shortName, table5, columns2[n8].getName(), rightMask);
                    }
                }
                break;
            }
            case 16: {
                for (final Locale locale : CompareMode.getCollationLocales(false)) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, CompareMode.getName(locale), locale.toString());
                }
                break;
            }
            case 17: {
                for (final Table table6 : this.getAllTables(sessionLocal)) {
                    if (table6.getTableType() != TableType.VIEW) {
                        continue;
                    }
                    final String name7 = table6.getName();
                    if (!this.checkIndex(sessionLocal, name7, value, value2)) {
                        continue;
                    }
                    final TableView tableView = (TableView)table6;
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, table6.getSchema().getName(), name7, table6.getCreateSQL(), "NONE", "NO", tableView.isInvalid() ? "INVALID" : "VALID", replaceNullWithEmpty(tableView.getComment()), ValueInteger.get(tableView.getId()));
                }
                break;
            }
            case 18: {
                final ArrayList<InDoubtTransaction> inDoubtTransactions = this.database.getInDoubtTransactions();
                if (inDoubtTransactions != null && admin) {
                    for (final InDoubtTransaction inDoubtTransaction : inDoubtTransactions) {
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, inDoubtTransaction.getTransactionName(), inDoubtTransaction.getStateDescription());
                    }
                    break;
                }
                break;
            }
            case 19: {
                for (final Constraint constraint2 : this.getAllSchemaObjects(5)) {
                    if (constraint2.getConstraintType() != Constraint.Type.REFERENTIAL) {
                        continue;
                    }
                    final ConstraintReferential constraintReferential = (ConstraintReferential)constraint2;
                    final IndexColumn[] columns3 = constraintReferential.getColumns();
                    final IndexColumn[] refColumns = constraintReferential.getRefColumns();
                    final Table table7 = constraintReferential.getTable();
                    final Table refTable = constraintReferential.getRefTable();
                    if (!this.checkIndex(sessionLocal, refTable.getName(), value, value2)) {
                        continue;
                    }
                    final ValueSmallint value6 = ValueSmallint.get(getRefAction(constraintReferential.getUpdateAction()));
                    final ValueSmallint value7 = ValueSmallint.get(getRefAction(constraintReferential.getDeleteAction()));
                    for (int n10 = 0; n10 < columns3.length; ++n10) {
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, refTable.getSchema().getName(), refTable.getName(), refColumns[n10].column.getName(), shortName, table7.getSchema().getName(), table7.getName(), columns3[n10].column.getName(), ValueSmallint.get((short)(n10 + 1)), value6, value7, constraintReferential.getName(), constraintReferential.getReferencedConstraint().getName(), ValueSmallint.get((short)7));
                    }
                }
                break;
            }
            case 21: {
                for (final Constraint constraint3 : this.getAllSchemaObjects(5)) {
                    final Constraint.Type constraintType = constraint3.getConstraintType();
                    Object sql = null;
                    IndexColumn[] array5 = null;
                    final Table table8 = constraint3.getTable();
                    if (this.hideTable(table8, sessionLocal)) {
                        continue;
                    }
                    final Index index4 = constraint3.getIndex();
                    Object name8 = null;
                    if (index4 != null) {
                        name8 = index4.getName();
                    }
                    final String name9 = table8.getName();
                    if (!this.checkIndex(sessionLocal, name9, value, value2)) {
                        continue;
                    }
                    if (constraintType == Constraint.Type.CHECK) {
                        sql = ((ConstraintCheck)constraint3).getExpression().getSQL(0);
                    }
                    else if (constraintType == Constraint.Type.UNIQUE || constraintType == Constraint.Type.PRIMARY_KEY) {
                        array5 = ((ConstraintUnique)constraint3).getColumns();
                    }
                    else if (constraintType == Constraint.Type.REFERENTIAL) {
                        array5 = ((ConstraintReferential)constraint3).getColumns();
                    }
                    Object string3 = null;
                    if (array5 != null) {
                        final StringBuilder sb = new StringBuilder();
                        for (int n11 = 0; n11 < array5.length; ++n11) {
                            if (n11 > 0) {
                                sb.append(',');
                            }
                            sb.append(array5[n11].column.getName());
                        }
                        string3 = sb.toString();
                    }
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, constraint3.getSchema().getName(), constraint3.getName(), (constraintType == Constraint.Type.PRIMARY_KEY) ? constraintType.getSqlName() : constraintType.name(), shortName, table8.getSchema().getName(), name9, name8, sql, string3, replaceNullWithEmpty(constraint3.getComment()), constraint3.getCreateSQL(), ValueInteger.get(constraint3.getId()));
                }
                break;
            }
            case 22: {
                for (final Constant constant : this.getAllSchemaObjects(11)) {
                    final ValueExpression value8 = constant.getValue();
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, constant.getSchema().getName(), constant.getName(), ValueInteger.get(DataType.convertTypeToSQLType(value8.getType())), replaceNullWithEmpty(constant.getComment()), value8.getSQL(0), ValueInteger.get(constant.getId()));
                }
                break;
            }
            case 23: {
                for (final Domain domain2 : this.getAllSchemaObjects(12)) {
                    final Domain domain3 = domain2.getDomain();
                    final TypeInfo dataType6 = domain2.getDataType();
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, domain2.getSchema().getName(), domain2.getName(), domain2.getDefaultSQL(), domain2.getOnUpdateSQL(), ValueInteger.get(DataType.convertTypeToSQLType(dataType6)), ValueInteger.get(MathUtils.convertLongToInt(dataType6.getPrecision())), ValueInteger.get(dataType6.getScale()), dataType6.getDeclaredTypeName(), (domain3 != null) ? shortName : null, (domain3 != null) ? domain3.getSchema().getName() : null, (domain3 != null) ? domain3.getName() : null, ValueInteger.get(50), replaceNullWithEmpty(domain2.getComment()), domain2.getCreateSQL(), ValueInteger.get(domain2.getId()), domain2.getDefaultSQL(), "YES", null);
                }
                break;
            }
            case 24: {
                for (final TriggerObject triggerObject : this.getAllSchemaObjects(4)) {
                    final Table table9 = triggerObject.getTable();
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, triggerObject.getSchema().getName(), triggerObject.getName(), triggerObject.getTypeNameList(new StringBuilder()).toString(), shortName, table9.getSchema().getName(), table9.getName(), ValueBoolean.get(triggerObject.isBefore()), triggerObject.getTriggerClassName(), ValueInteger.get(triggerObject.getQueueSize()), ValueBoolean.get(triggerObject.isNoWait()), replaceNullWithEmpty(triggerObject.getComment()), triggerObject.getCreateSQL(), ValueInteger.get(triggerObject.getId()));
                }
                break;
            }
            case 25: {
                for (final SessionLocal sessionLocal2 : this.database.getSessions(false)) {
                    if (admin || sessionLocal2 == sessionLocal) {
                        final NetworkConnectionInfo networkConnectionInfo = sessionLocal2.getNetworkConnectionInfo();
                        final Command currentCommand = sessionLocal2.getCurrentCommand();
                        final int blockingSessionId = sessionLocal2.getBlockingSessionId();
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(sessionLocal2.getId()), sessionLocal2.getUser().getName(), (networkConnectionInfo == null) ? null : networkConnectionInfo.getServer(), (networkConnectionInfo == null) ? null : networkConnectionInfo.getClient(), (networkConnectionInfo == null) ? null : networkConnectionInfo.getClientInfo(), sessionLocal2.getSessionStart(), sessionLocal.getIsolationLevel().getSQL(), (currentCommand == null) ? null : currentCommand.toString(), (currentCommand == null) ? null : sessionLocal2.getCommandStartOrEnd(), ValueBoolean.get(sessionLocal2.hasPendingTransaction()), String.valueOf(sessionLocal2.getState()), (blockingSessionId == 0) ? null : ValueInteger.get(blockingSessionId), (sessionLocal2.getState() == SessionLocal.State.SLEEP) ? sessionLocal2.getCommandStartOrEnd() : null);
                    }
                }
                break;
            }
            case 26: {
                for (final SessionLocal sessionLocal3 : this.database.getSessions(false)) {
                    if (admin || sessionLocal3 == sessionLocal) {
                        for (final Table table10 : sessionLocal3.getLocks()) {
                            this.add(sessionLocal, (ArrayList<Row>)smallArrayList, table10.getSchema().getName(), table10.getName(), ValueInteger.get(sessionLocal3.getId()), table10.isLockedExclusivelyBy(sessionLocal3) ? "WRITE" : "READ");
                        }
                    }
                }
                break;
            }
            case 27: {
                for (final String s8 : sessionLocal.getVariableNames()) {
                    final Value variable = sessionLocal.getVariable(s8);
                    final StringBuilder append = new StringBuilder().append("SET @").append(s8).append(' ');
                    variable.getSQL(append, 0);
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "@" + s8, append.toString());
                }
                for (final Table table11 : sessionLocal.getLocalTempTables()) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "TABLE " + table11.getName(), table11.getCreateSQL());
                }
                final String[] schemaSearchPath = sessionLocal.getSchemaSearchPath();
                if (schemaSearchPath != null && schemaSearchPath.length > 0) {
                    final StringBuilder sb2 = new StringBuilder("SET SCHEMA_SEARCH_PATH ");
                    for (int n15 = 0; n15 < schemaSearchPath.length; ++n15) {
                        if (n15 > 0) {
                            sb2.append(", ");
                        }
                        StringUtils.quoteIdentifier(sb2, schemaSearchPath[n15]);
                    }
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "SCHEMA_SEARCH_PATH", sb2.toString());
                }
                final String currentSchemaName = sessionLocal.getCurrentSchemaName();
                if (currentSchemaName != null) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "SCHEMA", StringUtils.quoteIdentifier(new StringBuilder("SET SCHEMA "), currentSchemaName).toString());
                }
                final TimeZoneProvider currentTimeZone = sessionLocal.currentTimeZone();
                if (!currentTimeZone.equals(DateTimeUtils.getTimeZone())) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, "TIME ZONE", StringUtils.quoteStringSQL(new StringBuilder("SET TIME ZONE "), currentTimeZone.getId()).toString());
                    break;
                }
                break;
            }
            case 28: {
                final QueryStatisticsData queryStatisticsData = this.database.getQueryStatisticsData();
                if (queryStatisticsData != null) {
                    for (final QueryStatisticsData.QueryEntry queryEntry : queryStatisticsData.getQueries()) {
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, queryEntry.sqlStatement, ValueInteger.get(queryEntry.count), ValueDouble.get(queryEntry.executionTimeMinNanos / 1000000.0), ValueDouble.get(queryEntry.executionTimeMaxNanos / 1000000.0), ValueDouble.get(queryEntry.executionTimeCumulativeNanos / 1000000.0), ValueDouble.get(queryEntry.executionTimeMeanNanos / 1000000.0), ValueDouble.get(queryEntry.getExecutionTimeStandardDeviation() / 1000000.0), ValueBigint.get(queryEntry.rowCountMin), ValueBigint.get(queryEntry.rowCountMax), ValueBigint.get(queryEntry.rowCountCumulative), ValueDouble.get(queryEntry.rowCountMean), ValueDouble.get(queryEntry.getRowCountStandardDeviation()));
                    }
                    break;
                }
                break;
            }
            case 29: {
                for (final TableSynonym tableSynonym : this.database.getAllSynonyms()) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, tableSynonym.getSchema().getName(), tableSynonym.getName(), tableSynonym.getSynonymForName(), tableSynonym.getSynonymForSchema().getName(), "SYNONYM", "VALID", replaceNullWithEmpty(tableSynonym.getComment()), ValueInteger.get(tableSynonym.getId()));
                }
                break;
            }
            case 30: {
                for (final Constraint constraint4 : this.getAllSchemaObjects(5)) {
                    final Constraint.Type constraintType2 = constraint4.getConstraintType();
                    if (constraintType2 == Constraint.Type.DOMAIN) {
                        continue;
                    }
                    final Table table12 = constraint4.getTable();
                    if (this.hideTable(table12, sessionLocal)) {
                        continue;
                    }
                    final String name10 = table12.getName();
                    if (!this.checkIndex(sessionLocal, name10, value, value2)) {
                        continue;
                    }
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, constraint4.getSchema().getName(), constraint4.getName(), constraintType2.getSqlName(), shortName, table12.getSchema().getName(), name10, "NO", "NO", replaceNullWithEmpty(constraint4.getComment()), constraint4.getCreateSQL(), ValueInteger.get(constraint4.getId()));
                }
                break;
            }
            case 31: {
                for (final SchemaObject schemaObject2 : this.getAllSchemaObjects(5)) {
                    if (((Constraint)schemaObject2).getConstraintType() != Constraint.Type.DOMAIN) {
                        continue;
                    }
                    final ConstraintDomain constraintDomain = (ConstraintDomain)schemaObject2;
                    final Domain domain4 = constraintDomain.getDomain();
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, constraintDomain.getSchema().getName(), constraintDomain.getName(), shortName, domain4.getSchema().getName(), domain4.getName(), "NO", "NO", replaceNullWithEmpty(constraintDomain.getComment()), constraintDomain.getCreateSQL(), ValueInteger.get(constraintDomain.getId()));
                }
                break;
            }
            case 32: {
                for (final Constraint constraint5 : this.getAllSchemaObjects(5)) {
                    final Constraint.Type constraintType3 = constraint5.getConstraintType();
                    IndexColumn[] array6 = null;
                    if (constraintType3 == Constraint.Type.UNIQUE || constraintType3 == Constraint.Type.PRIMARY_KEY) {
                        array6 = ((ConstraintUnique)constraint5).getColumns();
                    }
                    else if (constraintType3 == Constraint.Type.REFERENTIAL) {
                        array6 = ((ConstraintReferential)constraint5).getColumns();
                    }
                    if (array6 == null) {
                        continue;
                    }
                    final Table table13 = constraint5.getTable();
                    if (this.hideTable(table13, sessionLocal)) {
                        continue;
                    }
                    final String name11 = table13.getName();
                    if (!this.checkIndex(sessionLocal, name11, value, value2)) {
                        continue;
                    }
                    ConstraintUnique referencedConstraint;
                    if (constraintType3 == Constraint.Type.REFERENTIAL) {
                        referencedConstraint = ((ConstraintReferential)constraint5).getReferencedConstraint();
                    }
                    else {
                        referencedConstraint = null;
                    }
                    final Index index5 = constraint5.getIndex();
                    for (int n16 = 0; n16 < array6.length; ++n16) {
                        final IndexColumn indexColumn2 = array6[n16];
                        final ValueInteger value9 = ValueInteger.get(n16 + 1);
                        Object value10 = null;
                        if (referencedConstraint != null) {
                            final Column column2 = ((ConstraintReferential)constraint5).getRefColumns()[n16].column;
                            final IndexColumn[] columns4 = referencedConstraint.getColumns();
                            for (int n17 = 0; n17 < columns4.length; ++n17) {
                                if (columns4[n17].column.equals(column2)) {
                                    value10 = ValueInteger.get(n17 + 1);
                                    break;
                                }
                            }
                        }
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, constraint5.getSchema().getName(), constraint5.getName(), shortName, table13.getSchema().getName(), name11, indexColumn2.columnName, value9, value10, (index5 != null) ? shortName : null, (index5 != null) ? index5.getSchema().getName() : null, (index5 != null) ? index5.getName() : null);
                    }
                }
                break;
            }
            case 33: {
                for (final SchemaObject schemaObject3 : this.getAllSchemaObjects(5)) {
                    if (((Constraint)schemaObject3).getConstraintType() != Constraint.Type.REFERENTIAL) {
                        continue;
                    }
                    final ConstraintReferential constraintReferential2 = (ConstraintReferential)schemaObject3;
                    if (this.hideTable(constraintReferential2.getTable(), sessionLocal)) {
                        continue;
                    }
                    final ConstraintUnique referencedConstraint2 = constraintReferential2.getReferencedConstraint();
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, constraintReferential2.getSchema().getName(), constraintReferential2.getName(), shortName, referencedConstraint2.getSchema().getName(), referencedConstraint2.getName(), "NONE", constraintReferential2.getUpdateAction().getSqlName(), constraintReferential2.getDeleteAction().getSqlName());
                }
                break;
            }
            case 34: {
                for (final SchemaObject schemaObject4 : this.getAllSchemaObjects(5)) {
                    final Constraint constraint6 = (Constraint)schemaObject4;
                    final Constraint.Type constraintType4 = constraint6.getConstraintType();
                    if (constraintType4 == Constraint.Type.CHECK) {
                        if (this.hideTable(((ConstraintCheck)schemaObject4).getTable(), sessionLocal)) {
                            continue;
                        }
                    }
                    else if (constraintType4 != Constraint.Type.DOMAIN) {
                        continue;
                    }
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, schemaObject4.getSchema().getName(), schemaObject4.getName(), constraint6.getExpression().getSQL(0, 2));
                }
                break;
            }
            case 35: {
                for (final Constraint constraint7 : this.getAllSchemaObjects(5)) {
                    switch (constraint7.getConstraintType()) {
                        case CHECK:
                        case DOMAIN: {
                            final HashSet<Column> set = new HashSet<Column>();
                            constraint7.getExpression().isEverything(ExpressionVisitor.getColumnsVisitor(set, null));
                            for (final Column column3 : set) {
                                final Table table14 = column3.getTable();
                                if (this.checkIndex(sessionLocal, table14.getName(), value, value2) && !this.hideTable(table14, sessionLocal)) {
                                    this.addConstraintColumnUsage(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, constraint7, column3);
                                }
                            }
                            continue;
                        }
                        case REFERENTIAL: {
                            final Table refTable2 = constraint7.getRefTable();
                            if (this.checkIndex(sessionLocal, refTable2.getName(), value, value2) && !this.hideTable(refTable2, sessionLocal)) {
                                final Iterator<Column> iterator34 = constraint7.getReferencedColumns(refTable2).iterator();
                                while (iterator34.hasNext()) {
                                    this.addConstraintColumnUsage(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, constraint7, iterator34.next());
                                }
                            }
                        }
                        case PRIMARY_KEY:
                        case UNIQUE: {
                            final Table table15 = constraint7.getTable();
                            if (this.checkIndex(sessionLocal, table15.getName(), value, value2) && !this.hideTable(table15, sessionLocal)) {
                                final Iterator<Column> iterator35 = constraint7.getReferencedColumns(table15).iterator();
                                while (iterator35.hasNext()) {
                                    this.addConstraintColumnUsage(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, constraint7, iterator35.next());
                                }
                                continue;
                            }
                            continue;
                        }
                    }
                }
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.type);
            }
        }
        return (ArrayList<Row>)smallArrayList;
    }
    
    private static short getRefAction(final ConstraintActionType obj) {
        switch (obj) {
            case CASCADE: {
                return 0;
            }
            case RESTRICT: {
                return 1;
            }
            case SET_DEFAULT: {
                return 4;
            }
            case SET_NULL: {
                return 2;
            }
            default: {
                throw DbException.getInternalError("action=" + obj);
            }
        }
    }
    
    private void addConstraintColumnUsage(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final Constraint constraint, final Column column) {
        final Table table = column.getTable();
        this.add(sessionLocal, list, s, table.getSchema().getName(), table.getName(), column.getName(), s, constraint.getSchema().getName(), constraint.getName());
    }
    
    private void addPrivileges(final SessionLocal sessionLocal, final ArrayList<Row> list, final DbObject dbObject, final String s, final Table table, final String s2, final int n) {
        if ((n & 0x1) != 0x0) {
            this.addPrivilege(sessionLocal, list, dbObject, s, table, s2, "SELECT");
        }
        if ((n & 0x4) != 0x0) {
            this.addPrivilege(sessionLocal, list, dbObject, s, table, s2, "INSERT");
        }
        if ((n & 0x8) != 0x0) {
            this.addPrivilege(sessionLocal, list, dbObject, s, table, s2, "UPDATE");
        }
        if ((n & 0x2) != 0x0) {
            this.addPrivilege(sessionLocal, list, dbObject, s, table, s2, "DELETE");
        }
    }
    
    private void addPrivilege(final SessionLocal sessionLocal, final ArrayList<Row> list, final DbObject dbObject, final String s, final Table table, final String s2, final String s3) {
        String s4 = "NO";
        if (dbObject.getType() == 2 && ((User)dbObject).isAdmin()) {
            s4 = "YES";
        }
        if (s2 == null) {
            this.add(sessionLocal, list, null, this.identifier(dbObject.getName()), s, table.getSchema().getName(), table.getName(), s3, s4);
        }
        else {
            this.add(sessionLocal, list, null, this.identifier(dbObject.getName()), s, table.getSchema().getName(), table.getName(), s2, s3, s4);
        }
    }
    
    private ArrayList<SchemaObject> getAllSchemaObjects(final int n) {
        final ArrayList list = new ArrayList();
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            iterator.next().getAll(n, list);
        }
        return list;
    }
    
    private ArrayList<Table> getAllTables(final SessionLocal sessionLocal) {
        final ArrayList list = new ArrayList();
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            list.addAll(iterator.next().getAllTablesAndViews(sessionLocal));
        }
        list.addAll(sessionLocal.getLocalTempTables());
        return list;
    }
    
    private ArrayList<Table> getTablesByName(final SessionLocal sessionLocal, final String s) {
        final ArrayList list = new ArrayList(1);
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            final Table tableOrViewByName = iterator.next().getTableOrViewByName(sessionLocal, s);
            if (tableOrViewByName != null) {
                list.add(tableOrViewByName);
            }
        }
        final Table localTempTable = sessionLocal.findLocalTempTable(s);
        if (localTempTable != null) {
            list.add(localTempTable);
        }
        return list;
    }
    
    @Override
    public long getMaxDataModificationId() {
        switch (this.type) {
            case 6:
            case 8:
            case 18:
            case 25:
            case 26:
            case 27: {
                return Long.MAX_VALUE;
            }
            default: {
                return this.database.getModificationDataId();
            }
        }
    }
}
