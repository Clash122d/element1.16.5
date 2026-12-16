// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing;

import org.apache.batik.css.engine.CSSEngine;
import org.w3c.dom.events.Event;
import java.awt.event.MouseMotionAdapter;
import org.apache.batik.util.gui.JErrorPane;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import java.util.WeakHashMap;
import org.w3c.dom.Node;
import java.awt.EventQueue;
import javax.swing.ToolTipManager;
import java.awt.Component;
import org.w3c.dom.Element;
import org.apache.batik.constants.XMLConstants;
import java.awt.geom.AffineTransform;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import org.apache.batik.swing.svg.SVGDocumentLoaderEvent;
import org.apache.batik.gvt.GraphicsNode;
import java.util.Iterator;
import org.apache.batik.dom.events.NodeEventTarget;
import org.apache.batik.swing.gvt.JGVTComponent;
import org.apache.batik.bridge.UserAgent;
import org.w3c.dom.svg.SVGDocument;
import java.beans.PropertyChangeListener;
import javax.swing.InputMap;
import javax.swing.KeyStroke;
import javax.swing.ActionMap;
import javax.swing.Action;
import java.util.List;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.awt.Dimension;
import org.apache.batik.swing.gvt.AbstractResetTransformInteractor;
import org.apache.batik.swing.gvt.AbstractRotateInteractor;
import org.apache.batik.swing.gvt.AbstractPanInteractor;
import org.apache.batik.swing.gvt.AbstractImageZoomInteractor;
import java.awt.event.InputEvent;
import org.apache.batik.swing.gvt.AbstractZoomInteractor;
import java.awt.event.MouseMotionListener;
import org.apache.batik.swing.svg.SVGUserAgent;
import org.apache.batik.swing.gvt.Interactor;
import org.w3c.dom.events.EventTarget;
import org.w3c.dom.events.EventListener;
import java.util.Map;
import java.beans.PropertyChangeSupport;
import org.apache.batik.swing.svg.JSVGComponent;

public class JSVGCanvas extends JSVGComponent
{
    public static final String SCROLL_RIGHT_ACTION = "ScrollRight";
    public static final String SCROLL_LEFT_ACTION = "ScrollLeft";
    public static final String SCROLL_UP_ACTION = "ScrollUp";
    public static final String SCROLL_DOWN_ACTION = "ScrollDown";
    public static final String FAST_SCROLL_RIGHT_ACTION = "FastScrollRight";
    public static final String FAST_SCROLL_LEFT_ACTION = "FastScrollLeft";
    public static final String FAST_SCROLL_UP_ACTION = "FastScrollUp";
    public static final String FAST_SCROLL_DOWN_ACTION = "FastScrollDown";
    public static final String ZOOM_IN_ACTION = "ZoomIn";
    public static final String ZOOM_OUT_ACTION = "ZoomOut";
    public static final String RESET_TRANSFORM_ACTION = "ResetTransform";
    private boolean isZoomInteractorEnabled;
    private boolean isImageZoomInteractorEnabled;
    private boolean isPanInteractorEnabled;
    private boolean isRotateInteractorEnabled;
    private boolean isResetTransformInteractorEnabled;
    protected PropertyChangeSupport pcs;
    protected String uri;
    protected LocationListener locationListener;
    protected Map toolTipMap;
    protected EventListener toolTipListener;
    protected EventTarget lastTarget;
    protected Map toolTipDocs;
    protected static final Object MAP_TOKEN;
    protected long lastToolTipEventTimeStamp;
    protected EventTarget lastToolTipEventTarget;
    protected Interactor zoomInteractor;
    protected Interactor imageZoomInteractor;
    protected Interactor panInteractor;
    protected Interactor rotateInteractor;
    protected Interactor resetTransformInteractor;
    
    public JSVGCanvas() {
        this(null, true, true);
        this.addMouseMotionListener(this.locationListener);
    }
    
