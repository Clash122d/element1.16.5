// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.Role;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.Right;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.table.TableType;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DropDatabase extends DefineCommand
{
    private boolean dropAllObjects;
    private boolean deleteFiles;
    
    public DropDatabase(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    @Override
    public long update() {
        if (this.dropAllObjects) {
            this.dropAllObjects();
        }
        if (this.deleteFiles) {
            this.session.getDatabase().setDeleteFilesOnDisconnect(true);
        }
        return 0L;
    }
    
    private void dropAllObjects() {
        final User user = this.session.getUser();
        user.checkAdmin();
        final Database database = this.session.getDatabase();
        database.lockMeta(this.session);
        boolean b;
        do {
            final ArrayList<Table> allTablesAndViews = database.getAllTablesAndViews();
            final ArrayList list = new ArrayList<Table>(allTablesAndViews.size());
            for (final Table e : allTablesAndViews) {
                if (e.getName() != null && TableType.VIEW == e.getTableType()) {
                    list.add(e);
                }
            }
            for (final Table e2 : allTablesAndViews) {
                if (e2.getName() != null && TableType.TABLE_LINK == e2.getTableType()) {
                    list.add(e2);
                }
            }
            for (final Table e3 : allTablesAndViews) {
                if (e3.getName() != null && TableType.TABLE == e3.getTableType() && !e3.isHidden()) {
                    list.add(e3);
                }
            }
            for (final Table e4 : allTablesAndViews) {
                if (e4.getName() != null && TableType.EXTERNAL_TABLE_ENGINE == e4.getTableType() && !e4.isHidden()) {
                    list.add(e4);
                }
            }
            b = false;
            for (final Table table : list) {
                if (table.getName() == null) {
                    continue;
                }
                if (database.getDependentTable(table, table) == null) {
                    database.removeSchemaObject(this.session, table);
                }
                else {
                    b = true;
                }
            }
        } while (b);
        final Collection<Schema> allSchemasNoMeta = database.getAllSchemasNoMeta();
        for (final Schema schema : allSchemasNoMeta) {
            if (schema.canDrop()) {
                database.removeDatabaseObject(this.session, schema);
            }
        }
        final ArrayList<SchemaObject> list2 = new ArrayList<SchemaObject>();
        final Iterator<Schema> iterator7 = allSchemasNoMeta.iterator();
        while (iterator7.hasNext()) {
            for (final Sequence e5 : iterator7.next().getAllSequences()) {
                if (!e5.getBelongsToTable()) {
                    list2.add(e5);
                }
            }
        }
        addAll(allSchemasNoMeta, 5, list2);
        addAll(allSchemasNoMeta, 4, list2);
        addAll(allSchemasNoMeta, 11, list2);
        addAll(allSchemasNoMeta, 9, list2);
        addAll(allSchemasNoMeta, 12, list2);
        for (final SchemaObject schemaObject : list2) {
            if (schemaObject.getSchema().isValid()) {
                if (schemaObject.isHidden()) {
                    continue;
                }
                database.removeSchemaObject(this.session, schemaObject);
            }
        }
        final Role publicRole = database.getPublicRole();
        for (final RightOwner rightOwner : database.getAllUsersAndRoles()) {
            if (rightOwner != user && rightOwner != publicRole) {
                database.removeDatabaseObject(this.session, rightOwner);
            }
        }
        final Iterator<Right> iterator11 = database.getAllRights().iterator();
        while (iterator11.hasNext()) {
            database.removeDatabaseObject(this.session, iterator11.next());
        }
        final SessionLocal[] sessions = database.getSessions(false);
        for (int length = sessions.length, i = 0; i < length; ++i) {
            sessions[i].setLastIdentity(ValueNull.INSTANCE);
        }
    }
    
    private static void addAll(final Collection<Schema> collection, final int n, final ArrayList<SchemaObject> list) {
        final Iterator<Schema> iterator = collection.iterator();
        while (iterator.hasNext()) {
            iterator.next().getAll(n, list);
        }
    }
    
    public void setDropAllObjects(final boolean dropAllObjects) {
        this.dropAllObjects = dropAllObjects;
    }
    
    public void setDeleteFiles(final boolean deleteFiles) {
        this.deleteFiles = deleteFiles;
    }
    
    @Override
    public int getType() {
        return 38;
    }
}
