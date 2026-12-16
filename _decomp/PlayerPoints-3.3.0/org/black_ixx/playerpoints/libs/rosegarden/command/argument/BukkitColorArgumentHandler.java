// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import org.bukkit.Color;

public class BukkitColorArgumentHandler extends AbstractColorArgumentHandler<Color>
{
    protected BukkitColorArgumentHandler() {
        super(Color.class);
    }
    
    @Override
    protected Color rgbToColor(final int r, final int g, final int b) {
        return Color.fromRGB(r, g, b);
    }
}
