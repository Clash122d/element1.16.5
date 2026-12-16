// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.util.SmallLRUCache;
import ru.elementcraft.commons.__libraries__.h2.util.TempFileDeleter;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public interface DataHandler
{
    String getDatabasePath();
    
    FileStore openFile(final String p0, final String p1, final boolean p2);
    
    void checkPowerOff() throws DbException;
    
    void checkWritingAllowed() throws DbException;
    
    int getMaxLengthInplaceLob();
    
    TempFileDeleter getTempFileDeleter();
    
    Object getLobSyncObject();
    
    SmallLRUCache<String, String[]> getLobFileListCache();
    
    LobStorageInterface getLobStorage();
    
    int readLob(final long p0, final byte[] p1, final long p2, final byte[] p3, final int p4, final int p5);
    
    CompareMode getCompareMode();
}
