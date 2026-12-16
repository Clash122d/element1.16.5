// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing;

import org.apache.batik.bridge.UpdateManagerEvent;
import org.apache.batik.swing.gvt.GVTTreeRendererEvent;
import org.apache.batik.swing.svg.GVTTreeBuilderEvent;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentAdapter;
import javax.swing.BoundedRangeModel;
import javax.swing.event.ChangeEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import org.w3c.dom.events.Event;
import org.w3c.dom.events.EventListener;
import org.apache.batik.dom.events.NodeEventTarget;
import org.apache.batik.swing.svg.SVGDocumentLoaderEvent;
import org.apache.batik.swing.svg.SVGDocumentLoaderAdapter;
import org.apache.batik.gvt.GraphicsNode;
import org.w3c.dom.svg.SVGSVGElement;
import org.w3c.dom.svg.SVGDocument;
import org.apache.batik.bridge.BridgeContext;
import org.w3c.dom.Element;
import org.apache.batik.bridge.ViewBox;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import org.apache.batik.swing.svg.SVGDocumentLoaderListener;
import org.apache.batik.bridge.UpdateManagerListener;
import org.apache.batik.swing.svg.GVTTreeBuilderListener;
import org.apache.batik.swing.gvt.JGVTComponentListener;
import org.apache.batik.swing.gvt.GVTTreeRendererListener;
import java.awt.event.ComponentListener;
import javax.swing.event.ChangeListener;
import javax.swing.Box;
import java.awt.Dimension;
import java.awt.LayoutManager;
import java.awt.BorderLayout;
import java.awt.geom.Rectangle2D;
import java.awt.Component;
import javax.swing.JScrollBar;
import javax.swing.JPanel;

public class JSVGScrollPane extends JPanel
{
    protected JSVGCanvas canvas;
    protected JPanel horizontalPanel;
    protected JScrollBar vertical;
    protected JScrollBar horizontal;
    protected Component cornerBox;
    protected boolean scrollbarsAlwaysVisible;
    protected SBListener hsbListener;
    protected SBListener vsbListener;
    protected Rectangle2D viewBox;
    protected boolean ignoreScrollChange;
    
    public JSVGScrollPane(final JSVGCanvas canvas) {
        this.scrollbarsAlwaysVisible = false;
        this.viewBox = null;
        this.ignoreScrollChange = false;
        (this.canvas = canvas).setRecenterOnResize(false);
        this.vertical = new JScrollBar(1, 0, 0, 0, 0);
        this.horizontal = new JScrollBar(0, 0, 0, 0, 0);
        (this.horizontalPanel = new JPanel(new BorderLayout())).add(this.horizontal, "Center");
        this.cornerBox = Box.createRigidArea(new Dimension(this.vertical.getPreferredSize().width, this.horizontal.getPreferredSize().height));
        this.horizontalPanel.add(this.cornerBox, "East");
        this.hsbListener = this.createScrollBarListener(false);
        this.horizontal.getModel().addChangeListener(this.hsbListener);
        this.vsbListener = this.createScrollBarListener(true);
        this.vertical.getModel().addChangeListener(this.vsbListener);
        this.updateScrollbarState(false, false);
        this.setLayout(new BorderLayout());
        this.add(canvas, "Center");
        this.add(this.vertical, "East");
        this.add(this.horizontalPanel, "South");
        canvas.addSVGDocumentLoaderListener(this.createLoadListener());
        final ScrollListener xlistener = this.createScrollListener();
        this.addComponentListener(xlistener);
        canvas.addGVTTreeRendererListener(xlistener);
        canvas.addJGVTComponentListener(xlistener);
        canvas.addGVTTreeBuilderListener(xlistener);
        canvas.addUpdateManagerListener(xlistener);
    }
    
    public boolean getScrollbarsAlwaysVisible() {
        return this.scrollbarsAlwaysVisible;
    }
    
    public void setScrollbarsAlwaysVisible(final boolean vis) {
        this.scrollbarsAlwaysVisible = vis;
        this.resizeScrollBars();
    }
    
    protected SBListener createScrollBarListener(final boolean isVertical) {
        return new SBListener(isVertical);
    }
    
    protected ScrollListener createScrollListener() {
        return new ScrollListener();
    }
    
