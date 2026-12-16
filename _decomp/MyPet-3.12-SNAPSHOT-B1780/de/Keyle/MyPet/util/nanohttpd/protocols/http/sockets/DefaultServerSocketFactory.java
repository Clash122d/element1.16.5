// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.sockets;

import java.io.IOException;
import java.net.ServerSocket;
import de.Keyle.MyPet.util.nanohttpd.util.IFactoryThrowing;

public class DefaultServerSocketFactory implements IFactoryThrowing<ServerSocket, IOException>
{
    @Override
    public ServerSocket create() throws IOException {
        return new ServerSocket();
    }
}
