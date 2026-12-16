// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler;

import java.util.concurrent.ExecutionException;
import java.io.InputStream;
import java.util.concurrent.Future;
import java.io.FilterInputStream;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;
import io.netty.handler.codec.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus;
import java.io.IOException;
import java.util.concurrent.Semaphore;
import java.io.OutputStream;
import java.util.concurrent.CountDownLatch;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Response;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;

public class BodyDeferringAsyncHandler implements AsyncHandler<Response>
{
    private final Response.ResponseBuilder responseBuilder;
    private final CountDownLatch headersArrived;
    private final OutputStream output;
    private final Semaphore semaphore;
    private boolean responseSet;
    private volatile Response response;
    private volatile Throwable throwable;
    
    public BodyDeferringAsyncHandler(final OutputStream os) {
        this.responseBuilder = new Response.ResponseBuilder();
        this.headersArrived = new CountDownLatch(1);
        this.semaphore = new Semaphore(1);
        this.output = os;
        this.responseSet = false;
    }
    
    @Override
    public void onThrowable(final Throwable t) {
        this.throwable = t;
        try {
            this.semaphore.acquire();
        }
        catch (final InterruptedException ex) {}
        finally {
            this.headersArrived.countDown();
            this.semaphore.release();
        }
        try {
            this.closeOut();
        }
        catch (final IOException ex2) {}
    }
    
    @Override
    public State onStatusReceived(final HttpResponseStatus responseStatus) {
        this.responseBuilder.reset();
        this.responseBuilder.accumulate(responseStatus);
        return State.CONTINUE;
    }
    
    @Override
    public State onHeadersReceived(final HttpHeaders headers) {
        this.responseBuilder.accumulate(headers);
        return State.CONTINUE;
    }
    
    @Override
    public State onTrailingHeadersReceived(final HttpHeaders headers) {
        this.responseBuilder.accumulate(headers);
        return State.CONTINUE;
    }
    
    @Override
    public void onRetry() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName() + " cannot retry a request.");
    }
    
    @Override
    public State onBodyPartReceived(final HttpResponseBodyPart bodyPart) throws Exception {
        if (!this.responseSet) {
            this.response = this.responseBuilder.build();
            this.responseSet = true;
            this.headersArrived.countDown();
        }
        this.output.write(bodyPart.getBodyPartBytes());
        return State.CONTINUE;
    }
    
    protected void closeOut() throws IOException {
        try {
            this.output.flush();
        }
        finally {
            this.output.close();
        }
    }
    
    @Override
    public Response onCompleted() throws IOException {
        if (!this.responseSet) {
            this.response = this.responseBuilder.build();
            this.responseSet = true;
        }
        this.headersArrived.countDown();
        this.closeOut();
        try {
            this.semaphore.acquire();
            if (this.throwable != null) {
                throw new IOException(this.throwable);
            }
            return this.responseBuilder.build();
        }
        catch (final InterruptedException e) {
            return null;
        }
        finally {
            this.semaphore.release();
        }
    }
    
    public Response getResponse() throws InterruptedException, IOException {
        this.headersArrived.await();
        try {
            this.semaphore.acquire();
            if (this.throwable != null) {
                throw new IOException(this.throwable.getMessage(), this.throwable);
            }
            return this.response;
        }
        finally {
            this.semaphore.release();
        }
    }
    
    public static class BodyDeferringInputStream extends FilterInputStream
    {
        private final Future<Response> future;
        private final BodyDeferringAsyncHandler bdah;
        
        public BodyDeferringInputStream(final Future<Response> future, final BodyDeferringAsyncHandler bdah, final InputStream in) {
            super(in);
            this.future = future;
            this.bdah = bdah;
        }
        
        @Override
        public void close() throws IOException {
            super.close();
            try {
                this.getLastResponse();
            }
            catch (final ExecutionException e) {
                throw new IOException(e.getMessage(), e.getCause());
            }
            catch (final InterruptedException e2) {
                throw new IOException(e2.getMessage(), e2);
            }
        }
        
        public Response getAsapResponse() throws InterruptedException, IOException {
            return this.bdah.getResponse();
        }
        
        public Response getLastResponse() throws InterruptedException, ExecutionException {
            return this.future.get();
        }
    }
}
