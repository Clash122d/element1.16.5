// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.util.List;

public interface CmapLookup
{
    int getGlyphId(final int p0);
    
    List<Integer> getCharCodes(final int p0);
}
