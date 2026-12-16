// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.RawMessages;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import net.Zrips.CMILib.Colors.CMIChatColor;

public class RawMessageFragment
{
    private CMIChatColor lastColor;
    private Set<CMIChatColor> formats;
    private String font;
    private String text;
    
    public RawMessageFragment() {
        this.lastColor = null;
        this.formats = new HashSet<CMIChatColor>();
        this.font = null;
        this.text = "";
    }
    
    public RawMessageFragment(final RawMessageFragment old) {
        this.lastColor = null;
        this.formats = new HashSet<CMIChatColor>();
        this.font = null;
        this.text = "";
        this.lastColor = old.lastColor;
        this.formats = new HashSet<CMIChatColor>(old.formats);
        this.font = old.font;
    }
    
    public CMIChatColor getLastColor() {
        return this.lastColor;
    }
    
    public void setLastColor(final CMIChatColor lastColor) {
        this.lastColor = lastColor;
        this.formats.clear();
    }
    
    public Set<CMIChatColor> getFormats() {
        return this.formats;
    }
    
    public void setFormats(final Set<CMIChatColor> formats) {
        this.formats = formats;
    }
    
    public void addFormat(final CMIChatColor format) {
        if (format.isReset()) {
            this.formats.clear();
            this.lastColor = null;
            return;
        }
        this.formats.add(format);
    }
    
    public String getText() {
        return this.text;
    }
    
    public void setText(final String text) {
        this.text = text;
    }
    
    public String getFont() {
        return this.font;
    }
    
    public void setFont(String font) {
        if (font.startsWith("{@") && font.length() > "{@".length()) {
            font = font.substring("{@".length());
        }
        if (font.endsWith("}") && font.length() > "}".length()) {
            font = font.substring(0, font.length() - "}".length());
        }
        this.font = font;
    }
}
