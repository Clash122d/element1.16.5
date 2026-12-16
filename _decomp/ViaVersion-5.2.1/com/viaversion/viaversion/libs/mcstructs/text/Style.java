// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text;

import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.click.ClickEvent;
import com.viaversion.viaversion.libs.mcstructs.core.TextFormatting;
import com.viaversion.viaversion.libs.mcstructs.core.ICopyable;

public class Style implements ICopyable<Style>
{
    private Style parent;
    private TextFormatting color;
    private Integer shadowColor;
    private Boolean obfuscated;
    private Boolean bold;
    private Boolean strikethrough;
    private Boolean underlined;
    private Boolean italic;
    private ClickEvent clickEvent;
    private AHoverEvent hoverEvent;
    private String insertion;
    private Identifier font;
    
    public Style setParent(final Style style) {
        this.parent = style;
        return this;
    }
    
    public Style getParent() {
        return this.parent;
    }
    
    public Style setFormatting(final TextFormatting formatting) {
        if (formatting == null) {
            return this;
        }
        if (formatting.isColor()) {
            this.color = formatting;
        }
        else if (TextFormatting.OBFUSCATED.equals(formatting)) {
            this.obfuscated = true;
        }
        else if (TextFormatting.BOLD.equals(formatting)) {
            this.bold = true;
        }
        else if (TextFormatting.STRIKETHROUGH.equals(formatting)) {
            this.strikethrough = true;
        }
        else if (TextFormatting.UNDERLINE.equals(formatting)) {
            this.underlined = true;
        }
        else if (TextFormatting.ITALIC.equals(formatting)) {
            this.italic = true;
        }
        else {
            if (!TextFormatting.RESET.equals(formatting)) {
                throw new IllegalArgumentException("Invalid TextFormatting " + formatting);
            }
            this.color = null;
            this.obfuscated = null;
            this.bold = null;
            this.strikethrough = null;
            this.underlined = null;
            this.italic = null;
            this.clickEvent = null;
            this.hoverEvent = null;
            this.insertion = null;
            this.font = null;
        }
        return this;
    }
    
    public Style setFormatting(final TextFormatting... formattings) {
        for (final TextFormatting formatting : formattings) {
            this.setFormatting(formatting);
        }
        return this;
    }
    
    public Style setColor(final int rgb) {
        this.color = new TextFormatting(rgb);
        return this;
    }
    
    public TextFormatting getColor() {
        if (this.color == null && this.parent != null) {
            return this.parent.getColor();
        }
        return this.color;
    }
    
    public void setShadowColor(final Integer shadowColor) {
        this.shadowColor = shadowColor;
    }
    
    public Integer getShadowColor() {
        if (this.shadowColor == null && this.parent != null) {
            return this.parent.getShadowColor();
        }
        return this.shadowColor;
    }
    
    public Style setBold(final Boolean bold) {
        this.bold = bold;
        return this;
    }
    
    public Boolean getBold() {
        if (this.bold == null && this.parent != null) {
            return this.parent.getBold();
        }
        return this.bold;
    }
    
    public boolean isBold() {
        final Boolean bold = this.getBold();
        return bold != null && bold;
    }
    
    public Style setItalic(final Boolean italic) {
        this.italic = italic;
        return this;
    }
    
    public Boolean getItalic() {
        if (this.italic == null && this.parent != null) {
            return this.parent.getItalic();
        }
        return this.italic;
    }
    
    public boolean isItalic() {
        final Boolean italic = this.getItalic();
        return italic != null && italic;
    }
    
    public Style setUnderlined(final Boolean underlined) {
        this.underlined = underlined;
        return this;
    }
    
    public Boolean getUnderlined() {
        if (this.underlined == null && this.parent != null) {
            return this.parent.getUnderlined();
        }
        return this.underlined;
    }
    
    public boolean isUnderlined() {
        final Boolean underlined = this.getUnderlined();
        return underlined != null && underlined;
    }
    
    public Style setStrikethrough(final Boolean strikethrough) {
        this.strikethrough = strikethrough;
        return this;
    }
    
    public Boolean getStrikethrough() {
        if (this.strikethrough == null && this.parent != null) {
            return this.parent.getStrikethrough();
        }
        return this.strikethrough;
    }
    
    public boolean isStrikethrough() {
        final Boolean strikethrough = this.getStrikethrough();
        return strikethrough != null && strikethrough;
    }
    
