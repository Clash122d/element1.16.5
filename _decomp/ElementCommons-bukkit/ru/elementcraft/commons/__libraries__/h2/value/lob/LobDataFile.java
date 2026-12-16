// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value.lob;

import java.io.BufferedInputStream;
import ru.elementcraft.commons.__libraries__.h2.store.FileStoreInputStream;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.store.FileStore;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;

public final class LobDataFile extends LobData
{
    private DataHandler handler;
    private final String fileName;
    private final FileStore tempFile;
    
    public LobDataFile(final DataHandler handler, final String fileName, final FileStore tempFile) {
        this.handler = handler;
        this.fileName = fileName;
        this.tempFile = tempFile;
    }
    
    @Override
    public void remove(final ValueLob valueLob) {
        if (this.fileName != null) {
            if (this.tempFile != null) {
                this.tempFile.stopAutoDelete();
            }
            synchronized (this.handler.getLobSyncObject()) {
                FileUtils.delete(this.fileName);
            }
        }
    }
    
    @Override
    public InputStream getInputStream(final long n) {
        return new BufferedInputStream(new FileStoreInputStream(this.handler.openFile(this.fileName, "r", true), false, SysProperties.lobCloseBetweenReads), 4096);
    }
    
    @Override
    public DataHandler getDataHandler() {
        return this.handler;
    }
    
    @Override
    public String toString() {
        return "lob-file: " + this.fileName;
    }
}
