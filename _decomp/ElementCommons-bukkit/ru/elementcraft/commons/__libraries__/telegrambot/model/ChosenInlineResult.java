// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class ChosenInlineResult implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String result_id;
    private User from;
    private Location location;
    private String inline_message_id;
    private String query;
    
    public String resultId() {
        return this.result_id;
    }
    
    public User from() {
        return this.from;
    }
    
    public Location location() {
        return this.location;
    }
    
    public String inlineMessageId() {
        return this.inline_message_id;
    }
    
    public String query() {
        return this.query;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChosenInlineResult that = (ChosenInlineResult)o;
        Label_0062: {
            if (this.result_id != null) {
                if (this.result_id.equals(that.result_id)) {
                    break Label_0062;
                }
            }
            else if (that.result_id == null) {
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
            if (this.location != null) {
                if (this.location.equals(that.location)) {
                    break Label_0128;
                }
            }
            else if (that.location == null) {
                break Label_0128;
            }
            return false;
        }
        if (this.inline_message_id != null) {
            if (this.inline_message_id.equals(that.inline_message_id)) {
                return (this.query != null) ? this.query.equals(that.query) : (that.query == null);
            }
        }
        else if (that.inline_message_id == null) {
            return (this.query != null) ? this.query.equals(that.query) : (that.query == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.result_id != null) ? this.result_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "ChosenInlineResult{result_id='" + this.result_id + '\'' + ", from=" + this.from + ", location=" + this.location + ", inline_message_id='" + this.inline_message_id + '\'' + ", query='" + this.query + '\'' + '}';
    }
}
