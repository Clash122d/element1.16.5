// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.util.geometry.EWKTUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoGeometry;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.mvstore.FileStore;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import java.util.BitSet;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.engine.Constants;
import ru.elementcraft.commons.__libraries__.h2.engine.Setting;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.command.Command;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.engine.Role;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.engine.QueryStatisticsData;
import ru.elementcraft.commons.__libraries__.h2.store.InDoubtTransaction;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoEnum;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.schema.TriggerObject;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintReferential;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintUnique;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoRow;
import ru.elementcraft.commons.__libraries__.h2.schema.Constant;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter2;
import ru.elementcraft.commons.__libraries__.h2.schema.FunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.schema.UserDefinedFunction;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintDomain;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.engine.Right;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintCheck;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.index.MetaIndex;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;

public final class InformationSchemaTable extends MetaTable
{
    private static final String CHARACTER_SET_NAME = "Unicode";
    private static final int INFORMATION_SCHEMA_CATALOG_NAME = 0;
    private static final int CHECK_CONSTRAINTS = 1;
    private static final int COLLATIONS = 2;
    private static final int COLUMNS = 3;
    private static final int COLUMN_PRIVILEGES = 4;
    private static final int CONSTRAINT_COLUMN_USAGE = 5;
    private static final int DOMAINS = 6;
    private static final int DOMAIN_CONSTRAINTS = 7;
    private static final int ELEMENT_TYPES = 8;
    private static final int FIELDS = 9;
    private static final int KEY_COLUMN_USAGE = 10;
    private static final int PARAMETERS = 11;
    private static final int REFERENTIAL_CONSTRAINTS = 12;
    private static final int ROUTINES = 13;
    private static final int SCHEMATA = 14;
    private static final int SEQUENCES = 15;
    private static final int TABLES = 16;
    private static final int TABLE_CONSTRAINTS = 17;
    private static final int TABLE_PRIVILEGES = 18;
    private static final int TRIGGERS = 19;
    private static final int VIEWS = 20;
    private static final int CONSTANTS = 21;
    private static final int ENUM_VALUES = 22;
    private static final int INDEXES = 23;
    private static final int INDEX_COLUMNS = 24;
    private static final int IN_DOUBT = 25;
    private static final int LOCKS = 26;
    private static final int QUERY_STATISTICS = 27;
    private static final int RIGHTS = 28;
    private static final int ROLES = 29;
    private static final int SESSIONS = 30;
    private static final int SESSION_STATE = 31;
    private static final int SETTINGS = 32;
    private static final int SYNONYMS = 33;
    private static final int USERS = 34;
    public static final int META_TABLE_TYPE_COUNT = 35;
    private final boolean isView;
    
