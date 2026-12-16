// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.io;

import java.io.InputStream;
import java.io.FilterInputStream;

public class Resource extends FilterInputStream
{
    private final String type;
    
    public Resource(final String type, final InputStream inputStream) {
        super(inputStream);
        this.type = type;
    }
    
    public Resource(final InputStream inputStream) {
        this("unknown", inputStream);
    }
    
    public String getType() {
        return this.type;
    }
}
