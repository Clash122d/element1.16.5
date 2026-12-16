// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;

public class AlterView extends DefineCommand
{
    private boolean ifExists;
    private TableView view;
    
    public AlterView(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setView(final TableView view) {
        this.view = view;
    }
    
    @Override
    public long update() {
        if (this.view == null && this.ifExists) {
            return 0L;
        }
        this.session.getUser().checkSchemaOwner(this.view.getSchema());
        final DbException recompile = this.view.recompile(this.session, false, true);
        if (recompile != null) {
            throw recompile;
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 20;
    }
}
