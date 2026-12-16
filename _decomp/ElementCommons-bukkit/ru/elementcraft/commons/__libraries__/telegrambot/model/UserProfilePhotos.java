// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.io.Serializable;

public class UserProfilePhotos implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer total_count;
    private PhotoSize[][] photos;
    
    public Integer totalCount() {
        return this.total_count;
    }
    
    public PhotoSize[][] photos() {
        return this.photos;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserProfilePhotos that = (UserProfilePhotos)o;
        if (this.total_count != null) {
            if (this.total_count.equals(that.total_count)) {
                return Arrays.deepEquals(this.photos, that.photos);
            }
        }
        else if (that.total_count == null) {
            return Arrays.deepEquals(this.photos, that.photos);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.total_count != null) ? this.total_count.hashCode() : 0;
        result = 31 * result + Arrays.deepHashCode(this.photos);
        return result;
    }
    
    @Override
    public String toString() {
        return "UserProfilePhotos{total_count=" + this.total_count + ", photos=" + Arrays.deepToString(this.photos) + '}';
    }
}
