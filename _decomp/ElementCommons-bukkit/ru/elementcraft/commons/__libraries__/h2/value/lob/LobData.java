// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value.lob;

import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import java.io.InputStream;

public abstract class LobData
{
    LobData() {
    }
    
    public abstract InputStream getInputStream(final long p0);
    
    public DataHandler getDataHandler() {
        return null;
    }
    
    public boolean isLinkedToTable() {
        return false;
    }
    
    public void remove(final ValueLob valueLob) {
    }
    
    public int getMemory() {
        return 140;
    }
}
