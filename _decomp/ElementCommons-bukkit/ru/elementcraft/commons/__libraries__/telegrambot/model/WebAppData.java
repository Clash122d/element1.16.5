// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class WebAppData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String data;
    private String button_text;
    
    public String data() {
        return this.data;
    }
    
    public String buttonText() {
        return this.button_text;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WebAppData that = (WebAppData)o;
        return Objects.equals(this.data, that.data) && Objects.equals(this.button_text, that.button_text);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.data, this.button_text);
    }
    
    @Override
    public String toString() {
        return "WebAppData{data=" + this.data + ", button_text=" + this.button_text + '}';
    }
}
