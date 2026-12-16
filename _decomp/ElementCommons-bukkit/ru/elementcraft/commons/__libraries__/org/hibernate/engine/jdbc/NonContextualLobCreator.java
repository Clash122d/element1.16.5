// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.sql.NClob;
import java.io.Reader;
import java.sql.Clob;
import java.io.InputStream;
import java.sql.Blob;

public class NonContextualLobCreator extends AbstractLobCreator implements LobCreator
{
    public static final NonContextualLobCreator INSTANCE;
    
    private NonContextualLobCreator() {
    }
    
    @Override
    public Blob createBlob(final byte[] bytes) {
        return BlobProxy.generateProxy(bytes);
    }
    
    @Override
    public Blob createBlob(final InputStream stream, final long length) {
        return BlobProxy.generateProxy(stream, length);
    }
    
    @Override
    public Clob createClob(final String string) {
        return ClobProxy.generateProxy(string);
    }
    
    @Override
    public Clob createClob(final Reader reader, final long length) {
        return ClobProxy.generateProxy(reader, length);
    }
    
    @Override
    public NClob createNClob(final String string) {
        return NClobProxy.generateProxy(string);
    }
    
    @Override
    public NClob createNClob(final Reader reader, final long length) {
        return NClobProxy.generateProxy(reader, length);
    }
    
    static {
        INSTANCE = new NonContextualLobCreator();
    }
}
