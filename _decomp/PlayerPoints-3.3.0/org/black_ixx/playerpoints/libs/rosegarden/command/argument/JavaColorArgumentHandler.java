// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.awt.Color;

public class JavaColorArgumentHandler extends AbstractColorArgumentHandler<Color>
{
    protected JavaColorArgumentHandler() {
        super(Color.class);
    }
    
    public Color rgbToColor(final int r, final int g, final int b) {
        return new Color(r, g, b);
    }
}
