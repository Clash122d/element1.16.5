// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;

public abstract class CommandWithColumns extends SchemaCommand
{
    private ArrayList<DefineCommand> constraintCommands;
    private AlterTableAddConstraint primaryKey;
    
    protected CommandWithColumns(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public abstract void addColumn(final Column p0);
    
    public void addConstraintCommand(final DefineCommand e) {
        if (!(e instanceof CreateIndex)) {
            final AlterTableAddConstraint primaryKey = (AlterTableAddConstraint)e;
            if (primaryKey.getType() == 6 && this.setPrimaryKey(primaryKey)) {
                return;
            }
        }
        this.getConstraintCommands().add(e);
    }
    
    protected void changePrimaryKeysToNotNull(final ArrayList<Column> list) {
        if (this.primaryKey != null) {
            final IndexColumn[] indexColumns = this.primaryKey.getIndexColumns();
            for (final Column column : list) {
                final IndexColumn[] array = indexColumns;
                for (int length = array.length, i = 0; i < length; ++i) {
                    if (column.getName().equals(array[i].columnName)) {
                        column.setNullable(false);
                    }
                }
            }
        }
    }
    
    protected void createConstraints() {
        if (this.constraintCommands != null) {
            for (final DefineCommand defineCommand : this.constraintCommands) {
                defineCommand.setTransactional(this.transactional);
                defineCommand.update();
            }
        }
    }
    
    protected ArrayList<Sequence> generateSequences(final ArrayList<Column> list, final boolean b) {
        final ArrayList<Sequence> list2 = new ArrayList<Sequence>((list == null) ? 0 : list.size());
        if (list != null) {
            for (final Column column : list) {
                if (column.hasIdentityOptions()) {
                    column.initializeSequence(this.session, this.getSchema(), this.session.getDatabase().allocateObjectId(), b);
                    if (!"''".equals(this.session.getDatabase().getCluster())) {
                        throw DbException.getUnsupportedException("CLUSTERING && identity columns");
                    }
                }
                final Sequence sequence = column.getSequence();
                if (sequence != null) {
                    list2.add(sequence);
                }
            }
        }
        return list2;
    }
    
    private ArrayList<DefineCommand> getConstraintCommands() {
        if (this.constraintCommands == null) {
            this.constraintCommands = new ArrayList<DefineCommand>();
        }
        return this.constraintCommands;
    }
    
    private boolean setPrimaryKey(final AlterTableAddConstraint primaryKey) {
        if (this.primaryKey != null) {
            final IndexColumn[] indexColumns = this.primaryKey.getIndexColumns();
            final IndexColumn[] indexColumns2 = primaryKey.getIndexColumns();
            final int length = indexColumns2.length;
            if (length != indexColumns.length) {
                throw DbException.get(90017);
            }
            for (int i = 0; i < length; ++i) {
                if (!indexColumns2[i].columnName.equals(indexColumns[i].columnName)) {
                    throw DbException.get(90017);
                }
            }
            if (this.primaryKey.getConstraintName() != null) {
                return true;
            }
            this.constraintCommands.remove(this.primaryKey);
        }
        this.primaryKey = primaryKey;
        return false;
    }
    
    public AlterTableAddConstraint getPrimaryKey() {
        return this.primaryKey;
    }
}
