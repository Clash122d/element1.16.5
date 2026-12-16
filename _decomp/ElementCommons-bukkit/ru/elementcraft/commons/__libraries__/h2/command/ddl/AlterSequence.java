// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.table.Column;

public class AlterSequence extends SchemaOwnerCommand
{
    private boolean ifExists;
    private Column column;
    private Boolean always;
    private String sequenceName;
    private Sequence sequence;
    private SequenceOptions options;
    
    public AlterSequence(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
        this.transactional = true;
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setSequenceName(final String sequenceName) {
        this.sequenceName = sequenceName;
    }
    
    public void setOptions(final SequenceOptions options) {
        this.options = options;
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    public void setColumn(final Column column, final Boolean always) {
        this.column = column;
        this.always = always;
        this.sequence = column.getSequence();
        if (this.sequence == null && !this.ifExists) {
            throw DbException.get(90036, column.getTraceSQL());
        }
    }
    
    @Override
    long update(final Schema schema) {
        if (this.sequence == null) {
            this.sequence = schema.findSequence(this.sequenceName);
            if (this.sequence == null) {
                if (!this.ifExists) {
                    throw DbException.get(90036, this.sequenceName);
                }
                return 0L;
            }
        }
        if (this.column != null) {
            this.session.getUser().checkTableRight(this.column.getTable(), 32);
        }
        this.options.setDataType(this.sequence.getDataType());
        final Long startValue = this.options.getStartValue(this.session);
        this.sequence.modify(this.options.getRestartValue(this.session, (startValue != null) ? ((long)startValue) : this.sequence.getStartValue()), startValue, this.options.getMinValue(this.sequence, this.session), this.options.getMaxValue(this.sequence, this.session), this.options.getIncrement(this.session), this.options.getCycle(), this.options.getCacheSize(this.session));
        this.sequence.flush(this.session);
        if (this.column != null && this.always != null) {
            this.column.setSequence(this.sequence, this.always);
            this.session.getDatabase().updateMeta(this.session, this.column.getTable());
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 54;
    }
}
