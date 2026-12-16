// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles;

public interface ITempFileManager
{
    void clear();
    
    ITempFile createTempFile(final String p0) throws Exception;
}
