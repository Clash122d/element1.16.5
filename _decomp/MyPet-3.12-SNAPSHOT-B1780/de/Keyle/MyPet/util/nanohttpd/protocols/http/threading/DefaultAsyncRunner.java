// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.threading;

import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.ClientHandler;
import java.util.List;

public class DefaultAsyncRunner implements IAsyncRunner
{
    protected long requestCount;
    private final List<ClientHandler> running;
    
    public DefaultAsyncRunner() {
        this.running = Collections.synchronizedList(new ArrayList<ClientHandler>());
    }
    
    public List<ClientHandler> getRunning() {
        return this.running;
    }
    
    @Override
    public void closeAll() {
        for (final ClientHandler clientHandler : new ArrayList(this.running)) {
            clientHandler.close();
        }
    }
    
    @Override
    public void closed(final ClientHandler clientHandler) {
        this.running.remove(clientHandler);
    }
    
    @Override
    public void exec(final ClientHandler clientHandler) {
        ++this.requestCount;
        this.running.add(clientHandler);
        this.createThread(clientHandler).start();
    }
    
    protected Thread createThread(final ClientHandler clientHandler) {
        final Thread t = new Thread(clientHandler);
        t.setDaemon(true);
        t.setName("NanoHttpd Request Processor (#" + this.requestCount + ")");
        return t;
    }
}
