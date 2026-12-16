// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.format;

import com.google.common.base.Enums;
import com.google.gson.annotations.SerializedName;

public enum TextColor implements TextFormat
{
    @SerializedName("black")
    BLACK('0'), 
    @SerializedName("dark_blue")
    DARK_BLUE('1'), 
    @SerializedName("dark_green")
    DARK_GREEN('2'), 
    @SerializedName("dark_aqua")
    DARK_AQUA('3'), 
    @SerializedName("dark_red")
    DARK_RED('4'), 
    @SerializedName("dark_purple")
    DARK_PURPLE('5'), 
    @SerializedName("gold")
    GOLD('6'), 
    @SerializedName("gray")
    GRAY('7'), 
    @SerializedName("dark_gray")
    DARK_GRAY('8'), 
    @SerializedName("blue")
    BLUE('9'), 
    @SerializedName("green")
    GREEN('a'), 
    @SerializedName("aqua")
    AQUA('b'), 
    @SerializedName("red")
    RED('c'), 
    @SerializedName("light_purple")
    LIGHT_PURPLE('d'), 
    @SerializedName("yellow")
    YELLOW('e'), 
    @SerializedName("white")
    WHITE('f');
    
    private final String toString;
    @Deprecated
    private final char legacy;
    
    private TextColor(final char legacy) {
        this.toString = Enums.getField((Enum)this).getAnnotation(SerializedName.class).value();
        this.legacy = legacy;
    }
    
    @Deprecated
    @Override
    public char legacy() {
        return this.legacy;
    }
    
    @Override
    public String toString() {
        return this.toString;
    }
}
