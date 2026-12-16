// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.gvt;

import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.StringSelection;
import java.awt.Toolkit;
import java.security.Permission;
import java.awt.AWTPermission;
import java.text.CharacterIterator;
import org.apache.batik.gvt.event.SelectionEvent;
import org.apache.batik.gvt.event.SelectionAdapter;
import java.awt.event.MouseWheelEvent;
import org.apache.batik.util.Platform;
import java.awt.event.MouseEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.Shape;
import java.awt.Component;
import java.awt.geom.NoninvertibleTransformException;
import java.util.Iterator;
import java.awt.RenderingHints;
import java.awt.image.RenderedImage;
import java.awt.Paint;
import java.awt.Composite;
import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.EventQueue;
import java.awt.Dimension;
import java.awt.Rectangle;
import org.apache.batik.bridge.Mark;
import org.apache.batik.gvt.event.SelectionListener;
import org.apache.batik.gvt.event.EventDispatcher;
import java.awt.event.MouseWheelListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseListener;
import java.awt.event.KeyListener;
import java.awt.event.ComponentListener;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentAdapter;
import java.awt.Color;
import java.util.Collections;
import java.util.LinkedList;
import org.apache.batik.gvt.renderer.ConcreteImageRendererFactory;
import org.apache.batik.gvt.event.AWTEventDispatcher;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import org.apache.batik.util.HaltingThread;
import java.util.List;
import org.apache.batik.gvt.renderer.ImageRenderer;
import org.apache.batik.gvt.renderer.ImageRendererFactory;
import org.apache.batik.gvt.GraphicsNode;
import javax.swing.JComponent;

public class JGVTComponent extends JComponent
{
    protected Listener listener;
    protected GVTTreeRenderer gvtTreeRenderer;
    protected GraphicsNode gvtRoot;
    protected ImageRendererFactory rendererFactory;
    protected ImageRenderer renderer;
    protected List gvtTreeRendererListeners;
    protected boolean needRender;
    protected boolean progressivePaint;
    protected HaltingThread progressivePaintThread;
    protected BufferedImage image;
    protected AffineTransform initialTransform;
    protected AffineTransform renderingTransform;
    protected AffineTransform paintingTransform;
    protected List interactors;
    protected Interactor interactor;
    protected List overlays;
    protected List jgvtListeners;
    protected AWTEventDispatcher eventDispatcher;
    protected TextSelectionManager textSelectionManager;
    protected boolean doubleBufferedRendering;
    protected boolean eventsEnabled;
    protected boolean selectableText;
    protected boolean useUnixTextSelection;
    protected boolean suspendInteractions;
    protected boolean disableInteractions;
    
    public JGVTComponent() {
        this(false, false);
    }
    
