// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.threading;

import de.Keyle.MyPet.util.nanohttpd.protocols.http.ClientHandler;

public interface IAsyncRunner
{
    void closeAll();
    
    void closed(final ClientHandler p0);
    
    void exec(final ClientHandler p0);
}
