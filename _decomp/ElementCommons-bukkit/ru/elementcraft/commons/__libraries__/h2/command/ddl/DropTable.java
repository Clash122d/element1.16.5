// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintActionType;

public class DropTable extends DefineCommand
{
    private boolean ifExists;
    private ConstraintActionType dropAction;
    private final ArrayList<SchemaAndTable> tables;
    
    public DropTable(final SessionLocal sessionLocal) {
        super(sessionLocal);
        this.tables = Utils.newSmallArrayList();
        this.dropAction = (sessionLocal.getDatabase().getSettings().dropRestrict ? ConstraintActionType.RESTRICT : ConstraintActionType.CASCADE);
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void addTable(final Schema schema, final String s) {
        this.tables.add(new SchemaAndTable(schema, s));
    }
    
    private boolean prepareDrop() {
        final HashSet set = new HashSet();
        for (final SchemaAndTable schemaAndTable : this.tables) {
            final String tableName = schemaAndTable.tableName;
            final Table tableOrView = schemaAndTable.schema.findTableOrView(this.session, tableName);
            if (tableOrView == null) {
                if (!this.ifExists) {
                    throw DbException.get(42102, tableName);
                }
                continue;
            }
            else {
                this.session.getUser().checkTableRight(tableOrView, 32);
                if (!tableOrView.canDrop()) {
                    throw DbException.get(90118, tableName);
                }
                set.add(tableOrView);
            }
        }
        if (set.isEmpty()) {
            return false;
        }
        for (final Table table : set) {
            final ArrayList<String> elements = new ArrayList<String>();
            if (this.dropAction == ConstraintActionType.RESTRICT) {
                final CopyOnWriteArrayList<TableView> dependentViews = table.getDependentViews();
                if (dependentViews != null && !dependentViews.isEmpty()) {
                    for (final TableView o : dependentViews) {
                        if (!set.contains(o)) {
                            elements.add(o.getName());
                        }
                    }
                }
                final ArrayList<Constraint> constraints = table.getConstraints();
                if (constraints != null && !constraints.isEmpty()) {
                    for (final Constraint constraint : constraints) {
                        if (!set.contains(constraint.getTable())) {
                            elements.add(constraint.getName());
                        }
                    }
                }
                if (!elements.isEmpty()) {
                    throw DbException.get(90107, table.getName(), String.join(", ", elements));
                }
            }
            table.lock(this.session, 2);
        }
        return true;
    }
    
    private void executeDrop() {
        for (final SchemaAndTable schemaAndTable : this.tables) {
            final Table tableOrView = schemaAndTable.schema.findTableOrView(this.session, schemaAndTable.tableName);
            if (tableOrView != null) {
                tableOrView.setModified();
                final Database database = this.session.getDatabase();
                database.lockMeta(this.session);
                database.removeSchemaObject(this.session, tableOrView);
            }
        }
    }
    
    @Override
    public long update() {
        if (this.prepareDrop()) {
            this.executeDrop();
        }
        return 0L;
    }
    
    public void setDropAction(final ConstraintActionType dropAction) {
        this.dropAction = dropAction;
    }
    
    @Override
    public int getType() {
        return 44;
    }
    
    private static final class SchemaAndTable
    {
        final Schema schema;
        final String tableName;
        
        SchemaAndTable(final Schema schema, final String tableName) {
            this.schema = schema;
            this.tableName = tableName;
        }
    }
}
