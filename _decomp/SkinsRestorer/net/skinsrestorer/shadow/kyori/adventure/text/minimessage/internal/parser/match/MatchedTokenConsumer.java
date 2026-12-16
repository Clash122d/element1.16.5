// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.internal.parser.match;

import net.skinsrestorer.shadow.jbannotations.MustBeInvokedByOverriders;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.internal.parser.TokenType;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public abstract class MatchedTokenConsumer<T>
{
    protected final String input;
    private int lastIndex;
    
    public MatchedTokenConsumer(@NotNull final String input) {
        this.lastIndex = -1;
        this.input = input;
    }
    
    @MustBeInvokedByOverriders
    public void accept(final int start, final int end, @NotNull final TokenType tokenType) {
        this.lastIndex = end;
    }
    
    public abstract T result();
    
    public final int lastEndIndex() {
        return this.lastIndex;
    }
}
