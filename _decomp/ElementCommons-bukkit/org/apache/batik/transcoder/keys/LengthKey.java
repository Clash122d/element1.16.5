// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.transcoder.keys;

import org.apache.batik.transcoder.TranscodingHints;

public class LengthKey extends TranscodingHints.Key
{
    @Override
    public boolean isCompatibleValue(final Object v) {
        return v instanceof Float && (float)v > 0.0f;
    }
}
