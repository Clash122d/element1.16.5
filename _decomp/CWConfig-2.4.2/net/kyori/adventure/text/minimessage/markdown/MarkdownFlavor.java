// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.markdown;

public interface MarkdownFlavor
{
    default MarkdownFlavor defaultFlavor() {
        return LegacyFlavor.get();
    }
    
    boolean isBold(final char current, final char next);
    
    boolean isItalic(final char current, final char next);
    
    boolean isUnderline(final char current, final char next);
    
    boolean isStrikeThrough(final char current, final char next);
    
    boolean isObfuscate(final char current, final char next);
}
