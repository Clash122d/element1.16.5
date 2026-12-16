// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.gvt;

import java.awt.Shape;
import java.awt.Stroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.geom.AffineTransform;
import java.awt.event.MouseEvent;
import java.awt.BasicStroke;
import java.awt.geom.Line2D;

public class AbstractZoomInteractor extends InteractorAdapter
{
    protected boolean finished;
    protected int xStart;
    protected int yStart;
    protected int xCurrent;
    protected int yCurrent;
    protected Line2D markerTop;
    protected Line2D markerLeft;
    protected Line2D markerBottom;
    protected Line2D markerRight;
    protected Overlay overlay;
    protected BasicStroke markerStroke;
    
    public AbstractZoomInteractor() {
        this.finished = true;
        this.overlay = new ZoomOverlay();
        this.markerStroke = new BasicStroke(1.0f, 2, 0, 10.0f, new float[] { 4.0f, 4.0f }, 0.0f);
    }
    
    @Override
    public boolean endInteraction() {
        return this.finished;
    }
    
    @Override
    public void mousePressed(final MouseEvent e) {
        if (!this.finished) {
            this.mouseExited(e);
            return;
        }
        this.finished = false;
        this.markerTop = null;
        this.markerLeft = null;
        this.markerBottom = null;
        this.markerRight = null;
        this.xStart = e.getX();
        this.yStart = e.getY();
        final JGVTComponent c = (JGVTComponent)e.getSource();
        c.getOverlays().add(this.overlay);
    }
    
    @Override
    public void mouseReleased(final MouseEvent e) {
        this.finished = true;
        final JGVTComponent c = (JGVTComponent)e.getSource();
        c.getOverlays().remove(this.overlay);
        this.overlay.paint(c.getGraphics());
        this.xCurrent = e.getX();
        this.yCurrent = e.getY();
        if (this.xCurrent - this.xStart != 0 && this.yCurrent - this.yStart != 0) {
            int dx = this.xCurrent - this.xStart;
            int dy = this.yCurrent - this.yStart;
            if (dx < 0) {
                dx = -dx;
                this.xStart = this.xCurrent;
            }
            if (dy < 0) {
                dy = -dy;
                this.yStart = this.yCurrent;
            }
            final Dimension size = c.getSize();
            final float scaleX = size.width / (float)dx;
            final float scaleY = size.height / (float)dy;
            final float scale = (scaleX < scaleY) ? scaleX : scaleY;
            final AffineTransform at = new AffineTransform();
            at.scale(scale, scale);
            at.translate(-this.xStart, -this.yStart);
            at.concatenate(c.getRenderingTransform());
            c.setRenderingTransform(at);
        }
    }
    
    @Override
    public void mouseExited(final MouseEvent e) {
        this.finished = true;
        final JGVTComponent c = (JGVTComponent)e.getSource();
        c.getOverlays().remove(this.overlay);
        this.overlay.paint(c.getGraphics());
    }
    
    @Override
    public void mouseDragged(final MouseEvent e) {
        final JGVTComponent c = (JGVTComponent)e.getSource();
        this.overlay.paint(c.getGraphics());
        this.xCurrent = e.getX();
        this.yCurrent = e.getY();
        float xMin;
        float width;
        if (this.xStart < this.xCurrent) {
            xMin = (float)this.xStart;
            width = (float)(this.xCurrent - this.xStart);
        }
        else {
            xMin = (float)this.xCurrent;
            width = (float)(this.xStart - this.xCurrent);
        }
        float yMin;
        float height;
        if (this.yStart < this.yCurrent) {
            yMin = (float)this.yStart;
            height = (float)(this.yCurrent - this.yStart);
        }
        else {
            yMin = (float)this.yCurrent;
            height = (float)(this.yStart - this.yCurrent);
        }
        final Dimension d = c.getSize();
        final float compAR = d.width / (float)d.height;
        if (compAR > width / height) {
            width = compAR * height;
        }
        else {
            height = width / compAR;
        }
        this.markerTop = new Line2D.Float(xMin, yMin, xMin + width, yMin);
        this.markerLeft = new Line2D.Float(xMin, yMin, xMin, yMin + height);
        this.markerBottom = new Line2D.Float(xMin, yMin + height, xMin + width, yMin + height);
        this.markerRight = new Line2D.Float(xMin + width, yMin, xMin + width, yMin + height);
        this.overlay.paint(c.getGraphics());
    }
    
    protected class ZoomOverlay implements Overlay
    {
        @Override
        public void paint(final Graphics g) {
            if (AbstractZoomInteractor.this.markerTop != null) {
                final Graphics2D g2d = (Graphics2D)g;
                g2d.setXORMode(Color.white);
                g2d.setColor(Color.black);
                g2d.setStroke(AbstractZoomInteractor.this.markerStroke);
                g2d.draw(AbstractZoomInteractor.this.markerTop);
                g2d.draw(AbstractZoomInteractor.this.markerLeft);
                g2d.draw(AbstractZoomInteractor.this.markerBottom);
                g2d.draw(AbstractZoomInteractor.this.markerRight);
            }
        }
    }
}
