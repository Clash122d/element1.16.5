// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import com.onarandombox.MultiverseCore.api.FancyText;

public class FancyMessage implements FancyText
{
    private String title;
    private String message;
    private boolean main;
    private FancyColorScheme colors;
    
    public FancyMessage(final String title, final String message, final FancyColorScheme scheme) {
        this.main = true;
        this.title = title;
        this.message = message;
        this.colors = scheme;
    }
    
    public void setColorMain() {
        this.main = true;
    }
    
    public void setColorAlt() {
        this.main = false;
    }
    
    @Override
    public String getFancyText() {
        return this.colors.getMain(this.main) + this.title + this.colors.getDefault() + this.message;
    }
    
    public void setAltColor(final boolean altColor) {
        this.main = !altColor;
    }
    
    public void setMainColor(final boolean mainColor) {
        this.main = mainColor;
    }
}
