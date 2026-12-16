// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.draw;

import java.awt.geom.Point2D;
import java.awt.Color;
import org.w3c.dom.Node;
import org.apache.batik.svggen.SVGColor;
import org.w3c.dom.Element;
import java.awt.MultipleGradientPaint;
import java.awt.image.WritableRaster;
import java.awt.RenderingHints;
import java.awt.TexturePaint;
import org.apache.batik.svggen.SVGTexturePaint;
import java.util.Hashtable;
import java.awt.image.BufferedImage;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import org.apache.poi.sl.draw.Drawable;
import java.awt.Shape;
import org.apache.poi.sl.draw.PathGradientPaint;
import java.awt.RadialGradientPaint;
import java.awt.LinearGradientPaint;
import org.apache.batik.svggen.SVGPaintDescriptor;
import org.apache.batik.svggen.SVGGeneratorContext;
import java.awt.Paint;
import org.apache.poi.util.Internal;
import org.apache.batik.svggen.DefaultExtensionHandler;

@Internal
public class SVGRenderExtension extends DefaultExtensionHandler
{
    @Override
    public SVGPaintDescriptor handlePaint(final Paint paint, final SVGGeneratorContext generatorContext) {
        if (paint instanceof LinearGradientPaint) {
            return this.getLgpDescriptor((LinearGradientPaint)paint, generatorContext);
        }
        if (paint instanceof RadialGradientPaint) {
            return this.getRgpDescriptor((RadialGradientPaint)paint, generatorContext);
        }
        if (paint instanceof PathGradientPaint) {
            return this.getPathDescriptor((PathGradientPaint)paint, generatorContext);
        }
        return super.handlePaint(paint, generatorContext);
    }
    
    private SVGPaintDescriptor getPathDescriptor(final PathGradientPaint gradient, final SVGGeneratorContext genCtx) {
        final RenderingHints hints = genCtx.getGraphicContextDefaults().getRenderingHints();
        final Shape shape = (Shape)hints.get(Drawable.GRADIENT_SHAPE);
        if (shape == null) {
            return null;
        }
        final PathGradientPaint.PathGradientContext context = gradient.createContext(ColorModel.getRGBdefault(), shape.getBounds(), shape.getBounds2D(), new AffineTransform(), hints);
        final WritableRaster raster = context.createRaster();
        final BufferedImage img = new BufferedImage(context.getColorModel(), raster, false, null);
        final SVGTexturePaint texturePaint = new SVGTexturePaint(genCtx);
        final TexturePaint tp = new TexturePaint(img, shape.getBounds2D());
        return texturePaint.toSVG(tp);
    }
    
    private SVGPaintDescriptor getRgpDescriptor(final RadialGradientPaint gradient, final SVGGeneratorContext genCtx) {
        final Element gradElem = genCtx.getDOMFactory().createElementNS("http://www.w3.org/2000/svg", "radialGradient");
        final String id = genCtx.getIDGenerator().generateID("gradient");
        gradElem.setAttribute("id", id);
        setPoint(gradElem, gradient.getCenterPoint(), "cx", "cy");
        setPoint(gradElem, gradient.getFocusPoint(), "fx", "fy");
        gradElem.setAttribute("r", String.valueOf(gradient.getRadius()));
        this.addMgpAttributes(gradElem, genCtx, gradient);
        return new SVGPaintDescriptor("url(#" + id + ")", "1", gradElem);
    }
    
    private SVGPaintDescriptor getLgpDescriptor(final LinearGradientPaint gradient, final SVGGeneratorContext genCtx) {
        final Element gradElem = genCtx.getDOMFactory().createElementNS("http://www.w3.org/2000/svg", "linearGradient");
        final String id = genCtx.getIDGenerator().generateID("gradient");
        gradElem.setAttribute("id", id);
        setPoint(gradElem, gradient.getStartPoint(), "x1", "y1");
        setPoint(gradElem, gradient.getEndPoint(), "x2", "y2");
        this.addMgpAttributes(gradElem, genCtx, gradient);
        return new SVGPaintDescriptor("url(#" + id + ")", "1", gradElem);
    }
    
    private void addMgpAttributes(final Element gradElem, final SVGGeneratorContext genCtx, final MultipleGradientPaint gradient) {
        gradElem.setAttribute("gradientUnits", "userSpaceOnUse");
        String cycleVal = null;
        switch (gradient.getCycleMethod()) {
            case REFLECT: {
                cycleVal = "reflect";
                break;
            }
            case REPEAT: {
                cycleVal = "repeat";
                break;
            }
            default: {
                cycleVal = "pad";
                break;
            }
        }
        gradElem.setAttribute("spreadMethod", cycleVal);
        final String colorSpace = (gradient.getColorSpace() == MultipleGradientPaint.ColorSpaceType.LINEAR_RGB) ? "linearRGB" : "sRGB";
        gradElem.setAttribute("color-interpolation", colorSpace);
        final AffineTransform tf = gradient.getTransform();
        if (!tf.isIdentity()) {
            final String matrix = "matrix(" + tf.getScaleX() + " " + tf.getShearY() + " " + tf.getShearX() + " " + tf.getScaleY() + " " + tf.getTranslateX() + " " + tf.getTranslateY() + ")";
            gradElem.setAttribute("gradientTransform", matrix);
        }
        final Color[] colors = gradient.getColors();
        final float[] fracs = gradient.getFractions();
        for (int i = 0; i < colors.length; ++i) {
            final Element stop = genCtx.getDOMFactory().createElementNS("http://www.w3.org/2000/svg", "stop");
            final SVGPaintDescriptor pd = SVGColor.toSVG(colors[i], genCtx);
            stop.setAttribute("offset", (int)(fracs[i] * 100.0f) + "%");
            stop.setAttribute("stop-color", pd.getPaintValue());
            if (colors[i].getAlpha() != 255) {
                stop.setAttribute("stop-opacity", pd.getOpacityValue());
            }
            gradElem.appendChild(stop);
        }
    }
    
    private static void setPoint(final Element gradElem, final Point2D point, final String x, final String y) {
        gradElem.setAttribute(x, Double.toString(point.getX()));
        gradElem.setAttribute(y, Double.toString(point.getY()));
    }
}
