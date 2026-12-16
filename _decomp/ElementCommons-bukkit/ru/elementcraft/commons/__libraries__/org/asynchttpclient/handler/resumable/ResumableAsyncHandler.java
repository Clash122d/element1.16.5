// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.resumable;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.TransferCompletionHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.RequestBuilder;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Map;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Response;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;

public class ResumableAsyncHandler implements AsyncHandler<Response>
{
    private static final Logger logger;
    private static final ResumableIndexThread resumeIndexThread;
    private static Map<String, Long> resumableIndex;
    private final AtomicLong byteTransferred;
    private final ResumableProcessor resumableProcessor;
    private final AsyncHandler<Response> decoratedAsyncHandler;
    private final boolean accumulateBody;
    private String url;
    private Response.ResponseBuilder responseBuilder;
    private ResumableListener resumableListener;
    
    private ResumableAsyncHandler(final long byteTransferred, ResumableProcessor resumableProcessor, final AsyncHandler<Response> decoratedAsyncHandler, final boolean accumulateBody) {
        this.responseBuilder = new Response.ResponseBuilder();
        this.resumableListener = new NULLResumableListener();
        this.byteTransferred = new AtomicLong(byteTransferred);
        if (resumableProcessor == null) {
            resumableProcessor = new NULLResumableHandler();
        }
        this.resumableProcessor = resumableProcessor;
        ResumableAsyncHandler.resumableIndex = resumableProcessor.load();
        ResumableAsyncHandler.resumeIndexThread.addResumableProcessor(resumableProcessor);
        this.decoratedAsyncHandler = decoratedAsyncHandler;
        this.accumulateBody = accumulateBody;
    }
    
    public ResumableAsyncHandler(final long byteTransferred) {
        this(byteTransferred, null, null, false);
    }
    
    public ResumableAsyncHandler(final boolean accumulateBody) {
        this(0L, null, null, accumulateBody);
    }
    
    public ResumableAsyncHandler() {
        this(0L, null, null, false);
    }
    
    public ResumableAsyncHandler(final AsyncHandler<Response> decoratedAsyncHandler) {
        this(0L, new PropertiesBasedResumableProcessor(), decoratedAsyncHandler, false);
    }
    
    public ResumableAsyncHandler(final long byteTransferred, final AsyncHandler<Response> decoratedAsyncHandler) {
        this(byteTransferred, new PropertiesBasedResumableProcessor(), decoratedAsyncHandler, false);
    }
    
    public ResumableAsyncHandler(final ResumableProcessor resumableProcessor) {
        this(0L, resumableProcessor, null, false);
    }
    
    public ResumableAsyncHandler(final ResumableProcessor resumableProcessor, final boolean accumulateBody) {
        this(0L, resumableProcessor, null, accumulateBody);
    }
    
    @Override
    public State onStatusReceived(final HttpResponseStatus status) throws Exception {
        this.responseBuilder.accumulate(status);
        if (status.getStatusCode() != 200 && status.getStatusCode() != 206) {
            return State.ABORT;
        }
        this.url = status.getUri().toUrl();
        if (this.decoratedAsyncHandler != null) {
            return this.decoratedAsyncHandler.onStatusReceived(status);
        }
        return State.CONTINUE;
    }
    
    @Override
    public void onThrowable(final Throwable t) {
        if (this.decoratedAsyncHandler != null) {
            this.decoratedAsyncHandler.onThrowable(t);
        }
        else {
            ResumableAsyncHandler.logger.debug("", t);
        }
    }
    
    @Override
    public State onBodyPartReceived(final HttpResponseBodyPart bodyPart) throws Exception {
        if (this.accumulateBody) {
            this.responseBuilder.accumulate(bodyPart);
        }
        State state = State.CONTINUE;
        try {
            this.resumableListener.onBytesReceived(bodyPart.getBodyByteBuffer());
        }
        catch (final IOException ex) {
            return State.ABORT;
        }
        if (this.decoratedAsyncHandler != null) {
            state = this.decoratedAsyncHandler.onBodyPartReceived(bodyPart);
        }
        this.byteTransferred.addAndGet(bodyPart.getBodyPartBytes().length);
        this.resumableProcessor.put(this.url, this.byteTransferred.get());
        return state;
    }
    
