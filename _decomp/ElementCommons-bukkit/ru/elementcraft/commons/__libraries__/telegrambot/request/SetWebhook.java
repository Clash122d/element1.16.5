// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import java.io.File;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetWebhook extends BaseRequest<SetWebhook, BaseResponse>
{
    private boolean isMultipart;
    
    public SetWebhook() {
        super(BaseResponse.class);
        this.isMultipart = false;
    }
    
    public SetWebhook url(final String url) {
        return ((BaseRequest<SetWebhook, R>)this).add("url", url);
    }
    
    public SetWebhook certificate(final byte[] certificate) {
        this.isMultipart = true;
        return ((BaseRequest<SetWebhook, R>)this).add("certificate", certificate);
    }
    
    public SetWebhook certificate(final File certificate) {
        this.isMultipart = true;
        return ((BaseRequest<SetWebhook, R>)this).add("certificate", certificate);
    }
    
    public SetWebhook ipAddress(final String ipAddress) {
        return ((BaseRequest<SetWebhook, R>)this).add("ip_address", ipAddress);
    }
    
    public SetWebhook maxConnections(final int maxConnections) {
        return ((BaseRequest<SetWebhook, R>)this).add("max_connections", maxConnections);
    }
    
    public SetWebhook allowedUpdates(final String... allowedUpdates) {
        return ((BaseRequest<SetWebhook, R>)this).add("allowed_updates", allowedUpdates);
    }
    
    public SetWebhook dropPendingUpdates(final boolean dropPendingUpdates) {
        return ((BaseRequest<SetWebhook, R>)this).add("drop_pending_updates", dropPendingUpdates);
    }
    
    public SetWebhook secretToken(final String secretToken) {
        return ((BaseRequest<SetWebhook, R>)this).add("secret_token", secretToken);
    }
    
    @Override
    public boolean isMultipart() {
        return this.isMultipart;
    }
}
