// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.NClob;
import java.sql.Clob;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.Blob;

public interface LobMergeStrategy
{
    Blob mergeBlob(final Blob p0, final Blob p1, final SharedSessionContractImplementor p2);
    
    Clob mergeClob(final Clob p0, final Clob p1, final SharedSessionContractImplementor p2);
    
    NClob mergeNClob(final NClob p0, final NClob p1, final SharedSessionContractImplementor p2);
}
