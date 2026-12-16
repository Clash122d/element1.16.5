// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBlob;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.value.ValueClob;
import java.io.Reader;

public interface LobStorageInterface
{
    ValueClob createClob(final Reader p0, final long p1);
    
    ValueBlob createBlob(final InputStream p0, final long p1);
    
    ValueLob copyLob(final ValueLob p0, final int p1);
    
    InputStream getInputStream(final long p0, final long p1) throws IOException;
    
    InputStream getInputStream(final long p0, final int p1, final long p2) throws IOException;
    
    void removeLob(final ValueLob p0);
    
    void removeAllForTable(final int p0);
    
    boolean isReadOnly();
    
    default void close() {
    }
}
