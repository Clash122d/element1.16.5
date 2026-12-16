// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value.lob;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;

public final class LobDataDatabase extends LobData
{
    private final DataHandler handler;
    private final int tableId;
    private final long lobId;
    
    public LobDataDatabase(final DataHandler handler, final int tableId, final long lobId) {
        this.handler = handler;
        this.tableId = tableId;
        this.lobId = lobId;
    }
    
    @Override
    public void remove(final ValueLob valueLob) {
        if (this.handler != null) {
            this.handler.getLobStorage().removeLob(valueLob);
        }
    }
    
    @Override
    public boolean isLinkedToTable() {
        return this.tableId >= 0;
    }
    
    public int getTableId() {
        return this.tableId;
    }
    
    public long getLobId() {
        return this.lobId;
    }
    
    @Override
    public InputStream getInputStream(final long n) {
        try {
            return this.handler.getLobStorage().getInputStream(this.lobId, this.tableId, n);
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, this.toString());
        }
    }
    
    @Override
    public DataHandler getDataHandler() {
        return this.handler;
    }
    
    @Override
    public String toString() {
        return "lob-table: table: " + this.tableId + " id: " + this.lobId;
    }
}
