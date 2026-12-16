// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.markdown;

public final class DiscordFlavor implements MarkdownFlavor
{
    private static final DiscordFlavor INSTANCE;
    
    private DiscordFlavor() {
    }
    
    public static MarkdownFlavor get() {
        return DiscordFlavor.INSTANCE;
    }
    
    @Override
    public boolean isBold(final char current, final char next) {
        return current == '*' && next == current;
    }
    
    @Override
    public boolean isItalic(final char current, final char next) {
        return current == '*' && next != current;
    }
    
    @Override
    public boolean isUnderline(final char current, final char next) {
        return current == '_' && next == current;
    }
    
    @Override
    public boolean isStrikeThrough(final char current, final char next) {
        return current == '~' && next == current;
    }
    
    @Override
    public boolean isObfuscate(final char current, final char next) {
        return current == '|' && next == current;
    }
    
    static {
        INSTANCE = new DiscordFlavor();
    }
}
