// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.PhotoSize;

public class PaidMediaPhoto extends PaidMedia
{
    public static final String TYPE = "photo";
    private PhotoSize[] photo;
    
    public PaidMediaPhoto() {
        super("photo");
    }
    
    public PhotoSize[] getPhoto() {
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
        if (!super.equals(o)) {
            return false;
        }
        final PaidMediaPhoto that = (PaidMediaPhoto)o;
        return Objects.deepEquals(this.photo, that.photo);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), Arrays.hashCode(this.photo));
    }
    
    @Override
    public String toString() {
        return "PaidMediaPhoto{photo=" + Arrays.toString(this.photo) + '}';
    }
}
