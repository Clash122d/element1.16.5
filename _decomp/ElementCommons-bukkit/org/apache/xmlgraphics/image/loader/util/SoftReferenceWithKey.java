// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.util;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;

public class SoftReferenceWithKey extends SoftReference
{
    private Object key;
    
    public SoftReferenceWithKey(final Object referent, final Object key, final ReferenceQueue q) {
        super(referent, q);
        this.key = key;
    }
    
    public Object getKey() {
        return this.key;
    }
}
