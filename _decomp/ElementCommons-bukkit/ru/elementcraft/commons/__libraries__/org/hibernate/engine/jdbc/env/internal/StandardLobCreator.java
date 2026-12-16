// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.NonContextualLobCreator;
import java.io.Reader;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.NClob;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;

public class StandardLobCreator extends BlobAndClobCreator
{
    public static final LobCreationContext.Callback<NClob> CREATE_NCLOB_CALLBACK;
    
    public StandardLobCreator(final LobCreationContext lobCreationContext) {
        super(lobCreationContext);
    }
    
    public NClob createNClob() {
        return this.lobCreationContext.fromContext(StandardLobCreator.CREATE_NCLOB_CALLBACK);
    }
    
    @Override
    public NClob createNClob(final String string) {
        try {
            final NClob nclob = this.createNClob();
            nclob.setString(1L, string);
            return nclob;
        }
        catch (final SQLException e) {
            throw new JDBCException("Unable to set NCLOB string after creation", e);
        }
    }
    
    @Override
    public NClob createNClob(final Reader reader, final long length) {
        return NonContextualLobCreator.INSTANCE.createNClob(reader, length);
    }
    
    static {
        CREATE_NCLOB_CALLBACK = Connection::createNClob;
    }
}
