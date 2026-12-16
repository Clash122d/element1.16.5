// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueSmallint;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.schema.TriggerObject;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.server.pg.PgServer;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.table.MetaTable;

public final class PgCatalogTable extends MetaTable
{
    private static final int PG_AM = 0;
    private static final int PG_ATTRDEF = 1;
    private static final int PG_ATTRIBUTE = 2;
    private static final int PG_AUTHID = 3;
    private static final int PG_CLASS = 4;
    private static final int PG_CONSTRAINT = 5;
    private static final int PG_DATABASE = 6;
    private static final int PG_DESCRIPTION = 7;
    private static final int PG_GROUP = 8;
    private static final int PG_INDEX = 9;
    private static final int PG_INHERITS = 10;
    private static final int PG_NAMESPACE = 11;
    private static final int PG_PROC = 12;
    private static final int PG_ROLES = 13;
    private static final int PG_SETTINGS = 14;
    private static final int PG_TABLESPACE = 15;
    private static final int PG_TRIGGER = 16;
    private static final int PG_TYPE = 17;
    private static final int PG_USER = 18;
    public static final int META_TABLE_TYPE_COUNT = 19;
    private static final Object[][] PG_EXTRA_TYPES;
    
    public PgCatalogTable(final Schema schema, final int n, final int i) {
        super(schema, n, i);
        Column[] columns = null;
        switch (i) {
            case 0: {
                this.setMetaTableName("PG_AM");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("AMNAME", TypeInfo.TYPE_VARCHAR) };
                break;
            }
            case 1: {
                this.setMetaTableName("PG_ATTRDEF");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("ADSRC", TypeInfo.TYPE_INTEGER), this.column("ADRELID", TypeInfo.TYPE_INTEGER), this.column("ADNUM", TypeInfo.TYPE_INTEGER), this.column("ADBIN", TypeInfo.TYPE_VARCHAR) };
                break;
            }
            case 2: {
                this.setMetaTableName("PG_ATTRIBUTE");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("ATTRELID", TypeInfo.TYPE_INTEGER), this.column("ATTNAME", TypeInfo.TYPE_VARCHAR), this.column("ATTTYPID", TypeInfo.TYPE_INTEGER), this.column("ATTLEN", TypeInfo.TYPE_INTEGER), this.column("ATTNUM", TypeInfo.TYPE_INTEGER), this.column("ATTTYPMOD", TypeInfo.TYPE_INTEGER), this.column("ATTNOTNULL", TypeInfo.TYPE_BOOLEAN), this.column("ATTISDROPPED", TypeInfo.TYPE_BOOLEAN), this.column("ATTHASDEF", TypeInfo.TYPE_BOOLEAN) };
                break;
            }
            case 3: {
                this.setMetaTableName("PG_AUTHID");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("ROLNAME", TypeInfo.TYPE_VARCHAR), this.column("ROLSUPER", TypeInfo.TYPE_BOOLEAN), this.column("ROLINHERIT", TypeInfo.TYPE_BOOLEAN), this.column("ROLCREATEROLE", TypeInfo.TYPE_BOOLEAN), this.column("ROLCREATEDB", TypeInfo.TYPE_BOOLEAN), this.column("ROLCATUPDATE", TypeInfo.TYPE_BOOLEAN), this.column("ROLCANLOGIN", TypeInfo.TYPE_BOOLEAN), this.column("ROLCONNLIMIT", TypeInfo.TYPE_BOOLEAN), this.column("ROLPASSWORD", TypeInfo.TYPE_BOOLEAN), this.column("ROLVALIDUNTIL", TypeInfo.TYPE_TIMESTAMP_TZ), this.column("ROLCONFIG", TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.TYPE_VARCHAR)) };
                break;
            }
            case 4: {
                this.setMetaTableName("PG_CLASS");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("RELNAME", TypeInfo.TYPE_VARCHAR), this.column("RELNAMESPACE", TypeInfo.TYPE_INTEGER), this.column("RELKIND", TypeInfo.TYPE_CHAR), this.column("RELAM", TypeInfo.TYPE_INTEGER), this.column("RELTUPLES", TypeInfo.TYPE_DOUBLE), this.column("RELTABLESPACE", TypeInfo.TYPE_INTEGER), this.column("RELPAGES", TypeInfo.TYPE_INTEGER), this.column("RELHASINDEX", TypeInfo.TYPE_BOOLEAN), this.column("RELHASRULES", TypeInfo.TYPE_BOOLEAN), this.column("RELHASOIDS", TypeInfo.TYPE_BOOLEAN), this.column("RELCHECKS", TypeInfo.TYPE_SMALLINT), this.column("RELTRIGGERS", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 5: {
                this.setMetaTableName("PG_CONSTRAINT");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("CONNAME", TypeInfo.TYPE_VARCHAR), this.column("CONTYPE", TypeInfo.TYPE_VARCHAR), this.column("CONRELID", TypeInfo.TYPE_INTEGER), this.column("CONFRELID", TypeInfo.TYPE_INTEGER), this.column("CONKEY", TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.TYPE_SMALLINT)) };
                break;
            }
            case 6: {
                this.setMetaTableName("PG_DATABASE");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("DATNAME", TypeInfo.TYPE_VARCHAR), this.column("ENCODING", TypeInfo.TYPE_INTEGER), this.column("DATLASTSYSOID", TypeInfo.TYPE_INTEGER), this.column("DATALLOWCONN", TypeInfo.TYPE_BOOLEAN), this.column("DATCONFIG", TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.TYPE_VARCHAR)), this.column("DATACL", TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.TYPE_VARCHAR)), this.column("DATDBA", TypeInfo.TYPE_INTEGER), this.column("DATTABLESPACE", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 7: {
                this.setMetaTableName("PG_DESCRIPTION");
                columns = new Column[] { this.column("OBJOID", TypeInfo.TYPE_INTEGER), this.column("OBJSUBID", TypeInfo.TYPE_INTEGER), this.column("CLASSOID", TypeInfo.TYPE_INTEGER), this.column("DESCRIPTION", TypeInfo.TYPE_VARCHAR) };
                break;
            }
            case 8: {
                this.setMetaTableName("PG_GROUP");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("GRONAME", TypeInfo.TYPE_VARCHAR) };
                break;
            }
            case 9: {
                this.setMetaTableName("PG_INDEX");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("INDEXRELID", TypeInfo.TYPE_INTEGER), this.column("INDRELID", TypeInfo.TYPE_INTEGER), this.column("INDISCLUSTERED", TypeInfo.TYPE_BOOLEAN), this.column("INDISUNIQUE", TypeInfo.TYPE_BOOLEAN), this.column("INDISPRIMARY", TypeInfo.TYPE_BOOLEAN), this.column("INDEXPRS", TypeInfo.TYPE_VARCHAR), this.column("INDKEY", TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.TYPE_INTEGER)), this.column("INDPRED", TypeInfo.TYPE_VARCHAR) };
                break;
            }
            case 10: {
                this.setMetaTableName("PG_INHERITS");
                columns = new Column[] { this.column("INHRELID", TypeInfo.TYPE_INTEGER), this.column("INHPARENT", TypeInfo.TYPE_INTEGER), this.column("INHSEQNO", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 11: {
                this.setMetaTableName("PG_NAMESPACE");
                columns = new Column[] { this.column("ID", TypeInfo.TYPE_INTEGER), this.column("NSPNAME", TypeInfo.TYPE_VARCHAR) };
                break;
            }
            case 12: {
                this.setMetaTableName("PG_PROC");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("PRONAME", TypeInfo.TYPE_VARCHAR), this.column("PRORETTYPE", TypeInfo.TYPE_INTEGER), this.column("PROARGTYPES", TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.TYPE_INTEGER)), this.column("PRONAMESPACE", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 13: {
                this.setMetaTableName("PG_ROLES");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("ROLNAME", TypeInfo.TYPE_VARCHAR), this.column("ROLSUPER", TypeInfo.TYPE_CHAR), this.column("ROLCREATEROLE", TypeInfo.TYPE_CHAR), this.column("ROLCREATEDB", TypeInfo.TYPE_CHAR) };
                break;
            }
            case 14: {
                this.setMetaTableName("PG_SETTINGS");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("NAME", TypeInfo.TYPE_VARCHAR), this.column("SETTING", TypeInfo.TYPE_VARCHAR) };
                break;
            }
            case 15: {
                this.setMetaTableName("PG_TABLESPACE");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("SPCNAME", TypeInfo.TYPE_VARCHAR), this.column("SPCLOCATION", TypeInfo.TYPE_VARCHAR), this.column("SPCOWNER", TypeInfo.TYPE_INTEGER), this.column("SPCACL", TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.TYPE_VARCHAR)) };
                break;
            }
            case 16: {
                this.setMetaTableName("PG_TRIGGER");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("TGCONSTRRELID", TypeInfo.TYPE_INTEGER), this.column("TGFOID", TypeInfo.TYPE_INTEGER), this.column("TGARGS", TypeInfo.TYPE_INTEGER), this.column("TGNARGS", TypeInfo.TYPE_INTEGER), this.column("TGDEFERRABLE", TypeInfo.TYPE_BOOLEAN), this.column("TGINITDEFERRED", TypeInfo.TYPE_BOOLEAN), this.column("TGCONSTRNAME", TypeInfo.TYPE_VARCHAR), this.column("TGRELID", TypeInfo.TYPE_INTEGER) };
                break;
            }
            case 17: {
                this.setMetaTableName("PG_TYPE");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("TYPNAME", TypeInfo.TYPE_VARCHAR), this.column("TYPNAMESPACE", TypeInfo.TYPE_INTEGER), this.column("TYPLEN", TypeInfo.TYPE_INTEGER), this.column("TYPTYPE", TypeInfo.TYPE_VARCHAR), this.column("TYPDELIM", TypeInfo.TYPE_VARCHAR), this.column("TYPRELID", TypeInfo.TYPE_INTEGER), this.column("TYPELEM", TypeInfo.TYPE_INTEGER), this.column("TYPBASETYPE", TypeInfo.TYPE_INTEGER), this.column("TYPTYPMOD", TypeInfo.TYPE_INTEGER), this.column("TYPNOTNULL", TypeInfo.TYPE_BOOLEAN), this.column("TYPINPUT", TypeInfo.TYPE_VARCHAR) };
                break;
            }
            case 18: {
                this.setMetaTableName("PG_USER");
                columns = new Column[] { this.column("OID", TypeInfo.TYPE_INTEGER), this.column("USENAME", TypeInfo.TYPE_VARCHAR), this.column("USECREATEDB", TypeInfo.TYPE_BOOLEAN), this.column("USESUPER", TypeInfo.TYPE_BOOLEAN) };
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + i);
            }
        }
        this.setColumns(columns);
        this.indexColumn = -1;
        this.metaIndex = null;
    }
    
    @Override
    public ArrayList<Row> generateRows(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final String shortName = this.database.getShortName();
        final boolean admin = sessionLocal.getUser().isAdmin();
        switch (this.type) {
            case 0: {
                final String[] array = { "btree", "hash" };
                for (int i = 0; i < array.length; ++i) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(i), array[i]);
                }
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                final Iterator<Schema> iterator = this.database.getAllSchemas().iterator();
                while (iterator.hasNext()) {
                    for (final Table table : iterator.next().getAllTablesAndViews(sessionLocal)) {
                        if (!this.hideTable(table, sessionLocal)) {
                            this.pgAttribute(sessionLocal, (ArrayList<Row>)smallArrayList, table);
                        }
                    }
                }
                for (final Table table2 : sessionLocal.getLocalTempTables()) {
                    if (!this.hideTable(table2, sessionLocal)) {
                        this.pgAttribute(sessionLocal, (ArrayList<Row>)smallArrayList, table2);
                    }
                }
                break;
            }
            case 3: {
                break;
            }
            case 4: {
                final Iterator<Schema> iterator4 = this.database.getAllSchemas().iterator();
                while (iterator4.hasNext()) {
                    for (final Table table3 : iterator4.next().getAllTablesAndViews(sessionLocal)) {
                        if (!this.hideTable(table3, sessionLocal)) {
                            this.pgClass(sessionLocal, (ArrayList<Row>)smallArrayList, table3);
                        }
                    }
                }
                for (final Table table4 : sessionLocal.getLocalTempTables()) {
                    if (!this.hideTable(table4, sessionLocal)) {
                        this.pgClass(sessionLocal, (ArrayList<Row>)smallArrayList, table4);
                    }
                }
                break;
            }
            case 5: {
                this.pgConstraint(sessionLocal, (ArrayList<Row>)smallArrayList);
                break;
            }
            case 6: {
                int n = Integer.MAX_VALUE;
                for (final RightOwner rightOwner : this.database.getAllUsersAndRoles()) {
                    if (rightOwner instanceof User && ((User)rightOwner).isAdmin()) {
                        final int id = rightOwner.getId();
                        if (id >= n) {
                            continue;
                        }
                        n = id;
                    }
                }
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(100001), shortName, ValueInteger.get(6), ValueInteger.get(100000), ValueBoolean.TRUE, null, null, ValueInteger.get(n), ValueInteger.get(0));
                break;
            }
            case 7: {
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(0), ValueInteger.get(0), ValueInteger.get(-1), shortName);
                break;
            }
            case 8:
            case 9:
            case 10: {
                break;
            }
            case 11: {
                for (final Schema schema : this.database.getAllSchemas()) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(schema.getId()), schema.getName());
                }
                break;
            }
            case 12: {
                break;
            }
            case 13: {
                for (final RightOwner rightOwner2 : this.database.getAllUsersAndRoles()) {
                    if (admin || sessionLocal.getUser() == rightOwner2) {
                        final String s = (rightOwner2 instanceof User && ((User)rightOwner2).isAdmin()) ? "t" : "f";
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(rightOwner2.getId()), this.identifier(rightOwner2.getName()), s, s, s);
                    }
                }
                break;
            }
            case 14: {
                final String[][] array2 = { { "autovacuum", "on" }, { "stats_start_collector", "on" }, { "stats_row_level", "on" } };
                for (int j = 0; j < array2.length; ++j) {
                    final String[] array3 = array2[j];
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(j), array3[0], array3[1]);
                }
                break;
            }
            case 15: {
                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(0), "main", "?", ValueInteger.get(0), null);
                break;
            }
            case 16: {
                break;
            }
            case 17: {
                final HashSet set = new HashSet();
                for (int k = 1; k < 42; ++k) {
                    final DataType dataType = DataType.getDataType(k);
                    if (dataType.type != 40) {
                        final int convertType = PgServer.convertType(TypeInfo.getTypeInfo(dataType.type));
                        if (convertType != 705) {
                            if (set.add(convertType)) {
                                this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(convertType), Value.getTypeName(dataType.type), ValueInteger.get(-1000), ValueInteger.get(-1), "b", ",", ValueInteger.get(0), ValueInteger.get(0), ValueInteger.get(0), ValueInteger.get(-1), ValueBoolean.FALSE, null);
                            }
                        }
                    }
                }
                for (final Object[] array4 : PgCatalogTable.PG_EXTRA_TYPES) {
                    this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get((int)array4[0]), array4[1], ValueInteger.get(-1000), ValueInteger.get((int)array4[2]), "b", ",", ValueInteger.get(0), ValueInteger.get((int)array4[3]), ValueInteger.get(0), ValueInteger.get(-1), ValueBoolean.FALSE, null);
                }
                break;
            }
            case 18: {
                for (final RightOwner rightOwner3 : this.database.getAllUsersAndRoles()) {
                    if (rightOwner3 instanceof User) {
                        final User user = (User)rightOwner3;
                        if (!admin && sessionLocal.getUser() != user) {
                            continue;
                        }
                        final ValueBoolean value = ValueBoolean.get(user.isAdmin());
                        this.add(sessionLocal, (ArrayList<Row>)smallArrayList, ValueInteger.get(user.getId()), this.identifier(user.getName()), value, value);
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
    
    private void pgAttribute(final SessionLocal sessionLocal, final ArrayList<Row> list, final Table table) {
        final Column[] columns = table.getColumns();
        final int id = table.getId();
        int i = 0;
        while (i < columns.length) {
            this.addAttribute(sessionLocal, list, id * 10000 + i, id, columns[i++], i);
        }
        for (final Index index : table.getIndexes()) {
            if (index.getCreateSQL() == null) {
                continue;
            }
            final Column[] columns2 = index.getColumns();
            int j = 0;
            while (j < columns2.length) {
                final Column column = columns2[j++];
                final int id2 = index.getId();
                this.addAttribute(sessionLocal, list, 1000000 * id2 + id * 10000 + j, id2, column, j);
            }
        }
    }
    
    private void pgClass(final SessionLocal sessionLocal, final ArrayList<Row> list, final Table table) {
        final ArrayList<TriggerObject> triggers = table.getTriggers();
        this.addClass(sessionLocal, list, table.getId(), table.getName(), table.getSchema().getId(), table.isView() ? "v" : "r", false, (triggers != null) ? triggers.size() : 0);
        final ArrayList<Index> indexes = table.getIndexes();
        if (indexes != null) {
            for (final Index index : indexes) {
                if (index.getCreateSQL() == null) {
                    continue;
                }
                this.addClass(sessionLocal, list, index.getId(), index.getName(), index.getSchema().getId(), "i", true, 0);
            }
        }
    }
    
    private void pgConstraint(final SessionLocal sessionLocal, final ArrayList<Row> list) {
        final Iterator<Schema> iterator = this.database.getAllSchemasNoMeta().iterator();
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
                final ArrayList list2 = new ArrayList();
                final Iterator<Column> iterator3 = constraint.getReferencedColumns(table).iterator();
                while (iterator3.hasNext()) {
                    list2.add(ValueSmallint.get((short)(iterator3.next().getColumnId() + 1)));
                }
                final Table refTable = constraint.getRefTable();
                this.add(sessionLocal, list, ValueInteger.get(constraint.getId()), constraint.getName(), StringUtils.toLowerEnglish(constraintType.getSqlName().substring(0, 1)), ValueInteger.get(table.getId()), ValueInteger.get((refTable != null && refTable != table && !this.hideTable(refTable, sessionLocal)) ? table.getId() : 0), ValueArray.get(TypeInfo.TYPE_SMALLINT, (Value[])list2.toArray(Value.EMPTY_VALUES), null));
            }
        }
    }
    
    private void addAttribute(final SessionLocal sessionLocal, final ArrayList<Row> list, final int n, final int n2, final Column column, final int n3) {
        final long precision = column.getType().getPrecision();
        this.add(sessionLocal, list, ValueInteger.get(n), ValueInteger.get(n2), column.getName(), ValueInteger.get(PgServer.convertType(column.getType())), ValueInteger.get((precision > 255L) ? -1 : ((int)precision)), ValueInteger.get(n3), ValueInteger.get(-1), ValueBoolean.get(!column.isNullable()), ValueBoolean.FALSE, ValueBoolean.FALSE);
    }
    
    private void addClass(final SessionLocal sessionLocal, final ArrayList<Row> list, final int n, final String s, final int n2, final String s2, final boolean b, final int n3) {
        this.add(sessionLocal, list, ValueInteger.get(n), s, ValueInteger.get(n2), s2, ValueInteger.get(0), ValueDouble.get(0.0), ValueInteger.get(0), ValueInteger.get(0), ValueBoolean.get(b), ValueBoolean.FALSE, ValueBoolean.FALSE, ValueSmallint.get((short)0), ValueInteger.get(n3));
    }
    
    @Override
    public long getMaxDataModificationId() {
        return this.database.getModificationDataId();
    }
    
    static {
        PG_EXTRA_TYPES = new Object[][] { { 18, "char", 1, 0 }, { 19, "name", 64, 18 }, { 22, "int2vector", -1, 21 }, { 24, "regproc", 4, 0 }, { 1005, "_int2", -1, 21 }, { 1007, "_int4", -1, 23 }, { 1015, "_varchar", -1, 1043 }, { 2205, "regclass", 4, 0 } };
    }
}
