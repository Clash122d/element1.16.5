// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.business;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Sticker;

public class BusinessIntro
{
    private String title;
    private String message;
    private Sticker sticker;
    
    public String title() {
        return this.title;
    }
    
    public String message() {
        return this.message;
    }
    
    public Sticker sticker() {
        return this.sticker;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BusinessIntro that = (BusinessIntro)o;
        return Objects.equals(this.title, that.title) && Objects.equals(this.message, that.message) && Objects.equals(this.sticker, that.sticker);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.title, this.message, this.sticker);
    }
    
    @Override
    public String toString() {
        return "BusinessIntro{title='" + this.title + '\'' + ", message='" + this.message + '\'' + ", sticker=" + this.sticker + '}';
    }
}
