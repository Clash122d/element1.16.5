// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintReferential;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class AlterTableRenameColumn extends AlterTable
{
    private boolean ifExists;
    private String oldName;
    private String newName;
    
    public AlterTableRenameColumn(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setOldColumnName(final String oldName) {
        this.oldName = oldName;
    }
    
    public void setNewColumnName(final String newName) {
        this.newName = newName;
    }
    
    public long update(final Table table) {
        final Column column = table.getColumn(this.oldName, this.ifExists);
        if (column == null) {
            return 0L;
        }
        table.checkSupportAlter();
        table.renameColumn(column, this.newName);
        table.setModified();
        final Database database = this.session.getDatabase();
        database.updateMeta(this.session, table);
        for (final DbObject dbObject : table.getChildren()) {
            if (dbObject instanceof ConstraintReferential) {
                ((ConstraintReferential)dbObject).updateOnTableColumnRename();
            }
        }
        for (final DbObject dbObject2 : table.getChildren()) {
            if (dbObject2.getCreateSQL() != null) {
                database.updateMeta(this.session, dbObject2);
            }
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 16;
    }
}
