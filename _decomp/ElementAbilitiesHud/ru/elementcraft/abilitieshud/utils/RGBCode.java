// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.utils;

public class RGBCode
{
    int red;
    int green;
    int blue;
    
    public RGBCode(final int red, final int green, final int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }
    
    public RGBCode add(final int red, final int green, final int blue) {
        this.red += red;
        this.green += green;
        this.blue += blue;
        this.checkRange();
        return this;
    }
    
    private void checkRange() {
        this.red = Math.max(0, Math.min(255, this.red));
        this.green = Math.max(0, Math.min(255, this.green));
        this.blue = Math.max(0, Math.min(255, this.blue));
    }
    
    public String getHex() {
        return this.getHex('&');
    }
    
    public String getHex(final char colorChar) {
        return colorChar + "x" + colorChar + String.join(String.valueOf(colorChar), (CharSequence[])this.hex(this.red).split("")) + colorChar + String.join(String.valueOf(colorChar), (CharSequence[])this.hex(this.green).split("")) + colorChar + String.join(String.valueOf(colorChar), (CharSequence[])this.hex(this.blue).split(""));
    }
    
    private String hex(final int num) {
        return String.format("%1$02X", num);
    }
}
