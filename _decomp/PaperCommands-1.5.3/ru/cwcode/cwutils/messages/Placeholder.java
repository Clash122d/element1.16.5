// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.messages;

import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.TextReplacementConfig;
import net.kyori.adventure.text.Component;

class Placeholder
{
    private static Placeholder instance;
    private Message message;
    
    private Placeholder() {
    }
    
    protected static Placeholder getInstance(final Message message) {
        if (Placeholder.instance == null) {
            Placeholder.instance = new Placeholder();
        }
        Placeholder.instance.message = message.clone();
        return Placeholder.instance;
    }
    
    Message replacePlaceholders(String placeholder, final Component value) {
        placeholder = this.formatPlaceholder(placeholder);
        final TextReplacementConfig replacement = TextReplacementConfig.builder().matchLiteral(placeholder).replacement(value).build();
        this.message.set((TextComponent)this.message.get().replaceText(replacement));
        return this.message;
    }
    
    private String formatPlaceholder(final String placeholder) {
        if (placeholder.startsWith(PlaceholderSymbols.left.getSymbol()) && placeholder.endsWith(PlaceholderSymbols.right.getSymbol())) {
            return placeholder;
        }
        return PlaceholderSymbols.left.getSymbol() + placeholder + PlaceholderSymbols.right.getSymbol();
    }
    
    private enum PlaceholderSymbols
    {
        left("<"), 
        right(">");
        
        private final String symbol;
        
        private PlaceholderSymbols(final String symbol) {
            this.symbol = symbol;
        }
        
        public String getSymbol() {
            return this.symbol;
        }
    }
}
