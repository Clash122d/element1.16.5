// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import ru.elementcraft.commons.__libraries__.telegrambot.model.message.MaybeInaccessibleMessage;
import java.io.Serializable;

public class CallbackQuery implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String id;
    private User from;
    private MaybeInaccessibleMessage message;
    private String inline_message_id;
    private String chat_instance;
    private String data;
    private String game_short_name;
    
    public String id() {
        return this.id;
    }
    
    public User from() {
        return this.from;
    }
    
    public MaybeInaccessibleMessage maybeInaccessibleMessage() {
        return this.message;
    }
    
    @Deprecated
    public Message message() {
        if (this.message instanceof Message) {
            return (Message)this.message;
        }
        final Message result = new Message();
        result.setChat(this.message.chat());
        result.setMessageId(this.message.messageId());
        result.setDate(this.message.date());
        return result;
    }
    
    public String inlineMessageId() {
        return this.inline_message_id;
    }
    
    public String chatInstance() {
        return this.chat_instance;
    }
    
    public String data() {
        return this.data;
    }
    
    public String gameShortName() {
        return this.game_short_name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CallbackQuery that = (CallbackQuery)o;
        Label_0062: {
            if (this.id != null) {
                if (this.id.equals(that.id)) {
                    break Label_0062;
                }
            }
            else if (that.id == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.from != null) {
                if (this.from.equals(that.from)) {
                    break Label_0095;
                }
            }
            else if (that.from == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.message != null) {
                if (this.message.equals(that.message)) {
                    break Label_0128;
                }
            }
            else if (that.message == null) {
                break Label_0128;
            }
            return false;
        }
        Label_0161: {
            if (this.inline_message_id != null) {
                if (this.inline_message_id.equals(that.inline_message_id)) {
                    break Label_0161;
                }
            }
            else if (that.inline_message_id == null) {
                break Label_0161;
            }
            return false;
        }
        Label_0194: {
            if (this.chat_instance != null) {
                if (this.chat_instance.equals(that.chat_instance)) {
                    break Label_0194;
                }
            }
            else if (that.chat_instance == null) {
                break Label_0194;
            }
            return false;
        }
        if (this.data != null) {
            if (this.data.equals(that.data)) {
                return (this.game_short_name != null) ? this.game_short_name.equals(that.game_short_name) : (that.game_short_name == null);
            }
        }
        else if (that.data == null) {
            return (this.game_short_name != null) ? this.game_short_name.equals(that.game_short_name) : (that.game_short_name == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.id != null) ? this.id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "CallbackQuery{id='" + this.id + '\'' + ", from=" + this.from + ", message=" + this.message + ", inline_message_id='" + this.inline_message_id + '\'' + ", chat_instance='" + this.chat_instance + '\'' + ", data='" + this.data + '\'' + ", game_short_name='" + this.game_short_name + '\'' + '}';
    }
}
