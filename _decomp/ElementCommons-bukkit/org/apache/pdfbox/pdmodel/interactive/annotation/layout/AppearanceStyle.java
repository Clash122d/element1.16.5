// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.layout;

import org.apache.pdfbox.pdmodel.font.PDFont;

public class AppearanceStyle
{
    private PDFont font;
    private float fontSize;
    private float leading;
    
    public AppearanceStyle() {
        this.fontSize = 12.0f;
        this.leading = 14.4f;
    }
    
    PDFont getFont() {
        return this.font;
    }
    
    public void setFont(final PDFont font) {
        this.font = font;
    }
    
    float getFontSize() {
        return this.fontSize;
    }
    
    public void setFontSize(final float fontSize) {
        this.fontSize = fontSize;
        this.leading = fontSize * 1.2f;
    }
    
    float getLeading() {
        return this.leading;
    }
    
    void setLeading(final float leading) {
        this.leading = leading;
    }
}
