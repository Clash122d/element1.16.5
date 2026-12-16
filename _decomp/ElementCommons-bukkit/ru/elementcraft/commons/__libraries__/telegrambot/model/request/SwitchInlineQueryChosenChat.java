// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class SwitchInlineQueryChosenChat implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String query;
    private Boolean allow_user_chats;
    private Boolean allow_bot_chats;
    private Boolean allow_group_chats;
    private Boolean allow_channel_chats;
    
    public SwitchInlineQueryChosenChat query(final String query) {
        this.query = query;
        return this;
    }
    
    public SwitchInlineQueryChosenChat allowUserChats(final Boolean allowUserChats) {
        this.allow_user_chats = allowUserChats;
        return this;
    }
    
    public SwitchInlineQueryChosenChat allowBotChats(final Boolean allowBotChats) {
        this.allow_bot_chats = allowBotChats;
        return this;
    }
    
    public SwitchInlineQueryChosenChat allowGroupChats(final Boolean allowGroupChats) {
        this.allow_group_chats = allowGroupChats;
        return this;
    }
    
    public SwitchInlineQueryChosenChat allowChannelChats(final Boolean allowChannelChats) {
        this.allow_channel_chats = allowChannelChats;
        return this;
    }
}
