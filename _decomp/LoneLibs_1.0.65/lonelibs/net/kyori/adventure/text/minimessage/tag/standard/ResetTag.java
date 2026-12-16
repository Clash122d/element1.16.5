// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.minimessage.tag.standard;

import lonelibs.net.kyori.adventure.text.minimessage.tag.ParserDirective;
import lonelibs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class ResetTag
{
    private static final String RESET = "reset";
    static final TagResolver RESOLVER;
    
    private ResetTag() {
    }
    
    static {
        RESOLVER = TagResolver.resolver("reset", ParserDirective.RESET);
    }
}
