// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.format;

import com.sk89q.worldedit.util.formatting.text.util.ShadyPines;
import java.util.Set;
import com.sk89q.worldedit.util.formatting.text.util.NameMap;

public enum TextDecoration implements TextFormat
{
    OBFUSCATED("obfuscated"), 
    BOLD("bold"), 
    STRIKETHROUGH("strikethrough"), 
    UNDERLINED("underlined"), 
    ITALIC("italic");
    
    public static final NameMap<TextDecoration> NAMES;
    private final String name;
    
    private TextDecoration(final String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    @Deprecated
    public static Set<TextDecoration> setOf(final TextDecoration... decorations) {
        return ShadyPines.enumSet(TextDecoration.class, decorations);
    }
    
    static {
        NAMES = NameMap.create(TextDecoration.class, constant -> constant.name);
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
