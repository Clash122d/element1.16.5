// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.sql.NClob;
import java.io.Reader;
import java.sql.Clob;
import java.io.InputStream;
import java.sql.Blob;

public interface LobHelper
{
    Blob createBlob(final byte[] p0);
    
    Blob createBlob(final InputStream p0, final long p1);
    
    Clob createClob(final String p0);
    
    Clob createClob(final Reader p0, final long p1);
    
    NClob createNClob(final String p0);
    
    NClob createNClob(final Reader p0, final long p1);
}
