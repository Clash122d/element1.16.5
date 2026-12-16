// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.internal.parser.node;

import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.internal.parser.TokenParser;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.internal.parser.Token;
import net.skinsrestorer.shadow.jbannotations.Nullable;

public final class TextNode extends ValueNode
{
    private static boolean isEscape(final int escape) {
        return escape == 60 || escape == 92;
    }
    
    public TextNode(@Nullable final ElementNode parent, @NotNull final Token token, @NotNull final String sourceMessage) {
        super(parent, token, sourceMessage, TokenParser.unescape(sourceMessage, token.startIndex(), token.endIndex(), TextNode::isEscape));
    }
    
    @Override
    String valueName() {
        return "TextNode";
    }
}
