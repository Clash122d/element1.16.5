// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.gvt;

import java.awt.geom.AffineTransform;
import java.awt.event.MouseEvent;
import java.awt.Cursor;

public abstract class AbstractPanInteractor extends InteractorAdapter
{
    public static final Cursor PAN_CURSOR;
    protected boolean finished;
    protected int xStart;
    protected int yStart;
    protected int xCurrent;
    protected int yCurrent;
    protected Cursor previousCursor;
    
    public AbstractPanInteractor() {
        this.finished = true;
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
        this.xStart = e.getX();
        this.yStart = e.getY();
        final JGVTComponent c = (JGVTComponent)e.getSource();
        this.previousCursor = c.getCursor();
        c.setCursor(AbstractPanInteractor.PAN_CURSOR);
    }
    
    @Override
    public void mouseReleased(final MouseEvent e) {
        if (this.finished) {
            return;
        }
        this.finished = true;
        final JGVTComponent c = (JGVTComponent)e.getSource();
        this.xCurrent = e.getX();
        this.yCurrent = e.getY();
        final AffineTransform at = AffineTransform.getTranslateInstance(this.xCurrent - this.xStart, this.yCurrent - this.yStart);
        final AffineTransform rt = (AffineTransform)c.getRenderingTransform().clone();
        rt.preConcatenate(at);
        c.setRenderingTransform(rt);
        if (c.getCursor() == AbstractPanInteractor.PAN_CURSOR) {
            c.setCursor(this.previousCursor);
        }
    }
    
    @Override
    public void mouseExited(final MouseEvent e) {
        this.finished = true;
        final JGVTComponent c = (JGVTComponent)e.getSource();
        c.setPaintingTransform(null);
        if (c.getCursor() == AbstractPanInteractor.PAN_CURSOR) {
            c.setCursor(this.previousCursor);
        }
    }
    
    @Override
    public void mouseDragged(final MouseEvent e) {
        final JGVTComponent c = (JGVTComponent)e.getSource();
        this.xCurrent = e.getX();
        this.yCurrent = e.getY();
        final AffineTransform at = AffineTransform.getTranslateInstance(this.xCurrent - this.xStart, this.yCurrent - this.yStart);
        c.setPaintingTransform(at);
    }
    
    static {
        PAN_CURSOR = new Cursor(13);
    }
}
