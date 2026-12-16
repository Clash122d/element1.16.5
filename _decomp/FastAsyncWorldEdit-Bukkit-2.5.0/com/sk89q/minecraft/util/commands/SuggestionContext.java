// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.minecraft.util.commands;

public class SuggestionContext
{
    private static final SuggestionContext FOR_LAST;
    private static final SuggestionContext FOR_HANGING;
    private final Character flag;
    private final boolean forLast;
    
    private SuggestionContext(final Character flag, final boolean forLast) {
        this.flag = flag;
        this.forLast = forLast;
    }
    
    public boolean forHangingValue() {
        return this.flag == null && !this.forLast;
    }
    
    public boolean forLastValue() {
        return this.flag == null && this.forLast;
    }
    
    public boolean forFlag() {
        return this.flag != null;
    }
    
    public Character getFlag() {
        return this.flag;
    }
    
    @Override
    public String toString() {
        return this.forFlag() ? ("-" + this.getFlag()) : (this.forHangingValue() ? "hanging" : "last");
    }
    
    public static SuggestionContext flag(final Character flag) {
        return new SuggestionContext(flag, false);
    }
    
    public static SuggestionContext lastValue() {
        return SuggestionContext.FOR_LAST;
    }
    
    public static SuggestionContext hangingValue() {
        return SuggestionContext.FOR_HANGING;
    }
    
    static {
        FOR_LAST = new SuggestionContext(null, true);
        FOR_HANGING = new SuggestionContext(null, false);
    }
}
