// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class VideoChatScheduled implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer start_date;
    
    public Integer startDate() {
        return this.start_date;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VideoChatScheduled that = (VideoChatScheduled)o;
        return Objects.equals(this.start_date, that.start_date);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.start_date);
    }
    
    @Override
    public String toString() {
        return "VideoChatScheduled{start_date=" + this.start_date + '}';
    }
}
