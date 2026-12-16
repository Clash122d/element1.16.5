// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class KeyboardButtonRequestUsers implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer request_id;
    private Boolean user_is_bot;
    private Boolean user_is_premium;
    private Integer max_quantity;
    private Boolean request_name;
    private Boolean request_username;
    private Boolean request_photo;
    
    public KeyboardButtonRequestUsers(final Integer requestId) {
        this.request_id = requestId;
    }
    
    public KeyboardButtonRequestUsers userIsBot(final Boolean userIsBot) {
        this.user_is_bot = userIsBot;
        return this;
    }
    
    public KeyboardButtonRequestUsers userIsPremium(final Boolean userIsPremium) {
        this.user_is_premium = userIsPremium;
        return this;
    }
    
    public KeyboardButtonRequestUsers maxQuantity(final Integer maxQuantity) {
        this.max_quantity = maxQuantity;
        return this;
    }
    
    public KeyboardButtonRequestUsers requestName(final Boolean requestName) {
        this.request_name = requestName;
        return this;
    }
    
    public KeyboardButtonRequestUsers requestUsername(final Boolean requestUsername) {
        this.request_username = requestUsername;
        return this;
    }
    
    public KeyboardButtonRequestUsers requestPhoto(final Boolean requestPhoto) {
        this.request_photo = requestPhoto;
        return this;
    }
}
