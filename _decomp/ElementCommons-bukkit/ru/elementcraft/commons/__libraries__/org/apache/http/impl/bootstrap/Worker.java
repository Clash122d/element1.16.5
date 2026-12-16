// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.bootstrap;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpCoreContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.BasicHttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.ExceptionLogger;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpServerConnection;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpService;

class Worker implements Runnable
{
    private final HttpService httpservice;
    private final HttpServerConnection conn;
    private final ExceptionLogger exceptionLogger;
    
    Worker(final HttpService httpservice, final HttpServerConnection conn, final ExceptionLogger exceptionLogger) {
        this.httpservice = httpservice;
        this.conn = conn;
        this.exceptionLogger = exceptionLogger;
    }
    
    public HttpServerConnection getConnection() {
        return this.conn;
    }
    
    @Override
    public void run() {
        try {
            final BasicHttpContext localContext = new BasicHttpContext();
            final HttpCoreContext context = HttpCoreContext.adapt(localContext);
            while (!Thread.interrupted() && this.conn.isOpen()) {
                this.httpservice.handleRequest(this.conn, context);
                localContext.clear();
            }
            this.conn.close();
        }
        catch (final Exception ex) {
            this.exceptionLogger.log(ex);
            try {
                this.conn.shutdown();
            }
            catch (final IOException ex2) {
                this.exceptionLogger.log(ex2);
            }
        }
        finally {
            try {
                this.conn.shutdown();
            }
            catch (final IOException ex3) {
                this.exceptionLogger.log(ex3);
            }
        }
    }
}
