// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface ParserDirective extends Tag
{
    public static final Tag RESET = new ParserDirective() {
        @Override
        public String toString() {
            return "ParserDirective.RESET";
        }
    };
}
