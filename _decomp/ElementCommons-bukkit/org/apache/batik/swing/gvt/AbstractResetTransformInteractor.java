// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.gvt;

import java.awt.event.MouseEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public abstract class AbstractResetTransformInteractor implements Interactor
{
    protected boolean finished;
    
    public AbstractResetTransformInteractor() {
        this.finished = true;
    }
    
    @Override
    public boolean endInteraction() {
        return this.finished;
    }
    
    @Override
    public void keyTyped(final KeyEvent e) {
        this.resetTransform(e);
    }
    
    @Override
    public void keyPressed(final KeyEvent e) {
        this.resetTransform(e);
    }
    
    @Override
    public void keyReleased(final KeyEvent e) {
        this.resetTransform(e);
    }
    
    @Override
    public void mouseClicked(final MouseEvent e) {
        this.resetTransform(e);
    }
    
    @Override
    public void mousePressed(final MouseEvent e) {
        this.resetTransform(e);
    }
    
    @Override
    public void mouseReleased(final MouseEvent e) {
        this.resetTransform(e);
    }
    
    @Override
    public void mouseEntered(final MouseEvent e) {
        this.resetTransform(e);
    }
    
    @Override
    public void mouseExited(final MouseEvent e) {
        this.resetTransform(e);
    }
    
    @Override
    public void mouseDragged(final MouseEvent e) {
        this.resetTransform(e);
    }
    
    @Override
    public void mouseMoved(final MouseEvent e) {
        this.resetTransform(e);
    }
    
    protected void resetTransform(final InputEvent e) {
        final JGVTComponent c = (JGVTComponent)e.getSource();
        c.resetRenderingTransform();
        this.finished = true;
    }
}
