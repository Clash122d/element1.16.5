// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http;

import java.io.InputStream;
import java.net.Socket;
import java.util.logging.Level;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import java.io.IOException;

public class ServerRunnable implements Runnable
{
    private NanoHTTPD httpd;
    private final int timeout;
    private IOException bindException;
    private boolean hasBinded;
    
    public ServerRunnable(final NanoHTTPD httpd, final int timeout) {
        this.hasBinded = false;
        this.httpd = httpd;
        this.timeout = timeout;
    }
    
    @Override
    public void run() {
        try {
            this.httpd.getMyServerSocket().bind((this.httpd.hostname != null) ? new InetSocketAddress(this.httpd.hostname, this.httpd.myPort) : new InetSocketAddress(this.httpd.myPort));
            this.hasBinded = true;
        }
        catch (final IOException e) {
            this.bindException = e;
            return;
        }
        do {
            try {
                final Socket finalAccept = this.httpd.getMyServerSocket().accept();
                if (this.timeout > 0) {
                    finalAccept.setSoTimeout(this.timeout);
                }
                final InputStream inputStream = finalAccept.getInputStream();
                this.httpd.asyncRunner.exec(this.httpd.createClientHandler(finalAccept, inputStream));
            }
            catch (final IOException e) {
                NanoHTTPD.LOG.log(Level.FINE, "Communication with the client broken", e);
            }
        } while (!this.httpd.getMyServerSocket().isClosed());
    }
    
    public IOException getBindException() {
        return this.bindException;
    }
    
    public boolean hasBinded() {
        return this.hasBinded;
    }
}
