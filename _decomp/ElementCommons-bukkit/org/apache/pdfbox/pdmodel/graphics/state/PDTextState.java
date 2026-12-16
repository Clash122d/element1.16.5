// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.pdmodel.font.PDFont;

public class PDTextState implements Cloneable
{
    private float characterSpacing;
    private float wordSpacing;
    private float horizontalScaling;
    private float leading;
    private PDFont font;
    private float fontSize;
    private RenderingMode renderingMode;
    private float rise;
    private boolean knockout;
    
    public PDTextState() {
        this.characterSpacing = 0.0f;
        this.wordSpacing = 0.0f;
        this.horizontalScaling = 100.0f;
        this.leading = 0.0f;
        this.renderingMode = RenderingMode.FILL;
        this.rise = 0.0f;
        this.knockout = true;
    }
    
    public float getCharacterSpacing() {
        return this.characterSpacing;
    }
    
    public void setCharacterSpacing(final float value) {
        this.characterSpacing = value;
    }
    
    public float getWordSpacing() {
        return this.wordSpacing;
    }
    
    public void setWordSpacing(final float value) {
        this.wordSpacing = value;
    }
    
    public float getHorizontalScaling() {
        return this.horizontalScaling;
    }
    
    public void setHorizontalScaling(final float value) {
        this.horizontalScaling = value;
    }
    
    public float getLeading() {
        return this.leading;
    }
    
    public void setLeading(final float value) {
        this.leading = value;
    }
    
    public PDFont getFont() {
        return this.font;
    }
    
    public void setFont(final PDFont value) {
        this.font = value;
    }
    
    public float getFontSize() {
        return this.fontSize;
    }
    
    public void setFontSize(final float value) {
        this.fontSize = value;
    }
    
    public RenderingMode getRenderingMode() {
        return this.renderingMode;
    }
    
    public void setRenderingMode(final RenderingMode renderingMode) {
        this.renderingMode = renderingMode;
    }
    
    public float getRise() {
        return this.rise;
    }
    
    public void setRise(final float value) {
        this.rise = value;
    }
    
    public boolean getKnockoutFlag() {
        return this.knockout;
    }
    
    public void setKnockoutFlag(final boolean value) {
        this.knockout = value;
    }
    
    public PDTextState clone() {
        try {
            return (PDTextState)super.clone();
        }
        catch (final CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
