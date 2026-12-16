// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.shared.SharedUser;
import java.io.Serializable;

public class UsersShared implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer request_id;
    private Long[] user_ids;
    private SharedUser[] users;
    
    public Integer requestId() {
        return this.request_id;
    }
    
    public SharedUser[] users() {
        return this.users;
    }
    
    @Deprecated
    public Long[] userIds() {
        return this.user_ids;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UsersShared that = (UsersShared)o;
        return Objects.equals(this.request_id, that.request_id) && Arrays.equals(this.user_ids, that.user_ids) && Arrays.equals(this.users, that.users);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.request_id);
        result = 31 * result + Arrays.hashCode(this.user_ids);
        result = 31 * result + Arrays.hashCode(this.users);
        return result;
    }
    
    @Override
    public String toString() {
        return "UsersShared{request_id=" + this.request_id + ", user_ids=" + Arrays.toString(this.user_ids) + ", users=" + Arrays.toString(this.users) + '}';
    }
}
