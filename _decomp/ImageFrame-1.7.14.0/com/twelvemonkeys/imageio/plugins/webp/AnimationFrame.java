// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp;

import java.awt.Rectangle;

final class AnimationFrame extends RIFFChunk
{
    final Rectangle bounds;
    final int duration;
    final boolean blend;
    final boolean dispose;
    
    AnimationFrame(final long n, final long n2, final Rectangle rectangle, final int duration, final int n3) {
        super(1179471425, n, n2);
        this.bounds = rectangle.getBounds();
        this.duration = duration;
        this.blend = ((n3 & 0x2) == 0x0);
        this.dispose = ((n3 & 0x1) != 0x0);
    }
}
