// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground;

import java.util.Arrays;
import java.util.Objects;

public class BackgroundFillFreeformGradient extends BackgroundFill
{
    public static final String TYPE = "freeform_gradient";
    private Integer[] colors;
    
    public BackgroundFillFreeformGradient(final Integer... colors) {
        super("freeform_gradient");
        this.colors = colors;
    }
    
    public Integer[] colors() {
        return this.colors;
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
        final BackgroundFillFreeformGradient that = (BackgroundFillFreeformGradient)o;
        return Objects.deepEquals(this.colors, that.colors);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), Arrays.hashCode(this.colors));
    }
    
    @Override
    public String toString() {
        return "BackgroundFillFreeformGradient{colors=" + Arrays.toString(this.colors) + '}';
    }
}
