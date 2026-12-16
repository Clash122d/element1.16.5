// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.XMLNamespaceEnabledImageFlavor;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.w3c.dom.Document;
import org.apache.xmlgraphics.image.loader.ImageFlavor;

public class ImageXMLDOM extends AbstractImage
{
    private ImageFlavor flavor;
    private Document doc;
    private String rootNamespace;
    
    public ImageXMLDOM(final ImageInfo info, final Document doc, final String rootNamespace) {
        super(info);
        this.doc = doc;
        this.rootNamespace = rootNamespace;
        this.flavor = new XMLNamespaceEnabledImageFlavor(ImageFlavor.XML_DOM, rootNamespace);
    }
    
    public ImageXMLDOM(final ImageInfo info, final Document doc, final XMLNamespaceEnabledImageFlavor flavor) {
        super(info);
        this.doc = doc;
        this.rootNamespace = flavor.getNamespace();
        this.flavor = flavor;
    }
    
    @Override
    public ImageFlavor getFlavor() {
        return this.flavor;
    }
    
    @Override
    public boolean isCacheable() {
        return true;
    }
    
    public Document getDocument() {
        return this.doc;
    }
    
    public String getRootNamespace() {
        return this.rootNamespace;
    }
}
