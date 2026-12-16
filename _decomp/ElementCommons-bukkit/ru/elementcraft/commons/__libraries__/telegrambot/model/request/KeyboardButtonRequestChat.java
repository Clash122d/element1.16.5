// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ChatAdministratorRights;
import java.io.Serializable;

public class KeyboardButtonRequestChat implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer request_id;
    private Boolean chat_is_channel;
    private Boolean chat_is_forum;
    private Boolean chat_has_username;
    private Boolean chat_is_created;
    private ChatAdministratorRights user_administrator_rights;
    private ChatAdministratorRights bot_administrator_rights;
    private Boolean bot_is_member;
    private Boolean request_title;
    private Boolean request_username;
    private Boolean request_photo;
    
    public KeyboardButtonRequestChat(final Integer requestId, final Boolean chatIsChannel) {
        this.request_id = requestId;
        this.chat_is_channel = chatIsChannel;
    }
    
    public KeyboardButtonRequestChat chatIsForum(final Boolean chatIsForum) {
        this.chat_is_forum = chatIsForum;
        return this;
    }
    
    public KeyboardButtonRequestChat chatHasUsername(final Boolean chatHasUsername) {
        this.chat_has_username = chatHasUsername;
        return this;
    }
    
    public KeyboardButtonRequestChat chatIsCreated(final Boolean chatIsCreated) {
        this.chat_is_created = chatIsCreated;
        return this;
    }
    
    public KeyboardButtonRequestChat userAdministratorRights(final ChatAdministratorRights userAdministratorRights) {
        this.user_administrator_rights = userAdministratorRights;
        return this;
    }
    
    public KeyboardButtonRequestChat botAdministratorRights(final ChatAdministratorRights botAdministratorRights) {
        this.bot_administrator_rights = botAdministratorRights;
        return this;
    }
    
    public KeyboardButtonRequestChat botIsMember(final Boolean botIsMember) {
        this.bot_is_member = botIsMember;
        return this;
    }
    
    public KeyboardButtonRequestChat requestTitle(final Boolean requestTitle) {
        this.request_title = requestTitle;
        return this;
    }
    
    public KeyboardButtonRequestChat requestUsername(final Boolean requestUsername) {
        this.request_username = requestUsername;
        return this;
    }
    
    public KeyboardButtonRequestChat requestPhoto(final Boolean requestPhoto) {
        this.request_photo = requestPhoto;
        return this;
    }
}
