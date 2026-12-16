// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class DeleteWebhook extends BaseRequest<DeleteWebhook, BaseResponse>
{
    public DeleteWebhook() {
        super(BaseResponse.class);
    }
    
    public DeleteWebhook dropPendingUpdates(final boolean dropPendingUpdates) {
        return ((BaseRequest<DeleteWebhook, R>)this).add("drop_pending_updates", dropPendingUpdates);
    }
}
