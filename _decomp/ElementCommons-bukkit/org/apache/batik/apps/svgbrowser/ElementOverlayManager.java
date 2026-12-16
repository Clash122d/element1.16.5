// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.awt.Stroke;
import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import org.apache.batik.gvt.GraphicsNode;
import org.w3c.dom.Node;
import java.util.Iterator;
import java.awt.Rectangle;
import org.w3c.dom.Element;
import java.util.ArrayList;
import org.apache.batik.swing.gvt.Overlay;
import org.apache.batik.swing.JSVGCanvas;
import java.awt.Color;

public class ElementOverlayManager
{
    protected Color elementOverlayStrokeColor;
    protected Color elementOverlayColor;
    protected boolean xorMode;
    protected JSVGCanvas canvas;
    protected Overlay elementOverlay;
    protected ArrayList elements;
    protected ElementOverlayController controller;
    protected boolean isOverlayEnabled;
    
    public ElementOverlayManager(final JSVGCanvas canvas) {
        this.elementOverlayStrokeColor = Color.black;
        this.elementOverlayColor = Color.white;
        this.xorMode = true;
        this.elementOverlay = new ElementOverlay();
        this.isOverlayEnabled = true;
        this.canvas = canvas;
        this.elements = new ArrayList();
        canvas.getOverlays().add(this.elementOverlay);
    }
    
    public void addElement(final Element elem) {
        this.elements.add(elem);
    }
    
    public void removeElement(final Element elem) {
        if (this.elements.remove(elem)) {}
    }
    
    public void removeElements() {
        this.elements.clear();
        this.repaint();
    }
    
    protected Rectangle getAllElementsBounds() {
        Rectangle resultBound = null;
        final int n = this.elements.size();
        for (final Object element : this.elements) {
            final Element currentElement = (Element)element;
            final Rectangle currentBound = this.getElementBounds(currentElement);
            if (resultBound == null) {
                resultBound = currentBound;
            }
            else {
                resultBound.add(currentBound);
            }
        }
        return resultBound;
    }
    
    protected Rectangle getElementBounds(final Element elem) {
        return this.getElementBounds(this.canvas.getUpdateManager().getBridgeContext().getGraphicsNode(elem));
    }
    
    protected Rectangle getElementBounds(final GraphicsNode node) {
        if (node == null) {
            return null;
        }
        final AffineTransform at = this.canvas.getRenderingTransform();
        final Shape s = at.createTransformedShape(node.getOutline());
        return this.outset(s.getBounds(), 1);
    }
    
    protected Rectangle outset(final Rectangle r, final int amount) {
        r.x -= amount;
        r.y -= amount;
        r.width += 2 * amount;
        r.height += 2 * amount;
        return r;
    }
    
    public void repaint() {
        this.canvas.repaint();
    }
    
    public Color getElementOverlayColor() {
        return this.elementOverlayColor;
    }
    
    public void setElementOverlayColor(final Color selectionOverlayColor) {
        this.elementOverlayColor = selectionOverlayColor;
    }
    
    public Color getElementOverlayStrokeColor() {
        return this.elementOverlayStrokeColor;
    }
    
    public void setElementOverlayStrokeColor(final Color selectionOverlayStrokeColor) {
        this.elementOverlayStrokeColor = selectionOverlayStrokeColor;
    }
    
    public boolean isXorMode() {
        return this.xorMode;
    }
    
    public void setXorMode(final boolean xorMode) {
        this.xorMode = xorMode;
    }
    
    public Overlay getElementOverlay() {
        return this.elementOverlay;
    }
    
    public void removeOverlay() {
        this.canvas.getOverlays().remove(this.elementOverlay);
    }
    
    public void setController(final ElementOverlayController controller) {
        this.controller = controller;
    }
    
    public boolean isOverlayEnabled() {
        return this.isOverlayEnabled;
    }
    
    public void setOverlayEnabled(final boolean isOverlayEnabled) {
        this.isOverlayEnabled = isOverlayEnabled;
    }
    
    public class ElementOverlay implements Overlay
    {
        @Override
        public void paint(final Graphics g) {
            if (ElementOverlayManager.this.controller.isOverlayEnabled() && ElementOverlayManager.this.isOverlayEnabled()) {
                final int n = ElementOverlayManager.this.elements.size();
                for (final Object element : ElementOverlayManager.this.elements) {
                    final Element currentElement = (Element)element;
                    final GraphicsNode nodeToPaint = ElementOverlayManager.this.canvas.getUpdateManager().getBridgeContext().getGraphicsNode(currentElement);
                    if (nodeToPaint != null) {
                        final AffineTransform elementsAt = nodeToPaint.getGlobalTransform();
                        final Shape selectionHighlight = nodeToPaint.getOutline();
                        final AffineTransform at = ElementOverlayManager.this.canvas.getRenderingTransform();
                        at.concatenate(elementsAt);
                        final Shape s = at.createTransformedShape(selectionHighlight);
                        if (s == null) {
                            break;
                        }
                        final Graphics2D g2d = (Graphics2D)g;
                        if (ElementOverlayManager.this.xorMode) {
                            g2d.setColor(Color.black);
                            g2d.setXORMode(Color.yellow);
                            g2d.fill(s);
                            g2d.draw(s);
                        }
                        else {
                            g2d.setColor(ElementOverlayManager.this.elementOverlayColor);
                            g2d.setStroke(new BasicStroke(1.8f));
                            g2d.setColor(ElementOverlayManager.this.elementOverlayStrokeColor);
                            g2d.draw(s);
                        }
                    }
                }
            }
        }
    }
}
