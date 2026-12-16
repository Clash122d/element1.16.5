// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;

public class Context
{
    private final boolean strict;
    private List<Token> tokens;
    private final String ogMessage;
    private String replacedMessage;
    private final MiniMessageImpl miniMessage;
    private final Template[] templates;
    
    Context(final boolean strict, final List<Token> tokens, final String ogMessage, final String replacedMessage, final MiniMessageImpl miniMessage, final Template[] templates) {
        this.strict = strict;
        this.tokens = tokens;
        this.ogMessage = ogMessage;
        this.replacedMessage = replacedMessage;
        this.miniMessage = miniMessage;
        this.templates = templates;
    }
    
    public static Context of(final boolean strict, final String input, final MiniMessageImpl miniMessage) {
        return new Context(strict, null, input, null, miniMessage, null);
    }
    
    public static Context of(final boolean strict, final String input, final MiniMessageImpl miniMessage, final Template[] templates) {
        return new Context(strict, null, input, null, miniMessage, templates);
    }
    
    public void tokens(final List<Token> tokens) {
        this.tokens = tokens;
    }
    
    public void replacedMessage(final String replacedMessage) {
        this.replacedMessage = replacedMessage;
    }
    
    public boolean isStrict() {
        return this.strict;
    }
    
    public List<Token> tokens() {
        return this.tokens;
    }
    
    public String ogMessage() {
        return this.ogMessage;
    }
    
    public String replacedMessage() {
        return this.replacedMessage;
    }
    
    public MiniMessageImpl miniMessage() {
        return this.miniMessage;
    }
    
    public Component parse(final String message) {
        if (this.templates != null) {
            return this.miniMessage.parse(message, this.templates);
        }
        return this.miniMessage.parse(message);
    }
}
