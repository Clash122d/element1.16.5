// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class UserShared implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer request_id;
    private Long user_id;
    
    public Integer requestId() {
        return this.request_id;
    }
    
    public Long userId() {
        return this.user_id;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserShared that = (UserShared)o;
        return Objects.equals(this.request_id, that.request_id) && Objects.equals(this.user_id, that.user_id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.request_id, this.user_id);
    }
    
    @Override
    public String toString() {
        return "UserShared{request_id='" + this.request_id + '\'' + ", user_id='" + this.user_id + '\'' + '}';
    }
}
