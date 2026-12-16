// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.format;

import net.kyori.adventure.util.Index;

public enum TextDecoration implements StyleBuilderApplicable, TextFormat
{
    OBFUSCATED("obfuscated"), 
    BOLD("bold"), 
    STRIKETHROUGH("strikethrough"), 
    UNDERLINED("underlined"), 
    ITALIC("italic");
    
    public static final Index<String, TextDecoration> NAMES;
    private final String name;
    
    private TextDecoration(final String name) {
        this.name = name;
    }
    
    @Override
    public void styleApply(final Style.Builder style) {
        style.decorate(this);
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    static {
        NAMES = Index.create(TextDecoration.class, constant -> constant.name);
    }
    
    public enum State
    {
        NOT_SET("not_set"), 
        FALSE("false"), 
        TRUE("true");
        
        private final String name;
        
        private State(final String name) {
            this.name = name;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
        
        public static State byBoolean(final boolean flag) {
            return flag ? State.TRUE : State.FALSE;
        }
        
        public static State byBoolean(final Boolean flag) {
            return (flag == null) ? State.NOT_SET : byBoolean((boolean)flag);
        }
    }
}
