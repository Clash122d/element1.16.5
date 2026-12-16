// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.text;

import net.kyori.adventure.text.Component;
import org.by1337.blib.BLib;

public interface ComponentToANSI
{
    default ComponentToANSI get() {
        return BLib.getApi().getComponentToANSI();
    }
    
    String convert(final Component p0);
    
    String buildAndConvert(final String p0);
}
