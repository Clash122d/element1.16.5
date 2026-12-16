// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import ru.elementcraft.commons.__libraries__.h2.value.ValueClob;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBlob;
import java.io.IOException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionRemote;

public class LobStorageFrontend implements LobStorageInterface
{
    public static final int TABLE_ID_SESSION_VARIABLE = -1;
    public static final int TABLE_TEMP = -2;
    public static final int TABLE_RESULT = -3;
    private final SessionRemote sessionRemote;
    
    public LobStorageFrontend(final SessionRemote sessionRemote) {
        this.sessionRemote = sessionRemote;
    }
    
    @Override
    public void removeLob(final ValueLob valueLob) {
    }
    
    @Override
    public InputStream getInputStream(final long n, final long n2) throws IOException {
        throw new IllegalStateException();
    }
    
    @Override
    public InputStream getInputStream(final long n, final int n2, final long n3) throws IOException {
        throw new IllegalStateException();
    }
    
    @Override
    public boolean isReadOnly() {
        return false;
    }
    
    @Override
    public ValueLob copyLob(final ValueLob valueLob, final int n) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void removeAllForTable(final int n) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public ValueBlob createBlob(final InputStream inputStream, final long n) {
        return ValueBlob.createTempBlob(inputStream, n, this.sessionRemote);
    }
    
    @Override
    public ValueClob createClob(final Reader reader, final long n) {
        return ValueClob.createTempClob(reader, n, this.sessionRemote);
    }
}
