// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.callback;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.GsonHolder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.messages.CallbackMessage;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;

public abstract class CallbackApi implements CallbackEvent
{
    private static final Logger LOG;
    private final String confirmationCode;
    private final String secretKey;
    
    private boolean isSecretKeyValid(final String receivedKey) {
        return (this.secretKey == null && receivedKey == null) || (this.secretKey != null && receivedKey != null && this.secretKey.equals(receivedKey));
    }
    
    @Override
    public String confirmation() {
        return this.confirmationCode;
    }
    
    protected CallbackApi(final String confirmationCode) {
        this.confirmationCode = confirmationCode;
        this.secretKey = null;
    }
    
    protected CallbackApi(final String confirmationCode, final String secretKey) {
        this.confirmationCode = confirmationCode;
        this.secretKey = secretKey;
    }
    
    public String parse(final String json) {
        return this.parse(new GsonHolder().getGson().fromJson(json, CallbackMessage.class));
    }
    
    public String parse(final JsonObject json) {
        return this.parse(new GsonHolder().getGson().fromJson(json, CallbackMessage.class));
    }
    
    public String parseMessage(final CallbackMessage message) {
        if (this.isSecretKeyValid(message.getSecret())) {
            return this.parse(message);
        }
        CallbackApi.LOG.error("Secret key check was failed");
        return "failed";
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)CallbackApi.class);
    }
}