    public JSVGCanvas(final SVGUserAgent ua, final boolean eventsEnabled, final boolean selectableText) {
        super(ua, eventsEnabled, selectableText);
        this.isZoomInteractorEnabled = true;
        this.isImageZoomInteractorEnabled = true;
        this.isPanInteractorEnabled = true;
        this.isRotateInteractorEnabled = true;
        this.isResetTransformInteractorEnabled = true;
        this.pcs = new PropertyChangeSupport(this);
        this.locationListener = new LocationListener();
        this.toolTipMap = null;
        this.toolTipListener = new ToolTipModifier();
        this.lastTarget = null;
        this.toolTipDocs = null;
        this.zoomInteractor = new AbstractZoomInteractor() {
            @Override
            public boolean startInteraction(final InputEvent ie) {
                final int mods = ie.getModifiersEx();
                return ie.getID() == 501 && (mods & 0x400) != 0x0 && (mods & 0x80) != 0x0;
            }
        };
        this.imageZoomInteractor = new AbstractImageZoomInteractor() {
            @Override
            public boolean startInteraction(final InputEvent ie) {
                final int mods = ie.getModifiersEx();
                return ie.getID() == 501 && (mods & 0x1000) != 0x0 && (mods & 0x40) != 0x0;
            }
        };
        this.panInteractor = new AbstractPanInteractor() {
            @Override
            public boolean startInteraction(final InputEvent ie) {
                final int mods = ie.getModifiersEx();
                return ie.getID() == 501 && (mods & 0x400) != 0x0 && (mods & 0x40) != 0x0;
            }
        };
        this.rotateInteractor = new AbstractRotateInteractor() {
            @Override
            public boolean startInteraction(final InputEvent ie) {
                final int mods = ie.getModifiersEx();
                return ie.getID() == 501 && (mods & 0x1000) != 0x0 && (mods & 0x80) != 0x0;
            }
        };
        this.resetTransformInteractor = new AbstractResetTransformInteractor() {
            @Override
            public boolean startInteraction(final InputEvent ie) {
                final int mods = ie.getModifiersEx();
                return ie.getID() == 500 && (mods & 0x1000) != 0x0 && (mods & 0x40) != 0x0 && (mods & 0x80) != 0x0;
            }
        };
        this.setPreferredSize(new Dimension(200, 200));
        this.setMinimumSize(new Dimension(100, 100));
        final List intl = this.getInteractors();
        intl.add(this.zoomInteractor);
        intl.add(this.imageZoomInteractor);
        intl.add(this.panInteractor);
        intl.add(this.rotateInteractor);
        intl.add(this.resetTransformInteractor);
        this.installActions();
        if (eventsEnabled) {
            this.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(final MouseEvent evt) {
                    JSVGCanvas.this.requestFocus();
                }
            });
            this.installKeyboardActions();
        }
        this.addMouseMotionListener(this.locationListener);
    }
    
    protected void installActions() {
        final ActionMap actionMap = this.getActionMap();
        actionMap.put("ScrollRight", new ScrollRightAction(10));
        actionMap.put("ScrollLeft", new ScrollLeftAction(10));
        actionMap.put("ScrollUp", new ScrollUpAction(10));
        actionMap.put("ScrollDown", new ScrollDownAction(10));
        actionMap.put("FastScrollRight", new ScrollRightAction(30));
        actionMap.put("FastScrollLeft", new ScrollLeftAction(30));
        actionMap.put("FastScrollUp", new ScrollUpAction(30));
        actionMap.put("FastScrollDown", new ScrollDownAction(30));
        actionMap.put("ZoomIn", new ZoomInAction());
        actionMap.put("ZoomOut", new ZoomOutAction());
        actionMap.put("ResetTransform", new ResetTransformAction());
    }
    
    @Override
    public void setDisableInteractions(final boolean b) {
        super.setDisableInteractions(b);
        final ActionMap actionMap = this.getActionMap();
        actionMap.get("ScrollRight").setEnabled(!b);
        actionMap.get("ScrollLeft").setEnabled(!b);
        actionMap.get("ScrollUp").setEnabled(!b);
        actionMap.get("ScrollDown").setEnabled(!b);
        actionMap.get("FastScrollRight").setEnabled(!b);
        actionMap.get("FastScrollLeft").setEnabled(!b);
        actionMap.get("FastScrollUp").setEnabled(!b);
        actionMap.get("FastScrollDown").setEnabled(!b);
        actionMap.get("ZoomIn").setEnabled(!b);
        actionMap.get("ZoomOut").setEnabled(!b);
        actionMap.get("ResetTransform").setEnabled(!b);
    }
    
    protected void installKeyboardActions() {
        final InputMap inputMap = this.getInputMap(0);
        KeyStroke key = KeyStroke.getKeyStroke(39, 0);
        inputMap.put(key, "ScrollRight");
        key = KeyStroke.getKeyStroke(37, 0);
        inputMap.put(key, "ScrollLeft");
        key = KeyStroke.getKeyStroke(38, 0);
        inputMap.put(key, "ScrollUp");
        key = KeyStroke.getKeyStroke(40, 0);
        inputMap.put(key, "ScrollDown");
        key = KeyStroke.getKeyStroke(39, 64);
        inputMap.put(key, "FastScrollRight");
        key = KeyStroke.getKeyStroke(37, 64);
        inputMap.put(key, "FastScrollLeft");
        key = KeyStroke.getKeyStroke(38, 64);
        inputMap.put(key, "FastScrollUp");
        key = KeyStroke.getKeyStroke(40, 64);
        inputMap.put(key, "FastScrollDown");
        key = KeyStroke.getKeyStroke(73, 128);
        inputMap.put(key, "ZoomIn");
        key = KeyStroke.getKeyStroke(79, 128);
        inputMap.put(key, "ZoomOut");
        key = KeyStroke.getKeyStroke(84, 128);
        inputMap.put(key, "ResetTransform");
    }
    
    @Override
    public void addPropertyChangeListener(final PropertyChangeListener pcl) {
        this.pcs.addPropertyChangeListener(pcl);
    }
    
    @Override
    public void removePropertyChangeListener(final PropertyChangeListener pcl) {
        this.pcs.removePropertyChangeListener(pcl);
    }
    
    @Override
    public void addPropertyChangeListener(final String propertyName, final PropertyChangeListener pcl) {
        this.pcs.addPropertyChangeListener(propertyName, pcl);
    }
    
    @Override
    public void removePropertyChangeListener(final String propertyName, final PropertyChangeListener pcl) {
        this.pcs.removePropertyChangeListener(propertyName, pcl);
    }
    
    public void setEnableZoomInteractor(final boolean b) {
        if (this.isZoomInteractorEnabled != b) {
            final boolean oldValue = this.isZoomInteractorEnabled;
            this.isZoomInteractorEnabled = b;
            if (this.isZoomInteractorEnabled) {
                this.getInteractors().add(this.zoomInteractor);
            }
            else {
                this.getInteractors().remove(this.zoomInteractor);
            }
            this.pcs.firePropertyChange("enableZoomInteractor", oldValue, b);
        }
    }
    
    public boolean getEnableZoomInteractor() {
        return this.isZoomInteractorEnabled;
    }
    
    public void setEnableImageZoomInteractor(final boolean b) {
        if (this.isImageZoomInteractorEnabled != b) {
            final boolean oldValue = this.isImageZoomInteractorEnabled;
            this.isImageZoomInteractorEnabled = b;
            if (this.isImageZoomInteractorEnabled) {
                this.getInteractors().add(this.imageZoomInteractor);
            }
            else {
                this.getInteractors().remove(this.imageZoomInteractor);
            }
            this.pcs.firePropertyChange("enableImageZoomInteractor", oldValue, b);
        }
    }
    
    public boolean getEnableImageZoomInteractor() {
        return this.isImageZoomInteractorEnabled;
    }
    
    public void setEnablePanInteractor(final boolean b) {
        if (this.isPanInteractorEnabled != b) {
            final boolean oldValue = this.isPanInteractorEnabled;
            this.isPanInteractorEnabled = b;
            if (this.isPanInteractorEnabled) {
                this.getInteractors().add(this.panInteractor);
            }
            else {
                this.getInteractors().remove(this.panInteractor);
            }
            this.pcs.firePropertyChange("enablePanInteractor", oldValue, b);
        }
    }
    
    public boolean getEnablePanInteractor() {
        return this.isPanInteractorEnabled;
    }
    
    public void setEnableRotateInteractor(final boolean b) {
        if (this.isRotateInteractorEnabled != b) {
            final boolean oldValue = this.isRotateInteractorEnabled;
            this.isRotateInteractorEnabled = b;
            if (this.isRotateInteractorEnabled) {
                this.getInteractors().add(this.rotateInteractor);
            }
            else {
                this.getInteractors().remove(this.rotateInteractor);
            }
            this.pcs.firePropertyChange("enableRotateInteractor", oldValue, b);
        }
    }
    
    public boolean getEnableRotateInteractor() {
        return this.isRotateInteractorEnabled;
    }
    
    public void setEnableResetTransformInteractor(final boolean b) {
        if (this.isResetTransformInteractorEnabled != b) {
            final boolean oldValue = this.isResetTransformInteractorEnabled;
            this.isResetTransformInteractorEnabled = b;
            if (this.isResetTransformInteractorEnabled) {
                this.getInteractors().add(this.resetTransformInteractor);
            }
            else {
                this.getInteractors().remove(this.resetTransformInteractor);
            }
            this.pcs.firePropertyChange("enableResetTransformInteractor", oldValue, b);
        }
    }
    
    public boolean getEnableResetTransformInteractor() {
        return this.isResetTransformInteractorEnabled;
    }
    
    public String getURI() {
        return this.uri;
    }
    
    public void setURI(final String newURI) {
        final String oldValue = this.uri;
        this.uri = newURI;
        if (this.uri != null) {
            this.loadSVGDocument(this.uri);
        }
        else {
            this.setSVGDocument(null);
        }
        this.pcs.firePropertyChange("URI", oldValue, this.uri);
    }
    
    @Override
    protected UserAgent createUserAgent() {
        return new CanvasUserAgent();
    }
    
    @Override
    protected Listener createListener() {
        return new CanvasSVGListener();
    }
    
    @Override
    protected void installSVGDocument(final SVGDocument doc) {
        if (this.toolTipDocs != null) {
            for (final Object o : this.toolTipDocs.keySet()) {
                final SVGDocument ttdoc = (SVGDocument)o;
                if (ttdoc == null) {
                    continue;
                }
                final NodeEventTarget root = (NodeEventTarget)ttdoc.getRootElement();
                if (root == null) {
                    continue;
                }
                root.removeEventListenerNS("http://www.w3.org/2001/xml-events", "mouseover", this.toolTipListener, false);
                root.removeEventListenerNS("http://www.w3.org/2001/xml-events", "mouseout", this.toolTipListener, false);
            }
            this.toolTipDocs = null;
        }
        this.lastTarget = null;
        if (this.toolTipMap != null) {
            this.toolTipMap.clear();
        }
        super.installSVGDocument(doc);
    }
    
    public void setLastToolTipEvent(final long t, final EventTarget et) {
        this.lastToolTipEventTimeStamp = t;
        this.lastToolTipEventTarget = et;
    }
    
    public boolean matchLastToolTipEvent(final long t, final EventTarget et) {
        return this.lastToolTipEventTimeStamp == t && this.lastToolTipEventTarget == et;
    }
    
    static {
        MAP_TOKEN = new Object();
    }
    
    protected class CanvasSVGListener extends SVGListener
    {
        @Override
        public void documentLoadingStarted(final SVGDocumentLoaderEvent e) {
            super.documentLoadingStarted(e);
            JSVGCanvas.this.setToolTipText(null);
        }
    }
    
    public class ResetTransformAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent evt) {
            JSVGCanvas.this.fragmentIdentifier = null;
            JSVGCanvas.this.resetRenderingTransform();
        }
    }
    
    public class AffineAction extends AbstractAction
    {
        AffineTransform at;
        
        public AffineAction(final AffineTransform at) {
            this.at = at;
        }
        
        @Override
        public void actionPerformed(final ActionEvent evt) {
            if (JSVGCanvas.this.gvtRoot == null) {
                return;
            }
            final AffineTransform rat = JSVGCanvas.this.getRenderingTransform();
            if (this.at != null) {
                final Dimension dim = JSVGCanvas.this.getSize();
                final int x = dim.width / 2;
                final int y = dim.height / 2;
                final AffineTransform t = AffineTransform.getTranslateInstance(x, y);
                t.concatenate(this.at);
                t.translate(-x, -y);
                t.concatenate(rat);
                JSVGCanvas.this.setRenderingTransform(t);
            }
        }
    }
    
    public class ZoomAction extends AffineAction
    {
        public ZoomAction(final double scale) {
            super(AffineTransform.getScaleInstance(scale, scale));
        }
        
        public ZoomAction(final double scaleX, final double scaleY) {
            super(AffineTransform.getScaleInstance(scaleX, scaleY));
        }
    }
    
    public class ZoomInAction extends ZoomAction
    {
        ZoomInAction() {
            super(2.0);
        }
    }
    
    public class ZoomOutAction extends ZoomAction
    {
        ZoomOutAction() {
            super(0.5);
        }
    }
    
    public class RotateAction extends AffineAction
    {
        public RotateAction(final double theta) {
            super(AffineTransform.getRotateInstance(theta));
        }
    }
    
    public class ScrollAction extends AffineAction
    {
        public ScrollAction(final double tx, final double ty) {
            super(AffineTransform.getTranslateInstance(tx, ty));
        }
    }
    
    public class ScrollRightAction extends ScrollAction
    {
        public ScrollRightAction(final int inc) {
            super(-inc, 0.0);
        }
    }
    
    public class ScrollLeftAction extends ScrollAction
    {
        public ScrollLeftAction(final int inc) {
            super(inc, 0.0);
        }
    }
    
    public class ScrollUpAction extends ScrollAction
    {
        public ScrollUpAction(final int inc) {
            super(0.0, inc);
        }
    }
    
    public class ScrollDownAction extends ScrollAction
    {
        public ScrollDownAction(final int inc) {
            super(0.0, -inc);
        }
    }
    
    protected class CanvasUserAgent extends BridgeUserAgent implements XMLConstants
    {
        final String TOOLTIP_TITLE_ONLY = "JSVGCanvas.CanvasUserAgent.ToolTip.titleOnly";
        final String TOOLTIP_DESC_ONLY = "JSVGCanvas.CanvasUserAgent.ToolTip.descOnly";
        final String TOOLTIP_TITLE_AND_TEXT = "JSVGCanvas.CanvasUserAgent.ToolTip.titleAndDesc";
        
        @Override
        public void handleElement(final Element elt, final Object data) {
            super.handleElement(elt, data);
            if (!JSVGCanvas.this.isInteractive()) {
                return;
            }
            if (!"http://www.w3.org/2000/svg".equals(elt.getNamespaceURI())) {
                return;
            }
            if (elt.getParentNode() == elt.getOwnerDocument().getDocumentElement()) {
                return;
            }
            Element parent;
            if (data instanceof Element) {
                parent = (Element)data;
            }
            else {
                parent = (Element)elt.getParentNode();
            }
            Element descPeer = null;
            Element titlePeer = null;
            if (elt.getLocalName().equals("title")) {
                if (data == Boolean.TRUE) {
                    titlePeer = elt;
                }
                descPeer = this.getPeerWithTag(parent, "http://www.w3.org/2000/svg", "desc");
            }
            else if (elt.getLocalName().equals("desc")) {
                if (data == Boolean.TRUE) {
                    descPeer = elt;
                }
                titlePeer = this.getPeerWithTag(parent, "http://www.w3.org/2000/svg", "title");
            }
            String titleTip = null;
            if (titlePeer != null) {
                titlePeer.normalize();
                if (titlePeer.getFirstChild() != null) {
                    titleTip = titlePeer.getFirstChild().getNodeValue();
                }
            }
            String descTip = null;
            if (descPeer != null) {
                descPeer.normalize();
                if (descPeer.getFirstChild() != null) {
                    descTip = descPeer.getFirstChild().getNodeValue();
                }
            }
            String toolTip;
            if (titleTip != null && titleTip.length() != 0) {
                if (descTip != null && descTip.length() != 0) {
                    toolTip = Messages.formatMessage("JSVGCanvas.CanvasUserAgent.ToolTip.titleAndDesc", new Object[] { this.toFormattedHTML(titleTip), this.toFormattedHTML(descTip) });
                }
                else {
                    toolTip = Messages.formatMessage("JSVGCanvas.CanvasUserAgent.ToolTip.titleOnly", new Object[] { this.toFormattedHTML(titleTip) });
                }
            }
            else if (descTip != null && descTip.length() != 0) {
                toolTip = Messages.formatMessage("JSVGCanvas.CanvasUserAgent.ToolTip.descOnly", new Object[] { this.toFormattedHTML(descTip) });
            }
            else {
                toolTip = null;
            }
            if (toolTip == null) {
                this.removeToolTip(parent);
                return;
            }
            if (JSVGCanvas.this.lastTarget != parent) {
                this.setToolTip(parent, toolTip);
            }
            else {
                Object o = null;
                if (JSVGCanvas.this.toolTipMap != null) {
                    o = JSVGCanvas.this.toolTipMap.get(parent);
                    JSVGCanvas.this.toolTipMap.put(parent, toolTip);
                }
                if (o != null) {
                    EventQueue.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            JSVGCanvas.this.setToolTipText(toolTip);
                            final MouseEvent e = new MouseEvent(JSVGCanvas.this, 503, System.currentTimeMillis(), 0, JSVGCanvas.this.locationListener.getLastX(), JSVGCanvas.this.locationListener.getLastY(), 0, false);
                            ToolTipManager.sharedInstance().mouseMoved(e);
                        }
                    });
                }
                else {
                    EventQueue.invokeLater(new ToolTipRunnable(toolTip));
                }
            }
        }
        
        public String toFormattedHTML(final String str) {
            final StringBuffer sb = new StringBuffer(str);
            this.replace(sb, '&', "&amp;");
            this.replace(sb, '<', "&lt;");
            this.replace(sb, '>', "&gt;");
            this.replace(sb, '\"', "&quot;");
            this.replace(sb, '\n', "<br>");
            return sb.toString();
        }
        
        protected void replace(final StringBuffer sb, final char c, final String r) {
            final String v = sb.toString();
            int i = v.length();
            while ((i = v.lastIndexOf(c, i - 1)) != -1) {
                sb.deleteCharAt(i);
                sb.insert(i, r);
            }
        }
        
        public Element getPeerWithTag(final Element parent, final String nameSpaceURI, final String localName) {
            final Element p = parent;
            if (p == null) {
                return null;
            }
            for (Node n = p.getFirstChild(); n != null; n = n.getNextSibling()) {
                if (nameSpaceURI.equals(n.getNamespaceURI())) {
                    if (localName.equals(n.getLocalName())) {
                        if (n.getNodeType() == 1) {
                            return (Element)n;
                        }
                    }
                }
            }
            return null;
        }
        
        public boolean hasPeerWithTag(final Element elt, final String nameSpaceURI, final String localName) {
            return this.getPeerWithTag(elt, nameSpaceURI, localName) != null;
        }
        
        public void setToolTip(final Element elt, final String toolTip) {
            if (JSVGCanvas.this.toolTipMap == null) {
                JSVGCanvas.this.toolTipMap = new WeakHashMap();
            }
            if (JSVGCanvas.this.toolTipDocs == null) {
                JSVGCanvas.this.toolTipDocs = new WeakHashMap();
            }
            final SVGDocument doc = (SVGDocument)elt.getOwnerDocument();
            if (JSVGCanvas.this.toolTipDocs.put(doc, JSVGCanvas.MAP_TOKEN) == null) {
                final NodeEventTarget root = (NodeEventTarget)doc.getRootElement();
                root.addEventListenerNS("http://www.w3.org/2001/xml-events", "mouseover", JSVGCanvas.this.toolTipListener, false, null);
                root.addEventListenerNS("http://www.w3.org/2001/xml-events", "mouseout", JSVGCanvas.this.toolTipListener, false, null);
            }
            JSVGCanvas.this.toolTipMap.put(elt, toolTip);
            if (elt == JSVGCanvas.this.lastTarget) {
                EventQueue.invokeLater(new ToolTipRunnable(toolTip));
            }
        }
        
        public void removeToolTip(final Element elt) {
            if (JSVGCanvas.this.toolTipMap != null) {
                JSVGCanvas.this.toolTipMap.remove(elt);
            }
            if (JSVGCanvas.this.lastTarget == elt) {
                EventQueue.invokeLater(new ToolTipRunnable(null));
            }
        }
        
        @Override
        public void displayError(final String message) {
            if (JSVGCanvas.this.svgUserAgent != null) {
                super.displayError(message);
            }
            else {
                final JOptionPane pane = new JOptionPane(message, 0);
                final JDialog dialog = pane.createDialog(JSVGCanvas.this, "ERROR");
                dialog.setModal(false);
                dialog.setVisible(true);
            }
        }
        
        @Override
        public void displayError(final Exception ex) {
            if (JSVGCanvas.this.svgUserAgent != null) {
                super.displayError(ex);
            }
            else {
                final JErrorPane pane = new JErrorPane(ex, 0);
                final JDialog dialog = pane.createDialog(JSVGCanvas.this, "ERROR");
                dialog.setModal(false);
                dialog.setVisible(true);
            }
        }
    }
    
    protected static class LocationListener extends MouseMotionAdapter
    {
        protected int lastX;
        protected int lastY;
        
        public LocationListener() {
            this.lastX = 0;
            this.lastY = 0;
        }
        
        @Override
        public void mouseMoved(final MouseEvent evt) {
            this.lastX = evt.getX();
            this.lastY = evt.getY();
        }
        
        public int getLastX() {
            return this.lastX;
        }
        
        public int getLastY() {
            return this.lastY;
        }
    }
    
    protected class ToolTipModifier implements EventListener
    {
        protected CanvasUserAgent canvasUserAgent;
        
        public ToolTipModifier() {
        }
        
        @Override
        public void handleEvent(final Event evt) {
            if (JSVGCanvas.this.matchLastToolTipEvent(evt.getTimeStamp(), evt.getTarget())) {
                return;
            }
            JSVGCanvas.this.setLastToolTipEvent(evt.getTimeStamp(), evt.getTarget());
            final EventTarget prevLastTarget = JSVGCanvas.this.lastTarget;
            if ("mouseover".equals(evt.getType())) {
                JSVGCanvas.this.lastTarget = evt.getTarget();
            }
            else if ("mouseout".equals(evt.getType())) {
                final org.w3c.dom.events.MouseEvent mouseEvt = (org.w3c.dom.events.MouseEvent)evt;
                JSVGCanvas.this.lastTarget = mouseEvt.getRelatedTarget();
            }
            if (JSVGCanvas.this.toolTipMap != null) {
                Element e = (Element)JSVGCanvas.this.lastTarget;
                Object o = null;
                while (e != null) {
                    o = JSVGCanvas.this.toolTipMap.get(e);
                    if (o != null) {
                        break;
                    }
                    e = CSSEngine.getParentCSSStylableElement(e);
                }
                final String theToolTip = (String)o;
                if (prevLastTarget != JSVGCanvas.this.lastTarget) {
                    EventQueue.invokeLater(new ToolTipRunnable(theToolTip));
                }
            }
        }
    }
    
    protected class ToolTipRunnable implements Runnable
    {
        String theToolTip;
        
        public ToolTipRunnable(final String toolTip) {
            this.theToolTip = toolTip;
        }
        
        @Override
        public void run() {
            JSVGCanvas.this.setToolTipText(this.theToolTip);
            if (this.theToolTip != null) {
                MouseEvent e = new MouseEvent(JSVGCanvas.this, 504, System.currentTimeMillis(), 0, JSVGCanvas.this.locationListener.getLastX(), JSVGCanvas.this.locationListener.getLastY(), 0, false);
                ToolTipManager.sharedInstance().mouseEntered(e);
                e = new MouseEvent(JSVGCanvas.this, 503, System.currentTimeMillis(), 0, JSVGCanvas.this.locationListener.getLastX(), JSVGCanvas.this.locationListener.getLastY(), 0, false);
                ToolTipManager.sharedInstance().mouseMoved(e);
            }
            else {
                final MouseEvent e = new MouseEvent(JSVGCanvas.this, 503, System.currentTimeMillis(), 0, JSVGCanvas.this.locationListener.getLastX(), JSVGCanvas.this.locationListener.getLastY(), 0, false);
                ToolTipManager.sharedInstance().mouseMoved(e);
            }
        }
    }
}
