// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import com.onarandombox.MultiverseCore.api.FancyText;

public class FancyHeader implements FancyText
{
    private FancyColorScheme colors;
    private StringBuilder text;
    
    public FancyHeader(final String text, final FancyColorScheme scheme) {
        this.colors = scheme;
        this.text = new StringBuilder(text);
    }
    
    @Override
    public String getFancyText() {
        return String.format("%s--- %s%s ---", this.colors.getHeader(), this.text.toString(), this.colors.getHeader());
    }
    
    public void appendText(final String string) {
        this.text.append(string);
    }
}
