// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.gvt;

import java.awt.geom.AffineTransform;
import java.awt.event.MouseEvent;

public class AbstractImageZoomInteractor extends InteractorAdapter
{
    protected boolean finished;
    protected int xStart;
    protected int yStart;
    protected int xCurrent;
    protected int yCurrent;
    
    public AbstractImageZoomInteractor() {
        this.finished = true;
    }
    
    @Override
    public boolean endInteraction() {
        return this.finished;
    }
    
    @Override
    public void mousePressed(final MouseEvent e) {
        if (!this.finished) {
            final JGVTComponent c = (JGVTComponent)e.getSource();
            c.setPaintingTransform(null);
            return;
        }
        this.finished = false;
        this.xStart = e.getX();
        this.yStart = e.getY();
    }
    
    @Override
    public void mouseReleased(final MouseEvent e) {
        this.finished = true;
        final JGVTComponent c = (JGVTComponent)e.getSource();
        final AffineTransform pt = c.getPaintingTransform();
        if (pt != null) {
            final AffineTransform rt = (AffineTransform)c.getRenderingTransform().clone();
            rt.preConcatenate(pt);
            c.setRenderingTransform(rt);
        }
    }
    
    @Override
    public void mouseDragged(final MouseEvent e) {
        final JGVTComponent c = (JGVTComponent)e.getSource();
        this.xCurrent = e.getX();
        this.yCurrent = e.getY();
        final AffineTransform at = AffineTransform.getTranslateInstance(this.xStart, this.yStart);
        int dy = this.yCurrent - this.yStart;
        double s;
        if (dy < 0) {
            dy -= 10;
            s = ((dy > -15) ? 1.0 : (-15.0 / dy));
        }
        else {
            dy += 10;
            s = ((dy < 15) ? 1.0 : (dy / 15.0));
        }
        at.scale(s, s);
        at.translate(-this.xStart, -this.yStart);
        c.setPaintingTransform(at);
    }
}