    @Override
    public Response onCompleted() throws Exception {
        this.resumableProcessor.remove(this.url);
        this.resumableListener.onAllBytesReceived();
        if (this.decoratedAsyncHandler != null) {
            this.decoratedAsyncHandler.onCompleted();
        }
        return this.responseBuilder.build();
    }
    
    @Override
    public State onHeadersReceived(final HttpHeaders headers) throws Exception {
        this.responseBuilder.accumulate(headers);
        final String contentLengthHeader = headers.get((CharSequence)HttpHeaderNames.CONTENT_LENGTH);
        if (contentLengthHeader != null && Long.parseLong(contentLengthHeader) == -1L) {
            return State.ABORT;
        }
        if (this.decoratedAsyncHandler != null) {
            return this.decoratedAsyncHandler.onHeadersReceived(headers);
        }
        return State.CONTINUE;
    }
    
    @Override
    public State onTrailingHeadersReceived(final HttpHeaders headers) {
        this.responseBuilder.accumulate(headers);
        return State.CONTINUE;
    }
    
    public Request adjustRequestRange(final Request request) {
        final Long ri = ResumableAsyncHandler.resumableIndex.get(request.getUrl());
        if (ri != null) {
            this.byteTransferred.set(ri);
        }
        if (this.resumableListener != null && this.resumableListener.length() > 0L && this.byteTransferred.get() != this.resumableListener.length()) {
            this.byteTransferred.set(this.resumableListener.length());
        }
        final RequestBuilder builder = request.toBuilder();
        if (request.getHeaders().get((CharSequence)HttpHeaderNames.RANGE) == null && this.byteTransferred.get() != 0L) {
            builder.setHeader((CharSequence)HttpHeaderNames.RANGE, "bytes=" + this.byteTransferred.get() + "-");
        }
        return builder.build();
    }
    
    public ResumableAsyncHandler setResumableListener(final ResumableListener resumableListener) {
        this.resumableListener = resumableListener;
        return this;
    }
    
    static {
        logger = LoggerFactory.getLogger((Class)TransferCompletionHandler.class);
        resumeIndexThread = new ResumableIndexThread();
    }
    
    private static class ResumableIndexThread extends Thread
    {
        public final ConcurrentLinkedQueue<ResumableProcessor> resumableProcessors;
        
        public ResumableIndexThread() {
            this.resumableProcessors = new ConcurrentLinkedQueue<ResumableProcessor>();
            Runtime.getRuntime().addShutdownHook(this);
        }
        
        public void addResumableProcessor(final ResumableProcessor p) {
            this.resumableProcessors.offer(p);
        }
        
        @Override
        public void run() {
            for (final ResumableProcessor p : this.resumableProcessors) {
                p.save(ResumableAsyncHandler.resumableIndex);
            }
        }
    }
    
    private static class NULLResumableHandler implements ResumableProcessor
    {
        @Override
        public void put(final String url, final long transferredBytes) {
        }
        
        @Override
        public void remove(final String uri) {
        }
        
        @Override
        public void save(final Map<String, Long> map) {
        }
        
        @Override
        public Map<String, Long> load() {
            return new HashMap<String, Long>();
        }
    }
    
    private static class NULLResumableListener implements ResumableListener
    {
        private long length;
        
        private NULLResumableListener() {
            this.length = 0L;
        }
        
        @Override
        public void onBytesReceived(final ByteBuffer byteBuffer) {
            this.length += byteBuffer.remaining();
        }
        
        @Override
        public void onAllBytesReceived() {
        }
        
        @Override
        public long length() {
            return this.length;
        }
    }
    
    public interface ResumableProcessor
    {
        void put(final String p0, final long p1);
        
        void remove(final String p0);
        
        void save(final Map<String, Long> p0);
        
        Map<String, Long> load();
    }
}
