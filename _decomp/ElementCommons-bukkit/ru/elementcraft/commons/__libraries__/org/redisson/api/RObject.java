// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.concurrent.TimeUnit;

public interface RObject extends RObjectAsync
{
    Long getIdleTime();
    
    int getReferenceCount();
    
    int getAccessFrequency();
    
    ObjectEncoding getInternalEncoding();
    
    long sizeInMemory();
    
    void restore(final byte[] p0);
    
    void restore(final byte[] p0, final long p1, final TimeUnit p2);
    
    void restoreAndReplace(final byte[] p0);
    
    void restoreAndReplace(final byte[] p0, final long p1, final TimeUnit p2);
    
    byte[] dump();
    
    boolean touch();
    
    void migrate(final String p0, final int p1, final int p2, final long p3);
    
    void copy(final String p0, final int p1, final int p2, final long p3);
    
    boolean copy(final String p0);
    
    boolean copy(final String p0, final int p1);
    
    boolean copyAndReplace(final String p0);
    
    boolean copyAndReplace(final String p0, final int p1);
    
    boolean move(final int p0);
    
    String getName();
    
    boolean delete();
    
    boolean unlink();
    
    void rename(final String p0);
    
    boolean renamenx(final String p0);
    
    boolean isExists();
    
    Codec getCodec();
    
    int addListener(final ObjectListener p0);
    
    void removeListener(final int p0);
}
