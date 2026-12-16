// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.gvt;

import java.awt.Stroke;
import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.Graphics;
import org.apache.batik.gvt.event.SelectionEvent;
import org.apache.batik.gvt.Selectable;
import org.apache.batik.gvt.event.GraphicsNodeMouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.Rectangle;
import org.apache.batik.bridge.Mark;
import org.apache.batik.gvt.event.GraphicsNodeMouseListener;
import org.apache.batik.gvt.event.EventDispatcher;
import java.awt.Color;
import org.apache.batik.gvt.event.SelectionListener;
import java.awt.Shape;
import org.apache.batik.bridge.ConcreteTextSelector;
import java.awt.Cursor;

public class TextSelectionManager
{
    public static final Cursor TEXT_CURSOR;
    protected ConcreteTextSelector textSelector;
    protected JGVTComponent component;
    protected Overlay selectionOverlay;
    protected MouseListener mouseListener;
    protected Cursor previousCursor;
    protected Shape selectionHighlight;
    protected SelectionListener textSelectionListener;
    protected Color selectionOverlayColor;
    protected Color selectionOverlayStrokeColor;
    protected boolean xorMode;
    Object selection;
    
    public TextSelectionManager(final JGVTComponent comp, final EventDispatcher ed) {
        this.selectionOverlay = new SelectionOverlay();
        this.selectionOverlayColor = new Color(100, 100, 255, 100);
        this.selectionOverlayStrokeColor = Color.white;
        this.xorMode = false;
        this.selection = null;
        this.textSelector = new ConcreteTextSelector();
        this.textSelectionListener = new TextSelectionListener();
        this.textSelector.addSelectionListener(this.textSelectionListener);
        this.mouseListener = new MouseListener();
        this.component = comp;
        this.component.getOverlays().add(this.selectionOverlay);
        ed.addGraphicsNodeMouseListener(this.mouseListener);
    }
    
    public void addSelectionListener(final SelectionListener sl) {
        this.textSelector.addSelectionListener(sl);
    }
    
    public void removeSelectionListener(final SelectionListener sl) {
        this.textSelector.removeSelectionListener(sl);
    }
    
    public void setSelectionOverlayColor(final Color color) {
        this.selectionOverlayColor = color;
    }
    
    public Color getSelectionOverlayColor() {
        return this.selectionOverlayColor;
    }
    
    public void setSelectionOverlayStrokeColor(final Color color) {
        this.selectionOverlayStrokeColor = color;
    }
    
    public Color getSelectionOverlayStrokeColor() {
        return this.selectionOverlayStrokeColor;
    }
    
    public void setSelectionOverlayXORMode(final boolean state) {
        this.xorMode = state;
    }
    
    public boolean isSelectionOverlayXORMode() {
        return this.xorMode;
    }
    
    public Overlay getSelectionOverlay() {
        return this.selectionOverlay;
    }
    
    public Object getSelection() {
        return this.selection;
    }
    
    public void setSelection(final Mark start, final Mark end) {
        this.textSelector.setSelection(start, end);
    }
    
    public void clearSelection() {
        this.textSelector.clearSelection();
    }
    
    protected Rectangle outset(final Rectangle r, final int amount) {
        r.x -= amount;
        r.y -= amount;
        r.width += 2 * amount;
        r.height += 2 * amount;
        return r;
    }
    
    protected Rectangle getHighlightBounds() {
        final AffineTransform at = this.component.getRenderingTransform();
        final Shape s = at.createTransformedShape(this.selectionHighlight);
        return this.outset(s.getBounds(), 1);
    }
    
    static {
        TEXT_CURSOR = new Cursor(2);
    }
    
    protected class MouseListener implements GraphicsNodeMouseListener
    {
        @Override
        public void mouseClicked(final GraphicsNodeMouseEvent evt) {
            if (evt.getSource() instanceof Selectable) {
                TextSelectionManager.this.textSelector.mouseClicked(evt);
            }
        }
        
        @Override
        public void mousePressed(final GraphicsNodeMouseEvent evt) {
            if (evt.getSource() instanceof Selectable) {
                TextSelectionManager.this.textSelector.mousePressed(evt);
            }
            else if (TextSelectionManager.this.selectionHighlight != null) {
                TextSelectionManager.this.textSelector.clearSelection();
            }
        }
        
