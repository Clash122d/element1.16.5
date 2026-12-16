// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value.lob;

import java.io.BufferedInputStream;
import ru.elementcraft.commons.__libraries__.h2.store.LobStorageRemoteInputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionRemote;

public final class LobDataFetchOnDemand extends LobData
{
    private SessionRemote handler;
    private final int tableId;
    private final long lobId;
    private final byte[] hmac;
    
    public LobDataFetchOnDemand(final DataHandler dataHandler, final int tableId, final long lobId, final byte[] hmac) {
        this.hmac = hmac;
        this.handler = (SessionRemote)dataHandler;
        this.tableId = tableId;
        this.lobId = lobId;
    }
    
    @Override
    public boolean isLinkedToTable() {
        throw new IllegalStateException();
    }
    
    public int getTableId() {
        return this.tableId;
    }
    
    public long getLobId() {
        return this.lobId;
    }
    
    @Override
    public InputStream getInputStream(final long n) {
        return new BufferedInputStream(new LobStorageRemoteInputStream(this.handler, this.lobId, this.hmac));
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
