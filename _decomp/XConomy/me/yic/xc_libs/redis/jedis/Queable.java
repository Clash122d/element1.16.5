// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.LinkedList;
import java.util.Queue;

public class Queable
{
    private final Queue<Response<?>> pipelinedResponses;
    
    public Queable() {
        this.pipelinedResponses = new LinkedList<Response<?>>();
    }
    
    protected final void clean() {
        this.pipelinedResponses.clear();
    }
    
    protected final Response<?> generateResponse(final Object data) {
        final Response<?> response = this.pipelinedResponses.poll();
        response.set(data);
        return response;
    }
    
    protected final <T> Response<T> enqueResponse(final Builder<T> builder) {
        final Response<T> lr = new Response<T>(builder);
        this.pipelinedResponses.add(lr);
        return lr;
    }
    
    protected final int getPipelinedResponseLength() {
        return this.pipelinedResponses.size();
    }
}
