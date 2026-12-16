// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import ru.elementcraft.commons.__libraries__.h2.table.TableLink;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateSynonymData;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateTableData;
import java.util.Collection;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.h2.table.MetaTable;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Right;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.table.TableSynonym;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;

public class Schema extends DbObject
{
    private RightOwner owner;
    private final boolean system;
    private ArrayList<String> tableEngineParams;
    private final ConcurrentHashMap<String, Table> tablesAndViews;
    private final ConcurrentHashMap<String, Domain> domains;
    private final ConcurrentHashMap<String, TableSynonym> synonyms;
    private final ConcurrentHashMap<String, Index> indexes;
    private final ConcurrentHashMap<String, Sequence> sequences;
    private final ConcurrentHashMap<String, TriggerObject> triggers;
    private final ConcurrentHashMap<String, Constraint> constraints;
    private final ConcurrentHashMap<String, Constant> constants;
    private final ConcurrentHashMap<String, UserDefinedFunction> functionsAndAggregates;
    private final HashSet<String> temporaryUniqueNames;
    
    public Schema(final Database database, final int n, final String s, final RightOwner owner, final boolean system) {
        super(database, n, s, 8);
        this.temporaryUniqueNames = new HashSet<String>();
        this.tablesAndViews = database.newConcurrentStringMap();
        this.domains = database.newConcurrentStringMap();
        this.synonyms = database.newConcurrentStringMap();
        this.indexes = database.newConcurrentStringMap();
        this.sequences = database.newConcurrentStringMap();
        this.triggers = database.newConcurrentStringMap();
        this.constraints = database.newConcurrentStringMap();
        this.constants = database.newConcurrentStringMap();
        this.functionsAndAggregates = database.newConcurrentStringMap();
        this.owner = owner;
        this.system = system;
    }
    
    public boolean canDrop() {
        return !this.system;
    }
    
    @Override
    public String getCreateSQL() {
        if (this.system) {
            return null;
        }
        final StringBuilder sb = new StringBuilder("CREATE SCHEMA IF NOT EXISTS ");
        this.getSQL(sb, 0).append(" AUTHORIZATION ");
        this.owner.getSQL(sb, 0);
        return sb.toString();
    }
    
    @Override
    public int getType() {
        return 10;
    }
    
    public boolean isEmpty() {
        return this.tablesAndViews.isEmpty() && this.domains.isEmpty() && this.synonyms.isEmpty() && this.indexes.isEmpty() && this.sequences.isEmpty() && this.triggers.isEmpty() && this.constraints.isEmpty() && this.constants.isEmpty() && this.functionsAndAggregates.isEmpty();
    }
    
    @Override
    public ArrayList<DbObject> getChildren() {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        for (final Right e : this.database.getAllRights()) {
            if (e.getGrantedObject() == this) {
                smallArrayList.add(e);
            }
        }
        return (ArrayList<DbObject>)smallArrayList;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.removeChildrenFromMap(sessionLocal, this.triggers);
        this.removeChildrenFromMap(sessionLocal, this.constraints);
        int n = 1;
        while (!this.tablesAndViews.isEmpty()) {
            int n2 = 0;
            for (final Table table : this.tablesAndViews.values()) {
                if (table.getName() != null) {
                    final Table dependentTable = this.database.getDependentTable(table, table);
                    if (dependentTable == null) {
                        this.database.removeSchemaObject(sessionLocal, table);
                        n2 = 1;
                    }
                    else {
                        if (dependentTable.getSchema() != this) {
                            throw DbException.get(90107, table.getTraceSQL(), dependentTable.getTraceSQL());
                        }
                        if (n != 0) {
                            continue;
                        }
                        dependentTable.removeColumnExpressionsDependencies(sessionLocal);
                        dependentTable.setModified();
                        this.database.updateMeta(sessionLocal, dependentTable);
                    }
                }
            }
            n = n2;
        }
        this.removeChildrenFromMap(sessionLocal, this.domains);
        this.removeChildrenFromMap(sessionLocal, this.indexes);
        this.removeChildrenFromMap(sessionLocal, this.sequences);
        this.removeChildrenFromMap(sessionLocal, this.constants);
        this.removeChildrenFromMap(sessionLocal, this.functionsAndAggregates);
        for (final Right right : this.database.getAllRights()) {
            if (right.getGrantedObject() == this) {
                this.database.removeDatabaseObject(sessionLocal, right);
            }
        }
        this.database.removeMeta(sessionLocal, this.getId());
        this.owner = null;
        this.invalidate();
    }
    
