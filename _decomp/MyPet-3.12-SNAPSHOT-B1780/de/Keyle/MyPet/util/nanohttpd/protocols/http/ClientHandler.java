// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http;

import java.io.OutputStream;
import java.util.logging.Level;
import java.net.SocketTimeoutException;
import java.net.SocketException;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles.ITempFileManager;
import java.net.Socket;
import java.io.InputStream;

public class ClientHandler implements Runnable
{
    private final NanoHTTPD httpd;
    private final InputStream inputStream;
    private final Socket acceptSocket;
    
    public ClientHandler(final NanoHTTPD httpd, final InputStream inputStream, final Socket acceptSocket) {
        this.httpd = httpd;
        this.inputStream = inputStream;
        this.acceptSocket = acceptSocket;
    }
    
    public void close() {
        NanoHTTPD.safeClose(this.inputStream);
        NanoHTTPD.safeClose(this.acceptSocket);
    }
    
    @Override
    public void run() {
        OutputStream outputStream = null;
        try {
            outputStream = this.acceptSocket.getOutputStream();
            final ITempFileManager tempFileManager = this.httpd.getTempFileManagerFactory().create();
            final HTTPSession session = new HTTPSession(this.httpd, tempFileManager, this.inputStream, outputStream, this.acceptSocket.getInetAddress());
            while (!this.acceptSocket.isClosed()) {
                session.execute();
            }
        }
        catch (final Exception e) {
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                NanoHTTPD.LOG.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", e);
            }
        }
        finally {
            NanoHTTPD.safeClose(outputStream);
            NanoHTTPD.safeClose(this.inputStream);
            NanoHTTPD.safeClose(this.acceptSocket);
            this.httpd.asyncRunner.closed(this);
        }
    }
}
