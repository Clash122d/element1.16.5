// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.transcoder.keys;

import org.apache.batik.transcoder.TranscodingHints;

public class BooleanKey extends TranscodingHints.Key
{
    @Override
    public boolean isCompatibleValue(final Object v) {
        return v != null && v instanceof Boolean;
    }
}
