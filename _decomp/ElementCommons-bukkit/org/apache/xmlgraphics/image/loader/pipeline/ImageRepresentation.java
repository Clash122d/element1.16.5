// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.pipeline;

import org.apache.xmlgraphics.image.loader.ImageFlavor;
import org.apache.xmlgraphics.util.dijkstra.Vertex;

public class ImageRepresentation implements Vertex
{
    private ImageFlavor flavor;
    
    public ImageRepresentation(final ImageFlavor flavor) {
        if (flavor == null) {
            throw new NullPointerException("flavor must not be null");
        }
        this.flavor = flavor;
    }
    
    public ImageFlavor getFlavor() {
        return this.flavor;
    }
    
    @Override
    public boolean equals(final Object obj) {
        assert obj != null;
        return this.toString().equals(obj.toString());
    }
    
    @Override
    public int hashCode() {
        return this.getFlavor().hashCode();
    }
    
    @Override
    public int compareTo(final Object obj) {
        return this.toString().compareTo(((ImageRepresentation)obj).toString());
    }
    
    @Override
    public String toString() {
        return this.getFlavor().toString();
    }
}
