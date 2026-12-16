// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class Birthdate implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer day;
    private Integer month;
    private Integer year;
    
    public Integer day() {
        return this.day;
    }
    
    public Integer month() {
        return this.month;
    }
    
    public Integer year() {
        return this.year;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Birthdate birthdate = (Birthdate)o;
        return Objects.equals(this.day, birthdate.day) && Objects.equals(this.month, birthdate.month) && Objects.equals(this.year, birthdate.year);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.day, this.month, this.year);
    }
    
    @Override
    public String toString() {
        return "Birthday{day=" + this.day + ", month=" + this.month + ", year=" + this.year + '}';
    }
}
