// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.schematic;

import ru.elementcraft.commons.__libraries__.litecommands.shared.Validation;

public class Brackets
{
    public static final Brackets PARENTHESES;
    public static final Brackets ANGLED;
    public static final Brackets SQUARE;
    public static final Brackets BRACES;
    public static final Brackets NONE;
    private final String front;
    private final String back;
    
    private Brackets(final String front, final String back) {
        this.front = front;
        this.back = back;
    }
    
    public String close(final String text) {
        if (this.front == null || this.back == null) {
            return text;
        }
        return this.front + text + this.back;
    }
    
    public static Brackets of(final String front, final String back) {
        Validation.isNotNull(front, "Front must not be null");
        Validation.isNotNull(back, "Back must not be null");
        return new Brackets(front, back);
    }
    
    static {
        PARENTHESES = new Brackets("(", ")");
        ANGLED = new Brackets("<", ">");
        SQUARE = new Brackets("[", "]");
        BRACES = new Brackets("{", "}");
        NONE = new Brackets(null, null);
    }
}
