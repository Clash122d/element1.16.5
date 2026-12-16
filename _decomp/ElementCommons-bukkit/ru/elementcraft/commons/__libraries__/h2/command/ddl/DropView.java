// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.table.TableType;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintActionType;

public class DropView extends SchemaCommand
{
    private String viewName;
    private boolean ifExists;
    private ConstraintActionType dropAction;
    
    public DropView(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
        this.dropAction = (sessionLocal.getDatabase().getSettings().dropRestrict ? ConstraintActionType.RESTRICT : ConstraintActionType.CASCADE);
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setDropAction(final ConstraintActionType dropAction) {
        this.dropAction = dropAction;
    }
    
    public void setViewName(final String viewName) {
        this.viewName = viewName;
    }
    
    @Override
    public long update() {
        final Table tableOrView = this.getSchema().findTableOrView(this.session, this.viewName);
        if (tableOrView == null) {
            if (!this.ifExists) {
                throw DbException.get(90037, this.viewName);
            }
        }
        else {
            if (TableType.VIEW != tableOrView.getTableType()) {
                throw DbException.get(90037, this.viewName);
            }
            this.session.getUser().checkSchemaOwner(tableOrView.getSchema());
            if (this.dropAction == ConstraintActionType.RESTRICT) {
                for (final DbObject dbObject : tableOrView.getChildren()) {
                    if (dbObject instanceof TableView) {
                        throw DbException.get(90107, this.viewName, dbObject.getName());
                    }
                }
            }
            final ArrayList list = new ArrayList(((TableView)tableOrView).getTables());
            tableOrView.lock(this.session, 2);
            this.session.getDatabase().removeSchemaObject(this.session, tableOrView);
            for (final Table table : list) {
                if (TableType.VIEW == table.getTableType()) {
                    final TableView tableView = (TableView)table;
                    if (!tableView.isTableExpression() || tableView.getName() == null) {
                        continue;
                    }
                    this.session.getDatabase().removeSchemaObject(this.session, tableView);
                }
            }
            this.session.getDatabase().unlockMeta(this.session);
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 48;
    }
}
