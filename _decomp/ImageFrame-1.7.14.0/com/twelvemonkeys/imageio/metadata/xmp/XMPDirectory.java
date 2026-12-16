// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.xmp;

import com.twelvemonkeys.imageio.metadata.Directory;
import java.util.Collection;
import com.twelvemonkeys.imageio.metadata.AbstractCompoundDirectory;

final class XMPDirectory extends AbstractCompoundDirectory
{
    private final String toolkit;
    
    public XMPDirectory(final Collection<? extends Directory> collection, final String toolkit) {
        super(collection);
        this.toolkit = toolkit;
    }
    
    String getWriterToolkit() {
        return this.toolkit;
    }
    
    @Override
    public boolean isReadOnly() {
        return super.isReadOnly();
    }
}
