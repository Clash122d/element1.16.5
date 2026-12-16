// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.Body;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.RandomAccessBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import java.io.File;

public final class FileBodyGenerator implements BodyGenerator
{
    private final File file;
    private final long regionSeek;
    private final long regionLength;
    
    public FileBodyGenerator(final File file) {
        this(file, 0L, file.length());
    }
    
    public FileBodyGenerator(final File file, final long regionSeek, final long regionLength) {
        this.file = Assertions.assertNotNull(file, "file");
        this.regionLength = regionLength;
        this.regionSeek = regionSeek;
    }
    
    public File getFile() {
        return this.file;
    }
    
    public long getRegionLength() {
        return this.regionLength;
    }
    
    public long getRegionSeek() {
        return this.regionSeek;
    }
    
    @Override
    public RandomAccessBody createBody() {
        throw new UnsupportedOperationException("FileBodyGenerator.createBody isn't used, Netty direclt sends the file");
    }
}
