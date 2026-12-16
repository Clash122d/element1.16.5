// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia;

import java.util.Arrays;
import java.util.Objects;
import java.io.Serializable;

public class PaidMediaInfo implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer star_count;
    private PaidMedia[] paid_media;
    
    public Integer starCount() {
        return this.star_count;
    }
    
    public PaidMedia[] paidMedia() {
        return this.paid_media;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PaidMediaInfo that = (PaidMediaInfo)o;
        return Objects.equals(this.star_count, that.star_count) && Objects.deepEquals(this.paid_media, that.paid_media);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.star_count, Arrays.hashCode(this.paid_media));
    }
    
    @Override
    public String toString() {
        return "PaidMediaInfo{star_count='" + this.star_count + "',paid_media='" + Arrays.toString(this.paid_media) + "'" + '}';
    }
}