    protected SVGDocumentLoaderListener createLoadListener() {
        return new SVGScrollDocumentLoaderListener();
    }
    
    public JSVGCanvas getCanvas() {
        return this.canvas;
    }
    
    public void reset() {
        this.viewBox = null;
        this.updateScrollbarState(false, false);
        this.revalidate();
    }
    
    protected void setScrollPosition() {
        this.checkAndSetViewBoxRect();
        if (this.viewBox == null) {
            return;
        }
        AffineTransform crt = this.canvas.getRenderingTransform();
        AffineTransform vbt = this.canvas.getViewBoxTransform();
        if (crt == null) {
            crt = new AffineTransform();
        }
        if (vbt == null) {
            vbt = new AffineTransform();
        }
        final Rectangle r2d = vbt.createTransformedShape(this.viewBox).getBounds();
        int tx = 0;
        int ty = 0;
        if (r2d.x < 0) {
            tx -= r2d.x;
        }
        if (r2d.y < 0) {
            ty -= r2d.y;
        }
        final int deltaX = this.horizontal.getValue() - tx;
        final int deltaY = this.vertical.getValue() - ty;
        crt.preConcatenate(AffineTransform.getTranslateInstance(-deltaX, -deltaY));
        this.canvas.setRenderingTransform(crt);
    }
    
    protected void resizeScrollBars() {
        this.ignoreScrollChange = true;
        this.checkAndSetViewBoxRect();
        if (this.viewBox == null) {
            return;
        }
        AffineTransform vbt = this.canvas.getViewBoxTransform();
        if (vbt == null) {
            vbt = new AffineTransform();
        }
        final Rectangle r2d = vbt.createTransformedShape(this.viewBox).getBounds();
        int maxW = r2d.width;
        int maxH = r2d.height;
        int tx = 0;
        int ty = 0;
        if (r2d.x > 0) {
            maxW += r2d.x;
        }
        else {
            tx -= r2d.x;
        }
        if (r2d.y > 0) {
            maxH += r2d.y;
        }
        else {
            ty -= r2d.y;
        }
        final Dimension vpSize = this.updateScrollbarVisibility(tx, ty, maxW, maxH);
        this.vertical.setValues(ty, vpSize.height, 0, maxH);
        this.horizontal.setValues(tx, vpSize.width, 0, maxW);
        this.vertical.setBlockIncrement((int)(0.9f * vpSize.height));
        this.horizontal.setBlockIncrement((int)(0.9f * vpSize.width));
        this.vertical.setUnitIncrement((int)(0.2f * vpSize.height));
        this.horizontal.setUnitIncrement((int)(0.2f * vpSize.width));
        this.doLayout();
        this.horizontalPanel.doLayout();
        this.horizontal.doLayout();
        this.vertical.doLayout();
        this.ignoreScrollChange = false;
    }
    
    protected Dimension updateScrollbarVisibility(final int tx, final int ty, final int maxW, final int maxH) {
        final Dimension vpSize = this.canvas.getSize();
        int maxVPW = vpSize.width;
        int minVPW = vpSize.width;
        int maxVPH = vpSize.height;
        int minVPH = vpSize.height;
        if (this.vertical.isVisible()) {
            maxVPW += this.vertical.getPreferredSize().width;
        }
        else {
            minVPW -= this.vertical.getPreferredSize().width;
        }
        if (this.horizontalPanel.isVisible()) {
            maxVPH += this.horizontal.getPreferredSize().height;
        }
        else {
            minVPH -= this.horizontal.getPreferredSize().height;
        }
        final Dimension ret = new Dimension();
        boolean hNeeded;
        boolean vNeeded;
        if (this.scrollbarsAlwaysVisible) {
            hNeeded = (maxW > minVPW);
            vNeeded = (maxH > minVPH);
            ret.width = minVPW;
            ret.height = minVPH;
        }
        else {
            hNeeded = (maxW > maxVPW || tx != 0);
            vNeeded = (maxH > maxVPH || ty != 0);
            if (vNeeded && !hNeeded) {
                hNeeded = (maxW > minVPW);
            }
            else if (hNeeded && !vNeeded) {
                vNeeded = (maxH > minVPH);
            }
            ret.width = (hNeeded ? minVPW : maxVPW);
            ret.height = (vNeeded ? minVPH : maxVPH);
        }
        this.updateScrollbarState(hNeeded, vNeeded);
        return ret;
    }
    
