// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.util;

import java.io.IOException;
import java.io.File;
import org.w3c.dom.Document;
import org.w3c.dom.DOMImplementation;
import java.awt.Dimension;
import org.apache.poi.xslf.draw.SVGPOIGraphics2D;
import org.w3c.dom.DocumentType;
import org.apache.batik.dom.GenericDOMImplementation;
import java.awt.Graphics2D;
import org.apache.batik.svggen.SVGGraphics2D;
import org.apache.poi.util.Internal;

@Internal
public class SVGFormat implements OutputFormat
{
    static final String svgNS = "http://www.w3.org/2000/svg";
    private SVGGraphics2D svgGenerator;
    private final boolean textAsShapes;
    
    public SVGFormat(final boolean textAsShapes) {
        this.textAsShapes = textAsShapes;
    }
    
    @Override
    public Graphics2D addSlide(final double width, final double height) {
        final DOMImplementation domImpl = GenericDOMImplementation.getDOMImplementation();
        final Document document = domImpl.createDocument("http://www.w3.org/2000/svg", "svg", null);
        (this.svgGenerator = new SVGPOIGraphics2D(document, this.textAsShapes)).setSVGCanvasSize(new Dimension((int)width, (int)height));
        return this.svgGenerator;
    }
    
    @Override
    public void writeSlide(final MFProxy proxy, final File outFile) throws IOException {
        this.svgGenerator.stream(outFile.getCanonicalPath(), true);
    }
    
    @Override
    public void close() throws IOException {
        this.svgGenerator.dispose();
    }
}