    public Style setObfuscated(final Boolean obfuscated) {
        this.obfuscated = obfuscated;
        return this;
    }
    
    public Boolean getObfuscated() {
        if (this.obfuscated == null && this.parent != null) {
            return this.parent.getObfuscated();
        }
        return this.obfuscated;
    }
    
    public boolean isObfuscated() {
        final Boolean obfuscated = this.getObfuscated();
        return obfuscated != null && obfuscated;
    }
    
    public Style setClickEvent(final ClickEvent clickEvent) {
        this.clickEvent = clickEvent;
        return this;
    }
    
    public ClickEvent getClickEvent() {
        if (this.clickEvent == null && this.parent != null) {
            return this.parent.getClickEvent();
        }
        return this.clickEvent;
    }
    
    public Style setHoverEvent(final AHoverEvent hoverEvent) {
        this.hoverEvent = hoverEvent;
        return this;
    }
    
    public AHoverEvent getHoverEvent() {
        if (this.hoverEvent == null && this.parent != null) {
            return this.parent.getHoverEvent();
        }
        return this.hoverEvent;
    }
    
    public Style setInsertion(final String insertion) {
        this.insertion = insertion;
        return this;
    }
    
    public String getInsertion() {
        if (this.insertion == null && this.parent != null) {
            return this.parent.getInsertion();
        }
        return this.insertion;
    }
    
    public Style setFont(final Identifier font) {
        this.font = font;
        return this;
    }
    
    public Identifier getFont() {
        if (this.font == null && this.parent != null) {
            return this.parent.getFont();
        }
        return this.font;
    }
    
    public boolean isEmpty() {
        return this.getColor() == null && this.getShadowColor() == null && this.getBold() == null && this.getItalic() == null && this.getUnderlined() == null && this.getStrikethrough() == null && this.getObfuscated() == null && this.getClickEvent() == null && this.getHoverEvent() == null && this.getInsertion() == null && this.getFont() == null;
    }
    
    public void applyParent() {
        this.color = this.getColor();
        this.shadowColor = this.getShadowColor();
        this.bold = this.getBold();
        this.italic = this.getItalic();
        this.underlined = this.getUnderlined();
        this.strikethrough = this.getStrikethrough();
        this.obfuscated = this.getObfuscated();
        this.clickEvent = this.getClickEvent();
        this.hoverEvent = this.getHoverEvent();
        this.insertion = this.getInsertion();
        this.font = this.getFont();
        this.parent = null;
    }
    
    @Override
    public Style copy() {
        final Style style = new Style();
        style.parent = this.parent;
        style.color = this.color;
        style.shadowColor = this.shadowColor;
        style.bold = this.bold;
        style.italic = this.italic;
        style.underlined = this.underlined;
        style.strikethrough = this.strikethrough;
        style.obfuscated = this.obfuscated;
        style.clickEvent = this.clickEvent;
        style.hoverEvent = this.hoverEvent;
        style.insertion = this.insertion;
        style.font = this.font;
        return style;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Style style = (Style)o;
        return Objects.equals(this.parent, style.parent) && Objects.equals(this.color, style.color) && Objects.equals(this.shadowColor, style.shadowColor) && Objects.equals(this.obfuscated, style.obfuscated) && Objects.equals(this.bold, style.bold) && Objects.equals(this.strikethrough, style.strikethrough) && Objects.equals(this.underlined, style.underlined) && Objects.equals(this.italic, style.italic) && Objects.equals(this.clickEvent, style.clickEvent) && Objects.equals(this.hoverEvent, style.hoverEvent) && Objects.equals(this.insertion, style.insertion) && Objects.equals(this.font, style.font);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.parent, this.color, this.shadowColor, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion, this.font);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("parent", this.parent, Objects::nonNull).add("shadowColor", this.shadowColor, Objects::nonNull).add("color", this.color, Objects::nonNull).add("obfuscated", this.obfuscated, Objects::nonNull).add("bold", this.bold, Objects::nonNull).add("strikethrough", this.strikethrough, Objects::nonNull).add("underlined", this.underlined, Objects::nonNull).add("italic", this.italic, Objects::nonNull).add("clickEvent", this.clickEvent, Objects::nonNull).add("hoverEvent", this.hoverEvent, Objects::nonNull).add("insertion", this.insertion, Objects::nonNull).add("font", this.font, Objects::nonNull).toString();
    }
}