        @Override
        public void mouseReleased(final GraphicsNodeMouseEvent evt) {
            TextSelectionManager.this.textSelector.mouseReleased(evt);
        }
        
        @Override
        public void mouseEntered(final GraphicsNodeMouseEvent evt) {
            if (evt.getSource() instanceof Selectable) {
                TextSelectionManager.this.textSelector.mouseEntered(evt);
                TextSelectionManager.this.previousCursor = TextSelectionManager.this.component.getCursor();
                if (TextSelectionManager.this.previousCursor.getType() == 0) {
                    TextSelectionManager.this.component.setCursor(TextSelectionManager.TEXT_CURSOR);
                }
            }
        }
        
        @Override
        public void mouseExited(final GraphicsNodeMouseEvent evt) {
            if (evt.getSource() instanceof Selectable) {
                TextSelectionManager.this.textSelector.mouseExited(evt);
                if (TextSelectionManager.this.component.getCursor() == TextSelectionManager.TEXT_CURSOR) {
                    TextSelectionManager.this.component.setCursor(TextSelectionManager.this.previousCursor);
                }
            }
        }
        
        @Override
        public void mouseDragged(final GraphicsNodeMouseEvent evt) {
            if (evt.getSource() instanceof Selectable) {
                TextSelectionManager.this.textSelector.mouseDragged(evt);
            }
        }
        
        @Override
        public void mouseMoved(final GraphicsNodeMouseEvent evt) {
        }
    }
    
    protected class TextSelectionListener implements SelectionListener
    {
        @Override
        public void selectionDone(final SelectionEvent e) {
            this.selectionChanged(e);
            TextSelectionManager.this.selection = e.getSelection();
        }
        
        @Override
        public void selectionCleared(final SelectionEvent e) {
            this.selectionStarted(e);
        }
        
        @Override
        public void selectionStarted(final SelectionEvent e) {
            if (TextSelectionManager.this.selectionHighlight != null) {
                final Rectangle r = TextSelectionManager.this.getHighlightBounds();
                TextSelectionManager.this.selectionHighlight = null;
                TextSelectionManager.this.component.repaint(r);
            }
            TextSelectionManager.this.selection = null;
        }
        
        @Override
        public void selectionChanged(final SelectionEvent e) {
            Rectangle r = null;
            final AffineTransform at = TextSelectionManager.this.component.getRenderingTransform();
            if (TextSelectionManager.this.selectionHighlight != null) {
                r = at.createTransformedShape(TextSelectionManager.this.selectionHighlight).getBounds();
                TextSelectionManager.this.outset(r, 1);
            }
            TextSelectionManager.this.selectionHighlight = e.getHighlightShape();
            if (TextSelectionManager.this.selectionHighlight != null) {
                if (r != null) {
                    final Rectangle r2 = TextSelectionManager.this.getHighlightBounds();
                    r2.add(r);
                    TextSelectionManager.this.component.repaint(r2);
                }
                else {
                    TextSelectionManager.this.component.repaint(TextSelectionManager.this.getHighlightBounds());
                }
            }
            else if (r != null) {
                TextSelectionManager.this.component.repaint(r);
            }
        }
    }
    
    protected class SelectionOverlay implements Overlay
    {
        @Override
        public void paint(final Graphics g) {
            if (TextSelectionManager.this.selectionHighlight != null) {
                final AffineTransform at = TextSelectionManager.this.component.getRenderingTransform();
                final Shape s = at.createTransformedShape(TextSelectionManager.this.selectionHighlight);
                final Graphics2D g2d = (Graphics2D)g;
                if (TextSelectionManager.this.xorMode) {
                    g2d.setColor(Color.black);
                    g2d.setXORMode(Color.white);
                    g2d.fill(s);
                }
                else {
                    g2d.setColor(TextSelectionManager.this.selectionOverlayColor);
                    g2d.fill(s);
                    if (TextSelectionManager.this.selectionOverlayStrokeColor != null) {
                        g2d.setStroke(new BasicStroke(1.0f));
                        g2d.setColor(TextSelectionManager.this.selectionOverlayStrokeColor);
                        g2d.draw(s);
                    }
                }
            }
        }
    }
}