    protected void updateScrollbarState(final boolean hNeeded, final boolean vNeeded) {
        this.horizontal.setEnabled(hNeeded);
        this.vertical.setEnabled(vNeeded);
        if (this.scrollbarsAlwaysVisible) {
            this.horizontalPanel.setVisible(true);
            this.vertical.setVisible(true);
            this.cornerBox.setVisible(true);
        }
        else {
            this.horizontalPanel.setVisible(hNeeded);
            this.vertical.setVisible(vNeeded);
            this.cornerBox.setVisible(hNeeded && vNeeded);
        }
    }
    
    protected void checkAndSetViewBoxRect() {
        if (this.viewBox != null) {
            return;
        }
        final Rectangle2D newview = this.getViewBoxRect();
        if (newview == null) {
            return;
        }
        this.viewBox = newview;
    }
    
    protected Rectangle2D getViewBoxRect() {
        final SVGDocument doc = this.canvas.getSVGDocument();
        if (doc == null) {
            return null;
        }
        final SVGSVGElement el = doc.getRootElement();
        if (el == null) {
            return null;
        }
        final String viewBoxStr = el.getAttributeNS(null, "viewBox");
        if (viewBoxStr.length() != 0) {
            final float[] rect = ViewBox.parseViewBoxAttribute(el, viewBoxStr, null);
            return new Rectangle2D.Float(rect[0], rect[1], rect[2], rect[3]);
        }
        final GraphicsNode gn = this.canvas.getGraphicsNode();
        if (gn == null) {
            return null;
        }
        final Rectangle2D bounds = gn.getBounds();
        if (bounds == null) {
            return null;
        }
        return (Rectangle2D)bounds.clone();
    }
    
    public void scaleChange(final float scale) {
    }
    
    class SVGScrollDocumentLoaderListener extends SVGDocumentLoaderAdapter
    {
        @Override
        public void documentLoadingCompleted(final SVGDocumentLoaderEvent e) {
            final NodeEventTarget root = (NodeEventTarget)e.getSVGDocument().getRootElement();
            root.addEventListenerNS("http://www.w3.org/2001/xml-events", "SVGZoom", new EventListener() {
                @Override
                public void handleEvent(final Event evt) {
                    if (!(evt.getTarget() instanceof SVGSVGElement)) {
                        return;
                    }
                    final SVGSVGElement svg = (SVGSVGElement)evt.getTarget();
                    JSVGScrollPane.this.scaleChange(svg.getCurrentScale());
                }
            }, false, null);
        }
    }
    
    protected class WheelListener implements MouseWheelListener
    {
        @Override
        public void mouseWheelMoved(final MouseWheelEvent e) {
            final JScrollBar sb = JSVGScrollPane.this.vertical.isVisible() ? JSVGScrollPane.this.vertical : JSVGScrollPane.this.horizontal;
            if (e.getScrollType() == 0) {
                final int amt = e.getUnitsToScroll() * sb.getUnitIncrement();
                sb.setValue(sb.getValue() + amt);
            }
            else if (e.getScrollType() == 1) {
                final int amt = e.getWheelRotation() * sb.getBlockIncrement();
                sb.setValue(sb.getValue() + amt);
            }
        }
    }
    
    protected class SBListener implements ChangeListener
    {
        protected boolean inDrag;
        protected int startValue;
        protected boolean isVertical;
        
        public SBListener(final boolean vertical) {
            this.inDrag = false;
            this.isVertical = vertical;
        }
        
        @Override
        public synchronized void stateChanged(final ChangeEvent e) {
            if (JSVGScrollPane.this.ignoreScrollChange) {
                return;
            }
            final Object src = e.getSource();
            if (!(src instanceof BoundedRangeModel)) {
                return;
            }
            final int val = this.isVertical ? JSVGScrollPane.this.vertical.getValue() : JSVGScrollPane.this.horizontal.getValue();
            final BoundedRangeModel brm = (BoundedRangeModel)src;
            if (brm.getValueIsAdjusting()) {
                if (!this.inDrag) {
                    this.inDrag = true;
                    this.startValue = val;
                }
                else {
                    AffineTransform at;
                    if (this.isVertical) {
                        at = AffineTransform.getTranslateInstance(0.0, this.startValue - val);
                    }
                    else {
                        at = AffineTransform.getTranslateInstance(this.startValue - val, 0.0);
                    }
                    JSVGScrollPane.this.canvas.setPaintingTransform(at);
                }
            }
            else {
                if (this.inDrag) {
                    this.inDrag = false;
                    if (val == this.startValue) {
                        JSVGScrollPane.this.canvas.setPaintingTransform(new AffineTransform());
                        return;
                    }
                }
                JSVGScrollPane.this.setScrollPosition();
            }
        }
    }
    
