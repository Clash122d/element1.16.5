// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles;

import java.io.OutputStream;

public interface ITempFile
{
    void delete() throws Exception;
    
    String getName();
    
    OutputStream open() throws Exception;
}
