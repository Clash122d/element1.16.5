// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.xmp;

import com.twelvemonkeys.imageio.metadata.Entry;
import java.util.Collection;
import com.twelvemonkeys.imageio.metadata.AbstractDirectory;

final class RDFDescription extends AbstractDirectory
{
    private final String namespace;
    
    public RDFDescription(final Collection<? extends Entry> collection) {
        this(null, collection);
    }
    
    public RDFDescription(final String namespace, final Collection<? extends Entry> collection) {
        super(collection);
        this.namespace = namespace;
    }
    
    @Override
    public String toString() {
        return (this.namespace != null) ? super.toString().replaceAll("^RDFDescription\\[", String.format("%s[%s|%s, ", this.getClass().getSimpleName(), XMP.DEFAULT_NS_MAPPING.get(this.namespace), this.namespace)) : super.toString();
    }
}
