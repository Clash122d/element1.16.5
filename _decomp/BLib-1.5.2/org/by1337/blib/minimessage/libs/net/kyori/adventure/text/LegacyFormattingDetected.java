// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text;

import org.by1337.blib.minimessage.libs.net.kyori.adventure.util.Nag;

final class LegacyFormattingDetected extends Nag
{
    private static final long serialVersionUID = -947793022628807411L;
    
    LegacyFormattingDetected(final Component component) {
        super("Legacy formatting codes have been detected in a component - this is unsupported behaviour. Please refer to the Adventure documentation (https://docs.advntr.dev) for more information. Component: " + component);
    }
}
