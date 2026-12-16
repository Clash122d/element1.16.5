// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.hologram.replacer;

import com.google.common.collect.UnmodifiableIterator;
import io.github.gonalez.znpcs.utility.Utils;
import io.github.gonalez.znpcs.user.ZUser;
import com.google.common.collect.ImmutableList;

public interface LineReplacer
{
    public static final ImmutableList<LineReplacer> LINE_REPLACERS = ImmutableList.of((Object)new RGBLine());
    
    String make(final String p0);
    
    boolean isSupported();
    
    default String makeAll(final ZUser user, String string) {
        for (final LineReplacer lineReplacer : LineReplacer.LINE_REPLACERS) {
            if (!lineReplacer.isSupported()) {
                continue;
            }
            string = lineReplacer.make(string);
        }
        return Utils.toColor((Utils.PLACEHOLDER_SUPPORT && user != null) ? Utils.getWithPlaceholders(string, user.toPlayer()) : string);
    }
}
