// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler;

import org.slf4j.LoggerFactory;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Response;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncCompletionHandlerBase;

public class TransferCompletionHandler extends AsyncCompletionHandlerBase
{
    private static final Logger logger;
    private final ConcurrentLinkedQueue<TransferListener> listeners;
    private final boolean accumulateResponseBytes;
    private HttpHeaders headers;
    
    public TransferCompletionHandler() {
        this(false);
    }
    
    public TransferCompletionHandler(final boolean accumulateResponseBytes) {
        this.listeners = new ConcurrentLinkedQueue<TransferListener>();
        this.accumulateResponseBytes = accumulateResponseBytes;
    }
    
    public TransferCompletionHandler addTransferListener(final TransferListener t) {
        this.listeners.offer(t);
        return this;
    }
    
    public TransferCompletionHandler removeTransferListener(final TransferListener t) {
        this.listeners.remove(t);
        return this;
    }
    
    public void headers(final HttpHeaders headers) {
        this.headers = headers;
    }
    
    @Override
    public AsyncHandler.State onHeadersReceived(final HttpHeaders headers) throws Exception {
        this.fireOnHeaderReceived(headers);
        return super.onHeadersReceived(headers);
    }
    
    @Override
    public AsyncHandler.State onTrailingHeadersReceived(final HttpHeaders headers) throws Exception {
        this.fireOnHeaderReceived(headers);
        return super.onHeadersReceived(headers);
    }
    
    @Override
    public AsyncHandler.State onBodyPartReceived(final HttpResponseBodyPart content) throws Exception {
        AsyncHandler.State s = AsyncHandler.State.CONTINUE;
        if (this.accumulateResponseBytes) {
            s = super.onBodyPartReceived(content);
        }
        this.fireOnBytesReceived(content.getBodyPartBytes());
        return s;
    }
    
    @Override
    public Response onCompleted(final Response response) throws Exception {
        this.fireOnEnd();
        return response;
    }
    
    @Override
    public AsyncHandler.State onHeadersWritten() {
        if (this.headers != null) {
            this.fireOnHeadersSent(this.headers);
        }
        return AsyncHandler.State.CONTINUE;
    }
    
    @Override
    public AsyncHandler.State onContentWriteProgress(final long amount, final long current, final long total) {
        this.fireOnBytesSent(amount, current, total);
        return AsyncHandler.State.CONTINUE;
    }
    
    @Override
    public void onThrowable(final Throwable t) {
        this.fireOnThrowable(t);
    }
    
    private void fireOnHeadersSent(final HttpHeaders headers) {
        for (final TransferListener l : this.listeners) {
            try {
                l.onRequestHeadersSent(headers);
            }
            catch (final Throwable t) {
                l.onThrowable(t);
            }
        }
    }
    
    private void fireOnHeaderReceived(final HttpHeaders headers) {
        for (final TransferListener l : this.listeners) {
            try {
                l.onResponseHeadersReceived(headers);
            }
            catch (final Throwable t) {
                l.onThrowable(t);
            }
        }
    }
    
    private void fireOnEnd() {
        for (final TransferListener l : this.listeners) {
            try {
                l.onRequestResponseCompleted();
            }
            catch (final Throwable t) {
                l.onThrowable(t);
            }
        }
    }
    
    private void fireOnBytesReceived(final byte[] b) {
        for (final TransferListener l : this.listeners) {
            try {
                l.onBytesReceived(b);
            }
            catch (final Throwable t) {
                l.onThrowable(t);
            }
        }
    }
    
    private void fireOnBytesSent(final long amount, final long current, final long total) {
        for (final TransferListener l : this.listeners) {
            try {
                l.onBytesSent(amount, current, total);
            }
            catch (final Throwable t) {
                l.onThrowable(t);
            }
        }
    }
    
    private void fireOnThrowable(final Throwable t) {
        for (final TransferListener l : this.listeners) {
            try {
                l.onThrowable(t);
            }
            catch (final Throwable t2) {
                TransferCompletionHandler.logger.warn("onThrowable", t2);
            }
        }
    }
    
    static {
        logger = LoggerFactory.getLogger((Class)TransferCompletionHandler.class);
    }
}