    private void removeChildrenFromMap(final SessionLocal sessionLocal, final ConcurrentHashMap<String, ? extends SchemaObject> concurrentHashMap) {
        if (!concurrentHashMap.isEmpty()) {
            for (final SchemaObject schemaObject : concurrentHashMap.values()) {
                if (schemaObject.isValid()) {
                    this.database.removeSchemaObject(sessionLocal, schemaObject);
                }
            }
        }
    }
    
    public RightOwner getOwner() {
        return this.owner;
    }
    
    public ArrayList<String> getTableEngineParams() {
        return this.tableEngineParams;
    }
    
    public void setTableEngineParams(final ArrayList<String> tableEngineParams) {
        this.tableEngineParams = tableEngineParams;
    }
    
    private Map<String, SchemaObject> getMap(final int i) {
        Object o = null;
        switch (i) {
            case 0: {
                o = this.tablesAndViews;
                break;
            }
            case 12: {
                o = this.domains;
                break;
            }
            case 15: {
                o = this.synonyms;
                break;
            }
            case 3: {
                o = this.sequences;
                break;
            }
            case 1: {
                o = this.indexes;
                break;
            }
            case 4: {
                o = this.triggers;
                break;
            }
            case 5: {
                o = this.constraints;
                break;
            }
            case 11: {
                o = this.constants;
                break;
            }
            case 9:
            case 14: {
                o = this.functionsAndAggregates;
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + i);
            }
        }
        return (Map<String, SchemaObject>)o;
    }
    
    public void add(final SchemaObject value) {
        if (value.getSchema() != this) {
            throw DbException.getInternalError("wrong schema");
        }
        final String name = value.getName();
        if (this.getMap(value.getType()).putIfAbsent(name, value) != null) {
            throw DbException.getInternalError("object already exists: " + name);
        }
        this.freeUniqueName(name);
    }
    
    public void rename(final SchemaObject schemaObject, final String s) {
        final Map<String, SchemaObject> map = this.getMap(schemaObject.getType());
        if (SysProperties.CHECK) {
            if (!map.containsKey(schemaObject.getName()) && !(schemaObject instanceof MetaTable)) {
                throw DbException.getInternalError("not found: " + schemaObject.getName());
            }
            if (schemaObject.getName().equals(s) || map.containsKey(s)) {
                throw DbException.getInternalError("object already exists: " + s);
            }
        }
        schemaObject.checkRename();
        map.remove(schemaObject.getName());
        this.freeUniqueName(schemaObject.getName());
        schemaObject.rename(s);
        map.put(s, schemaObject);
        this.freeUniqueName(s);
    }
    
    public Table findTableOrView(final SessionLocal sessionLocal, final String key) {
        Table localTempTable = this.tablesAndViews.get(key);
        if (localTempTable == null && sessionLocal != null) {
            localTempTable = sessionLocal.findLocalTempTable(key);
        }
        return localTempTable;
    }
    
    public Table resolveTableOrView(final SessionLocal sessionLocal, final String key) {
        final Table tableOrView = this.findTableOrView(sessionLocal, key);
        if (tableOrView == null) {
            final TableSynonym tableSynonym = this.synonyms.get(key);
            if (tableSynonym != null) {
                return tableSynonym.getSynonymFor();
            }
        }
        return tableOrView;
    }
    
    public TableSynonym getSynonym(final String key) {
        return this.synonyms.get(key);
    }
    
    public Domain findDomain(final String key) {
        return this.domains.get(key);
    }
    
    public Index findIndex(final SessionLocal sessionLocal, final String key) {
        Index localTempTableIndex = this.indexes.get(key);
        if (localTempTableIndex == null) {
            localTempTableIndex = sessionLocal.findLocalTempTableIndex(key);
        }
        return localTempTableIndex;
    }
    
    public TriggerObject findTrigger(final String key) {
        return this.triggers.get(key);
    }
    
    public Sequence findSequence(final String key) {
        return this.sequences.get(key);
    }
    
    public Constraint findConstraint(final SessionLocal sessionLocal, final String key) {
        Constraint localTempTableConstraint = this.constraints.get(key);
        if (localTempTableConstraint == null) {
            localTempTableConstraint = sessionLocal.findLocalTempTableConstraint(key);
        }
        return localTempTableConstraint;
    }
    
    public Constant findConstant(final String key) {
        return this.constants.get(key);
    }
    
    public FunctionAlias findFunction(final String s) {
        final UserDefinedFunction functionOrAggregate = this.findFunctionOrAggregate(s);
        return (functionOrAggregate instanceof FunctionAlias) ? ((FunctionAlias)functionOrAggregate) : null;
    }
    
    public UserAggregate findAggregate(final String s) {
        final UserDefinedFunction functionOrAggregate = this.findFunctionOrAggregate(s);
        return (functionOrAggregate instanceof UserAggregate) ? ((UserAggregate)functionOrAggregate) : null;
    }
    
    public UserDefinedFunction findFunctionOrAggregate(final String key) {
        return this.functionsAndAggregates.get(key);
    }
    
    public void reserveUniqueName(final String e) {
        if (e != null) {
            synchronized (this.temporaryUniqueNames) {
                this.temporaryUniqueNames.add(e);
            }
        }
    }
    
    public void freeUniqueName(final String o) {
        if (o != null) {
            synchronized (this.temporaryUniqueNames) {
                this.temporaryUniqueNames.remove(o);
            }
        }
    }
    
    private String getUniqueName(final DbObject dbObject, final Map<String, ? extends SchemaObject> map, final String str) {
        final StringBuilder sb = new StringBuilder(str);
        final String hexString = Integer.toHexString(dbObject.getName().hashCode());
        synchronized (this.temporaryUniqueNames) {
            for (int i = 0; i < hexString.length(); ++i) {
                final char char1 = hexString.charAt(i);
                final String string = sb.append((char1 >= 'a') ? ((char)(char1 - ' ')) : char1).toString();
                if (!map.containsKey(string) && this.temporaryUniqueNames.add(string)) {
                    return string;
                }
            }
            final int length = sb.append('_').length();
            int j = 0;
            String string2;
            while (true) {
                string2 = sb.append(j).toString();
                if (!map.containsKey(string2) && this.temporaryUniqueNames.add(string2)) {
                    break;
                }
                sb.setLength();
                ++j;
            }
            return string2;
        }
    }
    
    public String getUniqueConstraintName(final SessionLocal sessionLocal, final Table table) {
        Serializable s;
        if (table.isTemporary() && !table.isGlobalTemporary()) {
            s = sessionLocal.getLocalTempTableConstraints();
        }
        else {
            s = this.constraints;
        }
        return this.getUniqueName(table, (Map<String, ? extends SchemaObject>)s, "CONSTRAINT_");
    }
    
    public String getUniqueDomainConstraintName(final SessionLocal sessionLocal, final Domain domain) {
        return this.getUniqueName(domain, this.constraints, "CONSTRAINT_");
    }
    
    public String getUniqueIndexName(final SessionLocal sessionLocal, final Table table, final String s) {
        Serializable s2;
        if (table.isTemporary() && !table.isGlobalTemporary()) {
            s2 = sessionLocal.getLocalTempTableIndexes();
        }
        else {
            s2 = this.indexes;
        }
        return this.getUniqueName(table, (Map<String, ? extends SchemaObject>)s2, s);
    }
    
    public Table getTableOrView(final SessionLocal sessionLocal, final String key) {
        Table localTempTable = this.tablesAndViews.get(key);
        if (localTempTable == null) {
            if (sessionLocal != null) {
                localTempTable = sessionLocal.findLocalTempTable(key);
            }
            if (localTempTable == null) {
                throw DbException.get(42102, key);
            }
        }
        return localTempTable;
    }
    
    public Domain getDomain(final String key) {
        final Domain domain = this.domains.get(key);
        if (domain == null) {
            throw DbException.get(90120, key);
        }
        return domain;
    }
    
    public Index getIndex(final String key) {
        final Index index = this.indexes.get(key);
        if (index == null) {
            throw DbException.get(42112, key);
        }
        return index;
    }
    
    public Constraint getConstraint(final String key) {
        final Constraint constraint = this.constraints.get(key);
        if (constraint == null) {
            throw DbException.get(90057, key);
        }
        return constraint;
    }
    
    public Constant getConstant(final String key) {
        final Constant constant = this.constants.get(key);
        if (constant == null) {
            throw DbException.get(90115, key);
        }
        return constant;
    }
    
    public Sequence getSequence(final String key) {
        final Sequence sequence = this.sequences.get(key);
        if (sequence == null) {
            throw DbException.get(90036, key);
        }
        return sequence;
    }
    
    public ArrayList<SchemaObject> getAll(ArrayList<SchemaObject> smallArrayList) {
        if (smallArrayList == null) {
            smallArrayList = Utils.newSmallArrayList();
        }
        smallArrayList.addAll(this.tablesAndViews.values());
        smallArrayList.addAll(this.domains.values());
        smallArrayList.addAll(this.synonyms.values());
        smallArrayList.addAll(this.sequences.values());
        smallArrayList.addAll(this.indexes.values());
        smallArrayList.addAll(this.triggers.values());
        smallArrayList.addAll(this.constraints.values());
        smallArrayList.addAll(this.constants.values());
        smallArrayList.addAll(this.functionsAndAggregates.values());
        return smallArrayList;
    }
    
    public void getAll(final int n, final ArrayList<SchemaObject> list) {
        list.addAll(this.getMap(n).values());
    }
    
    public Collection<Domain> getAllDomains() {
        return this.domains.values();
    }
    
    public Collection<Constraint> getAllConstraints() {
        return this.constraints.values();
    }
    
    public Collection<Constant> getAllConstants() {
        return this.constants.values();
    }
    
    public Collection<Sequence> getAllSequences() {
        return this.sequences.values();
    }
    
    public Collection<TriggerObject> getAllTriggers() {
        return this.triggers.values();
    }
    
    public Collection<Table> getAllTablesAndViews(final SessionLocal sessionLocal) {
        return this.tablesAndViews.values();
    }
    
    public Collection<Index> getAllIndexes() {
        return this.indexes.values();
    }
    
    public Collection<TableSynonym> getAllSynonyms() {
        return this.synonyms.values();
    }
    
    public Collection<UserDefinedFunction> getAllFunctionsAndAggregates() {
        return this.functionsAndAggregates.values();
    }
    
    public Table getTableOrViewByName(final SessionLocal sessionLocal, final String key) {
        return this.tablesAndViews.get(key);
    }
    
    public void remove(final SchemaObject schemaObject) {
        final String name = schemaObject.getName();
        if (this.getMap(schemaObject.getType()).remove(name) == null) {
            throw DbException.getInternalError("not found: " + name);
        }
        this.freeUniqueName(name);
    }
    
    public Table createTable(final CreateTableData createTableData) {
        synchronized (this.database) {
            if (!createTableData.temporary || createTableData.globalTemporary) {
                this.database.lockMeta(createTableData.session);
            }
            createTableData.schema = this;
            String tableEngine = createTableData.tableEngine;
            if (tableEngine == null) {
                tableEngine = this.database.getSettings().defaultTableEngine;
                if (tableEngine == null) {
                    return this.database.getStore().createTable(createTableData);
                }
                createTableData.tableEngine = tableEngine;
            }
            if (createTableData.tableEngineParams == null) {
                createTableData.tableEngineParams = this.tableEngineParams;
            }
            return this.database.getTableEngine(tableEngine).createTable(createTableData);
        }
    }
    
    public TableSynonym createSynonym(final CreateSynonymData createSynonymData) {
        synchronized (this.database) {
            this.database.lockMeta(createSynonymData.session);
            createSynonymData.schema = this;
            return new TableSynonym(createSynonymData);
        }
    }
    
    public TableLink createTableLink(final int n, final String s, final String s2, final String s3, final String s4, final String s5, final String s6, final String s7, final boolean b, final boolean b2) {
        synchronized (this.database) {
            return new TableLink(this, n, s, s2, s3, s4, s5, s6, s7, b, b2);
        }
    }
}
