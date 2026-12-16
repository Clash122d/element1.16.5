// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.parser.node;

import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.parser.TokenParser;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.parser.Token;
import org.jetbrains.annotations.Nullable;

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
