// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.Table;

public class TruncateTable extends DefineCommand
{
    private Table table;
    private boolean restart;
    
    public TruncateTable(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setTable(final Table table) {
        this.table = table;
    }
    
    public void setRestart(final boolean restart) {
        this.restart = restart;
    }
    
    @Override
    public long update() {
        if (!this.table.canTruncate()) {
            throw DbException.get(90106, this.table.getTraceSQL());
        }
        this.session.getUser().checkTableRight(this.table, 2);
        this.table.lock(this.session, 2);
        final long truncate = this.table.truncate(this.session);
        if (this.restart) {
            final Column[] columns = this.table.getColumns();
            for (int length = columns.length, i = 0; i < length; ++i) {
                final Sequence sequence = columns[i].getSequence();
                if (sequence != null) {
                    sequence.modify(sequence.getStartValue(), null, null, null, null, null, null);
                    this.session.getDatabase().updateMeta(this.session, sequence);
                }
            }
        }
        return truncate;
    }
    
    @Override
    public int getType() {
        return 53;
    }
}
