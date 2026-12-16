// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.gvt;

import java.awt.geom.AffineTransform;
import java.awt.Dimension;
import java.awt.event.MouseEvent;

public class AbstractRotateInteractor extends InteractorAdapter
{
    protected boolean finished;
    protected double initialRotation;
    
    @Override
    public boolean endInteraction() {
        return this.finished;
    }
    
    @Override
    public void mousePressed(final MouseEvent e) {
        this.finished = false;
        final JGVTComponent c = (JGVTComponent)e.getSource();
        final Dimension d = c.getSize();
        final double dx = e.getX() - d.width / 2;
        final double dy = e.getY() - d.height / 2;
        final double cos = -dy / Math.sqrt(dx * dx + dy * dy);
        this.initialRotation = ((dx > 0.0) ? Math.acos(cos) : (-Math.acos(cos)));
    }
    
    @Override
    public void mouseReleased(final MouseEvent e) {
        this.finished = true;
        final JGVTComponent c = (JGVTComponent)e.getSource();
        final AffineTransform at = this.rotateTransform(c.getSize(), e.getX(), e.getY());
        at.concatenate(c.getRenderingTransform());
        c.setRenderingTransform(at);
    }
    
    @Override
    public void mouseExited(final MouseEvent e) {
        this.finished = true;
        final JGVTComponent c = (JGVTComponent)e.getSource();
        c.setPaintingTransform(null);
    }
    
    @Override
    public void mouseDragged(final MouseEvent e) {
        final JGVTComponent c = (JGVTComponent)e.getSource();
        c.setPaintingTransform(this.rotateTransform(c.getSize(), e.getX(), e.getY()));
    }
    
    protected AffineTransform rotateTransform(final Dimension d, final int x, final int y) {
        final double dx = x - d.width / 2;
        final double dy = y - d.height / 2;
        final double cos = -dy / Math.sqrt(dx * dx + dy * dy);
        double angle = (dx > 0.0) ? Math.acos(cos) : (-Math.acos(cos));
        angle -= this.initialRotation;
        return AffineTransform.getRotateInstance(angle, d.width / 2, d.height / 2);
    }
}