    protected class ScrollListener extends ComponentAdapter implements JGVTComponentListener, GVTTreeBuilderListener, GVTTreeRendererListener, UpdateManagerListener
    {
        protected boolean isReady;
        
        protected ScrollListener() {
            this.isReady = false;
        }
        
        @Override
        public void componentTransformChanged(final ComponentEvent evt) {
            if (this.isReady) {
                JSVGScrollPane.this.resizeScrollBars();
            }
        }
        
        @Override
        public void componentResized(final ComponentEvent evt) {
            if (this.isReady) {
                JSVGScrollPane.this.resizeScrollBars();
            }
        }
        
        @Override
        public void gvtBuildStarted(final GVTTreeBuilderEvent e) {
            this.isReady = false;
            JSVGScrollPane.this.updateScrollbarState(false, false);
        }
        
        @Override
        public void gvtBuildCompleted(final GVTTreeBuilderEvent e) {
            this.isReady = true;
            JSVGScrollPane.this.viewBox = null;
        }
        
        @Override
        public void gvtRenderingCompleted(final GVTTreeRendererEvent e) {
            if (JSVGScrollPane.this.viewBox == null) {
                JSVGScrollPane.this.resizeScrollBars();
                return;
            }
            final Rectangle2D newview = JSVGScrollPane.this.getViewBoxRect();
            if (newview == null) {
                return;
            }
            if (newview.getX() != JSVGScrollPane.this.viewBox.getX() || newview.getY() != JSVGScrollPane.this.viewBox.getY() || newview.getWidth() != JSVGScrollPane.this.viewBox.getWidth() || newview.getHeight() != JSVGScrollPane.this.viewBox.getHeight()) {
                JSVGScrollPane.this.viewBox = newview;
                JSVGScrollPane.this.resizeScrollBars();
            }
        }
        
        @Override
        public void updateCompleted(final UpdateManagerEvent e) {
            if (JSVGScrollPane.this.viewBox == null) {
                JSVGScrollPane.this.resizeScrollBars();
                return;
            }
            final Rectangle2D newview = JSVGScrollPane.this.getViewBoxRect();
            if (newview == null) {
                return;
            }
            if (newview.getX() != JSVGScrollPane.this.viewBox.getX() || newview.getY() != JSVGScrollPane.this.viewBox.getY() || newview.getWidth() != JSVGScrollPane.this.viewBox.getWidth() || newview.getHeight() != JSVGScrollPane.this.viewBox.getHeight()) {
                JSVGScrollPane.this.viewBox = newview;
                JSVGScrollPane.this.resizeScrollBars();
            }
        }
        
        @Override
        public void gvtBuildCancelled(final GVTTreeBuilderEvent e) {
        }
        
        @Override
        public void gvtBuildFailed(final GVTTreeBuilderEvent e) {
        }
        
        @Override
        public void gvtRenderingPrepare(final GVTTreeRendererEvent e) {
        }
        
        @Override
        public void gvtRenderingStarted(final GVTTreeRendererEvent e) {
        }
        
        @Override
        public void gvtRenderingCancelled(final GVTTreeRendererEvent e) {
        }
        
        @Override
        public void gvtRenderingFailed(final GVTTreeRendererEvent e) {
        }
        
        @Override
        public void managerStarted(final UpdateManagerEvent e) {
        }
        
        @Override
        public void managerSuspended(final UpdateManagerEvent e) {
        }
        
        @Override
        public void managerResumed(final UpdateManagerEvent e) {
        }
        
        @Override
        public void managerStopped(final UpdateManagerEvent e) {
        }
        
        @Override
        public void updateStarted(final UpdateManagerEvent e) {
        }
        
        @Override
        public void updateFailed(final UpdateManagerEvent e) {
        }
    }
}
