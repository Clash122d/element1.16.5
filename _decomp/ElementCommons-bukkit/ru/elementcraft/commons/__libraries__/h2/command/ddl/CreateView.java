// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.table.TableType;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;

public class CreateView extends SchemaOwnerCommand
{
    private Query select;
    private String viewName;
    private boolean ifNotExists;
    private String selectSQL;
    private String[] columnNames;
    private String comment;
    private boolean orReplace;
    private boolean force;
    private boolean isTableExpression;
    
    public CreateView(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setViewName(final String viewName) {
        this.viewName = viewName;
    }
    
    public void setSelect(final Query select) {
        this.select = select;
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    public void setSelectSQL(final String selectSQL) {
        this.selectSQL = selectSQL;
    }
    
    public void setColumnNames(final String[] columnNames) {
        this.columnNames = columnNames;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    public void setOrReplace(final boolean orReplace) {
        this.orReplace = orReplace;
    }
    
    public void setForce(final boolean force) {
        this.force = force;
    }
    
    public void setTableExpression(final boolean isTableExpression) {
        this.isTableExpression = isTableExpression;
    }
    
    @Override
    long update(final Schema schema) {
        final Database database = this.session.getDatabase();
        TableView tableViewMaybeRecursive = null;
        final Table tableOrView = schema.findTableOrView(this.session, this.viewName);
        if (tableOrView != null) {
            if (this.ifNotExists) {
                return 0L;
            }
            if (!this.orReplace || TableType.VIEW != tableOrView.getTableType()) {
                throw DbException.get(90038, this.viewName);
            }
            tableViewMaybeRecursive = (TableView)tableOrView;
        }
        final int objectId = this.getObjectId();
        String s;
        if (this.select == null) {
            s = this.selectSQL;
        }
        else {
            final ArrayList<Parameter> parameters = this.select.getParameters();
            if (parameters != null && !parameters.isEmpty()) {
                throw DbException.getUnsupportedException("parameters in views");
            }
            s = this.select.getPlanSQL(0);
        }
        Column[] array = null;
        Column[] array2 = null;
        if (this.columnNames != null) {
            array = new Column[this.columnNames.length];
            array2 = new Column[this.columnNames.length];
            for (int i = 0; i < this.columnNames.length; ++i) {
                array[i] = new Column(this.columnNames[i], TypeInfo.TYPE_UNKNOWN);
                array2[i] = new Column(this.columnNames[i], TypeInfo.TYPE_VARCHAR);
            }
        }
        if (tableViewMaybeRecursive == null) {
            if (this.isTableExpression) {
                tableViewMaybeRecursive = TableView.createTableViewMaybeRecursive(schema, objectId, this.viewName, s, null, array2, this.session, false, this.isTableExpression, false, database);
            }
            else {
                tableViewMaybeRecursive = new TableView(schema, objectId, this.viewName, s, null, array, this.session, false, false, this.isTableExpression, false);
            }
        }
        else {
            tableViewMaybeRecursive.replace(s, array, this.session, false, this.force, false);
            tableViewMaybeRecursive.setModified();
        }
        if (this.comment != null) {
            tableViewMaybeRecursive.setComment(this.comment);
        }
        if (tableOrView == null) {
            database.addSchemaObject(this.session, tableViewMaybeRecursive);
            database.unlockMeta(this.session);
        }
        else {
            database.updateMeta(this.session, tableViewMaybeRecursive);
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 34;
    }
}
