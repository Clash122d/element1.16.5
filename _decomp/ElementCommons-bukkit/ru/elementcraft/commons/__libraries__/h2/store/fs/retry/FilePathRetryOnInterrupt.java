// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.retry;

import java.io.IOException;
import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePathWrapper;

public class FilePathRetryOnInterrupt extends FilePathWrapper
{
    static final String SCHEME = "retry";
    
    @Override
    public FileChannel open(final String s) throws IOException {
        return new FileRetryOnInterrupt(this.name.substring(this.getScheme().length() + 1), s);
    }
    
    @Override
    public String getScheme() {
        return "retry";
    }
}
