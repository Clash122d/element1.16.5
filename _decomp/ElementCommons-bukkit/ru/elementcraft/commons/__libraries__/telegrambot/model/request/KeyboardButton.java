// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.WebAppInfo;
import java.io.Serializable;

public class KeyboardButton implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String text;
    private boolean request_contact;
    private boolean request_location;
    private KeyboardButtonPollType request_poll;
    private KeyboardButtonRequestUsers request_users;
    private KeyboardButtonRequestUser request_user;
    private KeyboardButtonRequestChat request_chat;
    private WebAppInfo web_app;
    
    public KeyboardButton(final String text) {
        this.text = text;
    }
    
    public KeyboardButton requestLocation(final boolean requestLocation) {
        this.request_location = requestLocation;
        return this;
    }
    
    public KeyboardButton requestContact(final boolean requestContact) {
        this.request_contact = requestContact;
        return this;
    }
    
    public KeyboardButton requestPoll(final KeyboardButtonPollType poll) {
        this.request_poll = poll;
        return this;
    }
    
    @Deprecated
    public KeyboardButton requestUser(final KeyboardButtonRequestUser user) {
        this.request_user = user;
        return this;
    }
    
    public KeyboardButton requestUsers(final KeyboardButtonRequestUsers users) {
        this.request_users = users;
        return this;
    }
    
    public KeyboardButton requestChat(final KeyboardButtonRequestChat chat) {
        this.request_chat = chat;
        return this;
    }
    
    public KeyboardButton webAppInfo(final WebAppInfo webApp) {
        this.web_app = webApp;
        return this;
    }
}
