// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.markdown;

@Deprecated
public final class LegacyFlavor implements MarkdownFlavor
{
    private static final LegacyFlavor INSTANCE;
    
    private LegacyFlavor() {
    }
    
    public static MarkdownFlavor get() {
        return LegacyFlavor.INSTANCE;
    }
    
    @Override
    public boolean isBold(final char current, final char next) {
        return (current == '*' && next == current) || (current == '_' && next == current);
    }
    
    @Override
    public boolean isItalic(final char current, final char next) {
        return (current == '*' && next != current) || (current == '_' && next != current);
    }
    
    @Override
    public boolean isUnderline(final char current, final char next) {
        return current == '~' && next == current;
    }
    
    @Override
    public boolean isStrikeThrough(final char current, final char next) {
        return false;
    }
    
    @Override
    public boolean isObfuscate(final char current, final char next) {
        return current == '|' && next == current;
    }
    
    static {
        INSTANCE = new LegacyFlavor();
    }
}
