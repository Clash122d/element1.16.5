// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateSynonymData;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;

public class TableSynonym extends SchemaObject
{
    private CreateSynonymData data;
    private Table synonymFor;
    
    public TableSynonym(final CreateSynonymData data) {
        super(data.schema, data.id, data.synonymName, 11);
        this.data = data;
    }
    
    public Table getSynonymFor() {
        return this.synonymFor;
    }
    
    public void updateData(final CreateSynonymData data) {
        this.data = data;
    }
    
    @Override
    public int getType() {
        return 15;
    }
    
    @Override
    public String getCreateSQLForCopy(final Table table, final String s) {
        return this.synonymFor.getCreateSQLForCopy(table, s);
    }
    
    @Override
    public void rename(final String s) {
        throw DbException.getUnsupportedException("SYNONYM");
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.synonymFor.removeSynonym(this);
        this.database.removeMeta(sessionLocal, this.getId());
    }
    
    @Override
    public String getCreateSQL() {
        final StringBuilder sb = new StringBuilder("CREATE SYNONYM ");
        this.getSQL(sb, 0).append(" FOR ");
        ParserUtil.quoteIdentifier(sb, this.data.synonymForSchema.getName(), 0).append('.');
        ParserUtil.quoteIdentifier(sb, this.data.synonymFor, 0);
        return sb.toString();
    }
    
    @Override
    public String getDropSQL() {
        return this.getSQL(new StringBuilder("DROP SYNONYM "), 0).toString();
    }
    
    @Override
    public void checkRename() {
        throw DbException.getUnsupportedException("SYNONYM");
    }
    
    public String getSynonymForName() {
        return this.data.synonymFor;
    }
    
    public Schema getSynonymForSchema() {
        return this.data.synonymForSchema;
    }
    
    public boolean isInvalid() {
        return this.synonymFor.isValid();
    }
    
    public void updateSynonymFor() {
        if (this.synonymFor != null) {
            this.synonymFor.removeSynonym(this);
        }
        (this.synonymFor = this.data.synonymForSchema.getTableOrView(this.data.session, this.data.synonymFor)).addSynonym(this);
    }
}
