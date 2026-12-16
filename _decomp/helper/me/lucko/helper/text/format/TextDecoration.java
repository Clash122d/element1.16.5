// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.format;

import com.google.common.base.Enums;
import com.google.gson.annotations.SerializedName;

public enum TextDecoration implements TextFormat
{
    @SerializedName("obfuscated")
    OBFUSCATED('k'), 
    @SerializedName("bold")
    BOLD('l'), 
    @SerializedName("strikethrough")
    STRIKETHROUGH('m'), 
    @SerializedName("underlined")
    UNDERLINE('n'), 
    @SerializedName("italic")
    ITALIC('o');
    
    private final String toString;
    @Deprecated
    private final char legacy;
    
    private TextDecoration(final char legacy) {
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
    
    public enum State
    {
        NOT_SET {
            @Override
            public String toString() {
                return "null";
            }
        }, 
        FALSE, 
        TRUE;
        
        @Override
        public String toString() {
            return this.name().toLowerCase();
        }
        
        public static State byBoolean(final boolean flag) {
            return flag ? State.TRUE : State.FALSE;
        }
        
        public static State byBoolean(final Boolean flag) {
            return (flag == null) ? State.NOT_SET : byBoolean((boolean)flag);
        }
    }
}