    public InformationSchemaTable(final Schema schema, final int n, final int i) {
        super(schema, n, i);
        String s = null;
        boolean isView = true;
        Column[] columns = null;
        switch (i) {
            case 0: {
                this.setMetaTableName("INFORMATION_SCHEMA_CATALOG_NAME");
                isView = false;
                columns = new Column[] { this.column("CATALOG_NAME") };
                break;
            }
            case 1: {
                this.setMetaTableName("CHECK_CONSTRAINTS");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("CHECK_CLAUSE") };
                s = "CONSTRAINT_NAME";
                break;
            }
            case 2: {
                this.setMetaTableName("COLLATIONS");
                columns = new Column[] { this.column("COLLATION_CATALOG"), this.column("COLLATION_SCHEMA"), this.column("COLLATION_NAME"), this.column("PAD_ATTRIBUTE"), this.column("LANGUAGE_TAG") };
                break;
            }
            case 3: {
                this.setMetaTableName("COLUMNS");
                columns = new Column[] { this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("COLUMN_NAME"), this.column("ORDINAL_POSITION", TypeInfo.TYPE_INTEGER), this.column("COLUMN_DEFAULT"), this.column("IS_NULLABLE"), this.column("DATA_TYPE"), this.column("CHARACTER_MAXIMUM_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_OCTET_LENGTH", TypeInfo.TYPE_BIGINT), this.column("NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION_RADIX", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("DATETIME_PRECISION", TypeInfo.TYPE_INTEGER), this.column("INTERVAL_TYPE"), this.column("INTERVAL_PRECISION", TypeInfo.TYPE_INTEGER), this.column("CHARACTER_SET_CATALOG"), this.column("CHARACTER_SET_SCHEMA"), this.column("CHARACTER_SET_NAME"), this.column("COLLATION_CATALOG"), this.column("COLLATION_SCHEMA"), this.column("COLLATION_NAME"), this.column("DOMAIN_CATALOG"), this.column("DOMAIN_SCHEMA"), this.column("DOMAIN_NAME"), this.column("MAXIMUM_CARDINALITY", TypeInfo.TYPE_INTEGER), this.column("DTD_IDENTIFIER"), this.column("IS_IDENTITY"), this.column("IDENTITY_GENERATION"), this.column("IDENTITY_START", TypeInfo.TYPE_BIGINT), this.column("IDENTITY_INCREMENT", TypeInfo.TYPE_BIGINT), this.column("IDENTITY_MAXIMUM", TypeInfo.TYPE_BIGINT), this.column("IDENTITY_MINIMUM", TypeInfo.TYPE_BIGINT), this.column("IDENTITY_CYCLE"), this.column("IS_GENERATED"), this.column("GENERATION_EXPRESSION"), this.column("DECLARED_DATA_TYPE"), this.column("DECLARED_NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("DECLARED_NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("GEOMETRY_TYPE"), this.column("GEOMETRY_SRID", TypeInfo.TYPE_INTEGER), this.column("IDENTITY_BASE", TypeInfo.TYPE_BIGINT), this.column("IDENTITY_CACHE", TypeInfo.TYPE_BIGINT), this.column("COLUMN_ON_UPDATE"), this.column("IS_VISIBLE", TypeInfo.TYPE_BOOLEAN), this.column("DEFAULT_ON_NULL", TypeInfo.TYPE_BOOLEAN), this.column("SELECTIVITY", TypeInfo.TYPE_INTEGER), this.column("REMARKS") };
                s = "TABLE_NAME";
                break;
            }
            case 4: {
                this.setMetaTableName("COLUMN_PRIVILEGES");
                columns = new Column[] { this.column("GRANTOR"), this.column("GRANTEE"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("COLUMN_NAME"), this.column("PRIVILEGE_TYPE"), this.column("IS_GRANTABLE") };
                s = "TABLE_NAME";
                break;
            }
            case 5: {
                this.setMetaTableName("CONSTRAINT_COLUMN_USAGE");
                columns = new Column[] { this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("COLUMN_NAME"), this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME") };
                s = "TABLE_NAME";
                break;
            }
            case 6: {
                this.setMetaTableName("DOMAINS");
                columns = new Column[] { this.column("DOMAIN_CATALOG"), this.column("DOMAIN_SCHEMA"), this.column("DOMAIN_NAME"), this.column("DATA_TYPE"), this.column("CHARACTER_MAXIMUM_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_OCTET_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_SET_CATALOG"), this.column("CHARACTER_SET_SCHEMA"), this.column("CHARACTER_SET_NAME"), this.column("COLLATION_CATALOG"), this.column("COLLATION_SCHEMA"), this.column("COLLATION_NAME"), this.column("NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION_RADIX", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("DATETIME_PRECISION", TypeInfo.TYPE_INTEGER), this.column("INTERVAL_TYPE"), this.column("INTERVAL_PRECISION", TypeInfo.TYPE_INTEGER), this.column("DOMAIN_DEFAULT"), this.column("MAXIMUM_CARDINALITY", TypeInfo.TYPE_INTEGER), this.column("DTD_IDENTIFIER"), this.column("DECLARED_DATA_TYPE"), this.column("DECLARED_NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("DECLARED_NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("GEOMETRY_TYPE"), this.column("GEOMETRY_SRID", TypeInfo.TYPE_INTEGER), this.column("DOMAIN_ON_UPDATE"), this.column("PARENT_DOMAIN_CATALOG"), this.column("PARENT_DOMAIN_SCHEMA"), this.column("PARENT_DOMAIN_NAME"), this.column("REMARKS") };
                s = "DOMAIN_NAME";
                break;
            }
            case 7: {
                this.setMetaTableName("DOMAIN_CONSTRAINTS");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("DOMAIN_CATALOG"), this.column("DOMAIN_SCHEMA"), this.column("DOMAIN_NAME"), this.column("IS_DEFERRABLE"), this.column("INITIALLY_DEFERRED"), this.column("REMARKS") };
                s = "DOMAIN_NAME";
                break;
            }
            case 8: {
                this.setMetaTableName("ELEMENT_TYPES");
                columns = new Column[] { this.column("OBJECT_CATALOG"), this.column("OBJECT_SCHEMA"), this.column("OBJECT_NAME"), this.column("OBJECT_TYPE"), this.column("COLLECTION_TYPE_IDENTIFIER"), this.column("DATA_TYPE"), this.column("CHARACTER_MAXIMUM_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_OCTET_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_SET_CATALOG"), this.column("CHARACTER_SET_SCHEMA"), this.column("CHARACTER_SET_NAME"), this.column("COLLATION_CATALOG"), this.column("COLLATION_SCHEMA"), this.column("COLLATION_NAME"), this.column("NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION_RADIX", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("DATETIME_PRECISION", TypeInfo.TYPE_INTEGER), this.column("INTERVAL_TYPE"), this.column("INTERVAL_PRECISION", TypeInfo.TYPE_INTEGER), this.column("MAXIMUM_CARDINALITY", TypeInfo.TYPE_INTEGER), this.column("DTD_IDENTIFIER"), this.column("DECLARED_DATA_TYPE"), this.column("DECLARED_NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("DECLARED_NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("GEOMETRY_TYPE"), this.column("GEOMETRY_SRID", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 9: {
                this.setMetaTableName("FIELDS");
                columns = new Column[] { this.column("OBJECT_CATALOG"), this.column("OBJECT_SCHEMA"), this.column("OBJECT_NAME"), this.column("OBJECT_TYPE"), this.column("ROW_IDENTIFIER"), this.column("FIELD_NAME"), this.column("ORDINAL_POSITION", TypeInfo.TYPE_INTEGER), this.column("DATA_TYPE"), this.column("CHARACTER_MAXIMUM_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_OCTET_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_SET_CATALOG"), this.column("CHARACTER_SET_SCHEMA"), this.column("CHARACTER_SET_NAME"), this.column("COLLATION_CATALOG"), this.column("COLLATION_SCHEMA"), this.column("COLLATION_NAME"), this.column("NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION_RADIX", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("DATETIME_PRECISION", TypeInfo.TYPE_INTEGER), this.column("INTERVAL_TYPE"), this.column("INTERVAL_PRECISION", TypeInfo.TYPE_INTEGER), this.column("MAXIMUM_CARDINALITY", TypeInfo.TYPE_INTEGER), this.column("DTD_IDENTIFIER"), this.column("DECLARED_DATA_TYPE"), this.column("DECLARED_NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("DECLARED_NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("GEOMETRY_TYPE"), this.column("GEOMETRY_SRID", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 10: {
                this.setMetaTableName("KEY_COLUMN_USAGE");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("COLUMN_NAME"), this.column("ORDINAL_POSITION", TypeInfo.TYPE_INTEGER), this.column("POSITION_IN_UNIQUE_CONSTRAINT", TypeInfo.TYPE_INTEGER) };
                s = "TABLE_NAME";
                break;
            }
            case 11: {
                this.setMetaTableName("PARAMETERS");
                columns = new Column[] { this.column("SPECIFIC_CATALOG"), this.column("SPECIFIC_SCHEMA"), this.column("SPECIFIC_NAME"), this.column("ORDINAL_POSITION", TypeInfo.TYPE_INTEGER), this.column("PARAMETER_MODE"), this.column("IS_RESULT"), this.column("AS_LOCATOR"), this.column("PARAMETER_NAME"), this.column("DATA_TYPE"), this.column("CHARACTER_MAXIMUM_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_OCTET_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_SET_CATALOG"), this.column("CHARACTER_SET_SCHEMA"), this.column("CHARACTER_SET_NAME"), this.column("COLLATION_CATALOG"), this.column("COLLATION_SCHEMA"), this.column("COLLATION_NAME"), this.column("NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION_RADIX", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("DATETIME_PRECISION", TypeInfo.TYPE_INTEGER), this.column("INTERVAL_TYPE"), this.column("INTERVAL_PRECISION", TypeInfo.TYPE_INTEGER), this.column("MAXIMUM_CARDINALITY", TypeInfo.TYPE_INTEGER), this.column("DTD_IDENTIFIER"), this.column("DECLARED_DATA_TYPE"), this.column("DECLARED_NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("DECLARED_NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("PARAMETER_DEFAULT"), this.column("GEOMETRY_TYPE"), this.column("GEOMETRY_SRID", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 12: {
                this.setMetaTableName("REFERENTIAL_CONSTRAINTS");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("UNIQUE_CONSTRAINT_CATALOG"), this.column("UNIQUE_CONSTRAINT_SCHEMA"), this.column("UNIQUE_CONSTRAINT_NAME"), this.column("MATCH_OPTION"), this.column("UPDATE_RULE"), this.column("DELETE_RULE") };
                s = "CONSTRAINT_NAME";
                break;
            }
            case 13: {
                this.setMetaTableName("ROUTINES");
                columns = new Column[] { this.column("SPECIFIC_CATALOG"), this.column("SPECIFIC_SCHEMA"), this.column("SPECIFIC_NAME"), this.column("ROUTINE_CATALOG"), this.column("ROUTINE_SCHEMA"), this.column("ROUTINE_NAME"), this.column("ROUTINE_TYPE"), this.column("DATA_TYPE"), this.column("CHARACTER_MAXIMUM_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_OCTET_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_SET_CATALOG"), this.column("CHARACTER_SET_SCHEMA"), this.column("CHARACTER_SET_NAME"), this.column("COLLATION_CATALOG"), this.column("COLLATION_SCHEMA"), this.column("COLLATION_NAME"), this.column("NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION_RADIX", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("DATETIME_PRECISION", TypeInfo.TYPE_INTEGER), this.column("INTERVAL_TYPE"), this.column("INTERVAL_PRECISION", TypeInfo.TYPE_INTEGER), this.column("MAXIMUM_CARDINALITY", TypeInfo.TYPE_INTEGER), this.column("DTD_IDENTIFIER"), this.column("ROUTINE_BODY"), this.column("ROUTINE_DEFINITION"), this.column("EXTERNAL_NAME"), this.column("EXTERNAL_LANGUAGE"), this.column("PARAMETER_STYLE"), this.column("IS_DETERMINISTIC"), this.column("DECLARED_DATA_TYPE"), this.column("DECLARED_NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("DECLARED_NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("GEOMETRY_TYPE"), this.column("GEOMETRY_SRID", TypeInfo.TYPE_INTEGER), this.column("REMARKS") };
                break;
            }
            case 14: {
                this.setMetaTableName("SCHEMATA");
                columns = new Column[] { this.column("CATALOG_NAME"), this.column("SCHEMA_NAME"), this.column("SCHEMA_OWNER"), this.column("DEFAULT_CHARACTER_SET_CATALOG"), this.column("DEFAULT_CHARACTER_SET_SCHEMA"), this.column("DEFAULT_CHARACTER_SET_NAME"), this.column("SQL_PATH"), this.column("DEFAULT_COLLATION_NAME"), this.column("REMARKS") };
                break;
            }
            case 15: {
                this.setMetaTableName("SEQUENCES");
                columns = new Column[] { this.column("SEQUENCE_CATALOG"), this.column("SEQUENCE_SCHEMA"), this.column("SEQUENCE_NAME"), this.column("DATA_TYPE"), this.column("NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION_RADIX", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("START_VALUE", TypeInfo.TYPE_BIGINT), this.column("MINIMUM_VALUE", TypeInfo.TYPE_BIGINT), this.column("MAXIMUM_VALUE", TypeInfo.TYPE_BIGINT), this.column("INCREMENT", TypeInfo.TYPE_BIGINT), this.column("CYCLE_OPTION"), this.column("DECLARED_DATA_TYPE"), this.column("DECLARED_NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("DECLARED_NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("BASE_VALUE", TypeInfo.TYPE_BIGINT), this.column("CACHE", TypeInfo.TYPE_BIGINT), this.column("REMARKS") };
                s = "SEQUENCE_NAME";
                break;
            }
            case 16: {
                this.setMetaTableName("TABLES");
                columns = new Column[] { this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("TABLE_TYPE"), this.column("IS_INSERTABLE_INTO"), this.column("COMMIT_ACTION"), this.column("STORAGE_TYPE"), this.column("REMARKS"), this.column("LAST_MODIFICATION", TypeInfo.TYPE_BIGINT), this.column("TABLE_CLASS"), this.column("ROW_COUNT_ESTIMATE", TypeInfo.TYPE_BIGINT) };
                s = "TABLE_NAME";
                break;
            }
            case 17: {
                this.setMetaTableName("TABLE_CONSTRAINTS");
                columns = new Column[] { this.column("CONSTRAINT_CATALOG"), this.column("CONSTRAINT_SCHEMA"), this.column("CONSTRAINT_NAME"), this.column("CONSTRAINT_TYPE"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("IS_DEFERRABLE"), this.column("INITIALLY_DEFERRED"), this.column("ENFORCED"), this.column("INDEX_CATALOG"), this.column("INDEX_SCHEMA"), this.column("INDEX_NAME"), this.column("REMARKS") };
                s = "TABLE_NAME";
                break;
            }
            case 18: {
                this.setMetaTableName("TABLE_PRIVILEGES");
                columns = new Column[] { this.column("GRANTOR"), this.column("GRANTEE"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("PRIVILEGE_TYPE"), this.column("IS_GRANTABLE"), this.column("WITH_HIERARCHY") };
                s = "TABLE_NAME";
                break;
            }
            case 19: {
                this.setMetaTableName("TRIGGERS");
                columns = new Column[] { this.column("TRIGGER_CATALOG"), this.column("TRIGGER_SCHEMA"), this.column("TRIGGER_NAME"), this.column("EVENT_MANIPULATION"), this.column("EVENT_OBJECT_CATALOG"), this.column("EVENT_OBJECT_SCHEMA"), this.column("EVENT_OBJECT_TABLE"), this.column("ACTION_ORIENTATION"), this.column("ACTION_TIMING"), this.column("IS_ROLLBACK", TypeInfo.TYPE_BOOLEAN), this.column("JAVA_CLASS"), this.column("QUEUE_SIZE", TypeInfo.TYPE_INTEGER), this.column("NO_WAIT", TypeInfo.TYPE_BOOLEAN), this.column("REMARKS") };
                s = "EVENT_OBJECT_TABLE";
                break;
            }
            case 20: {
                this.setMetaTableName("VIEWS");
                columns = new Column[] { this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("VIEW_DEFINITION"), this.column("CHECK_OPTION"), this.column("IS_UPDATABLE"), this.column("INSERTABLE_INTO"), this.column("IS_TRIGGER_UPDATABLE"), this.column("IS_TRIGGER_DELETABLE"), this.column("IS_TRIGGER_INSERTABLE_INTO"), this.column("STATUS"), this.column("REMARKS") };
                s = "TABLE_NAME";
                break;
            }
            case 21: {
                this.setMetaTableName("CONSTANTS");
                isView = false;
                columns = new Column[] { this.column("CONSTANT_CATALOG"), this.column("CONSTANT_SCHEMA"), this.column("CONSTANT_NAME"), this.column("VALUE_DEFINITION"), this.column("DATA_TYPE"), this.column("CHARACTER_MAXIMUM_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_OCTET_LENGTH", TypeInfo.TYPE_BIGINT), this.column("CHARACTER_SET_CATALOG"), this.column("CHARACTER_SET_SCHEMA"), this.column("CHARACTER_SET_NAME"), this.column("COLLATION_CATALOG"), this.column("COLLATION_SCHEMA"), this.column("COLLATION_NAME"), this.column("NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_PRECISION_RADIX", TypeInfo.TYPE_INTEGER), this.column("NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("DATETIME_PRECISION", TypeInfo.TYPE_INTEGER), this.column("INTERVAL_TYPE"), this.column("INTERVAL_PRECISION", TypeInfo.TYPE_INTEGER), this.column("MAXIMUM_CARDINALITY", TypeInfo.TYPE_INTEGER), this.column("DTD_IDENTIFIER"), this.column("DECLARED_DATA_TYPE"), this.column("DECLARED_NUMERIC_PRECISION", TypeInfo.TYPE_INTEGER), this.column("DECLARED_NUMERIC_SCALE", TypeInfo.TYPE_INTEGER), this.column("GEOMETRY_TYPE"), this.column("GEOMETRY_SRID", TypeInfo.TYPE_INTEGER), this.column("REMARKS") };
                s = "CONSTANT_NAME";
                break;
            }
            case 22: {
                this.setMetaTableName("ENUM_VALUES");
                isView = false;
                columns = new Column[] { this.column("OBJECT_CATALOG"), this.column("OBJECT_SCHEMA"), this.column("OBJECT_NAME"), this.column("OBJECT_TYPE"), this.column("ENUM_IDENTIFIER"), this.column("VALUE_NAME"), this.column("VALUE_ORDINAL") };
                break;
            }
            case 23: {
                this.setMetaTableName("INDEXES");
                isView = false;
                columns = new Column[] { this.column("INDEX_CATALOG"), this.column("INDEX_SCHEMA"), this.column("INDEX_NAME"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("INDEX_TYPE_NAME"), this.column("IS_GENERATED", TypeInfo.TYPE_BOOLEAN), this.column("REMARKS"), this.column("INDEX_CLASS") };
                s = "TABLE_NAME";
                break;
            }
            case 24: {
                this.setMetaTableName("INDEX_COLUMNS");
                isView = false;
                columns = new Column[] { this.column("INDEX_CATALOG"), this.column("INDEX_SCHEMA"), this.column("INDEX_NAME"), this.column("TABLE_CATALOG"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("COLUMN_NAME"), this.column("ORDINAL_POSITION", TypeInfo.TYPE_INTEGER), this.column("ORDERING_SPECIFICATION"), this.column("NULL_ORDERING"), this.column("IS_UNIQUE", TypeInfo.TYPE_BOOLEAN) };
                s = "TABLE_NAME";
                break;
            }
            case 25: {
                this.setMetaTableName("IN_DOUBT");
                isView = false;
                columns = new Column[] { this.column("TRANSACTION_NAME"), this.column("TRANSACTION_STATE") };
                break;
            }
            case 26: {
                this.setMetaTableName("LOCKS");
                isView = false;
                columns = new Column[] { this.column("TABLE_SCHEMA"), this.column("TABLE_NAME"), this.column("SESSION_ID", TypeInfo.TYPE_INTEGER), this.column("LOCK_TYPE") };
                break;
            }
            case 27: {
                this.setMetaTableName("QUERY_STATISTICS");
                isView = false;
                columns = new Column[] { this.column("SQL_STATEMENT"), this.column("EXECUTION_COUNT", TypeInfo.TYPE_INTEGER), this.column("MIN_EXECUTION_TIME", TypeInfo.TYPE_DOUBLE), this.column("MAX_EXECUTION_TIME", TypeInfo.TYPE_DOUBLE), this.column("CUMULATIVE_EXECUTION_TIME", TypeInfo.TYPE_DOUBLE), this.column("AVERAGE_EXECUTION_TIME", TypeInfo.TYPE_DOUBLE), this.column("STD_DEV_EXECUTION_TIME", TypeInfo.TYPE_DOUBLE), this.column("MIN_ROW_COUNT", TypeInfo.TYPE_BIGINT), this.column("MAX_ROW_COUNT", TypeInfo.TYPE_BIGINT), this.column("CUMULATIVE_ROW_COUNT", TypeInfo.TYPE_BIGINT), this.column("AVERAGE_ROW_COUNT", TypeInfo.TYPE_DOUBLE), this.column("STD_DEV_ROW_COUNT", TypeInfo.TYPE_DOUBLE) };
                break;
            }
            case 28: {
                this.setMetaTableName("RIGHTS");
                isView = false;
                columns = new Column[] { this.column("GRANTEE"), this.column("GRANTEETYPE"), this.column("GRANTEDROLE"), this.column("RIGHTS"), this.column("TABLE_SCHEMA"), this.column("TABLE_NAME") };
                s = "TABLE_NAME";
                break;
            }
            case 29: {
                this.setMetaTableName("ROLES");
                isView = false;
                columns = new Column[] { this.column("ROLE_NAME"), this.column("REMARKS") };
                break;
            }
            case 30: {
                this.setMetaTableName("SESSIONS");
                isView = false;
                columns = new Column[] { this.column("SESSION_ID", TypeInfo.TYPE_INTEGER), this.column("USER_NAME"), this.column("SERVER"), this.column("CLIENT_ADDR"), this.column("CLIENT_INFO"), this.column("SESSION_START", TypeInfo.TYPE_TIMESTAMP_TZ), this.column("ISOLATION_LEVEL"), this.column("EXECUTING_STATEMENT"), this.column("EXECUTING_STATEMENT_START", TypeInfo.TYPE_TIMESTAMP_TZ), this.column("CONTAINS_UNCOMMITTED", TypeInfo.TYPE_BOOLEAN), this.column("SESSION_STATE"), this.column("BLOCKER_ID", TypeInfo.TYPE_INTEGER), this.column("SLEEP_SINCE", TypeInfo.TYPE_TIMESTAMP_TZ) };
                break;
            }
            case 31: {
                this.setMetaTableName("SESSION_STATE");
                isView = false;
                columns = new Column[] { this.column("STATE_KEY"), this.column("STATE_COMMAND") };
                break;
            }
            case 32: {
                this.setMetaTableName("SETTINGS");
                isView = false;
                columns = new Column[] { this.column("SETTING_NAME"), this.column("SETTING_VALUE") };
                break;
            }
            case 33: {
                this.setMetaTableName("SYNONYMS");
                isView = false;
                columns = new Column[] { this.column("SYNONYM_CATALOG"), this.column("SYNONYM_SCHEMA"), this.column("SYNONYM_NAME"), this.column("SYNONYM_FOR"), this.column("SYNONYM_FOR_SCHEMA"), this.column("TYPE_NAME"), this.column("STATUS"), this.column("REMARKS") };
                s = "SYNONYM_NAME";
                break;
            }
            case 34: {
                this.setMetaTableName("USERS");
                isView = false;
                columns = new Column[] { this.column("USER_NAME"), this.column("IS_ADMIN", TypeInfo.TYPE_BOOLEAN), this.column("REMARKS") };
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
        this.isView = isView;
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
        switch (this.type) {
            case 0: {
                this.informationSchemaCatalogName(sessionLocal, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 1: {
                this.checkConstraints(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 2: {
                this.collations(sessionLocal, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 3: {
                this.columns(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 4: {
                this.columnPrivileges(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 5: {
                this.constraintColumnUsage(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 6: {
                this.domains(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 7: {
                this.domainConstraints(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 8: {
                this.elementTypesFields(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, 8);
                break;
            }
            case 9: {
                this.elementTypesFields(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, 9);
                break;
            }
            case 10: {
                this.keyColumnUsage(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 11: {
                this.parameters(sessionLocal, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 12: {
                this.referentialConstraints(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 13: {
                this.routines(sessionLocal, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 14: {
                this.schemata(sessionLocal, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 15: {
                this.sequences(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 16: {
                this.tables(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 17: {
                this.tableConstraints(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 18: {
                this.tablePrivileges(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 19: {
                this.triggers(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 20: {
                this.views(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 21: {
                this.constants(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 22: {
                this.elementTypesFields(sessionLocal, (ArrayList<Row>)smallArrayList, shortName, 22);
                break;
            }
            case 23: {
                this.indexes(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName, false);
                break;
            }
            case 24: {
                this.indexes(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList, shortName, true);
                break;
            }
            case 25: {
                this.inDoubt(sessionLocal, (ArrayList<Row>)smallArrayList);
                break;
            }
            case 26: {
                this.locks(sessionLocal, (ArrayList<Row>)smallArrayList);
                break;
            }
            case 27: {
                this.queryStatistics(sessionLocal, (ArrayList<Row>)smallArrayList);
                break;
            }
            case 28: {
                this.rights(sessionLocal, value, value2, (ArrayList<Row>)smallArrayList);
                break;
            }
            case 29: {
                this.roles(sessionLocal, (ArrayList<Row>)smallArrayList);
                break;
            }
            case 30: {
                this.sessions(sessionLocal, (ArrayList<Row>)smallArrayList);
                break;
            }
            case 31: {
                this.sessionState(sessionLocal, (ArrayList<Row>)smallArrayList);
                break;
            }
            case 32: {
                this.settings(sessionLocal, (ArrayList<Row>)smallArrayList);
                break;
            }
            case 33: {
                this.synonyms(sessionLocal, (ArrayList<Row>)smallArrayList, shortName);
                break;
            }
            case 34: {
                this.users(sessionLocal, (ArrayList<Row>)smallArrayList);
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.type);
            }
        }
        return (ArrayList<Row>)smallArrayList;
    }
    
    private void informationSchemaCatalogName(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s) {
        this.add(sessionLocal, list, s);
    }
    
    private void checkConstraints(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final Constraint constraint : iterator.next().getAllConstraints()) {
                final Constraint.Type constraintType = constraint.getConstraintType();
                if (constraintType == Constraint.Type.CHECK) {
                    if (this.hideTable(((ConstraintCheck)constraint).getTable(), sessionLocal)) {
                        continue;
                    }
                }
                else if (constraintType != Constraint.Type.DOMAIN) {
                    continue;
                }
                final String name = constraint.getName();
                if (!this.checkIndex(sessionLocal, name, value, value2)) {
                    continue;
                }
                this.checkConstraints(sessionLocal, list, s, constraint, name);
            }
        }
    }
    
    private void checkConstraints(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final Constraint constraint, final String s2) {
        this.add(sessionLocal, list, s, constraint.getSchema().getName(), s2, constraint.getExpression().getSQL(0, 2));
    }
    
    private void collations(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s) {
        final String name = this.database.getMainSchema().getName();
        this.collations(sessionLocal, list, s, name, "OFF", null);
        for (final Locale locale : CompareMode.getCollationLocales(false)) {
            this.collations(sessionLocal, list, s, name, CompareMode.getName(locale), locale.toLanguageTag());
        }
    }
    
    private void collations(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final String s2, final String s3, String anObject) {
        if ("und".equals(anObject)) {
            anObject = null;
        }
        this.add(sessionLocal, list, s, s2, s3, "NO PAD", anObject);
    }
    
    private void columns(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final String name = this.database.getMainSchema().getName();
        final String name2 = this.database.getCompareMode().getName();
        if (value != null && value.equals(value2)) {
            final String string = value.getString();
            if (string == null) {
                return;
            }
            final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
            while (iterator.hasNext()) {
                final Table tableOrViewByName = iterator.next().getTableOrViewByName(sessionLocal, string);
                if (tableOrViewByName != null) {
                    this.columns(sessionLocal, list, s, name, name2, tableOrViewByName, tableOrViewByName.getName());
                }
            }
            final Table localTempTable = sessionLocal.findLocalTempTable(string);
            if (localTempTable != null) {
                this.columns(sessionLocal, list, s, name, name2, localTempTable, localTempTable.getName());
            }
        }
        else {
            final Iterator<Schema> iterator2 = this.database.getAllSchemas().iterator();
            while (iterator2.hasNext()) {
                for (final Table table : iterator2.next().getAllTablesAndViews(sessionLocal)) {
                    final String name3 = table.getName();
                    if (this.checkIndex(sessionLocal, name3, value, value2)) {
                        this.columns(sessionLocal, list, s, name, name2, table, name3);
                    }
                }
            }
            for (final Table table2 : sessionLocal.getLocalTempTables()) {
                final String name4 = table2.getName();
                if (this.checkIndex(sessionLocal, name4, value, value2)) {
                    this.columns(sessionLocal, list, s, name, name2, table2, name4);
                }
            }
        }
    }
    
    private void columns(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final String s2, final String s3, final Table table, final String s4) {
        if (this.hideTable(table, sessionLocal)) {
            return;
        }
        final Column[] columns = table.getColumns();
        int i = 0;
        while (i < columns.length) {
            this.columns(sessionLocal, list, s, s2, s3, table, s4, columns[i], ++i);
        }
    }
    
    private void columns(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final String s2, final String s3, final Table table, final String s4, final Column column, final int i) {
        final DataTypeInformation value = DataTypeInformation.valueOf(column.getType());
        String s5;
        String s6;
        String s7;
        String s8;
        if (value.hasCharsetAndCollation) {
            s5 = s;
            s6 = s2;
            s7 = "Unicode";
            s8 = s3;
        }
        else {
            s6 = (s5 = (s7 = (s8 = null)));
        }
        final Domain domain = column.getDomain();
        Object o = null;
        Object name = null;
        Object name2 = null;
        if (domain != null) {
            o = s;
            name = domain.getSchema().getName();
            name2 = domain.getName();
        }
        final Sequence sequence = column.getSequence();
        Object defaultSQL;
        String s9;
        Object defaultSQL2;
        String s10;
        String s11;
        ValueBigint value2;
        ValueBigint value3;
        ValueBigint value4;
        ValueBigint value5;
        String s12;
        ValueBigint valueBigint;
        ValueBigint value6;
        if (sequence != null) {
            defaultSQL = null;
            s9 = "NEVER";
            defaultSQL2 = null;
            s10 = "YES";
            s11 = (column.isGeneratedAlways() ? "ALWAYS" : "BY DEFAULT");
            value2 = ValueBigint.get(sequence.getStartValue());
            value3 = ValueBigint.get(sequence.getIncrement());
            value4 = ValueBigint.get(sequence.getMaxValue());
            value5 = ValueBigint.get(sequence.getMinValue());
            final Sequence.Cycle cycle = sequence.getCycle();
            s12 = (cycle.isCycle() ? "YES" : "NO");
            valueBigint = ((cycle != Sequence.Cycle.EXHAUSTED) ? ValueBigint.get(sequence.getBaseValue()) : null);
            value6 = ValueBigint.get(sequence.getCacheSize());
        }
        else {
            if (column.isGenerated()) {
                defaultSQL = null;
                s9 = "ALWAYS";
                defaultSQL2 = column.getDefaultSQL();
            }
            else {
                defaultSQL = column.getDefaultSQL();
                s9 = "NEVER";
                defaultSQL2 = null;
            }
            s10 = "NO";
            s12 = (s11 = null);
            value3 = (value2 = (value4 = (value5 = (valueBigint = (value6 = null)))));
        }
        this.add(sessionLocal, list, s, table.getSchema().getName(), s4, column.getName(), ValueInteger.get(i), defaultSQL, column.isNullable() ? "YES" : "NO", this.identifier(value.dataType), value.characterPrecision, value.characterPrecision, value.numericPrecision, value.numericPrecisionRadix, value.numericScale, value.datetimePrecision, value.intervalType, value.intervalPrecision, s5, s6, s7, s5, s6, s8, o, name, name2, value.maximumCardinality, Integer.toString(i), s10, s11, value2, value3, value4, value5, s12, s9, defaultSQL2, value.declaredDataType, value.declaredNumericPrecision, value.declaredNumericScale, value.geometryType, value.geometrySrid, valueBigint, value6, column.getOnUpdateSQL(), ValueBoolean.get(column.getVisible()), ValueBoolean.get(column.isDefaultOnNull()), ValueInteger.get(column.getSelectivity()), column.getComment());
    }
    
    private void columnPrivileges(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        for (final Right right : this.database.getAllRights()) {
            final DbObject grantedObject = right.getGrantedObject();
            if (!(grantedObject instanceof Table)) {
                continue;
            }
            final Table table = (Table)grantedObject;
            if (this.hideTable(table, sessionLocal)) {
                continue;
            }
            if (!this.checkIndex(sessionLocal, table.getName(), value, value2)) {
                continue;
            }
            final DbObject grantee = right.getGrantee();
            final int rightMask = right.getRightMask();
            final Column[] columns = table.getColumns();
            for (int length = columns.length, i = 0; i < length; ++i) {
                this.addPrivileges(sessionLocal, list, grantee, s, table, columns[i].getName(), rightMask);
            }
        }
    }
    
    private void constraintColumnUsage(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            final Iterator<Constraint> iterator2 = iterator.next().getAllConstraints().iterator();
            while (iterator2.hasNext()) {
                this.constraintColumnUsage(sessionLocal, value, value2, list, s, iterator2.next());
            }
        }
    }
    
    private void constraintColumnUsage(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s, final Constraint constraint) {
        switch (constraint.getConstraintType()) {
            case CHECK:
            case DOMAIN: {
                final HashSet set = new HashSet();
                constraint.getExpression().isEverything(ExpressionVisitor.getColumnsVisitor(set, null));
                for (final Column column : set) {
                    final Table table = column.getTable();
                    if (this.checkIndex(sessionLocal, table.getName(), value, value2) && !this.hideTable(table, sessionLocal)) {
                        this.addConstraintColumnUsage(sessionLocal, list, s, constraint, column);
                    }
                }
                break;
            }
            case REFERENTIAL: {
                final Table refTable = constraint.getRefTable();
                if (this.checkIndex(sessionLocal, refTable.getName(), value, value2) && !this.hideTable(refTable, sessionLocal)) {
                    final Iterator<Column> iterator2 = constraint.getReferencedColumns(refTable).iterator();
                    while (iterator2.hasNext()) {
                        this.addConstraintColumnUsage(sessionLocal, list, s, constraint, iterator2.next());
                    }
                }
            }
            case PRIMARY_KEY:
            case UNIQUE: {
                final Table table2 = constraint.getTable();
                if (this.checkIndex(sessionLocal, table2.getName(), value, value2) && !this.hideTable(table2, sessionLocal)) {
                    final Iterator<Column> iterator3 = constraint.getReferencedColumns(table2).iterator();
                    while (iterator3.hasNext()) {
                        this.addConstraintColumnUsage(sessionLocal, list, s, constraint, iterator3.next());
                    }
                    break;
                }
                break;
            }
        }
    }
    
    private void domains(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final String name = this.database.getMainSchema().getName();
        final String name2 = this.database.getCompareMode().getName();
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final Domain domain : iterator.next().getAllDomains()) {
                final String name3 = domain.getName();
                if (!this.checkIndex(sessionLocal, name3, value, value2)) {
                    continue;
                }
                this.domains(sessionLocal, list, s, name, name2, domain, name3);
            }
        }
    }
    
    private void domains(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final String s2, final String s3, final Domain domain, final String s4) {
        final Domain domain2 = domain.getDomain();
        final DataTypeInformation value = DataTypeInformation.valueOf(domain.getDataType());
        String s5;
        String s6;
        String s7;
        String s8;
        if (value.hasCharsetAndCollation) {
            s5 = s;
            s6 = s2;
            s7 = "Unicode";
            s8 = s3;
        }
        else {
            s6 = (s5 = (s7 = (s8 = null)));
        }
        this.add(sessionLocal, list, s, domain.getSchema().getName(), s4, value.dataType, value.characterPrecision, value.characterPrecision, s5, s6, s7, s5, s6, s8, value.numericPrecision, value.numericPrecisionRadix, value.numericScale, value.datetimePrecision, value.intervalType, value.intervalPrecision, domain.getDefaultSQL(), value.maximumCardinality, "TYPE", value.declaredDataType, value.declaredNumericPrecision, value.declaredNumericScale, value.geometryType, value.geometrySrid, domain.getOnUpdateSQL(), (domain2 != null) ? s : null, (domain2 != null) ? domain2.getSchema().getName() : null, (domain2 != null) ? domain2.getName() : null, domain.getComment());
    }
    
    private void domainConstraints(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final Constraint constraint : iterator.next().getAllConstraints()) {
                if (constraint.getConstraintType() != Constraint.Type.DOMAIN) {
                    continue;
                }
                final ConstraintDomain constraintDomain = (ConstraintDomain)constraint;
                final Domain domain = constraintDomain.getDomain();
                final String name = domain.getName();
                if (!this.checkIndex(sessionLocal, name, value, value2)) {
                    continue;
                }
                this.domainConstraints(sessionLocal, list, s, constraintDomain, domain, name);
            }
        }
    }
    
    private void domainConstraints(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final ConstraintDomain constraintDomain, final Domain domain, final String s2) {
        this.add(sessionLocal, list, s, constraintDomain.getSchema().getName(), constraintDomain.getName(), s, domain.getSchema().getName(), s2, "NO", "NO", constraintDomain.getComment());
    }
    
    private void elementTypesFields(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final int n) {
        final String name = this.database.getMainSchema().getName();
        final String name2 = this.database.getCompareMode().getName();
        for (final Schema schema : this.database.getAllSchemas()) {
            final String name3 = schema.getName();
            final Iterator<Table> iterator2 = schema.getAllTablesAndViews(sessionLocal).iterator();
            while (iterator2.hasNext()) {
                this.elementTypesFieldsForTable(sessionLocal, list, s, n, name, name2, name3, iterator2.next());
            }
            for (final Domain domain : schema.getAllDomains()) {
                this.elementTypesFieldsRow(sessionLocal, list, s, n, name, name2, name3, domain.getName(), "DOMAIN", "TYPE", domain.getDataType());
            }
            for (final UserDefinedFunction userDefinedFunction : schema.getAllFunctionsAndAggregates()) {
                if (userDefinedFunction instanceof FunctionAlias) {
                    final String name4 = userDefinedFunction.getName();
                    FunctionAlias.JavaMethod[] javaMethods;
                    try {
                        javaMethods = ((FunctionAlias)userDefinedFunction).getJavaMethods();
                    }
                    catch (final DbException ex) {
                        continue;
                    }
                    for (int i = 0; i < javaMethods.length; ++i) {
                        final FunctionAlias.JavaMethod javaMethod = javaMethods[i];
                        final TypeInfo dataType = javaMethod.getDataType();
                        final String string = name4 + '_' + (i + 1);
                        if (dataType != null && dataType.getValueType() != 0) {
                            this.elementTypesFieldsRow(sessionLocal, list, s, n, name, name2, name3, string, "ROUTINE", "RESULT", dataType);
                        }
                        final Class<?>[] columnClasses = javaMethod.getColumnClasses();
                        int j = 1;
                        for (int k = javaMethod.hasConnectionParam() ? 1 : 0; k < columnClasses.length; ++k) {
                            this.elementTypesFieldsRow(sessionLocal, list, s, n, name, name2, name3, string, "ROUTINE", Integer.toString(j), ValueToObjectConverter2.classToType(columnClasses[k]));
                            ++j;
                        }
                    }
                }
            }
            for (final Constant constant : schema.getAllConstants()) {
                this.elementTypesFieldsRow(sessionLocal, list, s, n, name, name2, name3, constant.getName(), "CONSTANT", "TYPE", constant.getValue().getType());
            }
        }
        for (final Table table : sessionLocal.getLocalTempTables()) {
            this.elementTypesFieldsForTable(sessionLocal, list, s, n, name, name2, table.getSchema().getName(), table);
        }
    }
    
    private void elementTypesFieldsForTable(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final int n, final String s2, final String s3, final String s4, final Table table) {
        if (this.hideTable(table, sessionLocal)) {
            return;
        }
        final String name = table.getName();
        final Column[] columns = table.getColumns();
        for (int i = 0; i < columns.length; ++i) {
            this.elementTypesFieldsRow(sessionLocal, list, s, n, s2, s3, s4, name, "TABLE", Integer.toString(i + 1), columns[i].getType());
        }
    }
    
    private void elementTypesFieldsRow(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final int n, final String s2, final String s3, final String s4, final String s5, final String s6, final String s7, TypeInfo typeInfo) {
        switch (typeInfo.getValueType()) {
            case 36: {
                if (n == 22) {
                    this.enumValues(sessionLocal, list, s, s4, s5, s6, s7, typeInfo);
                    break;
                }
                break;
            }
            case 40: {
                typeInfo = (TypeInfo)typeInfo.getExtTypeInfo();
                final String string = s7 + '_';
                if (n == 8) {
                    this.elementTypes(sessionLocal, list, s, s2, s3, s4, s5, s6, s7, string, typeInfo);
                }
                this.elementTypesFieldsRow(sessionLocal, list, s, n, s2, s3, s4, s5, s6, string, typeInfo);
                break;
            }
            case 41: {
                final ExtTypeInfoRow extTypeInfoRow = (ExtTypeInfoRow)typeInfo.getExtTypeInfo();
                int n2 = 0;
                for (final Map.Entry entry : extTypeInfoRow.getFields()) {
                    typeInfo = (TypeInfo)entry.getValue();
                    final String s8 = (String)entry.getKey();
                    final String string2 = s7 + '_' + ++n2;
                    if (n == 9) {
                        this.fields(sessionLocal, list, s, s2, s3, s4, s5, s6, s7, s8, n2, string2, typeInfo);
                    }
                    this.elementTypesFieldsRow(sessionLocal, list, s, n, s2, s3, s4, s5, s6, string2, typeInfo);
                }
                break;
            }
        }
    }
    
    private void elementTypes(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final String s2, final String s3, final String s4, final String s5, final String s6, final String s7, final String s8, final TypeInfo typeInfo) {
        final DataTypeInformation value = DataTypeInformation.valueOf(typeInfo);
        String s9;
        String s10;
        String s11;
        String s12;
        if (value.hasCharsetAndCollation) {
            s9 = s;
            s10 = s2;
            s11 = "Unicode";
            s12 = s3;
        }
        else {
            s10 = (s9 = (s11 = (s12 = null)));
        }
        this.add(sessionLocal, list, s, s4, s5, s6, s7, value.dataType, value.characterPrecision, value.characterPrecision, s9, s10, s11, s9, s10, s12, value.numericPrecision, value.numericPrecisionRadix, value.numericScale, value.datetimePrecision, value.intervalType, value.intervalPrecision, value.maximumCardinality, s8, value.declaredDataType, value.declaredNumericPrecision, value.declaredNumericScale, value.geometryType, value.geometrySrid);
    }
    
    private void fields(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final String s2, final String s3, final String s4, final String s5, final String s6, final String s7, final String s8, final int n, final String s9, final TypeInfo typeInfo) {
        final DataTypeInformation value = DataTypeInformation.valueOf(typeInfo);
        String s10;
        String s11;
        String s12;
        String s13;
        if (value.hasCharsetAndCollation) {
            s10 = s;
            s11 = s2;
            s12 = "Unicode";
            s13 = s3;
        }
        else {
            s11 = (s10 = (s12 = (s13 = null)));
        }
        this.add(sessionLocal, list, s, s4, s5, s6, s7, s8, ValueInteger.get(n), value.dataType, value.characterPrecision, value.characterPrecision, s10, s11, s12, s10, s11, s13, value.numericPrecision, value.numericPrecisionRadix, value.numericScale, value.datetimePrecision, value.intervalType, value.intervalPrecision, value.maximumCardinality, s9, value.declaredDataType, value.declaredNumericPrecision, value.declaredNumericScale, value.geometryType, value.geometrySrid);
    }
    
    private void keyColumnUsage(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final Constraint constraint : iterator.next().getAllConstraints()) {
                final Constraint.Type constraintType = constraint.getConstraintType();
                IndexColumn[] array = null;
                if (constraintType == Constraint.Type.UNIQUE || constraintType == Constraint.Type.PRIMARY_KEY) {
                    array = ((ConstraintUnique)constraint).getColumns();
                }
                else if (constraintType == Constraint.Type.REFERENTIAL) {
                    array = ((ConstraintReferential)constraint).getColumns();
                }
                if (array == null) {
                    continue;
                }
                final Table table = constraint.getTable();
                if (this.hideTable(table, sessionLocal)) {
                    continue;
                }
                final String name = table.getName();
                if (!this.checkIndex(sessionLocal, name, value, value2)) {
                    continue;
                }
                this.keyColumnUsage(sessionLocal, list, s, constraint, constraintType, array, table, name);
            }
        }
    }
    
    private void keyColumnUsage(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final Constraint constraint, final Constraint.Type type, final IndexColumn[] array, final Table table, final String s2) {
        ConstraintUnique referencedConstraint;
        if (type == Constraint.Type.REFERENTIAL) {
            referencedConstraint = ((ConstraintReferential)constraint).getReferencedConstraint();
        }
        else {
            referencedConstraint = null;
        }
        for (int i = 0; i < array.length; ++i) {
            final IndexColumn indexColumn = array[i];
            final ValueInteger value = ValueInteger.get(i + 1);
            Object value2 = null;
            if (referencedConstraint != null) {
                final Column column = ((ConstraintReferential)constraint).getRefColumns()[i].column;
                final IndexColumn[] columns = referencedConstraint.getColumns();
                for (int j = 0; j < columns.length; ++j) {
                    if (columns[j].column.equals(column)) {
                        value2 = ValueInteger.get(j + 1);
                        break;
                    }
                }
            }
            this.add(sessionLocal, list, s, constraint.getSchema().getName(), constraint.getName(), s, table.getSchema().getName(), s2, indexColumn.columnName, value, value2);
        }
    }
    
    private void parameters(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s) {
        final String name = this.database.getMainSchema().getName();
        final String name2 = this.database.getCompareMode().getName();
        for (final Schema schema : this.database.getAllSchemas()) {
            for (final UserDefinedFunction userDefinedFunction : schema.getAllFunctionsAndAggregates()) {
                if (userDefinedFunction instanceof FunctionAlias) {
                    FunctionAlias.JavaMethod[] javaMethods;
                    try {
                        javaMethods = ((FunctionAlias)userDefinedFunction).getJavaMethods();
                    }
                    catch (final DbException ex) {
                        continue;
                    }
                    for (int i = 0; i < javaMethods.length; ++i) {
                        final FunctionAlias.JavaMethod javaMethod = javaMethods[i];
                        final Class<?>[] columnClasses = javaMethod.getColumnClasses();
                        int n = 1;
                        for (int j = javaMethod.hasConnectionParam() ? 1 : 0; j < columnClasses.length; ++j) {
                            this.parameters(sessionLocal, list, s, name, name2, schema.getName(), userDefinedFunction.getName() + '_' + (i + 1), ValueToObjectConverter2.classToType(columnClasses[j]), n);
                            ++n;
                        }
                    }
                }
            }
        }
    }
    
    private void parameters(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final String s2, final String s3, final String s4, final String s5, final TypeInfo typeInfo, final int n) {
        final DataTypeInformation value = DataTypeInformation.valueOf(typeInfo);
        String s6;
        String s7;
        String s8;
        String s9;
        if (value.hasCharsetAndCollation) {
            s6 = s;
            s7 = s2;
            s8 = "Unicode";
            s9 = s3;
        }
        else {
            s7 = (s6 = (s8 = (s9 = null)));
        }
        this.add(sessionLocal, list, s, s4, s5, ValueInteger.get(n), "IN", "NO", DataType.isLargeObject(typeInfo.getValueType()) ? "YES" : "NO", "P" + n, this.identifier(value.dataType), value.characterPrecision, value.characterPrecision, s6, s7, s8, s6, s7, s9, value.numericPrecision, value.numericPrecisionRadix, value.numericScale, value.datetimePrecision, value.intervalType, value.intervalPrecision, value.maximumCardinality, Integer.toString(n), value.declaredDataType, value.declaredNumericPrecision, value.declaredNumericScale, null, value.geometryType, value.geometrySrid);
    }
    
    private void referentialConstraints(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final Constraint constraint : iterator.next().getAllConstraints()) {
                if (constraint.getConstraintType() != Constraint.Type.REFERENTIAL) {
                    continue;
                }
                if (this.hideTable(constraint.getTable(), sessionLocal)) {
                    continue;
                }
                final String name = constraint.getName();
                if (!this.checkIndex(sessionLocal, name, value, value2)) {
                    continue;
                }
                this.referentialConstraints(sessionLocal, list, s, (ConstraintReferential)constraint, name);
            }
        }
    }
    
    private void referentialConstraints(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final ConstraintReferential constraintReferential, final String s2) {
        final ConstraintUnique referencedConstraint = constraintReferential.getReferencedConstraint();
        this.add(sessionLocal, list, s, constraintReferential.getSchema().getName(), s2, s, referencedConstraint.getSchema().getName(), referencedConstraint.getName(), "NONE", constraintReferential.getUpdateAction().getSqlName(), constraintReferential.getDeleteAction().getSqlName());
    }
    
    private void routines(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s) {
        final boolean admin = sessionLocal.getUser().isAdmin();
        final String name = this.database.getMainSchema().getName();
        final String name2 = this.database.getCompareMode().getName();
        for (final Schema schema : this.database.getAllSchemas()) {
            final String name3 = schema.getName();
            for (final UserDefinedFunction userDefinedFunction : schema.getAllFunctionsAndAggregates()) {
                final String name4 = userDefinedFunction.getName();
                if (userDefinedFunction instanceof FunctionAlias) {
                    final FunctionAlias functionAlias = (FunctionAlias)userDefinedFunction;
                    FunctionAlias.JavaMethod[] javaMethods;
                    try {
                        javaMethods = functionAlias.getJavaMethods();
                    }
                    catch (final DbException ex) {
                        continue;
                    }
                    for (int i = 0; i < javaMethods.length; ++i) {
                        TypeInfo dataType = javaMethods[i].getDataType();
                        String s2;
                        if (dataType != null && dataType.getValueType() == 0) {
                            s2 = "PROCEDURE";
                            dataType = null;
                        }
                        else {
                            s2 = "FUNCTION";
                        }
                        final String javaClassName = functionAlias.getJavaClassName();
                        this.routines(sessionLocal, list, s, name, name2, name3, name4, name4 + '_' + (i + 1), s2, admin ? functionAlias.getSource() : null, (javaClassName != null) ? (javaClassName + '.' + functionAlias.getJavaMethodName()) : null, dataType, functionAlias.isDeterministic(), functionAlias.getComment());
                    }
                }
                else {
                    this.routines(sessionLocal, list, s, name, name2, name3, name4, name4, "AGGREGATE", null, userDefinedFunction.getJavaClassName(), TypeInfo.TYPE_NULL, false, userDefinedFunction.getComment());
                }
            }
        }
    }
    
    private void routines(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final String s2, final String s3, final String s4, final String s5, final String s6, final String s7, final String s8, final String s9, final TypeInfo typeInfo, final boolean b, final String s10) {
        final DataTypeInformation dataTypeInformation = (typeInfo != null) ? DataTypeInformation.valueOf(typeInfo) : DataTypeInformation.NULL;
        String s11;
        String s12;
        String s13;
        String s14;
        if (dataTypeInformation.hasCharsetAndCollation) {
            s11 = s;
            s12 = s2;
            s13 = "Unicode";
            s14 = s3;
        }
        else {
            s12 = (s11 = (s13 = (s14 = null)));
        }
        this.add(sessionLocal, list, s, s4, s6, s, s4, s5, s7, this.identifier(dataTypeInformation.dataType), dataTypeInformation.characterPrecision, dataTypeInformation.characterPrecision, s11, s12, s13, s11, s12, s14, dataTypeInformation.numericPrecision, dataTypeInformation.numericPrecisionRadix, dataTypeInformation.numericScale, dataTypeInformation.datetimePrecision, dataTypeInformation.intervalType, dataTypeInformation.intervalPrecision, dataTypeInformation.maximumCardinality, "RESULT", "EXTERNAL", s8, s9, "JAVA", "GENERAL", b ? "YES" : "NO", dataTypeInformation.declaredDataType, dataTypeInformation.declaredNumericPrecision, dataTypeInformation.declaredNumericScale, dataTypeInformation.geometryType, dataTypeInformation.geometrySrid, s10);
    }
    
    private void schemata(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s) {
        final String name = this.database.getMainSchema().getName();
        final String name2 = this.database.getCompareMode().getName();
        for (final Schema schema : this.database.getAllSchemas()) {
            this.add(sessionLocal, list, s, schema.getName(), this.identifier(schema.getOwner().getName()), s, name, "Unicode", null, name2, schema.getComment());
        }
    }
    
    private void sequences(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final Sequence sequence : iterator.next().getAllSequences()) {
                if (sequence.getBelongsToTable()) {
                    continue;
                }
                final String name = sequence.getName();
                if (!this.checkIndex(sessionLocal, name, value, value2)) {
                    continue;
                }
                this.sequences(sessionLocal, list, s, sequence, name);
            }
        }
    }
    
    private void sequences(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final Sequence sequence, final String s2) {
        final DataTypeInformation value = DataTypeInformation.valueOf(sequence.getDataType());
        final Sequence.Cycle cycle = sequence.getCycle();
        this.add(sessionLocal, list, s, sequence.getSchema().getName(), s2, value.dataType, ValueInteger.get(sequence.getEffectivePrecision()), value.numericPrecisionRadix, value.numericScale, ValueBigint.get(sequence.getStartValue()), ValueBigint.get(sequence.getMinValue()), ValueBigint.get(sequence.getMaxValue()), ValueBigint.get(sequence.getIncrement()), cycle.isCycle() ? "YES" : "NO", value.declaredDataType, value.declaredNumericPrecision, value.declaredNumericScale, (cycle != Sequence.Cycle.EXHAUSTED) ? ValueBigint.get(sequence.getBaseValue()) : null, ValueBigint.get(sequence.getCacheSize()), sequence.getComment());
    }
    
    private void tables(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final Table table : iterator.next().getAllTablesAndViews(sessionLocal)) {
                final String name = table.getName();
                if (this.checkIndex(sessionLocal, name, value, value2)) {
                    this.tables(sessionLocal, list, s, table, name);
                }
            }
        }
        for (final Table table2 : sessionLocal.getLocalTempTables()) {
            final String name2 = table2.getName();
            if (this.checkIndex(sessionLocal, name2, value, value2)) {
                this.tables(sessionLocal, list, s, table2, name2);
            }
        }
    }
    
    private void tables(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final Table table, final String s2) {
        if (this.hideTable(table, sessionLocal)) {
            return;
        }
        String s3;
        String s4 = null;
        if (table.isTemporary()) {
            s3 = (table.getOnCommitTruncate() ? "DELETE" : (table.getOnCommitDrop() ? "DROP" : "PRESERVE"));
            s4 = (table.isGlobalTemporary() ? "GLOBAL TEMPORARY" : "LOCAL TEMPORARY");
        }
        else {
            s3 = null;
            switch (table.getTableType()) {
                case TABLE_LINK: {
                    s4 = "TABLE LINK";
                    break;
                }
                case EXTERNAL_TABLE_ENGINE: {
                    s4 = "EXTERNAL";
                    break;
                }
                default: {
                    s4 = (table.isPersistIndexes() ? "CACHED" : "MEMORY");
                    break;
                }
            }
        }
        final long maxDataModificationId = table.getMaxDataModificationId();
        this.add(sessionLocal, list, s, table.getSchema().getName(), s2, table.getSQLTableType(), table.isInsertable() ? "YES" : "NO", s3, s4, table.getComment(), (maxDataModificationId != Long.MAX_VALUE) ? ValueBigint.get(maxDataModificationId) : null, table.getClass().getName(), ValueBigint.get(table.getRowCountApproximation(sessionLocal)));
    }
    
    private void tableConstraints(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final Constraint constraint : iterator.next().getAllConstraints()) {
                final Constraint.Type constraintType = constraint.getConstraintType();
                if (constraintType == Constraint.Type.DOMAIN) {
                    continue;
                }
                final Table table = constraint.getTable();
                if (this.hideTable(table, sessionLocal)) {
                    continue;
                }
                final String name = table.getName();
                if (!this.checkIndex(sessionLocal, name, value, value2)) {
                    continue;
                }
                this.tableConstraints(sessionLocal, list, s, constraint, constraintType, table, name);
            }
        }
    }
    
    private void tableConstraints(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final Constraint constraint, final Constraint.Type type, final Table table, final String s2) {
        final Index index = constraint.getIndex();
        this.add(sessionLocal, list, s, constraint.getSchema().getName(), constraint.getName(), type.getSqlName(), s, table.getSchema().getName(), s2, "NO", "NO", (type != Constraint.Type.REFERENTIAL || (this.database.getReferentialIntegrity() && table.getCheckForeignKeyConstraints() && ((ConstraintReferential)constraint).getRefTable().getCheckForeignKeyConstraints())) ? "YES" : "NO", (index != null) ? s : null, (index != null) ? index.getSchema().getName() : null, (index != null) ? index.getName() : null, constraint.getComment());
    }
    
    private void tablePrivileges(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        for (final Right right : this.database.getAllRights()) {
            final DbObject grantedObject = right.getGrantedObject();
            if (!(grantedObject instanceof Table)) {
                continue;
            }
            final Table table = (Table)grantedObject;
            if (this.hideTable(table, sessionLocal)) {
                continue;
            }
            if (!this.checkIndex(sessionLocal, table.getName(), value, value2)) {
                continue;
            }
            this.addPrivileges(sessionLocal, list, right.getGrantee(), s, table, null, right.getRightMask());
        }
    }
    
    private void triggers(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final TriggerObject triggerObject : iterator.next().getAllTriggers()) {
                final Table table = triggerObject.getTable();
                final String name = table.getName();
                if (!this.checkIndex(sessionLocal, name, value, value2)) {
                    continue;
                }
                final int typeMask = triggerObject.getTypeMask();
                if ((typeMask & 0x1) != 0x0) {
                    this.triggers(sessionLocal, list, s, triggerObject, "INSERT", table, name);
                }
                if ((typeMask & 0x2) != 0x0) {
                    this.triggers(sessionLocal, list, s, triggerObject, "UPDATE", table, name);
                }
                if ((typeMask & 0x4) != 0x0) {
                    this.triggers(sessionLocal, list, s, triggerObject, "DELETE", table, name);
                }
                if ((typeMask & 0x8) == 0x0) {
                    continue;
                }
                this.triggers(sessionLocal, list, s, triggerObject, "SELECT", table, name);
            }
        }
    }
    
    private void triggers(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final TriggerObject triggerObject, final String s2, final Table table, final String s3) {
        this.add(sessionLocal, list, s, triggerObject.getSchema().getName(), triggerObject.getName(), s2, s, table.getSchema().getName(), s3, triggerObject.isRowBased() ? "ROW" : "STATEMENT", triggerObject.isInsteadOf() ? "INSTEAD OF" : (triggerObject.isBefore() ? "BEFORE" : "AFTER"), ValueBoolean.get(triggerObject.isOnRollback()), triggerObject.getTriggerClassName(), ValueInteger.get(triggerObject.getQueueSize()), ValueBoolean.get(triggerObject.isNoWait()), triggerObject.getComment());
    }
    
    private void views(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final Table table : iterator.next().getAllTablesAndViews(sessionLocal)) {
                if (table.isView()) {
                    final String name = table.getName();
                    if (!this.checkIndex(sessionLocal, name, value, value2)) {
                        continue;
                    }
                    this.views(sessionLocal, list, s, table, name);
                }
            }
        }
        for (final Table table2 : sessionLocal.getLocalTempTables()) {
            if (table2.isView()) {
                final String name2 = table2.getName();
                if (!this.checkIndex(sessionLocal, name2, value, value2)) {
                    continue;
                }
                this.views(sessionLocal, list, s, table2, name2);
            }
        }
    }
    
    private void views(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final Table table, final String s2) {
        String s3 = "VALID";
        String querySQL;
        if (table instanceof TableView) {
            final TableView tableView = (TableView)table;
            querySQL = tableView.getQuerySQL();
            if (tableView.isInvalid()) {
                s3 = "INVALID";
            }
        }
        else {
            querySQL = null;
        }
        int n = 0;
        final ArrayList<TriggerObject> triggers = table.getTriggers();
        if (triggers != null) {
            for (final TriggerObject triggerObject : triggers) {
                if (triggerObject.isInsteadOf()) {
                    n |= triggerObject.getTypeMask();
                }
            }
        }
        this.add(sessionLocal, list, s, table.getSchema().getName(), s2, querySQL, "NONE", "NO", "NO", ((n & 0x2) != 0x0) ? "YES" : "NO", ((n & 0x4) != 0x0) ? "YES" : "NO", ((n & 0x1) != 0x0) ? "YES" : "NO", s3, table.getComment());
    }
    
    private void constants(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s) {
        final String name = this.database.getMainSchema().getName();
        final String name2 = this.database.getCompareMode().getName();
        final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
        while (iterator.hasNext()) {
            for (final Constant constant : iterator.next().getAllConstants()) {
                final String name3 = constant.getName();
                if (!this.checkIndex(sessionLocal, name3, value, value2)) {
                    continue;
                }
                this.constants(sessionLocal, list, s, name, name2, constant, name3);
            }
        }
    }
    
    private void constants(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final String s2, final String s3, final Constant constant, final String s4) {
        final ValueExpression value = constant.getValue();
        final DataTypeInformation value2 = DataTypeInformation.valueOf(value.getType());
        String s5;
        String s6;
        String s7;
        String s8;
        if (value2.hasCharsetAndCollation) {
            s5 = s;
            s6 = s2;
            s7 = "Unicode";
            s8 = s3;
        }
        else {
            s6 = (s5 = (s7 = (s8 = null)));
        }
        this.add(sessionLocal, list, s, constant.getSchema().getName(), s4, value.getSQL(0), value2.dataType, value2.characterPrecision, value2.characterPrecision, s5, s6, s7, s5, s6, s8, value2.numericPrecision, value2.numericPrecisionRadix, value2.numericScale, value2.datetimePrecision, value2.intervalType, value2.intervalPrecision, value2.maximumCardinality, "TYPE", value2.declaredDataType, value2.declaredNumericPrecision, value2.declaredNumericScale, value2.geometryType, value2.geometrySrid, constant.getComment());
    }
    
    private void enumValues(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final String s2, final String s3, final String s4, final String s5, final TypeInfo typeInfo) {
        final ExtTypeInfoEnum extTypeInfoEnum = (ExtTypeInfoEnum)typeInfo.getExtTypeInfo();
        if (extTypeInfoEnum == null) {
            return;
        }
        for (int i = 0, n = sessionLocal.zeroBasedEnums() ? 0 : 1; i < extTypeInfoEnum.getCount(); ++i, ++n) {
            this.add(sessionLocal, list, s, s2, s3, s4, s5, extTypeInfoEnum.getEnumerator(i), ValueInteger.get(n));
        }
    }
    
    private void indexes(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list, final String s, final boolean b) {
        if (value != null && value.equals(value2)) {
            final String string = value.getString();
            if (string == null) {
                return;
            }
            final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
            while (iterator.hasNext()) {
                final Table tableOrViewByName = iterator.next().getTableOrViewByName(sessionLocal, string);
                if (tableOrViewByName != null) {
                    this.indexes(sessionLocal, list, s, b, tableOrViewByName, tableOrViewByName.getName());
                }
            }
            final Table localTempTable = sessionLocal.findLocalTempTable(string);
            if (localTempTable != null) {
                this.indexes(sessionLocal, list, s, b, localTempTable, localTempTable.getName());
            }
        }
        else {
            final Iterator<Schema> iterator2 = this.database.getAllSchemas().iterator();
            while (iterator2.hasNext()) {
                for (final Table table : iterator2.next().getAllTablesAndViews(sessionLocal)) {
                    final String name = table.getName();
                    if (this.checkIndex(sessionLocal, name, value, value2)) {
                        this.indexes(sessionLocal, list, s, b, table, name);
                    }
                }
            }
            for (final Table table2 : sessionLocal.getLocalTempTables()) {
                final String name2 = table2.getName();
                if (this.checkIndex(sessionLocal, name2, value, value2)) {
                    this.indexes(sessionLocal, list, s, b, table2, name2);
                }
            }
        }
    }
    
    private void indexes(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final boolean b, final Table table, final String s2) {
        if (this.hideTable(table, sessionLocal)) {
            return;
        }
        final ArrayList<Index> indexes = table.getIndexes();
        if (indexes == null) {
            return;
        }
        for (final Index index : indexes) {
            if (index.getCreateSQL() == null) {
                continue;
            }
            if (b) {
                this.indexColumns(sessionLocal, list, s, table, s2, index);
            }
            else {
                this.indexes(sessionLocal, list, s, table, s2, index);
            }
        }
    }
    
    private void indexes(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final Table table, final String s2, final Index index) {
        this.add(sessionLocal, list, s, index.getSchema().getName(), index.getName(), s, table.getSchema().getName(), s2, index.getIndexType().getSQL(), ValueBoolean.get(index.getIndexType().getBelongsToConstraint()), index.getComment(), index.getClass().getName());
    }
    
    private void indexColumns(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s, final Table table, final String s2, final Index index) {
        final IndexColumn[] indexColumns = index.getIndexColumns();
        final int uniqueColumnCount = index.getUniqueColumnCount();
        int i = 0;
        while (i < indexColumns.length) {
            final IndexColumn indexColumn = indexColumns[i];
            final int sortType = indexColumn.sortType;
            this.add(sessionLocal, list, s, index.getSchema().getName(), index.getName(), s, table.getSchema().getName(), s2, indexColumn.column.getName(), ValueInteger.get(++i), ((sortType & 0x1) == 0x0) ? "ASC" : "DESC", ((sortType & 0x2) != 0x0) ? "FIRST" : (((sortType & 0x4) != 0x0) ? "LAST" : null), ValueBoolean.get(i <= uniqueColumnCount));
        }
    }
    
    private void inDoubt(final SessionLocal sessionLocal, final ArrayList<Row> list) {
        if (sessionLocal.getUser().isAdmin()) {
            final ArrayList<InDoubtTransaction> inDoubtTransactions = this.database.getInDoubtTransactions();
            if (inDoubtTransactions != null) {
                for (final InDoubtTransaction inDoubtTransaction : inDoubtTransactions) {
                    this.add(sessionLocal, list, inDoubtTransaction.getTransactionName(), inDoubtTransaction.getStateDescription());
                }
            }
        }
    }
    
    private void locks(final SessionLocal sessionLocal, final ArrayList<Row> list) {
        if (sessionLocal.getUser().isAdmin()) {
            final SessionLocal[] sessions = this.database.getSessions(false);
            for (int length = sessions.length, i = 0; i < length; ++i) {
                this.locks(sessionLocal, list, sessions[i]);
            }
        }
        else {
            this.locks(sessionLocal, list, sessionLocal);
        }
    }
    
    private void locks(final SessionLocal sessionLocal, final ArrayList<Row> list, final SessionLocal sessionLocal2) {
        for (final Table table : sessionLocal2.getLocks()) {
            this.add(sessionLocal, list, table.getSchema().getName(), table.getName(), ValueInteger.get(sessionLocal2.getId()), table.isLockedExclusivelyBy(sessionLocal2) ? "WRITE" : "READ");
        }
    }
    
    private void queryStatistics(final SessionLocal sessionLocal, final ArrayList<Row> list) {
        final QueryStatisticsData queryStatisticsData = this.database.getQueryStatisticsData();
        if (queryStatisticsData != null) {
            for (final QueryStatisticsData.QueryEntry queryEntry : queryStatisticsData.getQueries()) {
                this.add(sessionLocal, list, queryEntry.sqlStatement, ValueInteger.get(queryEntry.count), ValueDouble.get(queryEntry.executionTimeMinNanos / 1000000.0), ValueDouble.get(queryEntry.executionTimeMaxNanos / 1000000.0), ValueDouble.get(queryEntry.executionTimeCumulativeNanos / 1000000.0), ValueDouble.get(queryEntry.executionTimeMeanNanos / 1000000.0), ValueDouble.get(queryEntry.getExecutionTimeStandardDeviation() / 1000000.0), ValueBigint.get(queryEntry.rowCountMin), ValueBigint.get(queryEntry.rowCountMax), ValueBigint.get(queryEntry.rowCountCumulative), ValueDouble.get(queryEntry.rowCountMean), ValueDouble.get(queryEntry.getRowCountStandardDeviation()));
            }
        }
    }
    
    private void rights(final SessionLocal sessionLocal, final Value value, final Value value2, final ArrayList<Row> list) {
        if (!sessionLocal.getUser().isAdmin()) {
            return;
        }
        for (final Right right : this.database.getAllRights()) {
            final Role grantedRole = right.getGrantedRole();
            final DbObject grantee = right.getGrantee();
            final String s = (grantee.getType() == 2) ? "USER" : "ROLE";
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
                final String s2 = (schemaObject != null) ? schemaObject.getName() : "";
                final String s3 = (schema != null) ? schema.getName() : "";
                if (!this.checkIndex(sessionLocal, s2, value, value2)) {
                    continue;
                }
                this.add(sessionLocal, list, this.identifier(grantee.getName()), s, null, right.getRights(), s3, s2);
            }
            else {
                this.add(sessionLocal, list, this.identifier(grantee.getName()), s, this.identifier(grantedRole.getName()), null, null, null);
            }
        }
    }
    
    private void roles(final SessionLocal sessionLocal, final ArrayList<Row> list) {
        final boolean admin = sessionLocal.getUser().isAdmin();
        for (final RightOwner rightOwner : this.database.getAllUsersAndRoles()) {
            if (rightOwner instanceof Role) {
                final Role role = (Role)rightOwner;
                if (!admin && !sessionLocal.getUser().isRoleGranted(role)) {
                    continue;
                }
                this.add(sessionLocal, list, this.identifier(role.getName()), role.getComment());
            }
        }
    }
    
    private void sessions(final SessionLocal sessionLocal, final ArrayList<Row> list) {
        if (sessionLocal.getUser().isAdmin()) {
            final SessionLocal[] sessions = this.database.getSessions(false);
            for (int length = sessions.length, i = 0; i < length; ++i) {
                this.sessions(sessionLocal, list, sessions[i]);
            }
        }
        else {
            this.sessions(sessionLocal, list, sessionLocal);
        }
    }
    
    private void sessions(final SessionLocal sessionLocal, final ArrayList<Row> list, final SessionLocal sessionLocal2) {
        final NetworkConnectionInfo networkConnectionInfo = sessionLocal2.getNetworkConnectionInfo();
        final Command currentCommand = sessionLocal2.getCurrentCommand();
        final int blockingSessionId = sessionLocal2.getBlockingSessionId();
        this.add(sessionLocal, list, ValueInteger.get(sessionLocal2.getId()), sessionLocal2.getUser().getName(), (networkConnectionInfo == null) ? null : networkConnectionInfo.getServer(), (networkConnectionInfo == null) ? null : networkConnectionInfo.getClient(), (networkConnectionInfo == null) ? null : networkConnectionInfo.getClientInfo(), sessionLocal2.getSessionStart(), sessionLocal.getIsolationLevel().getSQL(), (currentCommand == null) ? null : currentCommand.toString(), (currentCommand == null) ? null : sessionLocal2.getCommandStartOrEnd(), ValueBoolean.get(sessionLocal2.hasPendingTransaction()), String.valueOf(sessionLocal2.getState()), (blockingSessionId == 0) ? null : ValueInteger.get(blockingSessionId), (sessionLocal2.getState() == SessionLocal.State.SLEEP) ? sessionLocal2.getCommandStartOrEnd() : null);
    }
    
    private void sessionState(final SessionLocal sessionLocal, final ArrayList<Row> list) {
        for (final String s : sessionLocal.getVariableNames()) {
            final Value variable = sessionLocal.getVariable(s);
            final StringBuilder append = new StringBuilder().append("SET @").append(s).append(' ');
            variable.getSQL(append, 0);
            this.add(sessionLocal, list, "@" + s, append.toString());
        }
        for (final Table table : sessionLocal.getLocalTempTables()) {
            this.add(sessionLocal, list, "TABLE " + table.getName(), table.getCreateSQL());
        }
        final String[] schemaSearchPath = sessionLocal.getSchemaSearchPath();
        if (schemaSearchPath != null && schemaSearchPath.length > 0) {
            final StringBuilder sb = new StringBuilder("SET SCHEMA_SEARCH_PATH ");
            for (int j = 0; j < schemaSearchPath.length; ++j) {
                if (j > 0) {
                    sb.append(", ");
                }
                StringUtils.quoteIdentifier(sb, schemaSearchPath[j]);
            }
            this.add(sessionLocal, list, "SCHEMA_SEARCH_PATH", sb.toString());
        }
        final String currentSchemaName = sessionLocal.getCurrentSchemaName();
        if (currentSchemaName != null) {
            this.add(sessionLocal, list, "SCHEMA", StringUtils.quoteIdentifier(new StringBuilder("SET SCHEMA "), currentSchemaName).toString());
        }
        final TimeZoneProvider currentTimeZone = sessionLocal.currentTimeZone();
        if (!currentTimeZone.equals(DateTimeUtils.getTimeZone())) {
            this.add(sessionLocal, list, "TIME ZONE", StringUtils.quoteStringSQL(new StringBuilder("SET TIME ZONE "), currentTimeZone.getId()).toString());
        }
    }
    
    private void settings(final SessionLocal sessionLocal, final ArrayList<Row> list) {
        for (final Setting setting : this.database.getAllSettings()) {
            String s = setting.getStringValue();
            if (s == null) {
                s = Integer.toString(setting.getIntValue());
            }
            this.add(sessionLocal, list, this.identifier(setting.getName()), s);
        }
        this.add(sessionLocal, list, "info.BUILD_ID", "214");
        this.add(sessionLocal, list, "info.VERSION_MAJOR", "2");
        this.add(sessionLocal, list, "info.VERSION_MINOR", "1");
        this.add(sessionLocal, list, "info.VERSION", Constants.FULL_VERSION);
        if (sessionLocal.getUser().isAdmin()) {
            for (final String str : new String[] { "java.runtime.version", "java.vm.name", "java.vendor", "os.name", "os.arch", "os.version", "sun.os.patch.level", "file.separator", "path.separator", "line.separator", "user.country", "user.language", "user.variant", "file.encoding" }) {
                this.add(sessionLocal, list, "property." + str, Utils.getProperty(str, ""));
            }
        }
        this.add(sessionLocal, list, "DEFAULT_NULL_ORDERING", this.database.getDefaultNullOrdering().name());
        this.add(sessionLocal, list, "EXCLUSIVE", (this.database.getExclusiveSession() == null) ? "FALSE" : "TRUE");
        this.add(sessionLocal, list, "MODE", this.database.getMode().getName());
        this.add(sessionLocal, list, "QUERY_TIMEOUT", Integer.toString(sessionLocal.getQueryTimeout()));
        this.add(sessionLocal, list, "TIME ZONE", sessionLocal.currentTimeZone().getId());
        this.add(sessionLocal, list, "TRUNCATE_LARGE_LENGTH", sessionLocal.isTruncateLargeLength() ? "TRUE" : "FALSE");
        this.add(sessionLocal, list, "VARIABLE_BINARY", sessionLocal.isVariableBinary() ? "TRUE" : "FALSE");
        this.add(sessionLocal, list, "OLD_INFORMATION_SCHEMA", sessionLocal.isOldInformationSchema() ? "TRUE" : "FALSE");
        final BitSet nonKeywords = sessionLocal.getNonKeywords();
        if (nonKeywords != null) {
            this.add(sessionLocal, list, "NON_KEYWORDS", Parser.formatNonKeywords(nonKeywords));
        }
        this.add(sessionLocal, list, "RETENTION_TIME", Integer.toString(this.database.getRetentionTime()));
        for (final Map.Entry<String, String> entry : this.database.getSettings().getSortedSettings()) {
            this.add(sessionLocal, list, entry.getKey(), entry.getValue());
        }
        final MVStore mvStore = this.database.getStore().getMvStore();
        final FileStore fileStore = mvStore.getFileStore();
        if (fileStore != null) {
            this.add(sessionLocal, list, "info.FILE_WRITE", Long.toString(fileStore.getWriteCount()));
            this.add(sessionLocal, list, "info.FILE_WRITE_BYTES", Long.toString(fileStore.getWriteBytes()));
            this.add(sessionLocal, list, "info.FILE_READ", Long.toString(fileStore.getReadCount()));
            this.add(sessionLocal, list, "info.FILE_READ_BYTES", Long.toString(fileStore.getReadBytes()));
            this.add(sessionLocal, list, "info.UPDATE_FAILURE_PERCENT", String.format(Locale.ENGLISH, "%.2f%%", 100.0 * mvStore.getUpdateFailureRatio()));
            this.add(sessionLocal, list, "info.FILL_RATE", Integer.toString(mvStore.getFillRate()));
            this.add(sessionLocal, list, "info.CHUNKS_FILL_RATE", Integer.toString(mvStore.getChunksFillRate()));
            this.add(sessionLocal, list, "info.CHUNKS_FILL_RATE_RW", Integer.toString(mvStore.getRewritableChunksFillRate()));
            try {
                this.add(sessionLocal, list, "info.FILE_SIZE", Long.toString(fileStore.getFile().size()));
            }
            catch (final IOException ex) {}
            this.add(sessionLocal, list, "info.CHUNK_COUNT", Long.toString(mvStore.getChunkCount()));
            this.add(sessionLocal, list, "info.PAGE_COUNT", Long.toString(mvStore.getPageCount()));
            this.add(sessionLocal, list, "info.PAGE_COUNT_LIVE", Long.toString(mvStore.getLivePageCount()));
            this.add(sessionLocal, list, "info.PAGE_SIZE", Integer.toString(mvStore.getPageSplitSize()));
            this.add(sessionLocal, list, "info.CACHE_MAX_SIZE", Integer.toString(mvStore.getCacheSize()));
            this.add(sessionLocal, list, "info.CACHE_SIZE", Integer.toString(mvStore.getCacheSizeUsed()));
            this.add(sessionLocal, list, "info.CACHE_HIT_RATIO", Integer.toString(mvStore.getCacheHitRatio()));
            this.add(sessionLocal, list, "info.TOC_CACHE_HIT_RATIO", Integer.toString(mvStore.getTocCacheHitRatio()));
            this.add(sessionLocal, list, "info.LEAF_RATIO", Integer.toString(mvStore.getLeafRatio()));
        }
    }
    
    private void synonyms(final SessionLocal sessionLocal, final ArrayList<Row> list, final String s) {
        for (final TableSynonym tableSynonym : this.database.getAllSynonyms()) {
            this.add(sessionLocal, list, s, tableSynonym.getSchema().getName(), tableSynonym.getName(), tableSynonym.getSynonymForName(), tableSynonym.getSynonymForSchema().getName(), "SYNONYM", "VALID", tableSynonym.getComment());
        }
    }
    
    private void users(final SessionLocal sessionLocal, final ArrayList<Row> list) {
        final User user = sessionLocal.getUser();
        if (user.isAdmin()) {
            for (final RightOwner rightOwner : this.database.getAllUsersAndRoles()) {
                if (rightOwner instanceof User) {
                    this.users(sessionLocal, list, (User)rightOwner);
                }
            }
        }
        else {
            this.users(sessionLocal, list, user);
        }
    }
    
    private void users(final SessionLocal sessionLocal, final ArrayList<Row> list, final User user) {
        this.add(sessionLocal, list, this.identifier(user.getName()), ValueBoolean.get(user.isAdmin()), user.getComment());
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
            this.add(sessionLocal, list, null, this.identifier(dbObject.getName()), s, table.getSchema().getName(), table.getName(), s3, s4, "NO");
        }
        else {
            this.add(sessionLocal, list, null, this.identifier(dbObject.getName()), s, table.getSchema().getName(), table.getName(), s2, s3, s4);
        }
    }
    
    @Override
    public long getMaxDataModificationId() {
        switch (this.type) {
            case 15:
            case 25:
            case 26:
            case 30:
            case 31:
            case 32: {
                return Long.MAX_VALUE;
            }
            default: {
                return this.database.getModificationDataId();
            }
        }
    }
    
    @Override
    public boolean isView() {
        return this.isView;
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return this.getRowCount(sessionLocal, false);
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return this.getRowCount(sessionLocal, true);
    }
    
    private long getRowCount(final SessionLocal sessionLocal, final boolean b) {
        switch (this.type) {
            case 0: {
                return 1L;
            }
            case 2: {
                final Locale[] collationLocales = CompareMode.getCollationLocales(b);
                if (collationLocales != null) {
                    return collationLocales.length + 1;
                }
                break;
            }
            case 14: {
                return sessionLocal.getDatabase().getAllSchemas().size();
            }
            case 25: {
                if (sessionLocal.getUser().isAdmin()) {
                    final ArrayList<InDoubtTransaction> inDoubtTransactions = sessionLocal.getDatabase().getInDoubtTransactions();
                    if (inDoubtTransactions != null) {
                        return inDoubtTransactions.size();
                    }
                }
                return 0L;
            }
            case 29: {
                if (sessionLocal.getUser().isAdmin()) {
                    long n = 0L;
                    final Iterator<RightOwner> iterator = sessionLocal.getDatabase().getAllUsersAndRoles().iterator();
                    while (iterator.hasNext()) {
                        if (iterator.next() instanceof Role) {
                            ++n;
                        }
                    }
                    return n;
                }
                break;
            }
            case 30: {
                if (sessionLocal.getUser().isAdmin()) {
                    return sessionLocal.getDatabase().getSessionCount();
                }
                return 1L;
            }
            case 34: {
                if (sessionLocal.getUser().isAdmin()) {
                    long n2 = 0L;
                    final Iterator<RightOwner> iterator2 = sessionLocal.getDatabase().getAllUsersAndRoles().iterator();
                    while (iterator2.hasNext()) {
                        if (iterator2.next() instanceof User) {
                            ++n2;
                        }
                    }
                    return n2;
                }
                return 1L;
            }
        }
        if (b) {
            return 1000L;
        }
        throw DbException.getInternalError(this.toString());
    }
    
    @Override
    public boolean canGetRowCount(final SessionLocal sessionLocal) {
        switch (this.type) {
            case 0:
            case 2:
            case 14:
            case 25:
            case 30:
            case 34: {
                return true;
            }
            case 29: {
                if (sessionLocal.getUser().isAdmin()) {
                    return true;
                }
                break;
            }
        }
        return false;
    }
    
    static final class DataTypeInformation
    {
        static final DataTypeInformation NULL;
        final String dataType;
        final Value characterPrecision;
        final Value numericPrecision;
        final Value numericPrecisionRadix;
        final Value numericScale;
        final Value datetimePrecision;
        final Value intervalPrecision;
        final Value intervalType;
        final Value maximumCardinality;
        final boolean hasCharsetAndCollation;
        final String declaredDataType;
        final Value declaredNumericPrecision;
        final Value declaredNumericScale;
        final String geometryType;
        final Value geometrySrid;
        
        static DataTypeInformation valueOf(final TypeInfo typeInfo) {
            final int valueType = typeInfo.getValueType();
            String typeName = Value.getTypeName(valueType);
            Value value = null;
            Value value2 = null;
            Value value3 = null;
            Value value4 = null;
            Value value5 = null;
            Value value6 = null;
            Value value7 = null;
            String string = null;
            boolean b = false;
            String s = null;
            Value value8 = null;
            Value value9 = null;
            String string2 = null;
            Value value10 = null;
            switch (valueType) {
                case 1:
                case 2:
                case 3:
                case 4: {
                    b = true;
                }
                case 5:
                case 6:
                case 7:
                case 35:
                case 38: {
                    value = ValueBigint.get(typeInfo.getPrecision());
                    break;
                }
                case 9:
                case 10:
                case 11:
                case 12: {
                    value2 = ValueInteger.get(MathUtils.convertLongToInt(typeInfo.getPrecision()));
                    value3 = ValueInteger.get(0);
                    value4 = ValueInteger.get(2);
                    s = typeName;
                    break;
                }
                case 13: {
                    value2 = ValueInteger.get(MathUtils.convertLongToInt(typeInfo.getPrecision()));
                    value3 = ValueInteger.get(typeInfo.getScale());
                    value4 = ValueInteger.get(10);
                    s = ((typeInfo.getExtTypeInfo() != null) ? "DECIMAL" : "NUMERIC");
                    if (typeInfo.getDeclaredPrecision() >= 0L) {
                        value8 = value2;
                    }
                    if (typeInfo.getDeclaredScale() >= 0) {
                        value9 = value3;
                        break;
                    }
                    break;
                }
                case 14:
                case 15: {
                    value2 = ValueInteger.get(MathUtils.convertLongToInt(typeInfo.getPrecision()));
                    value4 = ValueInteger.get(2);
                    final long declaredPrecision = typeInfo.getDeclaredPrecision();
                    if (declaredPrecision < 0L) {
                        s = typeName;
                        break;
                    }
                    s = "FLOAT";
                    if (declaredPrecision > 0L) {
                        value8 = ValueInteger.get((int)declaredPrecision);
                        break;
                    }
                    break;
                }
                case 16: {
                    value2 = ValueInteger.get(MathUtils.convertLongToInt(typeInfo.getPrecision()));
                    value4 = ValueInteger.get(10);
                    s = typeName;
                    if (typeInfo.getDeclaredPrecision() >= 0L) {
                        value8 = value2;
                        break;
                    }
                    break;
                }
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34: {
                    string = IntervalQualifier.valueOf(valueType - 22).toString();
                    typeName = "INTERVAL";
                    value6 = ValueInteger.get(MathUtils.convertLongToInt(typeInfo.getPrecision()));
                }
                case 17:
                case 18:
                case 19:
                case 20:
                case 21: {
                    value5 = ValueInteger.get(typeInfo.getScale());
                    break;
                }
                case 37: {
                    final ExtTypeInfoGeometry extTypeInfoGeometry = (ExtTypeInfoGeometry)typeInfo.getExtTypeInfo();
                    if (extTypeInfoGeometry != null) {
                        final int type = extTypeInfoGeometry.getType();
                        if (type != 0) {
                            string2 = EWKTUtils.formatGeometryTypeAndDimensionSystem(new StringBuilder(), type).toString();
                        }
                        final Integer srid = extTypeInfoGeometry.getSrid();
                        if (srid != null) {
                            value10 = ValueInteger.get(srid);
                        }
                        break;
                    }
                    break;
                }
                case 40: {
                    value7 = ValueInteger.get(MathUtils.convertLongToInt(typeInfo.getPrecision()));
                    break;
                }
            }
            return new DataTypeInformation(typeName, value, value2, value4, value3, value5, value6, (string != null) ? ValueVarchar.get(string) : ValueNull.INSTANCE, value7, b, s, value8, value9, string2, value10);
        }
        
        private DataTypeInformation(final String dataType, final Value characterPrecision, final Value numericPrecision, final Value numericPrecisionRadix, final Value numericScale, final Value datetimePrecision, final Value intervalPrecision, final Value intervalType, final Value maximumCardinality, final boolean hasCharsetAndCollation, final String declaredDataType, final Value declaredNumericPrecision, final Value declaredNumericScale, final String geometryType, final Value geometrySrid) {
            this.dataType = dataType;
            this.characterPrecision = characterPrecision;
            this.numericPrecision = numericPrecision;
            this.numericPrecisionRadix = numericPrecisionRadix;
            this.numericScale = numericScale;
            this.datetimePrecision = datetimePrecision;
            this.intervalPrecision = intervalPrecision;
            this.intervalType = intervalType;
            this.maximumCardinality = maximumCardinality;
            this.hasCharsetAndCollation = hasCharsetAndCollation;
            this.declaredDataType = declaredDataType;
            this.declaredNumericPrecision = declaredNumericPrecision;
            this.declaredNumericScale = declaredNumericScale;
            this.geometryType = geometryType;
            this.geometrySrid = geometrySrid;
        }
        
        static {
            NULL = new DataTypeInformation(null, null, null, null, null, null, null, null, null, false, null, null, null, null, null);
        }
    }
}
