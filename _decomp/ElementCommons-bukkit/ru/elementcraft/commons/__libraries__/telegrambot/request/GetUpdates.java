// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetUpdatesResponse;

public class GetUpdates extends BaseRequest<GetUpdates, GetUpdatesResponse>
{
    private int timeout;
    private int limit;
    
    public GetUpdates() {
        super(GetUpdatesResponse.class);
        this.timeout = 0;
        this.limit = 100;
    }
    
    public GetUpdates offset(final int offset) {
        return ((BaseRequest<GetUpdates, R>)this).add("offset", offset);
    }
    
    public GetUpdates limit(final int limit) {
        this.limit = limit;
        return ((BaseRequest<GetUpdates, R>)this).add("limit", limit);
    }
    
    public GetUpdates timeout(final int timeout) {
        this.timeout = timeout;
        return ((BaseRequest<GetUpdates, R>)this).add("timeout", timeout);
    }
    
    public GetUpdates allowedUpdates(final String... allowedUpdates) {
        return ((BaseRequest<GetUpdates, R>)this).add("allowed_updates", allowedUpdates);
    }
    
    @Override
    public int getTimeoutSeconds() {
        return this.timeout;
    }
    
    public int getLimit() {
        return this.limit;
    }
}
