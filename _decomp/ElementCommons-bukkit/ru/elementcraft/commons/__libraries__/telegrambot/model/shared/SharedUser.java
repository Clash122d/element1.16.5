// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.shared;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.PhotoSize;
import java.io.Serializable;

public class SharedUser implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Long user_id;
    private String first_name;
    private String last_name;
    private String username;
    private PhotoSize[] photo;
    
    public Long userId() {
        return this.user_id;
    }
    
    public String firstName() {
        return this.first_name;
    }
    
    public String lastName() {
        return this.last_name;
    }
    
    public String username() {
        return this.username;
    }
    
    public PhotoSize[] photo() {
        return this.photo;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SharedUser that = (SharedUser)o;
        return Objects.equals(this.user_id, that.user_id) && Objects.equals(this.first_name, that.first_name) && Objects.equals(this.last_name, that.last_name) && Objects.equals(this.username, that.username) && Objects.deepEquals(this.photo, that.photo);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.user_id, this.first_name, this.last_name, this.username, Arrays.hashCode(this.photo));
    }
    
    @Override
    public String toString() {
        return "SharedUser{user_id=" + this.user_id + ", first_name='" + this.first_name + '\'' + ", last_name='" + this.last_name + '\'' + ", username='" + this.username + '\'' + ", photo=" + Arrays.toString(this.photo) + '}';
    }
}
