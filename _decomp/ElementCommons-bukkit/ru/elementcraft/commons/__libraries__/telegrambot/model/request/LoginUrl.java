// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class LoginUrl implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String url;
    private String forward_text;
    private String bot_username;
    private Boolean request_write_access;
    
    public LoginUrl(final String url) {
        this.url = url;
    }
    
    public LoginUrl forwardText(final String forwardText) {
        this.forward_text = forwardText;
        return this;
    }
    
    public LoginUrl botUsername(final String botUsername) {
        this.bot_username = botUsername;
        return this;
    }
    
    public LoginUrl requestWriteAccess(final boolean requestWriteAccess) {
        this.request_write_access = requestWriteAccess;
        return this;
    }
}
