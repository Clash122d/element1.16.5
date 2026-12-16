// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.sql.NClob;
import java.sql.Clob;
import java.sql.Blob;

public abstract class AbstractLobCreator implements LobCreator
{
    @Override
    public Blob wrap(final Blob blob) {
        return SerializableBlobProxy.generateProxy(blob);
    }
    
    @Override
    public Clob wrap(final Clob clob) {
        if (clob instanceof NClob) {
            return this.wrap((NClob)clob);
        }
        return SerializableClobProxy.generateProxy(clob);
    }
    
    @Override
    public NClob wrap(final NClob nclob) {
        return SerializableNClobProxy.generateProxy(nclob);
    }
}
