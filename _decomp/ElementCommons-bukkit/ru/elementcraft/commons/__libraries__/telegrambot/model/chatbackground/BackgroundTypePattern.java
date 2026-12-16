// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Document;

public class BackgroundTypePattern extends BackgroundType
{
    public static final String TYPE = "pattern";
    private Document document;
    private BackgroundFill fill;
    private Integer intensity;
    private Boolean is_inverted;
    private Boolean is_moving;
    
    public BackgroundTypePattern(final Document document, final BackgroundFill fill, final Integer intensity) {
        super("pattern");
        this.document = document;
        this.fill = fill;
        this.intensity = intensity;
    }
    
    public Document document() {
        return this.document;
    }
    
    public BackgroundFill fill() {
        return this.fill;
    }
    
    public Integer intensity() {
        return this.intensity;
    }
    
    public Boolean isInverted() {
        return this.is_inverted;
    }
    
    public Boolean isMoving() {
        return this.is_moving;
    }
    
    public BackgroundTypePattern isInverted(final Boolean isInverted) {
        this.is_inverted = isInverted;
        return this;
    }
    
    public BackgroundTypePattern isMoving(final Boolean isMoving) {
        this.is_moving = isMoving;
        return this;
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
        final BackgroundTypePattern that = (BackgroundTypePattern)o;
        return Objects.equals(this.document, that.document) && Objects.equals(this.fill, that.fill) && Objects.equals(this.intensity, that.intensity) && Objects.equals(this.is_inverted, that.is_inverted) && Objects.equals(this.is_moving, that.is_moving);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.document, this.fill, this.intensity, this.is_inverted, this.is_moving);
    }
    
    @Override
    public String toString() {
        return "BackgroundTypePattern{document=" + this.document + ", fill=" + this.fill + ", intensity=" + this.intensity + ", is_inverted=" + this.is_inverted + ", is_moving=" + this.is_moving + '}';
    }
}
