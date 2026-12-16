// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.util;

import java.util.logging.Level;
import java.io.IOException;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.NanoHTTPD;
import java.util.logging.Logger;

public class ServerRunner
{
    private static final Logger LOG;
    
    public static void executeInstance(final NanoHTTPD server) {
        try {
            server.start(5000, false);
        }
        catch (final IOException ioe) {
            System.err.println("Couldn't start server:\n" + ioe);
            System.exit(-1);
        }
        System.out.println("Server started, Hit Enter to stop.\n");
        try {
            System.in.read();
        }
        catch (final Throwable t) {}
        server.stop();
        System.out.println("Server stopped.\n");
    }
    
    public static <T extends NanoHTTPD> void run(final Class<T> serverClass) {
        try {
            executeInstance(serverClass.newInstance());
        }
        catch (final Exception e) {
            ServerRunner.LOG.log(Level.SEVERE, "Could not create server", e);
        }
    }
    
    static {
        LOG = Logger.getLogger(ServerRunner.class.getName());
    }
}
