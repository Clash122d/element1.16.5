// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Document;

public class BackgroundTypeWallpaper extends BackgroundType
{
    public static final String TYPE = "wallpaper";
    private Document document;
    private Integer dark_theme_dimming;
    private Boolean is_blurred;
    private Boolean is_moving;
    
    public BackgroundTypeWallpaper(final Document document, final Integer darkThemeDimming) {
        super("wallpaper");
        this.document = document;
        this.dark_theme_dimming = darkThemeDimming;
    }
    
    public Document document() {
        return this.document;
    }
    
    public Integer darkThemeDimming() {
        return this.dark_theme_dimming;
    }
    
    public Boolean isBlurred() {
        return this.is_blurred;
    }
    
    public Boolean isMoving() {
        return this.is_moving;
    }
    
    public BackgroundTypeWallpaper isBlurred(final Boolean isBlurred) {
        this.is_blurred = isBlurred;
        return this;
    }
    
    public BackgroundTypeWallpaper isMoving(final Boolean isMoving) {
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
        final BackgroundTypeWallpaper that = (BackgroundTypeWallpaper)o;
        return Objects.equals(this.document, that.document) && Objects.equals(this.dark_theme_dimming, that.dark_theme_dimming) && Objects.equals(this.is_blurred, that.is_blurred) && Objects.equals(this.is_moving, that.is_moving);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.document, this.dark_theme_dimming, this.is_blurred, this.is_moving);
    }
    
    @Override
    public String toString() {
        return "BackgroundTypeWallpaper{type='" + this.type() + '\'' + ", document='" + this.document + '\'' + ", dark_theme_dimming=" + this.dark_theme_dimming + ", is_blurred=" + this.is_blurred + ", is_moving=" + this.is_moving + '}';
    }
}
