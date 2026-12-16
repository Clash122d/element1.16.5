// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia;

import java.util.Objects;

public class PaidMediaPreview extends PaidMedia
{
    public static final String TYPE = "preview";
    private Integer width;
    private Integer height;
    private Integer duration;
    
    public PaidMediaPreview() {
        super("preview");
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public Integer getHeight() {
        return this.height;
    }
    
    public Integer getDuration() {
        return this.duration;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PaidMediaPreview that = (PaidMediaPreview)o;
        return Objects.equals(this.type(), that.type()) && Objects.equals(this.width, that.width) && Objects.equals(this.height, that.height) && Objects.equals(this.duration, that.duration);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type(), this.width, this.height, this.duration);
    }
    
    @Override
    public String toString() {
        return "PaidMediaPreview{width=" + this.width + ", height=" + this.height + ", duration=" + this.duration + '}';
    }
}
