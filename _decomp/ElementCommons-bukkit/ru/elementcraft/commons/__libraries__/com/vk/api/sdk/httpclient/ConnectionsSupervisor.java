// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.httpclient;

import org.slf4j.LoggerFactory;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpUriRequest;
import java.util.Map;
import org.slf4j.Logger;

public class ConnectionsSupervisor extends Thread
{
    private static final Logger LOG;
    private static final int FULL_CONNECTION_TIMEOUT_S = 60;
    private static final int WAIT_BEFORE_KILL_REQUEST_S = 10;
    private static final int CONNECTIONS_SUPERVISOR_WAIT_MS = 1000;
    private final Map<HttpUriRequest, Long> streams;
    
    ConnectionsSupervisor() {
        this.streams = new ConcurrentHashMap<HttpUriRequest, Long>();
        this.setDaemon(true);
        this.setName("Connections supervisor");
    }
    
    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000L);
            }
            catch (final InterruptedException ex) {}
            final long time = Instant.now().getEpochSecond();
            this.streams.entrySet().stream().filter(entry -> time > entry.getValue()).forEach(entry -> {
                final HttpUriRequest request = entry.getKey();
                if (this.streams.containsKey(request)) {
                    ConnectionsSupervisor.LOG.error(String.format("HttpUriRequest killed after timeout (%d sec.) exceeded: %s", 60, request));
                    request.abort();
                    this.removeRequest(request);
                }
            });
        }
    }
    
    void addRequest(final HttpUriRequest request) {
        this.streams.put(request, Instant.now().getEpochSecond() + 60L + 10L);
    }
    
    void removeRequest(final HttpUriRequest request) {
        this.streams.remove(request);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)ConnectionsSupervisor.class);
    }
}
