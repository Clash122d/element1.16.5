// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc.meta;

import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintActionType;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintReferential;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintUnique;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.Right;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.TableSynonym;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import java.util.Arrays;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter2;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.CompareLike;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.schema.FunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.schema.UserDefinedFunction;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.result.SimpleResult;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Help;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.mode.DefaultNullOrdering;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueSmallint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public final class DatabaseMetaLocal extends DatabaseMetaLocalBase
{
    private static final Value YES;
    private static final Value NO;
    private static final ValueSmallint BEST_ROW_SESSION;
    private static final ValueSmallint BEST_ROW_NOT_PSEUDO;
    private static final ValueInteger COLUMN_NO_NULLS;
    private static final ValueSmallint COLUMN_NO_NULLS_SMALL;
    private static final ValueInteger COLUMN_NULLABLE;
    private static final ValueSmallint COLUMN_NULLABLE_UNKNOWN_SMALL;
    private static final ValueSmallint IMPORTED_KEY_CASCADE;
    private static final ValueSmallint IMPORTED_KEY_RESTRICT;
    private static final ValueSmallint IMPORTED_KEY_DEFAULT;
    private static final ValueSmallint IMPORTED_KEY_SET_NULL;
    private static final ValueSmallint IMPORTED_KEY_NOT_DEFERRABLE;
    private static final ValueSmallint PROCEDURE_COLUMN_IN;
    private static final ValueSmallint PROCEDURE_COLUMN_RETURN;
    private static final ValueSmallint PROCEDURE_NO_RESULT;
    private static final ValueSmallint PROCEDURE_RETURNS_RESULT;
    private static final ValueSmallint TABLE_INDEX_HASHED;
    private static final ValueSmallint TABLE_INDEX_OTHER;
    private static final String[] TABLE_TYPES;
    private static final ValueSmallint TYPE_NULLABLE;
    private static final ValueSmallint TYPE_SEARCHABLE;
    private static final Value NO_USAGE_RESTRICTIONS;
    private final SessionLocal session;
    
    public DatabaseMetaLocal(final SessionLocal session) {
        this.session = session;
    }
    
    @Override
    public final DefaultNullOrdering defaultNullOrdering() {
        return this.session.getDatabase().getDefaultNullOrdering();
    }
    
    @Override
    public String getSQLKeywords() {
        final StringBuilder append = new StringBuilder(103).append("CURRENT_CATALOG,CURRENT_SCHEMA,GROUPS,IF,ILIKE,KEY,");
        final Mode mode = this.session.getMode();
        if (mode.limit) {
            append.append("LIMIT,");
        }
        if (mode.minusIsExcept) {
            append.append("MINUS,");
        }
        append.append("OFFSET,QUALIFY,REGEXP,ROWNUM,");
        if (mode.topInSelect || mode.topInDML) {
            append.append("TOP,");
        }
        return append.append("_ROWID_").toString();
    }
    
    @Override
    public String getNumericFunctions() {
        return this.getFunctions("Functions (Numeric)");
    }
    
    @Override
    public String getStringFunctions() {
        return this.getFunctions("Functions (String)");
    }
    
    @Override
    public String getSystemFunctions() {
        return this.getFunctions("Functions (System)");
    }
    
    @Override
    public String getTimeDateFunctions() {
        return this.getFunctions("Functions (Time and Date)");
    }
    
    private String getFunctions(final String anObject) {
        this.checkClosed();
        final StringBuilder sb = new StringBuilder();
        try {
            final ResultSet table = Help.getTable();
            while (table.next()) {
                if (table.getString(1).trim().equals(anObject)) {
                    if (sb.length() != 0) {
                        sb.append(',');
                    }
                    final String trim = table.getString(2).trim();
                    final int index = trim.indexOf(32);
                    if (index >= 0) {
                        StringUtils.trimSubstring(sb, trim, 0, index);
                    }
                    else {
                        sb.append(trim);
                    }
                }
            }
        }
        catch (final Exception ex) {
            throw DbException.convert(ex);
        }
        return sb.toString();
    }
    
    @Override
    public String getSearchStringEscape() {
        return this.session.getDatabase().getSettings().defaultEscape;
    }
    
    @Override
    public ResultInterface getProcedures(final String s, final String s2, final String s3) {
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("PROCEDURE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PROCEDURE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PROCEDURE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("RESERVED1", TypeInfo.TYPE_NULL);
        simpleResult.addColumn("RESERVED2", TypeInfo.TYPE_NULL);
        simpleResult.addColumn("RESERVED3", TypeInfo.TYPE_NULL);
        simpleResult.addColumn("REMARKS", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PROCEDURE_TYPE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("SPECIFIC_NAME", TypeInfo.TYPE_VARCHAR);
        if (!this.checkCatalogName(s)) {
            return simpleResult;
        }
        final Value string = this.getString(this.session.getDatabase().getShortName());
        final CompareLike like = this.getLike(s3);
        for (final Schema schema : this.getSchemasForPattern(s2)) {
            final Value string2 = this.getString(schema.getName());
            for (final UserDefinedFunction userDefinedFunction : schema.getAllFunctionsAndAggregates()) {
                final String name = userDefinedFunction.getName();
                if (like != null && !like.test(name)) {
                    continue;
                }
                final Value string3 = this.getString(name);
                if (userDefinedFunction instanceof FunctionAlias) {
                    FunctionAlias.JavaMethod[] javaMethods;
                    try {
                        javaMethods = ((FunctionAlias)userDefinedFunction).getJavaMethods();
                    }
                    catch (final DbException ex) {
                        continue;
                    }
                    for (int i = 0; i < javaMethods.length; ++i) {
                        final TypeInfo dataType = javaMethods[i].getDataType();
                        this.getProceduresAdd(simpleResult, string, string2, string3, userDefinedFunction.getComment(), (dataType == null || dataType.getValueType() != 0) ? DatabaseMetaLocal.PROCEDURE_RETURNS_RESULT : DatabaseMetaLocal.PROCEDURE_NO_RESULT, this.getString(name + '_' + (i + 1)));
                    }
                }
                else {
                    this.getProceduresAdd(simpleResult, string, string2, string3, userDefinedFunction.getComment(), DatabaseMetaLocal.PROCEDURE_RETURNS_RESULT, string3);
                }
            }
        }
        simpleResult.sortRows(new SortOrder(this.session, new int[] { 1, 2, 8 }));
        return simpleResult;
    }
    
    private void getProceduresAdd(final SimpleResult simpleResult, final Value value, final Value value2, final Value value3, final String s, final ValueSmallint valueSmallint, final Value value4) {
        simpleResult.addRow(value, value2, value3, ValueNull.INSTANCE, ValueNull.INSTANCE, ValueNull.INSTANCE, this.getString(s), valueSmallint, value4);
    }
    
    @Override
    public ResultInterface getProcedureColumns(final String s, final String s2, final String s3, final String s4) {
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("PROCEDURE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PROCEDURE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PROCEDURE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("COLUMN_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("COLUMN_TYPE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("DATA_TYPE", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("TYPE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PRECISION", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("LENGTH", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("SCALE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("RADIX", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("NULLABLE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("REMARKS", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("COLUMN_DEF", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("SQL_DATA_TYPE", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("SQL_DATETIME_SUB", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("CHAR_OCTET_LENGTH", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("ORDINAL_POSITION", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("IS_NULLABLE", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("SPECIFIC_NAME", TypeInfo.TYPE_VARCHAR);
        if (!this.checkCatalogName(s)) {
            return simpleResult;
        }
        final Value string = this.getString(this.session.getDatabase().getShortName());
        final CompareLike like = this.getLike(s3);
        for (final Schema schema : this.getSchemasForPattern(s2)) {
            final Value string2 = this.getString(schema.getName());
            for (final UserDefinedFunction userDefinedFunction : schema.getAllFunctionsAndAggregates()) {
                if (!(userDefinedFunction instanceof FunctionAlias)) {
                    continue;
                }
                final String name = userDefinedFunction.getName();
                if (like != null && !like.test(name)) {
                    continue;
                }
                final Value string3 = this.getString(name);
                FunctionAlias.JavaMethod[] javaMethods;
                try {
                    javaMethods = ((FunctionAlias)userDefinedFunction).getJavaMethods();
                }
                catch (final DbException ex) {
                    continue;
                }
                for (int i = 0; i < javaMethods.length; ++i) {
                    final FunctionAlias.JavaMethod javaMethod = javaMethods[i];
                    final Value string4 = this.getString(name + '_' + (i + 1));
                    final TypeInfo dataType = javaMethod.getDataType();
                    if (dataType != null && dataType.getValueType() != 0) {
                        this.getProcedureColumnAdd(simpleResult, string, string2, string3, string4, dataType, javaMethod.getClass().isPrimitive(), 0);
                    }
                    final Class<?>[] columnClasses = javaMethod.getColumnClasses();
                    int n = 1;
                    for (int j = javaMethod.hasConnectionParam() ? 1 : 0; j < columnClasses.length; ++j) {
                        final Class<?> clazz = columnClasses[j];
                        this.getProcedureColumnAdd(simpleResult, string, string2, string3, string4, ValueToObjectConverter2.classToType(clazz), clazz.isPrimitive(), n);
                        ++n;
                    }
                }
            }
        }
        simpleResult.sortRows(new SortOrder(this.session, new int[] { 1, 2, 19 }));
        return simpleResult;
    }
    
    private void getProcedureColumnAdd(final SimpleResult simpleResult, final Value value, final Value value2, final Value value3, final Value value4, final TypeInfo typeInfo, final boolean b, final int i) {
        final int valueType = typeInfo.getValueType();
        final DataType dataType = DataType.getDataType(valueType);
        final ValueInteger value5 = ValueInteger.get(MathUtils.convertLongToInt(typeInfo.getPrecision()));
        final Value[] array = new Value[20];
        array[0] = value;
        array[1] = value2;
        array[2] = value3;
        array[3] = this.getString((i == 0) ? "RESULT" : ("P" + i));
        array[4] = ((i == 0) ? DatabaseMetaLocal.PROCEDURE_COLUMN_RETURN : DatabaseMetaLocal.PROCEDURE_COLUMN_IN);
        array[5] = ValueInteger.get(DataType.convertTypeToSQLType(typeInfo));
        array[6] = this.getDataTypeName(typeInfo);
        array[8] = (array[7] = value5);
        array[9] = (dataType.supportsScale ? ValueSmallint.get(MathUtils.convertIntToShort(dataType.defaultScale)) : ValueNull.INSTANCE);
        array[10] = getRadix(valueType, true);
        array[11] = (b ? DatabaseMetaLocal.COLUMN_NO_NULLS_SMALL : DatabaseMetaLocal.COLUMN_NULLABLE_UNKNOWN_SMALL);
        array[12] = ValueNull.INSTANCE;
        array[13] = ValueNull.INSTANCE;
        array[14] = ValueNull.INSTANCE;
        array[15] = ValueNull.INSTANCE;
        array[16] = ((DataType.isBinaryStringType(valueType) || DataType.isCharacterStringType(valueType)) ? value5 : ValueNull.INSTANCE);
        array[17] = ValueInteger.get(i);
        array[18] = ValueVarchar.EMPTY;
        array[19] = value4;
        simpleResult.addRow(array);
    }
    
    @Override
    public ResultInterface getTables(final String s, final String s2, final String s3, final String[] array) {
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_TYPE", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("REMARKS", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TYPE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TYPE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TYPE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("SELF_REFERENCING_COL_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("REF_GENERATION", TypeInfo.TYPE_VARCHAR);
        if (!this.checkCatalogName(s)) {
            return simpleResult;
        }
        final Value string = this.getString(this.session.getDatabase().getShortName());
        HashSet set;
        if (array != null) {
            set = new HashSet(8);
            for (final String key : array) {
                final int binarySearch = Arrays.binarySearch(DatabaseMetaLocal.TABLE_TYPES, key);
                if (binarySearch >= 0) {
                    set.add(DatabaseMetaLocal.TABLE_TYPES[binarySearch]);
                }
                else if (key.equals("TABLE")) {
                    set.add("BASE TABLE");
                }
            }
            if (set.isEmpty()) {
                return simpleResult;
            }
        }
        else {
            set = null;
        }
        for (final Schema schema : this.getSchemasForPattern(s2)) {
            final Value string2 = this.getString(schema.getName());
            for (final SchemaObject schemaObject : this.getTablesForPattern(schema, s3)) {
                final Value string3 = this.getString(schemaObject.getName());
                if (schemaObject instanceof Table) {
                    final Table table = (Table)schemaObject;
                    if (table.isHidden()) {
                        continue;
                    }
                    this.getTablesAdd(simpleResult, string, string2, string3, table, false, set);
                }
                else {
                    this.getTablesAdd(simpleResult, string, string2, string3, ((TableSynonym)schemaObject).getSynonymFor(), true, set);
                }
            }
        }
        simpleResult.sortRows(new SortOrder(this.session, new int[] { 3, 1, 2 }));
        return simpleResult;
    }
    
    private void getTablesAdd(final SimpleResult simpleResult, final Value value, final Value value2, final Value value3, final Table table, final boolean b, final HashSet<String> set) {
        final String o = b ? "SYNONYM" : table.getSQLTableType();
        if (set != null && !set.contains(o)) {
            return;
        }
        simpleResult.addRow(value, value2, value3, this.getString(o), this.getString(table.getComment()), ValueNull.INSTANCE, ValueNull.INSTANCE, ValueNull.INSTANCE, ValueNull.INSTANCE, ValueNull.INSTANCE);
    }
    
    @Override
    public ResultInterface getSchemas() {
        return this.getSchemas(null, null);
    }
    
    @Override
    public ResultInterface getCatalogs() {
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addRow(this.getString(this.session.getDatabase().getShortName()));
        return simpleResult;
    }
    
    @Override
    public ResultInterface getTableTypes() {
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_TYPE", TypeInfo.TYPE_VARCHAR);
        simpleResult.addRow(this.getString("BASE TABLE"));
        simpleResult.addRow(this.getString("GLOBAL TEMPORARY"));
        simpleResult.addRow(this.getString("LOCAL TEMPORARY"));
        simpleResult.addRow(this.getString("SYNONYM"));
        simpleResult.addRow(this.getString("VIEW"));
        return simpleResult;
    }
    
    @Override
    public ResultInterface getColumns(final String s, final String s2, final String s3, final String s4) {
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("COLUMN_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("DATA_TYPE", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("TYPE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("COLUMN_SIZE", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("BUFFER_LENGTH", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("DECIMAL_DIGITS", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("NUM_PREC_RADIX", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("NULLABLE", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("REMARKS", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("COLUMN_DEF", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("SQL_DATA_TYPE", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("SQL_DATETIME_SUB", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("CHAR_OCTET_LENGTH", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("ORDINAL_POSITION", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("IS_NULLABLE", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("SCOPE_CATALOG", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("SCOPE_SCHEMA", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("SCOPE_TABLE", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("SOURCE_DATA_TYPE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("IS_AUTOINCREMENT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("IS_GENERATEDCOLUMN", TypeInfo.TYPE_VARCHAR);
        if (!this.checkCatalogName(s)) {
            return simpleResult;
        }
        final Value string = this.getString(this.session.getDatabase().getShortName());
        final CompareLike like = this.getLike(s4);
        for (final Schema schema : this.getSchemasForPattern(s2)) {
            final Value string2 = this.getString(schema.getName());
            for (final SchemaObject schemaObject : this.getTablesForPattern(schema, s3)) {
                final Value string3 = this.getString(schemaObject.getName());
                if (schemaObject instanceof Table) {
                    final Table table = (Table)schemaObject;
                    if (table.isHidden()) {
                        continue;
                    }
                    this.getColumnsAdd(simpleResult, string, string2, string3, table, like);
                }
                else {
                    this.getColumnsAdd(simpleResult, string, string2, string3, ((TableSynonym)schemaObject).getSynonymFor(), like);
                }
            }
        }
        simpleResult.sortRows(new SortOrder(this.session, new int[] { 1, 2, 16 }));
        return simpleResult;
    }
    
    private void getColumnsAdd(final SimpleResult simpleResult, final Value value, final Value value2, final Value value3, final Table table, final CompareLike compareLike) {
        int n = 0;
        for (final Column column : table.getColumns()) {
            if (column.getVisible()) {
                ++n;
                final String name = column.getName();
                if (compareLike == null || compareLike.test(name)) {
                    final TypeInfo type = column.getType();
                    final ValueInteger value4 = ValueInteger.get(MathUtils.convertLongToInt(type.getPrecision()));
                    final boolean nullable = column.isNullable();
                    final boolean generated = column.isGenerated();
                    simpleResult.addRow(value, value2, value3, this.getString(name), ValueInteger.get(DataType.convertTypeToSQLType(type)), this.getDataTypeName(type), value4, ValueNull.INSTANCE, ValueInteger.get(type.getScale()), getRadix(type.getValueType(), false), nullable ? DatabaseMetaLocal.COLUMN_NULLABLE : DatabaseMetaLocal.COLUMN_NO_NULLS, this.getString(column.getComment()), generated ? ValueNull.INSTANCE : this.getString(column.getDefaultSQL()), ValueNull.INSTANCE, ValueNull.INSTANCE, value4, ValueInteger.get(n), nullable ? DatabaseMetaLocal.YES : DatabaseMetaLocal.NO, ValueNull.INSTANCE, ValueNull.INSTANCE, ValueNull.INSTANCE, ValueNull.INSTANCE, column.isIdentity() ? DatabaseMetaLocal.YES : DatabaseMetaLocal.NO, generated ? DatabaseMetaLocal.YES : DatabaseMetaLocal.NO);
                }
            }
        }
    }
    
    @Override
    public ResultInterface getColumnPrivileges(final String s, final String s2, final String s3, final String s4) {
        if (s3 == null) {
            throw DbException.getInvalidValueException("table", null);
        }
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("COLUMN_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("GRANTOR", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("GRANTEE", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PRIVILEGE", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("IS_GRANTABLE", TypeInfo.TYPE_VARCHAR);
        if (!this.checkCatalogName(s)) {
            return simpleResult;
        }
        final Database database = this.session.getDatabase();
        final Value string = this.getString(database.getShortName());
        final CompareLike like = this.getLike(s4);
        for (final Right right : database.getAllRights()) {
            final DbObject grantedObject = right.getGrantedObject();
            if (!(grantedObject instanceof Table)) {
                continue;
            }
            final Table table = (Table)grantedObject;
            if (table.isHidden()) {
                continue;
            }
            final String name = table.getName();
            if (!database.equalsIdentifiers(s3, name)) {
                continue;
            }
            final Schema schema = table.getSchema();
            if (!this.checkSchema(s2, schema)) {
                continue;
            }
            this.addPrivileges(simpleResult, string, schema.getName(), name, right.getGrantee(), right.getRightMask(), like, table.getColumns());
        }
        simpleResult.sortRows(new SortOrder(this.session, new int[] { 3, 6 }));
        return simpleResult;
    }
    
    @Override
    public ResultInterface getTablePrivileges(final String s, final String s2, final String s3) {
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("GRANTOR", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("GRANTEE", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PRIVILEGE", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("IS_GRANTABLE", TypeInfo.TYPE_VARCHAR);
        if (!this.checkCatalogName(s)) {
            return simpleResult;
        }
        final Database database = this.session.getDatabase();
        final Value string = this.getString(database.getShortName());
        final CompareLike like = this.getLike(s2);
        final CompareLike like2 = this.getLike(s3);
        for (final Right right : database.getAllRights()) {
            final DbObject grantedObject = right.getGrantedObject();
            if (!(grantedObject instanceof Table)) {
                continue;
            }
            final Table table = (Table)grantedObject;
            if (table.isHidden()) {
                continue;
            }
            final String name = table.getName();
            if (like2 != null && !like2.test(name)) {
                continue;
            }
            final Schema schema = table.getSchema();
            final String name2 = schema.getName();
            if (s2 != null) {
                if (s2.isEmpty()) {
                    if (schema != database.getMainSchema()) {
                        continue;
                    }
                }
                else if (!like.test(name2)) {
                    continue;
                }
            }
            this.addPrivileges(simpleResult, string, name2, name, right.getGrantee(), right.getRightMask(), null, null);
        }
        simpleResult.sortRows(new SortOrder(this.session, new int[] { 1, 2, 5 }));
        return simpleResult;
    }
    
    private void addPrivileges(final SimpleResult simpleResult, final Value value, final String s, final String s2, final DbObject dbObject, final int n, final CompareLike compareLike, final Column[] array) {
        final Value string = this.getString(s);
        final Value string2 = this.getString(s2);
        final Value string3 = this.getString(dbObject.getName());
        final boolean b = dbObject.getType() == 2 && ((User)dbObject).isAdmin();
        if ((n & 0x1) != 0x0) {
            this.addPrivilege(simpleResult, value, string, string2, string3, "SELECT", b, compareLike, array);
        }
        if ((n & 0x4) != 0x0) {
            this.addPrivilege(simpleResult, value, string, string2, string3, "INSERT", b, compareLike, array);
        }
        if ((n & 0x8) != 0x0) {
            this.addPrivilege(simpleResult, value, string, string2, string3, "UPDATE", b, compareLike, array);
        }
        if ((n & 0x2) != 0x0) {
            this.addPrivilege(simpleResult, value, string, string2, string3, "DELETE", b, compareLike, array);
        }
    }
    
    private void addPrivilege(final SimpleResult simpleResult, final Value value, final Value value2, final Value value3, final Value value4, final String s, final boolean b, final CompareLike compareLike, final Column[] array) {
        if (array == null) {
            simpleResult.addRow(value, value2, value3, ValueNull.INSTANCE, value4, this.getString(s), b ? DatabaseMetaLocal.YES : DatabaseMetaLocal.NO);
        }
        else {
            for (int length = array.length, i = 0; i < length; ++i) {
                final String name = array[i].getName();
                if (compareLike == null || compareLike.test(name)) {
                    simpleResult.addRow(value, value2, value3, this.getString(name), ValueNull.INSTANCE, value4, this.getString(s), b ? DatabaseMetaLocal.YES : DatabaseMetaLocal.NO);
                }
            }
        }
    }
    
    @Override
    public ResultInterface getBestRowIdentifier(final String s, final String s2, final String s3, final int n, final boolean b) {
        if (s3 == null) {
            throw DbException.getInvalidValueException("table", null);
        }
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("SCOPE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("COLUMN_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("DATA_TYPE", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("TYPE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("COLUMN_SIZE", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("BUFFER_LENGTH", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("DECIMAL_DIGITS", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("PSEUDO_COLUMN", TypeInfo.TYPE_SMALLINT);
        if (!this.checkCatalogName(s)) {
            return simpleResult;
        }
        final Iterator<Schema> iterator = this.getSchemas(s2).iterator();
        while (iterator.hasNext()) {
            final Table tableOrView = iterator.next().findTableOrView(this.session, s3);
            if (tableOrView != null) {
                if (tableOrView.isHidden()) {
                    continue;
                }
                final ArrayList<Constraint> constraints = tableOrView.getConstraints();
                if (constraints == null) {
                    continue;
                }
                for (final Constraint constraint : constraints) {
                    if (constraint.getConstraintType() != Constraint.Type.PRIMARY_KEY) {
                        continue;
                    }
                    final IndexColumn[] columns = ((ConstraintUnique)constraint).getColumns();
                    for (int i = 0; i < columns.length; ++i) {
                        final Column column = columns[i].column;
                        final TypeInfo type = column.getType();
                        simpleResult.addRow(DatabaseMetaLocal.BEST_ROW_SESSION, this.getString(column.getName()), ValueInteger.get(DataType.convertTypeToSQLType(type)), this.getDataTypeName(type), ValueInteger.get(MathUtils.convertLongToInt(type.getPrecision())), ValueNull.INSTANCE, DataType.getDataType(type.getValueType()).supportsScale ? ValueSmallint.get(MathUtils.convertIntToShort(type.getScale())) : ValueNull.INSTANCE, DatabaseMetaLocal.BEST_ROW_NOT_PSEUDO);
                    }
                }
            }
        }
        return simpleResult;
    }
    
    private Value getDataTypeName(final TypeInfo typeInfo) {
        return this.getString(typeInfo.getDeclaredTypeName());
    }
    
    @Override
    public ResultInterface getPrimaryKeys(final String s, final String s2, final String s3) {
        if (s3 == null) {
            throw DbException.getInvalidValueException("table", null);
        }
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("COLUMN_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("KEY_SEQ", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("PK_NAME", TypeInfo.TYPE_VARCHAR);
        if (!this.checkCatalogName(s)) {
            return simpleResult;
        }
        final Value string = this.getString(this.session.getDatabase().getShortName());
        for (final Schema schema : this.getSchemas(s2)) {
            final Table tableOrView = schema.findTableOrView(this.session, s3);
            if (tableOrView != null) {
                if (tableOrView.isHidden()) {
                    continue;
                }
                final ArrayList<Constraint> constraints = tableOrView.getConstraints();
                if (constraints == null) {
                    continue;
                }
                for (final Constraint constraint : constraints) {
                    if (constraint.getConstraintType() != Constraint.Type.PRIMARY_KEY) {
                        continue;
                    }
                    final Value string2 = this.getString(schema.getName());
                    final Value string3 = this.getString(tableOrView.getName());
                    final Value string4 = this.getString(constraint.getName());
                    final IndexColumn[] columns = ((ConstraintUnique)constraint).getColumns();
                    int i = 0;
                    while (i < columns.length) {
                        simpleResult.addRow(string, string2, string3, this.getString(columns[i].column.getName()), ValueSmallint.get((short)(++i)), string4);
                    }
                }
            }
        }
        simpleResult.sortRows(new SortOrder(this.session, new int[] { 3 }));
        return simpleResult;
    }
    
    @Override
    public ResultInterface getImportedKeys(final String s, final String s2, final String s3) {
        if (s3 == null) {
            throw DbException.getInvalidValueException("table", null);
        }
        final SimpleResult initCrossReferenceResult = this.initCrossReferenceResult();
        if (!this.checkCatalogName(s)) {
            return initCrossReferenceResult;
        }
        final Value string = this.getString(this.session.getDatabase().getShortName());
        final Iterator<Schema> iterator = this.getSchemas(s2).iterator();
        while (iterator.hasNext()) {
            final Table tableOrView = iterator.next().findTableOrView(this.session, s3);
            if (tableOrView != null) {
                if (tableOrView.isHidden()) {
                    continue;
                }
                final ArrayList<Constraint> constraints = tableOrView.getConstraints();
                if (constraints == null) {
                    continue;
                }
                for (final Constraint constraint : constraints) {
                    if (constraint.getConstraintType() != Constraint.Type.REFERENTIAL) {
                        continue;
                    }
                    final ConstraintReferential constraintReferential = (ConstraintReferential)constraint;
                    final Table table = constraintReferential.getTable();
                    if (table != tableOrView) {
                        continue;
                    }
                    final Table refTable = constraintReferential.getRefTable();
                    this.addCrossReferenceResult(initCrossReferenceResult, string, refTable.getSchema().getName(), refTable, table.getSchema().getName(), table, constraintReferential);
                }
            }
        }
        initCrossReferenceResult.sortRows(new SortOrder(this.session, new int[] { 1, 2, 8 }));
        return initCrossReferenceResult;
    }
    
    @Override
    public ResultInterface getExportedKeys(final String s, final String s2, final String s3) {
        if (s3 == null) {
            throw DbException.getInvalidValueException("table", null);
        }
        final SimpleResult initCrossReferenceResult = this.initCrossReferenceResult();
        if (!this.checkCatalogName(s)) {
            return initCrossReferenceResult;
        }
        final Value string = this.getString(this.session.getDatabase().getShortName());
        final Iterator<Schema> iterator = this.getSchemas(s2).iterator();
        while (iterator.hasNext()) {
            final Table tableOrView = iterator.next().findTableOrView(this.session, s3);
            if (tableOrView != null) {
                if (tableOrView.isHidden()) {
                    continue;
                }
                final ArrayList<Constraint> constraints = tableOrView.getConstraints();
                if (constraints == null) {
                    continue;
                }
                for (final Constraint constraint : constraints) {
                    if (constraint.getConstraintType() != Constraint.Type.REFERENTIAL) {
                        continue;
                    }
                    final ConstraintReferential constraintReferential = (ConstraintReferential)constraint;
                    final Table refTable = constraintReferential.getRefTable();
                    if (refTable != tableOrView) {
                        continue;
                    }
                    final Table table = constraintReferential.getTable();
                    this.addCrossReferenceResult(initCrossReferenceResult, string, refTable.getSchema().getName(), refTable, table.getSchema().getName(), table, constraintReferential);
                }
            }
        }
        initCrossReferenceResult.sortRows(new SortOrder(this.session, new int[] { 5, 6, 8 }));
        return initCrossReferenceResult;
    }
    
    @Override
    public ResultInterface getCrossReference(final String s, final String s2, final String s3, final String s4, final String s5, final String s6) {
        if (s3 == null) {
            throw DbException.getInvalidValueException("primaryTable", null);
        }
        if (s6 == null) {
            throw DbException.getInvalidValueException("foreignTable", null);
        }
        final SimpleResult initCrossReferenceResult = this.initCrossReferenceResult();
        if (!this.checkCatalogName(s) || !this.checkCatalogName(s4)) {
            return initCrossReferenceResult;
        }
        final Database database = this.session.getDatabase();
        final Value string = this.getString(database.getShortName());
        final Iterator<Schema> iterator = this.getSchemas(s5).iterator();
        while (iterator.hasNext()) {
            final Table tableOrView = iterator.next().findTableOrView(this.session, s6);
            if (tableOrView != null) {
                if (tableOrView.isHidden()) {
                    continue;
                }
                final ArrayList<Constraint> constraints = tableOrView.getConstraints();
                if (constraints == null) {
                    continue;
                }
                for (final Constraint constraint : constraints) {
                    if (constraint.getConstraintType() != Constraint.Type.REFERENTIAL) {
                        continue;
                    }
                    final ConstraintReferential constraintReferential = (ConstraintReferential)constraint;
                    final Table table = constraintReferential.getTable();
                    if (table != tableOrView) {
                        continue;
                    }
                    final Table refTable = constraintReferential.getRefTable();
                    if (!database.equalsIdentifiers(refTable.getName(), s3)) {
                        continue;
                    }
                    final Schema schema = refTable.getSchema();
                    if (!this.checkSchema(s2, schema)) {
                        continue;
                    }
                    this.addCrossReferenceResult(initCrossReferenceResult, string, schema.getName(), refTable, table.getSchema().getName(), table, constraintReferential);
                }
            }
        }
        initCrossReferenceResult.sortRows(new SortOrder(this.session, new int[] { 5, 6, 8 }));
        return initCrossReferenceResult;
    }
    
    private SimpleResult initCrossReferenceResult() {
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("PKTABLE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PKTABLE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PKTABLE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PKCOLUMN_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("FKTABLE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("FKTABLE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("FKTABLE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("FKCOLUMN_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("KEY_SEQ", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("UPDATE_RULE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("DELETE_RULE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("FK_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("PK_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("DEFERRABILITY", TypeInfo.TYPE_SMALLINT);
        return simpleResult;
    }
    
    private void addCrossReferenceResult(final SimpleResult simpleResult, final Value value, final String s, final Table table, final String s2, final Table table2, final ConstraintReferential constraintReferential) {
        final Value string = this.getString(s);
        final Value string2 = this.getString(table.getName());
        final Value string3 = this.getString(s2);
        final Value string4 = this.getString(table2.getName());
        final IndexColumn[] refColumns = constraintReferential.getRefColumns();
        final IndexColumn[] columns = constraintReferential.getColumns();
        final ValueSmallint refAction = getRefAction(constraintReferential.getUpdateAction());
        final ValueSmallint refAction2 = getRefAction(constraintReferential.getDeleteAction());
        final Value string5 = this.getString(constraintReferential.getName());
        final Value string6 = this.getString(constraintReferential.getReferencedConstraint().getName());
        for (int i = 0; i < columns.length; ++i) {
            simpleResult.addRow(value, string, string2, this.getString(refColumns[i].column.getName()), value, string3, string4, this.getString(columns[i].column.getName()), ValueSmallint.get((short)(i + 1)), refAction, refAction2, string5, string6, DatabaseMetaLocal.IMPORTED_KEY_NOT_DEFERRABLE);
        }
    }
    
    private static ValueSmallint getRefAction(final ConstraintActionType obj) {
        switch (obj) {
            case CASCADE: {
                return DatabaseMetaLocal.IMPORTED_KEY_CASCADE;
            }
            case RESTRICT: {
                return DatabaseMetaLocal.IMPORTED_KEY_RESTRICT;
            }
            case SET_DEFAULT: {
                return DatabaseMetaLocal.IMPORTED_KEY_DEFAULT;
            }
            case SET_NULL: {
                return DatabaseMetaLocal.IMPORTED_KEY_SET_NULL;
            }
            default: {
                throw DbException.getInternalError("action=" + obj);
            }
        }
    }
    
    @Override
    public ResultInterface getTypeInfo() {
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TYPE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("DATA_TYPE", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("PRECISION", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("LITERAL_PREFIX", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("LITERAL_SUFFIX", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("CREATE_PARAMS", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("NULLABLE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("CASE_SENSITIVE", TypeInfo.TYPE_BOOLEAN);
        simpleResult.addColumn("SEARCHABLE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("UNSIGNED_ATTRIBUTE", TypeInfo.TYPE_BOOLEAN);
        simpleResult.addColumn("FIXED_PREC_SCALE", TypeInfo.TYPE_BOOLEAN);
        simpleResult.addColumn("AUTO_INCREMENT", TypeInfo.TYPE_BOOLEAN);
        simpleResult.addColumn("LOCAL_TYPE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("MINIMUM_SCALE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("MAXIMUM_SCALE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("SQL_DATA_TYPE", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("SQL_DATETIME_SUB", TypeInfo.TYPE_INTEGER);
        simpleResult.addColumn("NUM_PREC_RADIX", TypeInfo.TYPE_INTEGER);
        for (int i = 1; i < 42; ++i) {
            final DataType dataType = DataType.getDataType(i);
            final Value string = this.getString(Value.getTypeName(dataType.type));
            simpleResult.addRow(string, ValueInteger.get(dataType.sqlType), ValueInteger.get(MathUtils.convertLongToInt(dataType.maxPrecision)), this.getString(dataType.prefix), this.getString(dataType.suffix), this.getString(dataType.params), DatabaseMetaLocal.TYPE_NULLABLE, ValueBoolean.get(dataType.caseSensitive), DatabaseMetaLocal.TYPE_SEARCHABLE, ValueBoolean.FALSE, ValueBoolean.get(dataType.type == 13), ValueBoolean.FALSE, string, ValueSmallint.get(MathUtils.convertIntToShort(dataType.minScale)), ValueSmallint.get(MathUtils.convertIntToShort(dataType.maxScale)), ValueNull.INSTANCE, ValueNull.INSTANCE, getRadix(dataType.type, false));
        }
        simpleResult.sortRows(new SortOrder(this.session, new int[] { 1 }));
        return simpleResult;
    }
    
    private static Value getRadix(final int n, final boolean b) {
        if (DataType.isNumericType(n)) {
            final int n2 = (n == 13 || n == 16) ? 10 : 2;
            return b ? ValueSmallint.get((short)n2) : ValueInteger.get(n2);
        }
        return ValueNull.INSTANCE;
    }
    
    @Override
    public ResultInterface getIndexInfo(final String s, final String s2, final String s3, final boolean b, final boolean b2) {
        if (s3 == null) {
            throw DbException.getInvalidValueException("table", null);
        }
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_CAT", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("NON_UNIQUE", TypeInfo.TYPE_BOOLEAN);
        simpleResult.addColumn("INDEX_QUALIFIER", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("INDEX_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TYPE", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("ORDINAL_POSITION", TypeInfo.TYPE_SMALLINT);
        simpleResult.addColumn("COLUMN_NAME", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("ASC_OR_DESC", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("CARDINALITY", TypeInfo.TYPE_BIGINT);
        simpleResult.addColumn("PAGES", TypeInfo.TYPE_BIGINT);
        simpleResult.addColumn("FILTER_CONDITION", TypeInfo.TYPE_VARCHAR);
        if (!this.checkCatalogName(s)) {
            return simpleResult;
        }
        final Database database = this.session.getDatabase();
        final Value string = this.getString(database.getShortName());
        for (final Schema schema : this.getSchemas(s2)) {
            final Table tableOrView = schema.findTableOrView(this.session, s3);
            if (tableOrView != null) {
                if (tableOrView.isHidden()) {
                    continue;
                }
                this.getIndexInfo(string, this.getString(schema.getName()), tableOrView, b, b2, simpleResult, database);
            }
        }
        simpleResult.sortRows(new SortOrder(this.session, new int[] { 3, 6, 5, 7 }));
        return simpleResult;
    }
    
    private void getIndexInfo(final Value value, final Value value2, final Table table, final boolean b, final boolean b2, final SimpleResult simpleResult, final Database database) {
        final ArrayList<Index> indexes = table.getIndexes();
        if (indexes != null) {
            for (final Index index : indexes) {
                if (index.getCreateSQL() == null) {
                    continue;
                }
                final int uniqueColumnCount = index.getUniqueColumnCount();
                if (b && uniqueColumnCount == 0) {
                    continue;
                }
                final Value string = this.getString(table.getName());
                final Value string2 = this.getString(index.getName());
                final IndexColumn[] indexColumns = index.getIndexColumns();
                final ValueSmallint valueSmallint = index.getIndexType().isHash() ? DatabaseMetaLocal.TABLE_INDEX_HASHED : DatabaseMetaLocal.TABLE_INDEX_OTHER;
                for (int i = 0; i < indexColumns.length; ++i) {
                    final IndexColumn indexColumn = indexColumns[i];
                    final boolean b3 = i >= uniqueColumnCount;
                    if (b && b3) {
                        break;
                    }
                    simpleResult.addRow(value, value2, string, ValueBoolean.get(b3), value, string2, valueSmallint, ValueSmallint.get((short)(i + 1)), this.getString(indexColumn.column.getName()), this.getString(((indexColumn.sortType & 0x1) != 0x0) ? "D" : "A"), ValueBigint.get(b2 ? index.getRowCountApproximation(this.session) : index.getRowCount(this.session)), ValueBigint.get(index.getDiskSpaceUsed() / database.getPageSize()), ValueNull.INSTANCE);
                }
            }
        }
    }
    
    @Override
    public ResultInterface getSchemas(final String s, final String s2) {
        this.checkClosed();
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_SCHEM", TypeInfo.TYPE_VARCHAR);
        simpleResult.addColumn("TABLE_CATALOG", TypeInfo.TYPE_VARCHAR);
        if (!this.checkCatalogName(s)) {
            return simpleResult;
        }
        final CompareLike like = this.getLike(s2);
        final Collection<Schema> allSchemas = this.session.getDatabase().getAllSchemas();
        final Value string = this.getString(this.session.getDatabase().getShortName());
        if (like == null) {
            final Iterator<Schema> iterator = allSchemas.iterator();
            while (iterator.hasNext()) {
                simpleResult.addRow(this.getString(iterator.next().getName()), string);
            }
        }
        else {
            for (final Schema schema : allSchemas) {
                if (like.test(schema.getName())) {
                    simpleResult.addRow(this.getString(schema.getName()), string);
                }
            }
        }
        simpleResult.sortRows(new SortOrder(this.session, new int[] { 0 }));
        return simpleResult;
    }
    
    @Override
    public ResultInterface getPseudoColumns(final String s, final String s2, final String s3, final String s4) {
        final SimpleResult pseudoColumnsResult = this.getPseudoColumnsResult();
        if (!this.checkCatalogName(s)) {
            return pseudoColumnsResult;
        }
        final Value string = this.getString(this.session.getDatabase().getShortName());
        final CompareLike like = this.getLike(s4);
        for (final Schema schema : this.getSchemasForPattern(s2)) {
            final Value string2 = this.getString(schema.getName());
            for (final SchemaObject schemaObject : this.getTablesForPattern(schema, s3)) {
                final Value string3 = this.getString(schemaObject.getName());
                if (schemaObject instanceof Table) {
                    final Table table = (Table)schemaObject;
                    if (table.isHidden()) {
                        continue;
                    }
                    this.getPseudoColumnsAdd(pseudoColumnsResult, string, string2, string3, table, like);
                }
                else {
                    this.getPseudoColumnsAdd(pseudoColumnsResult, string, string2, string3, ((TableSynonym)schemaObject).getSynonymFor(), like);
                }
            }
        }
        pseudoColumnsResult.sortRows(new SortOrder(this.session, new int[] { 1, 2, 3 }));
        return pseudoColumnsResult;
    }
    
    private void getPseudoColumnsAdd(final SimpleResult simpleResult, final Value value, final Value value2, final Value value3, final Table table, final CompareLike compareLike) {
        final Column rowIdColumn = table.getRowIdColumn();
        if (rowIdColumn != null) {
            this.getPseudoColumnsAdd(simpleResult, value, value2, value3, compareLike, rowIdColumn);
        }
        for (final Column column : table.getColumns()) {
            if (!column.getVisible()) {
                this.getPseudoColumnsAdd(simpleResult, value, value2, value3, compareLike, column);
            }
        }
    }
    
    private void getPseudoColumnsAdd(final SimpleResult simpleResult, final Value value, final Value value2, final Value value3, final CompareLike compareLike, final Column column) {
        final String name = column.getName();
        if (compareLike != null && !compareLike.test(name)) {
            return;
        }
        final TypeInfo type = column.getType();
        final ValueInteger value4 = ValueInteger.get(MathUtils.convertLongToInt(type.getPrecision()));
        simpleResult.addRow(value, value2, value3, this.getString(name), ValueInteger.get(DataType.convertTypeToSQLType(type)), value4, ValueInteger.get(type.getScale()), getRadix(type.getValueType(), false), DatabaseMetaLocal.NO_USAGE_RESTRICTIONS, this.getString(column.getComment()), value4, column.isNullable() ? DatabaseMetaLocal.YES : DatabaseMetaLocal.NO);
    }
    
    @Override
    void checkClosed() {
        if (this.session.isClosed()) {
            throw DbException.get(90121);
        }
    }
    
    Value getString(final String s) {
        return (s != null) ? ValueVarchar.get(s, this.session) : ValueNull.INSTANCE;
    }
    
    private boolean checkCatalogName(final String s) {
        if (s != null && !s.isEmpty()) {
            final Database database = this.session.getDatabase();
            return database.equalsIdentifiers(s, database.getShortName());
        }
        return true;
    }
    
    private Collection<Schema> getSchemas(final String s) {
        final Database database = this.session.getDatabase();
        if (s == null) {
            return database.getAllSchemas();
        }
        if (s.isEmpty()) {
            return Collections.singleton(database.getMainSchema());
        }
        final Schema schema = database.findSchema(s);
        if (schema != null) {
            return Collections.singleton(schema);
        }
        return (Collection<Schema>)Collections.emptySet();
    }
    
    private Collection<Schema> getSchemasForPattern(final String s) {
        final Database database = this.session.getDatabase();
        if (s == null) {
            return database.getAllSchemas();
        }
        if (s.isEmpty()) {
            return Collections.singleton(database.getMainSchema());
        }
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final CompareLike like = this.getLike(s);
        for (final Schema e : database.getAllSchemas()) {
            if (like.test(e.getName())) {
                smallArrayList.add(e);
            }
        }
        return (Collection<Schema>)smallArrayList;
    }
    
    private Collection<? extends SchemaObject> getTablesForPattern(final Schema schema, final String s) {
        final Collection<Table> allTablesAndViews = schema.getAllTablesAndViews(this.session);
        final Collection<TableSynonym> allSynonyms = schema.getAllSynonyms();
        if (s == null) {
            if (allTablesAndViews.isEmpty()) {
                return allSynonyms;
            }
            if (allSynonyms.isEmpty()) {
                return allTablesAndViews;
            }
            final ArrayList list = new ArrayList(allTablesAndViews.size() + allSynonyms.size());
            list.addAll((Collection)allTablesAndViews);
            list.addAll((Collection)allSynonyms);
            return (Collection<? extends SchemaObject>)list;
        }
        else {
            if (allTablesAndViews.isEmpty() && allSynonyms.isEmpty()) {
                return (Collection<? extends SchemaObject>)Collections.emptySet();
            }
            final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
            final CompareLike like = this.getLike(s);
            for (final Table e : allTablesAndViews) {
                if (like.test(e.getName())) {
                    smallArrayList.add(e);
                }
            }
            for (final TableSynonym e2 : allSynonyms) {
                if (like.test(e2.getName())) {
                    smallArrayList.add(e2);
                }
            }
            return (Collection<? extends SchemaObject>)smallArrayList;
        }
    }
    
    private boolean checkSchema(final String s, final Schema schema) {
        if (s == null) {
            return true;
        }
        if (s.isEmpty()) {
            return schema == this.session.getDatabase().getMainSchema();
        }
        return this.session.getDatabase().equalsIdentifiers(s, schema.getName());
    }
    
    private CompareLike getLike(final String s) {
        if (s == null) {
            return null;
        }
        final CompareLike compareLike = new CompareLike(this.session.getDatabase().getCompareMode(), "\\", null, false, false, null, null, CompareLike.LikeType.LIKE);
        compareLike.initPattern(s, '\\');
        return compareLike;
    }
    
    static {
        YES = ValueVarchar.get("YES");
        NO = ValueVarchar.get("NO");
        BEST_ROW_SESSION = ValueSmallint.get((short)2);
        BEST_ROW_NOT_PSEUDO = ValueSmallint.get((short)1);
        COLUMN_NO_NULLS = ValueInteger.get(0);
        COLUMN_NO_NULLS_SMALL = ValueSmallint.get((short)0);
        COLUMN_NULLABLE = ValueInteger.get(1);
        COLUMN_NULLABLE_UNKNOWN_SMALL = ValueSmallint.get((short)2);
        IMPORTED_KEY_CASCADE = ValueSmallint.get((short)0);
        IMPORTED_KEY_RESTRICT = ValueSmallint.get((short)1);
        IMPORTED_KEY_DEFAULT = ValueSmallint.get((short)4);
        IMPORTED_KEY_SET_NULL = ValueSmallint.get((short)2);
        IMPORTED_KEY_NOT_DEFERRABLE = ValueSmallint.get((short)7);
        PROCEDURE_COLUMN_IN = ValueSmallint.get((short)1);
        PROCEDURE_COLUMN_RETURN = ValueSmallint.get((short)5);
        PROCEDURE_NO_RESULT = ValueSmallint.get((short)1);
        PROCEDURE_RETURNS_RESULT = ValueSmallint.get((short)2);
        TABLE_INDEX_HASHED = ValueSmallint.get((short)2);
        TABLE_INDEX_OTHER = ValueSmallint.get((short)3);
        TABLE_TYPES = new String[] { "BASE TABLE", "GLOBAL TEMPORARY", "LOCAL TEMPORARY", "SYNONYM", "VIEW" };
        TYPE_NULLABLE = ValueSmallint.get((short)1);
        TYPE_SEARCHABLE = ValueSmallint.get((short)3);
        NO_USAGE_RESTRICTIONS = ValueVarchar.get("NO_USAGE_RESTRICTIONS");
    }
}