    public JGVTComponent(final boolean eventsEnabled, final boolean selectableText) {
        this.rendererFactory = new ConcreteImageRendererFactory();
        this.gvtTreeRendererListeners = Collections.synchronizedList(new LinkedList<Object>());
        this.initialTransform = new AffineTransform();
        this.renderingTransform = new AffineTransform();
        this.interactors = new LinkedList();
        this.overlays = new LinkedList();
        this.jgvtListeners = null;
        this.useUnixTextSelection = true;
        this.setBackground(Color.white);
        this.eventsEnabled = eventsEnabled;
        this.selectableText = selectableText;
        this.listener = this.createListener();
        this.addAWTListeners();
        this.addGVTTreeRendererListener(this.listener);
        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(final ComponentEvent e) {
                if (JGVTComponent.this.updateRenderingTransform()) {
                    JGVTComponent.this.scheduleGVTRendering();
                }
            }
        });
    }
    
    protected Listener createListener() {
        return new Listener();
    }
    
    protected void addAWTListeners() {
        this.addKeyListener(this.listener);
        this.addMouseListener(this.listener);
        this.addMouseMotionListener(this.listener);
        this.addMouseWheelListener(this.listener);
    }
    
    public void setDisableInteractions(final boolean b) {
        this.disableInteractions = b;
    }
    
    public boolean getDisableInteractions() {
        return this.disableInteractions;
    }
    
    public void setUseUnixTextSelection(final boolean b) {
        this.useUnixTextSelection = b;
    }
    
    public void getUseUnixTextSelection(final boolean b) {
        this.useUnixTextSelection = b;
    }
    
    public List getInteractors() {
        return this.interactors;
    }
    
    public List getOverlays() {
        return this.overlays;
    }
    
    public BufferedImage getOffScreen() {
        return this.image;
    }
    
    public void addJGVTComponentListener(final JGVTComponentListener listener) {
        if (this.jgvtListeners == null) {
            this.jgvtListeners = new LinkedList();
        }
        this.jgvtListeners.add(listener);
    }
    
    public void removeJGVTComponentListener(final JGVTComponentListener listener) {
        if (this.jgvtListeners == null) {
            return;
        }
        this.jgvtListeners.remove(listener);
    }
    
    public void resetRenderingTransform() {
        this.setRenderingTransform(this.initialTransform);
    }
    
    public void stopProcessing() {
        if (this.gvtTreeRenderer != null) {
            this.needRender = false;
            this.gvtTreeRenderer.halt();
            this.haltProgressivePaintThread();
        }
    }
    
    public GraphicsNode getGraphicsNode() {
        return this.gvtRoot;
    }
    
    public void setGraphicsNode(final GraphicsNode gn) {
        this.setGraphicsNode(gn, true);
        this.initialTransform = new AffineTransform();
        this.updateRenderingTransform();
        this.setRenderingTransform(this.initialTransform, true);
    }
    
    protected void setGraphicsNode(final GraphicsNode gn, final boolean createDispatcher) {
        this.gvtRoot = gn;
        if (gn != null && createDispatcher) {
            this.initializeEventHandling();
        }
        if (this.eventDispatcher != null) {
            this.eventDispatcher.setRootNode(gn);
        }
    }
    
    protected void initializeEventHandling() {
        if (this.eventsEnabled) {
            this.eventDispatcher = this.createEventDispatcher();
            if (this.selectableText) {
                (this.textSelectionManager = this.createTextSelectionManager(this.eventDispatcher)).addSelectionListener(new UnixTextSelectionListener());
            }
        }
    }
    
    protected AWTEventDispatcher createEventDispatcher() {
        return new AWTEventDispatcher();
    }
    
    protected TextSelectionManager createTextSelectionManager(final EventDispatcher ed) {
        return new TextSelectionManager(this, ed);
    }
    
    public TextSelectionManager getTextSelectionManager() {
        return this.textSelectionManager;
    }
    
    public void setSelectionOverlayColor(final Color color) {
        if (this.textSelectionManager != null) {
            this.textSelectionManager.setSelectionOverlayColor(color);
        }
    }
    
    public Color getSelectionOverlayColor() {
        if (this.textSelectionManager != null) {
            return this.textSelectionManager.getSelectionOverlayColor();
        }
        return null;
    }
    
    public void setSelectionOverlayStrokeColor(final Color color) {
        if (this.textSelectionManager != null) {
            this.textSelectionManager.setSelectionOverlayStrokeColor(color);
        }
    }
    
    public Color getSelectionOverlayStrokeColor() {
        if (this.textSelectionManager != null) {
            return this.textSelectionManager.getSelectionOverlayStrokeColor();
        }
        return null;
    }
    
    public void setSelectionOverlayXORMode(final boolean state) {
        if (this.textSelectionManager != null) {
            this.textSelectionManager.setSelectionOverlayXORMode(state);
        }
    }
    
    public boolean isSelectionOverlayXORMode() {
        return this.textSelectionManager != null && this.textSelectionManager.isSelectionOverlayXORMode();
    }
    
    public void select(final Mark start, final Mark end) {
        if (this.textSelectionManager != null) {
            this.textSelectionManager.setSelection(start, end);
        }
    }
    
    public void deselectAll() {
        if (this.textSelectionManager != null) {
            this.textSelectionManager.clearSelection();
        }
    }
    
    public void setProgressivePaint(final boolean b) {
        if (this.progressivePaint != b) {
            this.progressivePaint = b;
            this.haltProgressivePaintThread();
        }
    }
    
    public boolean getProgressivePaint() {
        return this.progressivePaint;
    }
    
    public Rectangle getRenderRect() {
        final Dimension d = this.getSize();
        return new Rectangle(0, 0, d.width, d.height);
    }
    
    public void immediateRepaint() {
        if (EventQueue.isDispatchThread()) {
            final Rectangle visRect = this.getRenderRect();
            if (this.doubleBufferedRendering) {
                this.repaint(visRect.x, visRect.y, visRect.width, visRect.height);
            }
            else {
                this.paintImmediately(visRect.x, visRect.y, visRect.width, visRect.height);
            }
        }
        else {
            try {
                EventQueue.invokeAndWait(new Runnable() {
                    @Override
                    public void run() {
                        final Rectangle visRect = JGVTComponent.this.getRenderRect();
                        if (JGVTComponent.this.doubleBufferedRendering) {
                            JGVTComponent.this.repaint(visRect.x, visRect.y, visRect.width, visRect.height);
                        }
                        else {
                            JGVTComponent.this.paintImmediately(visRect.x, visRect.y, visRect.width, visRect.height);
                        }
                    }
                });
            }
            catch (final Exception ex) {}
        }
    }
    
    public void paintComponent(final Graphics g) {
        super.paintComponent(g);
        final Graphics2D g2d = (Graphics2D)g;
        final Rectangle visRect = this.getRenderRect();
        g2d.setComposite(AlphaComposite.SrcOver);
        g2d.setPaint(this.getBackground());
        g2d.fillRect(visRect.x, visRect.y, visRect.width, visRect.height);
        if (this.image != null) {
            if (this.paintingTransform != null) {
                g2d.transform(this.paintingTransform);
            }
            g2d.drawRenderedImage(this.image, null);
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
            for (final Object overlay : this.overlays) {
                ((Overlay)overlay).paint(g);
            }
        }
    }
    
    public void setPaintingTransform(final AffineTransform at) {
        this.paintingTransform = at;
        this.immediateRepaint();
    }
    
    public AffineTransform getPaintingTransform() {
        return this.paintingTransform;
    }
    
    public void setRenderingTransform(final AffineTransform at) {
        this.setRenderingTransform(at, true);
    }
    
    public void setRenderingTransform(final AffineTransform at, final boolean performRedraw) {
        this.renderingTransform = new AffineTransform(at);
        this.suspendInteractions = true;
        if (this.eventDispatcher != null) {
            try {
                this.eventDispatcher.setBaseTransform(this.renderingTransform.createInverse());
            }
            catch (final NoninvertibleTransformException e) {
                this.handleException(e);
            }
        }
        if (this.jgvtListeners != null) {
            final Iterator iter = this.jgvtListeners.iterator();
            final ComponentEvent ce = new ComponentEvent(this, 1337);
            while (iter.hasNext()) {
                final JGVTComponentListener l = iter.next();
                l.componentTransformChanged(ce);
            }
        }
        if (performRedraw) {
            this.scheduleGVTRendering();
        }
    }
    
    public AffineTransform getInitialTransform() {
        return new AffineTransform(this.initialTransform);
    }
    
    public AffineTransform getRenderingTransform() {
        return new AffineTransform(this.renderingTransform);
    }
    
    public void setDoubleBufferedRendering(final boolean b) {
        this.doubleBufferedRendering = b;
    }
    
    public boolean getDoubleBufferedRendering() {
        return this.doubleBufferedRendering;
    }
    
    public void addGVTTreeRendererListener(final GVTTreeRendererListener l) {
        this.gvtTreeRendererListeners.add(l);
    }
    
    public void removeGVTTreeRendererListener(final GVTTreeRendererListener l) {
        this.gvtTreeRendererListeners.remove(l);
    }
    
    public void flush() {
        this.renderer.flush();
    }
    
    public void flush(final Rectangle r) {
        this.renderer.flush(r);
    }
    
    protected ImageRenderer createImageRenderer() {
        return this.rendererFactory.createStaticImageRenderer();
    }
    
    protected void renderGVTTree() {
        final Rectangle visRect = this.getRenderRect();
        if (this.gvtRoot == null || visRect.width <= 0 || visRect.height <= 0) {
            return;
        }
        if (this.renderer == null || this.renderer.getTree() != this.gvtRoot) {
            (this.renderer = this.createImageRenderer()).setTree(this.gvtRoot);
        }
        AffineTransform inv;
        try {
            inv = this.renderingTransform.createInverse();
        }
        catch (final NoninvertibleTransformException e) {
            throw new IllegalStateException("NoninvertibleTransformEx:" + e.getMessage());
        }
        final Shape s = inv.createTransformedShape(visRect);
        (this.gvtTreeRenderer = new GVTTreeRenderer(this.renderer, this.renderingTransform, this.doubleBufferedRendering, s, visRect.width, visRect.height)).setPriority(1);
        for (final Object gvtTreeRendererListener : this.gvtTreeRendererListeners) {
            this.gvtTreeRenderer.addGVTTreeRendererListener((GVTTreeRendererListener)gvtTreeRendererListener);
        }
        if (this.eventDispatcher != null) {
            this.eventDispatcher.setEventDispatchEnabled(false);
        }
        this.gvtTreeRenderer.start();
    }
    
    protected boolean computeRenderingTransform() {
        this.initialTransform = new AffineTransform();
        if (!this.initialTransform.equals(this.renderingTransform)) {
            this.setRenderingTransform(this.initialTransform, false);
            return true;
        }
        return false;
    }
    
    protected boolean updateRenderingTransform() {
        return false;
    }
    
    protected void handleException(final Exception e) {
    }
    
    protected void releaseRenderingReferences() {
        this.eventDispatcher = null;
        if (this.textSelectionManager != null) {
            this.overlays.remove(this.textSelectionManager.getSelectionOverlay());
            this.textSelectionManager = null;
        }
        this.renderer = null;
        this.image = null;
        this.gvtRoot = null;
    }
    
    protected void scheduleGVTRendering() {
        if (this.gvtTreeRenderer != null) {
            this.needRender = true;
            this.gvtTreeRenderer.halt();
        }
        else {
            this.renderGVTTree();
        }
    }
    
    private void haltProgressivePaintThread() {
        if (this.progressivePaintThread != null) {
            this.progressivePaintThread.halt();
            this.progressivePaintThread = null;
        }
    }
    
    protected class Listener implements GVTTreeRendererListener, KeyListener, MouseListener, MouseMotionListener, MouseWheelListener
    {
        boolean checkClick;
        boolean hadDrag;
        int startX;
        int startY;
        long startTime;
        long fakeClickTime;
        int MAX_DISP;
        long CLICK_TIME;
        
        protected Listener() {
            this.checkClick = false;
            this.hadDrag = false;
            this.MAX_DISP = 16;
            this.CLICK_TIME = 200L;
        }
        
        @Override
        public void gvtRenderingPrepare(final GVTTreeRendererEvent e) {
            JGVTComponent.this.suspendInteractions = true;
            if (!JGVTComponent.this.progressivePaint && !JGVTComponent.this.doubleBufferedRendering) {
                JGVTComponent.this.image = null;
            }
        }
        
        @Override
        public void gvtRenderingStarted(final GVTTreeRendererEvent e) {
            if (JGVTComponent.this.progressivePaint && !JGVTComponent.this.doubleBufferedRendering) {
                JGVTComponent.this.image = e.getImage();
                (JGVTComponent.this.progressivePaintThread = new HaltingThread() {
                    @Override
                    public void run() {
                        final Thread thisThread = this;
                        try {
                            while (!HaltingThread.hasBeenHalted()) {
                                EventQueue.invokeLater(new Runnable() {
                                    @Override
                                    public void run() {
                                        if (JGVTComponent.this.progressivePaintThread == thisThread) {
                                            final Rectangle vRect = JGVTComponent.this.getRenderRect();
                                            JGVTComponent.this.repaint(vRect.x, vRect.y, vRect.width, vRect.height);
                                        }
                                    }
                                });
                                Thread.sleep(200L);
                            }
                        }
                        catch (final InterruptedException ie) {}
                        catch (final ThreadDeath td) {
                            throw td;
                        }
                        catch (final Throwable t) {
                            t.printStackTrace();
                        }
                    }
                }).setPriority(2);
                JGVTComponent.this.progressivePaintThread.start();
            }
            if (!JGVTComponent.this.doubleBufferedRendering) {
                JGVTComponent.this.paintingTransform = null;
                JGVTComponent.this.suspendInteractions = false;
            }
        }
        
        @Override
        public void gvtRenderingCompleted(final GVTTreeRendererEvent e) {
            JGVTComponent.this.haltProgressivePaintThread();
            if (JGVTComponent.this.doubleBufferedRendering) {
                JGVTComponent.this.paintingTransform = null;
                JGVTComponent.this.suspendInteractions = false;
            }
            JGVTComponent.this.gvtTreeRenderer = null;
            if (JGVTComponent.this.needRender) {
                JGVTComponent.this.renderGVTTree();
                JGVTComponent.this.needRender = false;
            }
            else {
                JGVTComponent.this.image = e.getImage();
                JGVTComponent.this.immediateRepaint();
            }
            if (JGVTComponent.this.eventDispatcher != null) {
                JGVTComponent.this.eventDispatcher.setEventDispatchEnabled(true);
            }
        }
        
        @Override
        public void gvtRenderingCancelled(final GVTTreeRendererEvent e) {
            this.renderingStopped();
        }
        
        @Override
        public void gvtRenderingFailed(final GVTTreeRendererEvent e) {
            this.renderingStopped();
        }
        
        private void renderingStopped() {
            JGVTComponent.this.haltProgressivePaintThread();
            if (JGVTComponent.this.doubleBufferedRendering) {
                JGVTComponent.this.suspendInteractions = false;
            }
            JGVTComponent.this.gvtTreeRenderer = null;
            if (JGVTComponent.this.needRender) {
                JGVTComponent.this.renderGVTTree();
                JGVTComponent.this.needRender = false;
            }
            else {
                JGVTComponent.this.immediateRepaint();
            }
            if (JGVTComponent.this.eventDispatcher != null) {
                JGVTComponent.this.eventDispatcher.setEventDispatchEnabled(true);
            }
        }
        
        @Override
        public void keyTyped(final KeyEvent e) {
            this.selectInteractor(e);
            if (JGVTComponent.this.interactor != null) {
                JGVTComponent.this.interactor.keyTyped(e);
                this.deselectInteractor();
            }
            else if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchKeyTyped(e);
            }
        }
        
        protected void dispatchKeyTyped(final KeyEvent e) {
            JGVTComponent.this.eventDispatcher.keyTyped(e);
        }
        
        @Override
        public void keyPressed(final KeyEvent e) {
            this.selectInteractor(e);
            if (JGVTComponent.this.interactor != null) {
                JGVTComponent.this.interactor.keyPressed(e);
                this.deselectInteractor();
            }
            else if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchKeyPressed(e);
            }
        }
        
        protected void dispatchKeyPressed(final KeyEvent e) {
            JGVTComponent.this.eventDispatcher.keyPressed(e);
        }
        
        @Override
        public void keyReleased(final KeyEvent e) {
            this.selectInteractor(e);
            if (JGVTComponent.this.interactor != null) {
                JGVTComponent.this.interactor.keyReleased(e);
                this.deselectInteractor();
            }
            else if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchKeyReleased(e);
            }
        }
        
        protected void dispatchKeyReleased(final KeyEvent e) {
            JGVTComponent.this.eventDispatcher.keyReleased(e);
        }
        
        @Override
        public void mouseClicked(final MouseEvent e) {
            if (this.fakeClickTime != e.getWhen()) {
                this.handleMouseClicked(e);
            }
        }
        
        public void handleMouseClicked(final MouseEvent e) {
            this.selectInteractor(e);
            if (JGVTComponent.this.interactor != null) {
                JGVTComponent.this.interactor.mouseClicked(e);
                this.deselectInteractor();
            }
            else if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchMouseClicked(e);
            }
        }
        
        protected void dispatchMouseClicked(final MouseEvent e) {
            JGVTComponent.this.eventDispatcher.mouseClicked(e);
        }
        
        @Override
        public void mousePressed(final MouseEvent e) {
            this.startX = e.getX();
            this.startY = e.getY();
            this.startTime = e.getWhen();
            this.checkClick = true;
            this.selectInteractor(e);
            if (JGVTComponent.this.interactor != null) {
                JGVTComponent.this.interactor.mousePressed(e);
                this.deselectInteractor();
            }
            else if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchMousePressed(e);
            }
        }
        
        protected void dispatchMousePressed(final MouseEvent e) {
            JGVTComponent.this.eventDispatcher.mousePressed(e);
        }
        
        @Override
        public void mouseReleased(final MouseEvent e) {
            if (this.checkClick && this.hadDrag) {
                final int dx = this.startX - e.getX();
                final int dy = this.startY - e.getY();
                final long cTime = e.getWhen();
                if (dx * dx + dy * dy < this.MAX_DISP && cTime - this.startTime < this.CLICK_TIME) {
                    final MouseEvent click = new MouseEvent(e.getComponent(), 500, e.getWhen(), e.getModifiersEx(), e.getX(), e.getY(), e.getClickCount(), e.isPopupTrigger());
                    this.fakeClickTime = click.getWhen();
                    this.handleMouseClicked(click);
                }
            }
            this.checkClick = false;
            this.hadDrag = false;
            this.selectInteractor(e);
            if (JGVTComponent.this.interactor != null) {
                JGVTComponent.this.interactor.mouseReleased(e);
                this.deselectInteractor();
            }
            else if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchMouseReleased(e);
            }
        }
        
        protected void dispatchMouseReleased(final MouseEvent e) {
            JGVTComponent.this.eventDispatcher.mouseReleased(e);
        }
        
        @Override
        public void mouseEntered(final MouseEvent e) {
            this.selectInteractor(e);
            if (JGVTComponent.this.interactor != null) {
                JGVTComponent.this.interactor.mouseEntered(e);
                this.deselectInteractor();
            }
            else if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchMouseEntered(e);
            }
        }
        
        protected void dispatchMouseEntered(final MouseEvent e) {
            JGVTComponent.this.eventDispatcher.mouseEntered(e);
        }
        
        @Override
        public void mouseExited(final MouseEvent e) {
            this.selectInteractor(e);
            if (JGVTComponent.this.interactor != null) {
                JGVTComponent.this.interactor.mouseExited(e);
                this.deselectInteractor();
            }
            else if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchMouseExited(e);
            }
        }
        
        protected void dispatchMouseExited(final MouseEvent e) {
            JGVTComponent.this.eventDispatcher.mouseExited(e);
        }
        
        @Override
        public void mouseDragged(final MouseEvent e) {
            this.hadDrag = true;
            final int dx = this.startX - e.getX();
            final int dy = this.startY - e.getY();
            if (dx * dx + dy * dy > this.MAX_DISP) {
                this.checkClick = false;
            }
            this.selectInteractor(e);
            if (JGVTComponent.this.interactor != null) {
                JGVTComponent.this.interactor.mouseDragged(e);
                this.deselectInteractor();
            }
            else if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchMouseDragged(e);
            }
        }
        
        protected void dispatchMouseDragged(final MouseEvent e) {
            JGVTComponent.this.eventDispatcher.mouseDragged(e);
        }
        
        @Override
        public void mouseMoved(final MouseEvent e) {
            this.selectInteractor(e);
            if (JGVTComponent.this.interactor != null) {
                if (Platform.isOSX && JGVTComponent.this.interactor instanceof AbstractZoomInteractor) {
                    this.mouseDragged(e);
                }
                else {
                    JGVTComponent.this.interactor.mouseMoved(e);
                }
                this.deselectInteractor();
            }
            else if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchMouseMoved(e);
            }
        }
        
        protected void dispatchMouseMoved(final MouseEvent e) {
            JGVTComponent.this.eventDispatcher.mouseMoved(e);
        }
        
        @Override
        public void mouseWheelMoved(final MouseWheelEvent e) {
            if (JGVTComponent.this.eventDispatcher != null) {
                this.dispatchMouseWheelMoved(e);
            }
        }
        
        protected void dispatchMouseWheelMoved(final MouseWheelEvent e) {
            JGVTComponent.this.eventDispatcher.mouseWheelMoved(e);
        }
        
        protected void selectInteractor(final InputEvent ie) {
            if (!JGVTComponent.this.disableInteractions && !JGVTComponent.this.suspendInteractions && JGVTComponent.this.interactor == null && JGVTComponent.this.gvtRoot != null) {
                for (final Object interactor1 : JGVTComponent.this.interactors) {
                    final Interactor i = (Interactor)interactor1;
                    if (i.startInteraction(ie)) {
                        JGVTComponent.this.interactor = i;
                        break;
                    }
                }
            }
        }
        
        protected void deselectInteractor() {
            if (JGVTComponent.this.interactor.endInteraction()) {
                JGVTComponent.this.interactor = null;
            }
        }
    }
    
    protected class UnixTextSelectionListener extends SelectionAdapter
    {
        @Override
        public void selectionDone(final SelectionEvent evt) {
            if (!JGVTComponent.this.useUnixTextSelection) {
                return;
            }
            final Object o = evt.getSelection();
            if (!(o instanceof CharacterIterator)) {
                return;
            }
            final CharacterIterator iter = (CharacterIterator)o;
            final SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                try {
                    securityManager.checkPermission(new AWTPermission("accessClipboard"));
                }
                catch (final SecurityException e) {
                    return;
                }
            }
            final int sz = iter.getEndIndex() - iter.getBeginIndex();
            if (sz == 0) {
                return;
            }
            final char[] cbuff = new char[sz];
            cbuff[0] = iter.first();
            for (int i = 1; i < cbuff.length; ++i) {
                cbuff[i] = iter.next();
            }
            final String strSel = new String(cbuff);
            new Thread() {
                @Override
                public void run() {
                    final Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
                    final StringSelection sel = new StringSelection(strSel);
                    cb.setContents(sel, sel);
                }
            }.start();
        }
    }
}
