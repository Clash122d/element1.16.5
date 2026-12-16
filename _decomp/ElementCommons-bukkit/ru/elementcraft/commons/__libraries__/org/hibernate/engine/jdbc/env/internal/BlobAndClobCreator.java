// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import java.sql.Connection;
import java.sql.NClob;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.NonContextualLobCreator;
import java.io.InputStream;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.Clob;
import java.sql.Blob;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.AbstractLobCreator;

public class BlobAndClobCreator extends AbstractLobCreator implements LobCreator
{
    public static final LobCreationContext.Callback<Blob> CREATE_BLOB_CALLBACK;
    public static final LobCreationContext.Callback<Clob> CREATE_CLOB_CALLBACK;
    protected final LobCreationContext lobCreationContext;
    
    public BlobAndClobCreator(final LobCreationContext lobCreationContext) {
        this.lobCreationContext = lobCreationContext;
    }
    
    public Blob createBlob() {
        return this.lobCreationContext.fromContext(BlobAndClobCreator.CREATE_BLOB_CALLBACK);
    }
    
    @Override
    public Blob createBlob(final byte[] bytes) {
        final Blob blob = this.createBlob();
        try {
            blob.setBytes(1L, bytes);
            return blob;
        }
        catch (final SQLException e) {
            throw new JDBCException("Unable to set BLOB bytes after creation", e);
        }
    }
    
    @Override
    public Blob createBlob(final InputStream stream, final long length) {
        return NonContextualLobCreator.INSTANCE.createBlob(stream, length);
    }
    
    public Clob createClob() {
        return this.lobCreationContext.fromContext(BlobAndClobCreator.CREATE_CLOB_CALLBACK);
    }
    
    @Override
    public Clob createClob(final String string) {
        try {
            final Clob clob = this.createClob();
            clob.setString(1L, string);
            return clob;
        }
        catch (final SQLException e) {
            throw new JDBCException("Unable to set CLOB string after creation", e);
        }
    }
    
    @Override
    public Clob createClob(final Reader reader, final long length) {
        return NonContextualLobCreator.INSTANCE.createClob(reader, length);
    }
    
    @Override
    public NClob createNClob(final String string) {
        return NonContextualLobCreator.INSTANCE.createNClob(string);
    }
    
    @Override
    public NClob createNClob(final Reader reader, final long length) {
        return NonContextualLobCreator.INSTANCE.createNClob(reader, length);
    }
    
    static {
        CREATE_BLOB_CALLBACK = Connection::createBlob;
        CREATE_CLOB_CALLBACK = Connection::createClob;
    }
}
