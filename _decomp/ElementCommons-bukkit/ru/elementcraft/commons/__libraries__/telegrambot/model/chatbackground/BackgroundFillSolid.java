// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground;

import java.util.Objects;

public class BackgroundFillSolid extends BackgroundFill
{
    public static final String TYPE = "solid";
    private Integer color;
    
    public BackgroundFillSolid(final Integer color) {
        super("solid");
        this.color = color;
    }
    
    public Integer color() {
        return this.color;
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
        final BackgroundFillSolid that = (BackgroundFillSolid)o;
        return Objects.equals(this.color, that.color);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.color);
    }
    
    @Override
    public String toString() {
        return "BackgroundFillSolid{type='" + this.type() + '\'' + ", color=" + this.color + '}';
    }
}
