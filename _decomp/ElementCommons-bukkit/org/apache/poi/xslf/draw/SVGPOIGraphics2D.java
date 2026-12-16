// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.draw;

import java.util.Map;
import org.apache.batik.svggen.ExtensionHandler;
import org.apache.batik.svggen.SVGGeneratorContext;
import org.w3c.dom.Document;
import java.awt.RenderingHints;
import org.apache.poi.util.Internal;
import org.apache.batik.svggen.SVGGraphics2D;

@Internal
public class SVGPOIGraphics2D extends SVGGraphics2D
{
    private final RenderingHints hints;
    
    public SVGPOIGraphics2D(final Document document, final boolean textAsShapes) {
        super(getCtx(document), textAsShapes);
        this.hints = this.getGeneratorContext().getGraphicContextDefaults().getRenderingHints();
    }
    
    private static SVGGeneratorContext getCtx(final Document document) {
        final SVGGeneratorContext context = SVGGeneratorContext.createDefault(document);
        context.setExtensionHandler(new SVGRenderExtension());
        final SVGGeneratorContext.GraphicContextDefaults defs = new SVGGeneratorContext.GraphicContextDefaults();
        defs.setRenderingHints(new RenderingHints(null));
        context.setGraphicContextDefaults(defs);
        return context;
    }
    
    @Override
    public void setRenderingHint(final RenderingHints.Key hintKey, final Object hintValue) {
        this.hints.put(hintKey, hintValue);
        super.setRenderingHint(hintKey, hintValue);
    }
    
    @Override
    public void setRenderingHints(final Map hints) {
        this.hints.clear();
        this.hints.putAll(hints);
        super.setRenderingHints(hints);
    }
    
    @Override
    public void addRenderingHints(final Map hints) {
        this.hints.putAll(hints);
        super.addRenderingHints(hints);
    }
}
