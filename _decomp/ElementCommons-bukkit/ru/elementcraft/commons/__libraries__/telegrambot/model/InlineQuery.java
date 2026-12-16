// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class InlineQuery implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String id;
    private User from;
    private Location location;
    private String query;
    private String offset;
    private String chat_type;
    
    public String id() {
        return this.id;
    }
    
    public User from() {
        return this.from;
    }
    
    public Location location() {
        return this.location;
    }
    
    public String query() {
        return this.query;
    }
    
    public String offset() {
        return this.offset;
    }
    
    public String chatType() {
        return this.chat_type;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final InlineQuery that = (InlineQuery)o;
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
        Label_0161: {
            if (this.query != null) {
                if (this.query.equals(that.query)) {
                    break Label_0161;
                }
            }
            else if (that.query == null) {
                break Label_0161;
            }
            return false;
        }
        if (this.chat_type != null) {
            if (this.chat_type.equals(that.chat_type)) {
                return (this.offset != null) ? this.offset.equals(that.offset) : (that.offset == null);
            }
        }
        else if (that.chat_type == null) {
            return (this.offset != null) ? this.offset.equals(that.offset) : (that.offset == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.id != null) ? this.id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "InlineQuery{id='" + this.id + '\'' + ", from=" + this.from + ", location=" + this.location + ", query='" + this.query + '\'' + ", offset='" + this.offset + '\'' + ", chat_type='" + this.chat_type + '\'' + '}';
    }
}
