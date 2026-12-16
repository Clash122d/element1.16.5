// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.apache.batik.bridge.TextSpanLayout;
import java.awt.font.FontRenderContext;
import java.awt.geom.Point2D;
import java.text.AttributedCharacterIterator;
import org.apache.batik.bridge.TextLayoutFactory;

public class FlowExtTextLayoutFactory implements TextLayoutFactory
{
    @Override
    public TextSpanLayout createTextLayout(final AttributedCharacterIterator aci, final int[] charMap, final Point2D offset, final FontRenderContext frc) {
        return new FlowExtGlyphLayout(aci, charMap, offset, frc);
    }
}
