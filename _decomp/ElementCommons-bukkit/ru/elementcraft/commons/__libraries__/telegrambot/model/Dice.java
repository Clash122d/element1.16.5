// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class Dice implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String emoji;
    private Integer value;
    
    public String emoji() {
        return this.emoji;
    }
    
    public Integer value() {
        return this.value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Dice dice = (Dice)o;
        if (this.emoji != null) {
            if (this.emoji.equals(dice.emoji)) {
                return (this.value != null) ? this.value.equals(dice.value) : (dice.value == null);
            }
        }
        else if (dice.emoji == null) {
            return (this.value != null) ? this.value.equals(dice.value) : (dice.value == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.emoji != null) ? this.emoji.hashCode() : 0;
        result = 31 * result + ((this.value != null) ? this.value.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "Dice{emoji='" + this.emoji + '\'' + ", value=" + this.value + '}';
    }
}
