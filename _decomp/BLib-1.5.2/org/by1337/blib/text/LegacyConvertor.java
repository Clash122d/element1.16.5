// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.text;

import net.kyori.adventure.text.Component;
import org.by1337.blib.BLib;

public interface LegacyConvertor
{
    default LegacyConvertor get() {
        return BLib.getApi().getLegacyConvertor();
    }
    
    default Component convert0(final String legacy) {
        return get().convert(legacy);
    }
    
    Component convert(final String p0);
}
