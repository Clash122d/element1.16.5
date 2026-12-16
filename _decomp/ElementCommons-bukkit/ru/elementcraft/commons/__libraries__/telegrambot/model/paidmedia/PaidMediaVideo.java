// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Video;

public class PaidMediaVideo extends PaidMedia
{
    public static final String TYPE = "video";
    private Video video;
    
    public PaidMediaVideo() {
        super("video");
    }
    
    public Video getVideo() {
        return this.video;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PaidMediaVideo that = (PaidMediaVideo)o;
        return Objects.equals(this.type(), that.type()) && Objects.equals(this.video, that.video);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type(), this.video);
    }
    
    @Override
    public String toString() {
        return "PaidMediaVideo{video=" + this.video + '}';
    }
}
