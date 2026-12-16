// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.WebhookInfo;

public class GetWebhookInfoResponse extends BaseResponse
{
    private WebhookInfo result;
    
    public WebhookInfo webhookInfo() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetWebhookInfoResponse{result=" + this.result + '}';
    }
}
