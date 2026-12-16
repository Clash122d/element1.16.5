// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag;

import net.skinsrestorer.shadow.jbannotations.ApiStatus;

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
