// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class VideoChatEnded implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer duration;
    
    public Integer duration() {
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
        final VideoChatEnded that = (VideoChatEnded)o;
        return Objects.equals(this.duration, that.duration);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.duration);
    }
    
    @Override
    public String toString() {
        return "VideoChatEnded{duration=" + this.duration + '}';
    }
}
