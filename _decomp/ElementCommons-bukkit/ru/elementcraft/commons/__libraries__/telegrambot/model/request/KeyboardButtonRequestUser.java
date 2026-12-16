// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

@Deprecated
public class KeyboardButtonRequestUser implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer request_id;
    private Boolean user_is_bot;
    private Boolean user_is_premium;
    
    public KeyboardButtonRequestUser(final Integer requestId) {
        this.request_id = requestId;
    }
    
    public KeyboardButtonRequestUser userIsBot(final Boolean userIsBot) {
        this.user_is_bot = userIsBot;
        return this;
    }
    
    public KeyboardButtonRequestUser userIsPremium(final Boolean userIsPremium) {
        this.user_is_premium = userIsPremium;
        return this;
    }
}
