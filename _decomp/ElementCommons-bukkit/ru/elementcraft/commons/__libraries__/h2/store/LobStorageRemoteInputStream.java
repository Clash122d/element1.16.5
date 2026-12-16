// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionRemote;
import java.io.InputStream;

public class LobStorageRemoteInputStream extends InputStream
{
    private final SessionRemote sessionRemote;
    private final long lobId;
    private final byte[] hmac;
    private long pos;
    
    public LobStorageRemoteInputStream(final SessionRemote sessionRemote, final long lobId, final byte[] hmac) {
        this.sessionRemote = sessionRemote;
        this.lobId = lobId;
        this.hmac = hmac;
    }
    
    @Override
    public int read() throws IOException {
        final byte[] array = { 0 };
        final int read = this.read(array, 0, 1);
        return (read < 0) ? read : (array[0] & 0xFF);
    }
    
    @Override
    public int read(final byte[] array) throws IOException {
        return this.read(array, 0, array.length);
    }
    
    @Override
    public int read(final byte[] array, final int n, int lob) throws IOException {
        assert lob >= 0;
        if (lob == 0) {
            return 0;
        }
        try {
            lob = this.sessionRemote.readLob(this.lobId, this.hmac, this.pos, array, n, lob);
        }
        catch (final DbException ex) {
            throw DataUtils.convertToIOException(ex);
        }
        if (lob == 0) {
            return -1;
        }
        this.pos += lob;
        return lob;
    }
}
