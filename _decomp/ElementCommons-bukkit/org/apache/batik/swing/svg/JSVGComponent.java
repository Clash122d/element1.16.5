// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

import org.apache.batik.bridge.DefaultFontFamilyResolver;
import java.net.URL;
import org.w3c.dom.Node;
import org.apache.batik.bridge.RelaxedExternalResourceSecurity;
import org.apache.batik.bridge.DefaultScriptSecurity;
import org.apache.batik.util.XMLResourceDescriptor;
import org.apache.batik.dom.util.XLinkSupport;
import java.util.HashMap;
import java.util.Map;
import org.apache.batik.bridge.FontFamilyResolver;
import org.apache.batik.bridge.ExternalResourceSecurity;
import org.apache.batik.bridge.ScriptSecurity;
import org.apache.batik.bridge.BridgeExtension;
import java.awt.Point;
import org.apache.batik.bridge.Mark;
import java.awt.Cursor;
import org.w3c.dom.svg.SVGAElement;
import org.apache.batik.gvt.event.EventDispatcher;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseEvent;
import java.awt.event.KeyEvent;
import org.apache.batik.bridge.UpdateManagerEvent;
import org.apache.batik.swing.gvt.GVTTreeRendererEvent;
import java.awt.EventQueue;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentAdapter;
import org.apache.batik.util.SVGFeatureStrings;
import java.util.HashSet;
import org.apache.batik.gvt.event.AWTEventDispatcher;
import java.awt.image.BufferedImage;
import org.apache.batik.script.Interpreter;
import javax.swing.Icon;
import java.awt.Component;
import javax.swing.JOptionPane;
import org.apache.batik.bridge.UpdateManagerListener;
import org.apache.batik.util.RunnableQueue;
import java.awt.Shape;
import org.apache.batik.bridge.BridgeException;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import org.apache.batik.bridge.ViewBox;
import org.apache.batik.gvt.CompositeGraphicsNode;
import org.apache.batik.gvt.renderer.ImageRenderer;
import org.apache.batik.bridge.svg12.SVG12BridgeContext;
import org.apache.batik.gvt.CanvasGraphicsNode;
import org.w3c.dom.svg.SVGSVGElement;
import java.awt.event.ComponentListener;
import org.apache.batik.swing.gvt.JGVTComponentListener;
import org.apache.batik.gvt.GraphicsNode;
import org.apache.batik.ext.awt.image.spi.ImageTagRegistry;
import java.awt.geom.Dimension2D;
import java.awt.Rectangle;
import org.apache.batik.anim.dom.SVGOMDocument;
import org.w3c.dom.DOMImplementation;
import org.apache.batik.dom.util.DOMUtilities;
import org.apache.batik.anim.dom.SVGDOMImplementation;
import java.util.Iterator;
import org.apache.batik.util.ParsedURL;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import java.util.LinkedList;
import java.util.Set;
import java.awt.geom.AffineTransform;
import java.awt.Dimension;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.bridge.UserAgent;
import java.util.List;
import org.w3c.dom.svg.SVGDocument;
import org.apache.batik.bridge.UpdateManager;
import org.apache.batik.bridge.DocumentLoader;
import org.apache.batik.swing.gvt.JGVTComponent;

public class JSVGComponent extends JGVTComponent
{
    public static final int AUTODETECT = 0;
    public static final int ALWAYS_DYNAMIC = 1;
    public static final int ALWAYS_STATIC = 2;
    public static final int ALWAYS_INTERACTIVE = 3;
    public static final String SCRIPT_ALERT = "script.alert";
    public static final String SCRIPT_PROMPT = "script.prompt";
    public static final String SCRIPT_CONFIRM = "script.confirm";
    public static final String BROKEN_LINK_TITLE = "broken.link.title";
    protected SVGDocumentLoader documentLoader;
    protected SVGDocumentLoader nextDocumentLoader;
    protected DocumentLoader loader;
    protected GVTTreeBuilder gvtTreeBuilder;
    protected GVTTreeBuilder nextGVTTreeBuilder;
    protected SVGLoadEventDispatcher svgLoadEventDispatcher;
    protected UpdateManager updateManager;
    protected UpdateManager nextUpdateManager;
    protected SVGDocument svgDocument;
    protected List svgDocumentLoaderListeners;
    protected List gvtTreeBuilderListeners;
    protected List svgLoadEventDispatcherListeners;
    protected List linkActivationListeners;
    protected List updateManagerListeners;
    protected UserAgent userAgent;
    protected SVGUserAgent svgUserAgent;
    protected BridgeContext bridgeContext;
    protected String fragmentIdentifier;
    protected boolean isDynamicDocument;
    protected boolean isInteractiveDocument;
    protected boolean selfCallingDisableInteractions;
    protected boolean userSetDisableInteractions;
    protected int documentState;
    protected Dimension prevComponentSize;
    protected Runnable afterStopRunnable;
    protected SVGUpdateOverlay updateOverlay;
    protected boolean recenterOnResize;
    protected AffineTransform viewingTransform;
    protected int animationLimitingMode;
    protected float animationLimitingAmount;
    protected JSVGComponentListener jsvgComponentListener;
    protected static final Set FEATURES;
    
    public JSVGComponent() {
        this(null, false, false);
    }
    
    public JSVGComponent(final SVGUserAgent ua, final boolean eventsEnabled, final boolean selectableText) {
        super(eventsEnabled, selectableText);
        this.svgDocumentLoaderListeners = new LinkedList();
        this.gvtTreeBuilderListeners = new LinkedList();
        this.svgLoadEventDispatcherListeners = new LinkedList();
        this.linkActivationListeners = new LinkedList();
        this.updateManagerListeners = new LinkedList();
        this.selfCallingDisableInteractions = false;
        this.userSetDisableInteractions = false;
        this.afterStopRunnable = null;
        this.recenterOnResize = true;
        this.viewingTransform = null;
        this.jsvgComponentListener = new JSVGComponentListener();
        this.svgUserAgent = ua;
        this.userAgent = new BridgeUserAgentWrapper(this.createUserAgent());
        this.addSVGDocumentLoaderListener((SVGDocumentLoaderListener)this.listener);
        this.addGVTTreeBuilderListener((GVTTreeBuilderListener)this.listener);
        this.addSVGLoadEventDispatcherListener((SVGLoadEventDispatcherListener)this.listener);
        if (this.updateOverlay != null) {
            this.getOverlays().add(this.updateOverlay);
        }
    }
    
    public void dispose() {
        this.setSVGDocument(null);
    }
    
    @Override
    public void setDisableInteractions(final boolean b) {
        super.setDisableInteractions(b);
        if (!this.selfCallingDisableInteractions) {
            this.userSetDisableInteractions = true;
        }
    }
    
    public void clearUserSetDisableInteractions() {
        this.userSetDisableInteractions = false;
        this.updateZoomAndPanEnable(this.svgDocument);
    }
    
    public void updateZoomAndPanEnable(final Document doc) {
        if (this.userSetDisableInteractions) {
            return;
        }
        if (doc == null) {
            return;
        }
        try {
            final Element root = doc.getDocumentElement();
            final String znp = root.getAttributeNS(null, "zoomAndPan");
            final boolean enable = "magnify".equals(znp);
            this.selfCallingDisableInteractions = true;
            this.setDisableInteractions(!enable);
        }
        finally {
            this.selfCallingDisableInteractions = false;
        }
    }
    
    public boolean getRecenterOnResize() {
        return this.recenterOnResize;
    }
    
    public void setRecenterOnResize(final boolean recenterOnResize) {
        this.recenterOnResize = recenterOnResize;
    }
    
    public boolean isDynamic() {
        return this.isDynamicDocument;
    }
    
    public boolean isInteractive() {
        return this.isInteractiveDocument;
    }
    
    public void setDocumentState(final int state) {
        this.documentState = state;
    }
    
    public UpdateManager getUpdateManager() {
        if (this.svgLoadEventDispatcher != null) {
            return this.svgLoadEventDispatcher.getUpdateManager();
        }
        if (this.nextUpdateManager != null) {
            return this.nextUpdateManager;
        }
        return this.updateManager;
    }
    
    public void resumeProcessing() {
        if (this.updateManager != null) {
            this.updateManager.resume();
        }
    }
    
    public void suspendProcessing() {
        if (this.updateManager != null) {
            this.updateManager.suspend();
        }
    }
    
    @Override
    public void stopProcessing() {
        this.nextDocumentLoader = null;
        this.nextGVTTreeBuilder = null;
        if (this.documentLoader != null) {
            this.documentLoader.halt();
        }
        if (this.gvtTreeBuilder != null) {
            this.gvtTreeBuilder.halt();
        }
        if (this.svgLoadEventDispatcher != null) {
            this.svgLoadEventDispatcher.halt();
        }
        if (this.nextUpdateManager != null) {
            this.nextUpdateManager.interrupt();
            this.nextUpdateManager = null;
        }
        if (this.updateManager != null) {
            this.updateManager.interrupt();
        }
        super.stopProcessing();
    }
    
    public void loadSVGDocument(final String url) {
        String oldURI = null;
        if (this.svgDocument != null) {
            oldURI = this.svgDocument.getURL();
        }
        final ParsedURL newURI = new ParsedURL(oldURI, url);
        this.stopThenRun(new Runnable() {
            @Override
            public void run() {
                final String url = newURI.toString();
                JSVGComponent.this.fragmentIdentifier = newURI.getRef();
                JSVGComponent.this.loader = new DocumentLoader(JSVGComponent.this.userAgent);
                (JSVGComponent.this.nextDocumentLoader = new SVGDocumentLoader(url, JSVGComponent.this.loader)).setPriority(1);
                for (final Object svgDocumentLoaderListener : JSVGComponent.this.svgDocumentLoaderListeners) {
                    JSVGComponent.this.nextDocumentLoader.addSVGDocumentLoaderListener((SVGDocumentLoaderListener)svgDocumentLoaderListener);
                }
                JSVGComponent.this.startDocumentLoader();
            }
        });
    }
    
    private void startDocumentLoader() {
        this.documentLoader = this.nextDocumentLoader;
        this.nextDocumentLoader = null;
        this.documentLoader.start();
    }
    
    public void setDocument(Document doc) {
        if (doc != null && !(doc.getImplementation() instanceof SVGDOMImplementation)) {
            final DOMImplementation impl = SVGDOMImplementation.getDOMImplementation();
            final Document d = doc = DOMUtilities.deepCloneDocument(doc, impl);
        }
        this.setSVGDocument((SVGDocument)doc);
    }
    
    public void setSVGDocument(SVGDocument doc) {
        if (doc != null && !(doc.getImplementation() instanceof SVGDOMImplementation)) {
            final DOMImplementation impl = SVGDOMImplementation.getDOMImplementation();
            final Document d = DOMUtilities.deepCloneDocument(doc, impl);
            doc = (SVGDocument)d;
        }
        final SVGDocument svgdoc = doc;
        this.stopThenRun(new Runnable() {
            @Override
            public void run() {
                JSVGComponent.this.installSVGDocument(svgdoc);
            }
        });
    }
    
    protected void stopThenRun(final Runnable r) {
        if (this.afterStopRunnable != null) {
            this.afterStopRunnable = r;
            return;
        }
        this.afterStopRunnable = r;
        this.stopProcessing();
        if (this.documentLoader == null && this.gvtTreeBuilder == null && this.gvtTreeRenderer == null && this.svgLoadEventDispatcher == null && this.nextUpdateManager == null && this.updateManager == null) {
            final Runnable asr = this.afterStopRunnable;
            this.afterStopRunnable = null;
            asr.run();
        }
    }
    
    protected void installSVGDocument(final SVGDocument doc) {
        this.svgDocument = doc;
        if (this.bridgeContext != null) {
            this.bridgeContext.dispose();
            this.bridgeContext = null;
        }
        this.releaseRenderingReferences();
        if (doc == null) {
            this.isDynamicDocument = false;
            this.isInteractiveDocument = false;
            this.disableInteractions = true;
            this.setRenderingTransform(this.initialTransform = new AffineTransform(), false);
            final Rectangle vRect = this.getRenderRect();
            this.repaint(vRect.x, vRect.y, vRect.width, vRect.height);
            return;
        }
        this.bridgeContext = this.createBridgeContext((SVGOMDocument)doc);
        switch (this.documentState) {
            case 2: {
                this.isDynamicDocument = false;
                this.isInteractiveDocument = false;
                break;
            }
            case 3: {
                this.isDynamicDocument = false;
                this.isInteractiveDocument = true;
                break;
            }
            case 1: {
                this.isDynamicDocument = true;
                this.isInteractiveDocument = true;
                break;
            }
            case 0: {
                this.isDynamicDocument = this.bridgeContext.isDynamicDocument(doc);
                this.isInteractiveDocument = (this.isDynamicDocument || this.bridgeContext.isInteractiveDocument(doc));
                break;
            }
        }
        if (this.isInteractiveDocument) {
            if (this.isDynamicDocument) {
                this.bridgeContext.setDynamicState(2);
            }
            else {
                this.bridgeContext.setDynamicState(1);
            }
        }
        this.setBridgeContextAnimationLimitingMode();
        this.updateZoomAndPanEnable(doc);
        (this.nextGVTTreeBuilder = new GVTTreeBuilder(doc, this.bridgeContext)).setPriority(1);
        for (final Object gvtTreeBuilderListener : this.gvtTreeBuilderListeners) {
            this.nextGVTTreeBuilder.addGVTTreeBuilderListener((GVTTreeBuilderListener)gvtTreeBuilderListener);
        }
        this.initializeEventHandling();
        if (this.gvtTreeBuilder == null && this.documentLoader == null && this.gvtTreeRenderer == null && this.svgLoadEventDispatcher == null && this.updateManager == null) {
            this.startGVTTreeBuilder();
        }
    }
    
    protected void startGVTTreeBuilder() {
        this.gvtTreeBuilder = this.nextGVTTreeBuilder;
        this.nextGVTTreeBuilder = null;
        this.gvtTreeBuilder.start();
    }
    
    public SVGDocument getSVGDocument() {
        return this.svgDocument;
    }
    
    public Dimension2D getSVGDocumentSize() {
        return this.bridgeContext.getDocumentSize();
    }
    
    public String getFragmentIdentifier() {
        return this.fragmentIdentifier;
    }
    
    public void setFragmentIdentifier(final String fi) {
        this.fragmentIdentifier = fi;
        if (this.computeRenderingTransform()) {
            this.scheduleGVTRendering();
        }
    }
    
    public void flushImageCache() {
        final ImageTagRegistry reg = ImageTagRegistry.getRegistry();
        reg.flushCache();
    }
    
    public void setGraphicsNode(final GraphicsNode gn, final boolean createDispatcher) {
        final Dimension2D dim = this.bridgeContext.getDocumentSize();
        final Dimension mySz = new Dimension((int)dim.getWidth(), (int)dim.getHeight());
        this.setMySize(mySz);
        final SVGSVGElement elt = this.svgDocument.getRootElement();
        this.prevComponentSize = this.getSize();
        final AffineTransform at = this.calculateViewingTransform(this.fragmentIdentifier, elt);
        final CanvasGraphicsNode cgn = this.getCanvasGraphicsNode(gn);
        if (cgn != null) {
            cgn.setViewingTransform(at);
        }
        this.viewingTransform = null;
        this.setRenderingTransform(this.initialTransform = new AffineTransform(), false);
        this.jsvgComponentListener.updateMatrix(this.initialTransform);
        this.addJGVTComponentListener(this.jsvgComponentListener);
        this.addComponentListener(this.jsvgComponentListener);
        super.setGraphicsNode(gn, createDispatcher);
    }
    
    protected BridgeContext createBridgeContext(final SVGOMDocument doc) {
        if (this.loader == null) {
            this.loader = new DocumentLoader(this.userAgent);
        }
        BridgeContext result;
        if (doc.isSVG12()) {
            result = new SVG12BridgeContext(this.userAgent, this.loader);
        }
        else {
            result = new BridgeContext(this.userAgent, this.loader);
        }
        return result;
    }
    
    protected void startSVGLoadEventDispatcher(final GraphicsNode root) {
        final UpdateManager um = new UpdateManager(this.bridgeContext, root, this.svgDocument);
        this.svgLoadEventDispatcher = new SVGLoadEventDispatcher(root, this.svgDocument, this.bridgeContext, um);
        for (final Object svgLoadEventDispatcherListener : this.svgLoadEventDispatcherListeners) {
            this.svgLoadEventDispatcher.addSVGLoadEventDispatcherListener((SVGLoadEventDispatcherListener)svgLoadEventDispatcherListener);
        }
        this.svgLoadEventDispatcher.start();
    }
    
    @Override
    protected ImageRenderer createImageRenderer() {
        if (this.isDynamicDocument) {
            return this.rendererFactory.createDynamicImageRenderer();
        }
        return this.rendererFactory.createStaticImageRenderer();
    }
    
    public CanvasGraphicsNode getCanvasGraphicsNode() {
        return this.getCanvasGraphicsNode(this.gvtRoot);
    }
    
    protected CanvasGraphicsNode getCanvasGraphicsNode(GraphicsNode gn) {
        if (!(gn instanceof CompositeGraphicsNode)) {
            return null;
        }
        final CompositeGraphicsNode cgn = (CompositeGraphicsNode)gn;
        final List children = cgn.getChildren();
        if (children.size() == 0) {
            return null;
        }
        gn = children.get(0);
        if (!(gn instanceof CanvasGraphicsNode)) {
            return null;
        }
        return (CanvasGraphicsNode)gn;
    }
    
    public AffineTransform getViewingTransform() {
        AffineTransform vt;
        synchronized (this) {
            vt = this.viewingTransform;
            if (vt == null) {
                final CanvasGraphicsNode cgn = this.getCanvasGraphicsNode();
                if (cgn != null) {
                    vt = cgn.getViewingTransform();
                }
            }
        }
        return vt;
    }
    
    public AffineTransform getViewBoxTransform() {
        AffineTransform at = this.getRenderingTransform();
        if (at == null) {
            at = new AffineTransform();
        }
        else {
            at = new AffineTransform(at);
        }
        final AffineTransform vt = this.getViewingTransform();
        if (vt != null) {
            at.concatenate(vt);
        }
        return at;
    }
    
    @Override
    protected boolean computeRenderingTransform() {
        if (this.svgDocument == null || this.gvtRoot == null) {
            return false;
        }
        boolean ret = this.updateRenderingTransform();
        this.initialTransform = new AffineTransform();
        if (!this.initialTransform.equals(this.getRenderingTransform())) {
            this.setRenderingTransform(this.initialTransform, false);
            ret = true;
        }
        return ret;
    }
    
    protected AffineTransform calculateViewingTransform(final String fragIdent, final SVGSVGElement svgElt) {
        final Dimension d = this.getSize();
        if (d.width < 1) {
            d.width = 1;
        }
        if (d.height < 1) {
            d.height = 1;
        }
        return ViewBox.getViewTransform(fragIdent, svgElt, (float)d.width, (float)d.height, this.bridgeContext);
    }
    
    @Override
    protected boolean updateRenderingTransform() {
        if (this.svgDocument == null || this.gvtRoot == null) {
            return false;
        }
        try {
            final SVGSVGElement elt = this.svgDocument.getRootElement();
            final Dimension d = this.getSize();
            Dimension oldD = this.prevComponentSize;
            if (oldD == null) {
                oldD = d;
            }
            this.prevComponentSize = d;
            if (d.width < 1) {
                d.width = 1;
            }
            if (d.height < 1) {
                d.height = 1;
            }
            final AffineTransform at = this.calculateViewingTransform(this.fragmentIdentifier, elt);
            final AffineTransform vt = this.getViewingTransform();
            if (at.equals(vt)) {
                return oldD.width != d.width || oldD.height != d.height;
            }
            if (this.recenterOnResize) {
                Point2D pt = new Point2D.Float(oldD.width / 2.0f, oldD.height / 2.0f);
                final AffineTransform rendAT = this.getRenderingTransform();
                if (rendAT != null) {
                    try {
                        final AffineTransform invRendAT = rendAT.createInverse();
                        pt = invRendAT.transform(pt, null);
                    }
                    catch (final NoninvertibleTransformException ex) {}
                }
                if (vt != null) {
                    try {
                        final AffineTransform invVT = vt.createInverse();
                        pt = invVT.transform(pt, null);
                    }
                    catch (final NoninvertibleTransformException ex2) {}
                }
                if (at != null) {
                    pt = at.transform(pt, null);
                }
                if (rendAT != null) {
                    pt = rendAT.transform(pt, null);
                }
                float dx = (float)(d.width / 2.0f - pt.getX());
                float dy = (float)(d.height / 2.0f - pt.getY());
                dx = (float)(int)((dx < 0.0f) ? (dx - 0.5) : (dx + 0.5));
                dy = (float)(int)((dy < 0.0f) ? (dy - 0.5) : (dy + 0.5));
                if (dx != 0.0f || dy != 0.0f) {
                    rendAT.preConcatenate(AffineTransform.getTranslateInstance(dx, dy));
                    this.setRenderingTransform(rendAT, false);
                }
            }
            synchronized (this) {
                this.viewingTransform = at;
            }
            final Runnable r = new Runnable() {
                AffineTransform myAT = at;
                CanvasGraphicsNode myCGN = JSVGComponent.this.getCanvasGraphicsNode();
                
                @Override
                public void run() {
                    synchronized (JSVGComponent.this) {
                        if (this.myCGN != null) {
                            this.myCGN.setViewingTransform(this.myAT);
                        }
                        if (JSVGComponent.this.viewingTransform == this.myAT) {
                            JSVGComponent.this.viewingTransform = null;
                        }
                    }
                }
            };
            final UpdateManager um = this.getUpdateManager();
            if (um != null) {
                um.getUpdateRunnableQueue().invokeLater(r);
            }
            else {
                r.run();
            }
        }
        catch (final BridgeException e) {
            this.userAgent.displayError(e);
        }
        return true;
    }
    
    @Override
    protected void renderGVTTree() {
        if (!this.isInteractiveDocument || this.updateManager == null || !this.updateManager.isRunning()) {
            super.renderGVTTree();
            return;
        }
        final Rectangle visRect = this.getRenderRect();
        if (this.gvtRoot == null || visRect.width <= 0 || visRect.height <= 0) {
            return;
        }
        AffineTransform inv = null;
        try {
            inv = this.renderingTransform.createInverse();
        }
        catch (final NoninvertibleTransformException ex) {}
        Shape s;
        if (inv == null) {
            s = visRect;
        }
        else {
            s = inv.createTransformedShape(visRect);
        }
        final RunnableQueue rq = this.updateManager.getUpdateRunnableQueue();
        class UpdateRenderingRunnable implements Runnable
        {
            AffineTransform at;
            boolean doubleBuf;
            boolean clearPaintTrans;
            Shape aoi;
            int width;
            int height;
            boolean active;
            
            public UpdateRenderingRunnable(final boolean doubleBuf, final boolean clearPaintTrans, final Shape aoi, final int width, final int height) {
                this.updateInfo(at, doubleBuf, clearPaintTrans, aoi, width, height);
                this.active = true;
            }
            
            public void updateInfo(final AffineTransform at, final boolean doubleBuf, final boolean clearPaintTrans, final Shape aoi, final int width, final int height) {
                this.at = at;
                this.doubleBuf = doubleBuf;
                this.clearPaintTrans = clearPaintTrans;
                this.aoi = aoi;
                this.width = width;
                this.height = height;
                this.active = true;
            }
            
            public void deactivate() {
                this.active = false;
            }
            
            @Override
            public void run() {
                if (!this.active) {
                    return;
                }
                JSVGComponent.this.updateManager.updateRendering(this.at, this.doubleBuf, this.clearPaintTrans, this.aoi, this.width, this.height);
            }
        }
        synchronized (rq.getIteratorLock()) {
            for (final Object next : rq) {
                if (next instanceof UpdateRenderingRunnable) {
                    ((UpdateRenderingRunnable)next).deactivate();
                }
            }
        }
        rq.invokeLater(new UpdateRenderingRunnable(this.renderingTransform, this.doubleBufferedRendering, true, s, visRect.width, visRect.height));
    }
    
    @Override
    protected void handleException(final Exception e) {
        this.userAgent.displayError(e);
    }
    
    public void addSVGDocumentLoaderListener(final SVGDocumentLoaderListener l) {
        this.svgDocumentLoaderListeners.add(l);
    }
    
    public void removeSVGDocumentLoaderListener(final SVGDocumentLoaderListener l) {
        this.svgDocumentLoaderListeners.remove(l);
    }
    
    public void addGVTTreeBuilderListener(final GVTTreeBuilderListener l) {
        this.gvtTreeBuilderListeners.add(l);
    }
    
    public void removeGVTTreeBuilderListener(final GVTTreeBuilderListener l) {
        this.gvtTreeBuilderListeners.remove(l);
    }
    
    public void addSVGLoadEventDispatcherListener(final SVGLoadEventDispatcherListener l) {
        this.svgLoadEventDispatcherListeners.add(l);
    }
    
    public void removeSVGLoadEventDispatcherListener(final SVGLoadEventDispatcherListener l) {
        this.svgLoadEventDispatcherListeners.remove(l);
    }
    
    public void addLinkActivationListener(final LinkActivationListener l) {
        this.linkActivationListeners.add(l);
    }
    
    public void removeLinkActivationListener(final LinkActivationListener l) {
        this.linkActivationListeners.remove(l);
    }
    
    public void addUpdateManagerListener(final UpdateManagerListener l) {
        this.updateManagerListeners.add(l);
    }
    
    public void removeUpdateManagerListener(final UpdateManagerListener l) {
        this.updateManagerListeners.remove(l);
    }
    
    public void showAlert(final String message) {
        JOptionPane.showMessageDialog(this, Messages.formatMessage("script.alert", new Object[] { message }));
    }
    
    public String showPrompt(final String message) {
        return JOptionPane.showInputDialog(this, Messages.formatMessage("script.prompt", new Object[] { message }));
    }
    
    public String showPrompt(final String message, final String defaultValue) {
        return (String)JOptionPane.showInputDialog(this, Messages.formatMessage("script.prompt", new Object[] { message }), null, -1, null, null, defaultValue);
    }
    
    public boolean showConfirm(final String message) {
        return JOptionPane.showConfirmDialog(this, Messages.formatMessage("script.confirm", new Object[] { message }), "Confirm", 0) == 0;
    }
    
    public void setMySize(final Dimension d) {
        this.setPreferredSize(d);
        this.invalidate();
    }
    
    public void setAnimationLimitingNone() {
        this.animationLimitingMode = 0;
        if (this.bridgeContext != null) {
            this.setBridgeContextAnimationLimitingMode();
        }
    }
    
    public void setAnimationLimitingCPU(final float pc) {
        this.animationLimitingMode = 1;
        this.animationLimitingAmount = pc;
        if (this.bridgeContext != null) {
            this.setBridgeContextAnimationLimitingMode();
        }
    }
    
    public void setAnimationLimitingFPS(final float fps) {
        this.animationLimitingMode = 2;
        this.animationLimitingAmount = fps;
        if (this.bridgeContext != null) {
            this.setBridgeContextAnimationLimitingMode();
        }
    }
    
    public Interpreter getInterpreter(final String type) {
        if (this.bridgeContext != null) {
            return this.bridgeContext.getInterpreter(type);
        }
        return null;
    }
    
    protected void setBridgeContextAnimationLimitingMode() {
        switch (this.animationLimitingMode) {
            case 0: {
                this.bridgeContext.setAnimationLimitingNone();
                break;
            }
            case 1: {
                this.bridgeContext.setAnimationLimitingCPU(this.animationLimitingAmount);
                break;
            }
            case 2: {
                this.bridgeContext.setAnimationLimitingFPS(this.animationLimitingAmount);
                break;
            }
        }
    }
    
    @Override
    protected Listener createListener() {
        return new SVGListener();
    }
    
    protected UserAgent createUserAgent() {
        return new BridgeUserAgent();
    }
    
    static {
        SVGFeatureStrings.addSupportedFeatureStrings(FEATURES = new HashSet());
    }
    
    protected class JSVGComponentListener extends ComponentAdapter implements JGVTComponentListener
    {
        float prevScale;
        float prevTransX;
        float prevTransY;
        
        protected JSVGComponentListener() {
            this.prevScale = 0.0f;
            this.prevTransX = 0.0f;
            this.prevTransY = 0.0f;
        }
        
        @Override
        public void componentResized(final ComponentEvent ce) {
            if (JSVGComponent.this.isDynamicDocument && JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            JSVGComponent.this.updateManager.dispatchSVGResizeEvent();
                        }
                        catch (final InterruptedException ex) {}
                    }
                });
            }
        }
        
        @Override
        public void componentTransformChanged(final ComponentEvent event) {
            final AffineTransform at = JSVGComponent.this.getRenderingTransform();
            final float currScale = (float)Math.sqrt(at.getDeterminant());
            final float currTransX = (float)at.getTranslateX();
            final float currTransY = (float)at.getTranslateY();
            final boolean dispatchZoom = currScale != this.prevScale;
            final boolean dispatchScroll = currTransX != this.prevTransX || currTransY != this.prevTransY;
            if (JSVGComponent.this.isDynamicDocument && JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            if (dispatchZoom) {
                                JSVGComponent.this.updateManager.dispatchSVGZoomEvent();
                            }
                            if (dispatchScroll) {
                                JSVGComponent.this.updateManager.dispatchSVGScrollEvent();
                            }
                        }
                        catch (final InterruptedException ex) {}
                    }
                });
            }
            this.prevScale = currScale;
            this.prevTransX = currTransX;
            this.prevTransY = currTransY;
        }
        
        public void updateMatrix(final AffineTransform at) {
            this.prevScale = (float)Math.sqrt(at.getDeterminant());
            this.prevTransX = (float)at.getTranslateX();
            this.prevTransY = (float)at.getTranslateY();
        }
    }
    
    protected class SVGListener extends Listener implements SVGDocumentLoaderListener, GVTTreeBuilderListener, SVGLoadEventDispatcherListener, UpdateManagerListener
    {
        @Override
        public void documentLoadingStarted(final SVGDocumentLoaderEvent e) {
        }
        
        @Override
        public void documentLoadingCompleted(final SVGDocumentLoaderEvent e) {
            if (JSVGComponent.this.nextDocumentLoader != null) {
                JSVGComponent.this.startDocumentLoader();
                return;
            }
            JSVGComponent.this.documentLoader = null;
            if (JSVGComponent.this.afterStopRunnable != null) {
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            JSVGComponent.this.setSVGDocument(e.getSVGDocument());
        }
        
        @Override
        public void documentLoadingCancelled(final SVGDocumentLoaderEvent e) {
            if (JSVGComponent.this.nextDocumentLoader != null) {
                JSVGComponent.this.startDocumentLoader();
                return;
            }
            JSVGComponent.this.documentLoader = null;
            if (JSVGComponent.this.afterStopRunnable != null) {
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                JSVGComponent.this.startGVTTreeBuilder();
            }
        }
        
        @Override
        public void documentLoadingFailed(final SVGDocumentLoaderEvent e) {
            if (JSVGComponent.this.nextDocumentLoader != null) {
                JSVGComponent.this.startDocumentLoader();
                return;
            }
            JSVGComponent.this.documentLoader = null;
            JSVGComponent.this.userAgent.displayError(((SVGDocumentLoader)e.getSource()).getException());
            if (JSVGComponent.this.afterStopRunnable != null) {
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                JSVGComponent.this.startGVTTreeBuilder();
            }
        }
        
        @Override
        public void gvtBuildStarted(final GVTTreeBuilderEvent e) {
            JSVGComponent.this.removeJGVTComponentListener(JSVGComponent.this.jsvgComponentListener);
            JSVGComponent.this.removeComponentListener(JSVGComponent.this.jsvgComponentListener);
        }
        
        @Override
        public void gvtBuildCompleted(final GVTTreeBuilderEvent e) {
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                JSVGComponent.this.startGVTTreeBuilder();
                return;
            }
            JSVGComponent.this.loader = null;
            JSVGComponent.this.gvtTreeBuilder = null;
            if (JSVGComponent.this.afterStopRunnable != null) {
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextDocumentLoader != null) {
                JSVGComponent.this.startDocumentLoader();
                return;
            }
            JSVGComponent.this.gvtRoot = null;
            if (JSVGComponent.this.isDynamicDocument && JSVGComponent.this.eventsEnabled) {
                JSVGComponent.this.startSVGLoadEventDispatcher(e.getGVTRoot());
            }
            else {
                if (JSVGComponent.this.isInteractiveDocument) {
                    JSVGComponent.this.nextUpdateManager = new UpdateManager(JSVGComponent.this.bridgeContext, e.getGVTRoot(), JSVGComponent.this.svgDocument);
                }
                JSVGComponent.this.setGraphicsNode(e.getGVTRoot(), false);
                JGVTComponent.this.scheduleGVTRendering();
            }
        }
        
        @Override
        public void gvtBuildCancelled(final GVTTreeBuilderEvent e) {
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                JSVGComponent.this.startGVTTreeBuilder();
                return;
            }
            JSVGComponent.this.loader = null;
            JSVGComponent.this.gvtTreeBuilder = null;
            if (JSVGComponent.this.afterStopRunnable != null) {
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextDocumentLoader != null) {
                JSVGComponent.this.startDocumentLoader();
                return;
            }
            JSVGComponent.this.image = null;
            JSVGComponent.this.repaint();
        }
        
        @Override
        public void gvtBuildFailed(final GVTTreeBuilderEvent e) {
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                JSVGComponent.this.startGVTTreeBuilder();
                return;
            }
            JSVGComponent.this.loader = null;
            JSVGComponent.this.gvtTreeBuilder = null;
            if (JSVGComponent.this.afterStopRunnable != null) {
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextDocumentLoader != null) {
                JSVGComponent.this.startDocumentLoader();
                return;
            }
            final GraphicsNode gn = e.getGVTRoot();
            if (gn == null) {
                JSVGComponent.this.image = null;
                JSVGComponent.this.repaint();
            }
            else {
                JSVGComponent.this.setGraphicsNode(gn, false);
                JSVGComponent.this.computeRenderingTransform();
            }
            JSVGComponent.this.userAgent.displayError(((GVTTreeBuilder)e.getSource()).getException());
        }
        
        @Override
        public void svgLoadEventDispatchStarted(final SVGLoadEventDispatcherEvent e) {
        }
        
        @Override
        public void svgLoadEventDispatchCompleted(final SVGLoadEventDispatcherEvent e) {
            JSVGComponent.this.nextUpdateManager = JSVGComponent.this.svgLoadEventDispatcher.getUpdateManager();
            JSVGComponent.this.svgLoadEventDispatcher = null;
            if (JSVGComponent.this.afterStopRunnable != null) {
                JSVGComponent.this.nextUpdateManager.interrupt();
                JSVGComponent.this.nextUpdateManager = null;
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                JSVGComponent.this.nextUpdateManager.interrupt();
                JSVGComponent.this.nextUpdateManager = null;
                JSVGComponent.this.startGVTTreeBuilder();
                return;
            }
            if (JSVGComponent.this.nextDocumentLoader != null) {
                JSVGComponent.this.nextUpdateManager.interrupt();
                JSVGComponent.this.nextUpdateManager = null;
                JSVGComponent.this.startDocumentLoader();
                return;
            }
            JSVGComponent.this.setGraphicsNode(e.getGVTRoot(), false);
            JGVTComponent.this.scheduleGVTRendering();
        }
        
        @Override
        public void svgLoadEventDispatchCancelled(final SVGLoadEventDispatcherEvent e) {
            JSVGComponent.this.nextUpdateManager = JSVGComponent.this.svgLoadEventDispatcher.getUpdateManager();
            JSVGComponent.this.svgLoadEventDispatcher = null;
            JSVGComponent.this.nextUpdateManager.interrupt();
            JSVGComponent.this.nextUpdateManager = null;
            if (JSVGComponent.this.afterStopRunnable != null) {
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                JSVGComponent.this.startGVTTreeBuilder();
                return;
            }
            if (JSVGComponent.this.nextDocumentLoader != null) {
                JSVGComponent.this.startDocumentLoader();
            }
        }
        
        @Override
        public void svgLoadEventDispatchFailed(final SVGLoadEventDispatcherEvent e) {
            JSVGComponent.this.nextUpdateManager = JSVGComponent.this.svgLoadEventDispatcher.getUpdateManager();
            JSVGComponent.this.svgLoadEventDispatcher = null;
            JSVGComponent.this.nextUpdateManager.interrupt();
            JSVGComponent.this.nextUpdateManager = null;
            if (JSVGComponent.this.afterStopRunnable != null) {
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                JSVGComponent.this.startGVTTreeBuilder();
                return;
            }
            if (JSVGComponent.this.nextDocumentLoader != null) {
                JSVGComponent.this.startDocumentLoader();
                return;
            }
            final GraphicsNode gn = e.getGVTRoot();
            if (gn == null) {
                JSVGComponent.this.image = null;
                JSVGComponent.this.repaint();
            }
            else {
                JSVGComponent.this.setGraphicsNode(gn, false);
                JSVGComponent.this.computeRenderingTransform();
            }
            JSVGComponent.this.userAgent.displayError(((SVGLoadEventDispatcher)e.getSource()).getException());
        }
        
        @Override
        public void gvtRenderingCompleted(final GVTTreeRendererEvent e) {
            super.gvtRenderingCompleted(e);
            if (JSVGComponent.this.afterStopRunnable != null) {
                if (JSVGComponent.this.nextUpdateManager != null) {
                    JSVGComponent.this.nextUpdateManager.interrupt();
                    JSVGComponent.this.nextUpdateManager = null;
                }
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                if (JSVGComponent.this.nextUpdateManager != null) {
                    JSVGComponent.this.nextUpdateManager.interrupt();
                    JSVGComponent.this.nextUpdateManager = null;
                }
                JSVGComponent.this.startGVTTreeBuilder();
                return;
            }
            if (JSVGComponent.this.nextDocumentLoader != null) {
                if (JSVGComponent.this.nextUpdateManager != null) {
                    JSVGComponent.this.nextUpdateManager.interrupt();
                    JSVGComponent.this.nextUpdateManager = null;
                }
                JSVGComponent.this.startDocumentLoader();
                return;
            }
            if (JSVGComponent.this.nextUpdateManager != null) {
                JSVGComponent.this.updateManager = JSVGComponent.this.nextUpdateManager;
                JSVGComponent.this.nextUpdateManager = null;
                JSVGComponent.this.updateManager.addUpdateManagerListener(this);
                JSVGComponent.this.updateManager.manageUpdates(JSVGComponent.this.renderer);
            }
        }
        
        @Override
        public void gvtRenderingCancelled(final GVTTreeRendererEvent e) {
            super.gvtRenderingCancelled(e);
            if (JSVGComponent.this.afterStopRunnable != null) {
                if (JSVGComponent.this.nextUpdateManager != null) {
                    JSVGComponent.this.nextUpdateManager.interrupt();
                    JSVGComponent.this.nextUpdateManager = null;
                }
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                if (JSVGComponent.this.nextUpdateManager != null) {
                    JSVGComponent.this.nextUpdateManager.interrupt();
                    JSVGComponent.this.nextUpdateManager = null;
                }
                JSVGComponent.this.startGVTTreeBuilder();
                return;
            }
            if (JSVGComponent.this.nextDocumentLoader != null) {
                if (JSVGComponent.this.nextUpdateManager != null) {
                    JSVGComponent.this.nextUpdateManager.interrupt();
                    JSVGComponent.this.nextUpdateManager = null;
                }
                JSVGComponent.this.startDocumentLoader();
            }
        }
        
        @Override
        public void gvtRenderingFailed(final GVTTreeRendererEvent e) {
            super.gvtRenderingFailed(e);
            if (JSVGComponent.this.afterStopRunnable != null) {
                if (JSVGComponent.this.nextUpdateManager != null) {
                    JSVGComponent.this.nextUpdateManager.interrupt();
                    JSVGComponent.this.nextUpdateManager = null;
                }
                EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                JSVGComponent.this.afterStopRunnable = null;
                return;
            }
            if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                if (JSVGComponent.this.nextUpdateManager != null) {
                    JSVGComponent.this.nextUpdateManager.interrupt();
                    JSVGComponent.this.nextUpdateManager = null;
                }
                JSVGComponent.this.startGVTTreeBuilder();
                return;
            }
            if (JSVGComponent.this.nextDocumentLoader != null) {
                if (JSVGComponent.this.nextUpdateManager != null) {
                    JSVGComponent.this.nextUpdateManager.interrupt();
                    JSVGComponent.this.nextUpdateManager = null;
                }
                JSVGComponent.this.startDocumentLoader();
            }
        }
        
        @Override
        public void managerStarted(final UpdateManagerEvent e) {
            EventQueue.invokeLater(new Runnable() {
                @Override
                public void run() {
                    JSVGComponent.this.suspendInteractions = false;
                    final Object[] dll = JSVGComponent.this.updateManagerListeners.toArray();
                    if (dll.length > 0) {
                        for (final Object aDll : dll) {
                            ((UpdateManagerListener)aDll).managerStarted(e);
                        }
                    }
                }
            });
        }
        
        @Override
        public void managerSuspended(final UpdateManagerEvent e) {
            EventQueue.invokeLater(new Runnable() {
                @Override
                public void run() {
                    final Object[] dll = JSVGComponent.this.updateManagerListeners.toArray();
                    if (dll.length > 0) {
                        for (final Object aDll : dll) {
                            ((UpdateManagerListener)aDll).managerSuspended(e);
                        }
                    }
                }
            });
        }
        
        @Override
        public void managerResumed(final UpdateManagerEvent e) {
            EventQueue.invokeLater(new Runnable() {
                @Override
                public void run() {
                    final Object[] dll = JSVGComponent.this.updateManagerListeners.toArray();
                    if (dll.length > 0) {
                        for (final Object aDll : dll) {
                            ((UpdateManagerListener)aDll).managerResumed(e);
                        }
                    }
                }
            });
        }
        
        @Override
        public void managerStopped(final UpdateManagerEvent e) {
            EventQueue.invokeLater(new Runnable() {
                @Override
                public void run() {
                    JSVGComponent.this.updateManager = null;
                    final Object[] dll = JSVGComponent.this.updateManagerListeners.toArray();
                    if (dll.length > 0) {
                        for (final Object aDll : dll) {
                            ((UpdateManagerListener)aDll).managerStopped(e);
                        }
                    }
                    if (JSVGComponent.this.afterStopRunnable != null) {
                        EventQueue.invokeLater(JSVGComponent.this.afterStopRunnable);
                        JSVGComponent.this.afterStopRunnable = null;
                        return;
                    }
                    if (JSVGComponent.this.nextGVTTreeBuilder != null) {
                        JSVGComponent.this.startGVTTreeBuilder();
                        return;
                    }
                    if (JSVGComponent.this.nextDocumentLoader != null) {
                        JSVGComponent.this.startDocumentLoader();
                    }
                }
            });
        }
        
        @Override
        public void updateStarted(final UpdateManagerEvent e) {
            EventQueue.invokeLater(new Runnable() {
                @Override
                public void run() {
                    if (!JSVGComponent.this.doubleBufferedRendering) {
                        JSVGComponent.this.image = e.getImage();
                    }
                    final Object[] dll = JSVGComponent.this.updateManagerListeners.toArray();
                    if (dll.length > 0) {
                        for (final Object aDll : dll) {
                            ((UpdateManagerListener)aDll).updateStarted(e);
                        }
                    }
                }
            });
        }
        
        @Override
        public void updateCompleted(final UpdateManagerEvent e) {
            try {
                EventQueue.invokeAndWait(new Runnable() {
                    @Override
                    public void run() {
                        JSVGComponent.this.image = e.getImage();
                        if (e.getClearPaintingTransform()) {
                            JSVGComponent.this.paintingTransform = null;
                        }
                        final List l = e.getDirtyAreas();
                        if (l != null) {
                            for (final Object aL : l) {
                                Rectangle r = (Rectangle)aL;
                                if (JSVGComponent.this.updateOverlay != null) {
                                    JSVGComponent.this.updateOverlay.addRect(r);
                                    r = JSVGComponent.this.getRenderRect();
                                }
                                if (JSVGComponent.this.doubleBufferedRendering) {
                                    JSVGComponent.this.repaint(r);
                                }
                                else {
                                    JSVGComponent.this.paintImmediately(r);
                                }
                            }
                            if (JSVGComponent.this.updateOverlay != null) {
                                JSVGComponent.this.updateOverlay.endUpdate();
                            }
                        }
                        JSVGComponent.this.suspendInteractions = false;
                    }
                });
            }
            catch (final Exception ex) {}
            EventQueue.invokeLater(new Runnable() {
                @Override
                public void run() {
                    final Object[] dll = JSVGComponent.this.updateManagerListeners.toArray();
                    if (dll.length > 0) {
                        for (final Object aDll : dll) {
                            ((UpdateManagerListener)aDll).updateCompleted(e);
                        }
                    }
                }
            });
        }
        
        @Override
        public void updateFailed(final UpdateManagerEvent e) {
            EventQueue.invokeLater(new Runnable() {
                @Override
                public void run() {
                    final Object[] dll = JSVGComponent.this.updateManagerListeners.toArray();
                    if (dll.length > 0) {
                        for (final Object aDll : dll) {
                            ((UpdateManagerListener)aDll).updateFailed(e);
                        }
                    }
                }
            });
        }
        
        @Override
        protected void dispatchKeyTyped(final KeyEvent e) {
            if (!JSVGComponent.this.isDynamicDocument) {
                super.dispatchKeyTyped(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.keyTyped(e);
                    }
                });
            }
        }
        
        @Override
        protected void dispatchKeyPressed(final KeyEvent e) {
            if (!JSVGComponent.this.isDynamicDocument) {
                super.dispatchKeyPressed(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.keyPressed(e);
                    }
                });
            }
        }
        
        @Override
        protected void dispatchKeyReleased(final KeyEvent e) {
            if (!JSVGComponent.this.isDynamicDocument) {
                super.dispatchKeyReleased(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.keyReleased(e);
                    }
                });
            }
        }
        
        @Override
        protected void dispatchMouseClicked(final MouseEvent e) {
            if (!JSVGComponent.this.isInteractiveDocument) {
                super.dispatchMouseClicked(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.mouseClicked(e);
                    }
                });
            }
        }
        
        @Override
        protected void dispatchMousePressed(final MouseEvent e) {
            if (!JSVGComponent.this.isDynamicDocument) {
                super.dispatchMousePressed(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.mousePressed(e);
                    }
                });
            }
        }
        
        @Override
        protected void dispatchMouseReleased(final MouseEvent e) {
            if (!JSVGComponent.this.isDynamicDocument) {
                super.dispatchMouseReleased(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.mouseReleased(e);
                    }
                });
            }
        }
        
        @Override
        protected void dispatchMouseEntered(final MouseEvent e) {
            if (!JSVGComponent.this.isInteractiveDocument) {
                super.dispatchMouseEntered(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.mouseEntered(e);
                    }
                });
            }
        }
        
        @Override
        protected void dispatchMouseExited(final MouseEvent e) {
            if (!JSVGComponent.this.isInteractiveDocument) {
                super.dispatchMouseExited(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.mouseExited(e);
                    }
                });
            }
        }
        
        @Override
        protected void dispatchMouseDragged(final MouseEvent e) {
            if (!JSVGComponent.this.isDynamicDocument) {
                super.dispatchMouseDragged(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                final RunnableQueue rq = JSVGComponent.this.updateManager.getUpdateRunnableQueue();
                class MouseDraggedRunnable implements Runnable
                {
                    MouseEvent event = e;
                    
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.mouseDragged(this.event);
                    }
                }
                synchronized (rq.getIteratorLock()) {
                    for (final Object next : rq) {
                        if (next instanceof MouseDraggedRunnable) {
                            final MouseDraggedRunnable mdr = (MouseDraggedRunnable)next;
                            final MouseEvent mev = mdr.event;
                            if (mev.getModifiersEx() == e.getModifiersEx()) {
                                mdr.event = e;
                            }
                            return;
                        }
                    }
                }
                rq.invokeLater(new MouseDraggedRunnable());
            }
        }
        
        @Override
        protected void dispatchMouseMoved(final MouseEvent e) {
            if (!JSVGComponent.this.isInteractiveDocument) {
                super.dispatchMouseMoved(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                final RunnableQueue rq = JSVGComponent.this.updateManager.getUpdateRunnableQueue();
                int i = 0;
                class MouseMovedRunnable implements Runnable
                {
                    MouseEvent event = e;
                    
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.mouseMoved(this.event);
                    }
                }
                synchronized (rq.getIteratorLock()) {
                    for (final Object next : rq) {
                        if (next instanceof MouseMovedRunnable) {
                            final MouseMovedRunnable mmr = (MouseMovedRunnable)next;
                            final MouseEvent mev = mmr.event;
                            if (mev.getModifiersEx() == e.getModifiersEx()) {
                                mmr.event = e;
                            }
                            return;
                        }
                        ++i;
                    }
                }
                rq.invokeLater(new MouseMovedRunnable());
            }
        }
        
        @Override
        protected void dispatchMouseWheelMoved(final MouseWheelEvent e) {
            if (!JSVGComponent.this.isInteractiveDocument) {
                super.dispatchMouseWheelMoved(e);
                return;
            }
            if (JSVGComponent.this.updateManager != null && JSVGComponent.this.updateManager.isRunning()) {
                JSVGComponent.this.updateManager.getUpdateRunnableQueue().invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        JSVGComponent.this.eventDispatcher.mouseWheelMoved(e);
                    }
                });
            }
        }
    }
    
    protected static class BridgeUserAgentWrapper implements UserAgent
    {
        protected UserAgent userAgent;
        
        public BridgeUserAgentWrapper(final UserAgent ua) {
            this.userAgent = ua;
        }
        
        @Override
        public EventDispatcher getEventDispatcher() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getEventDispatcher();
            }
            class Query implements Runnable
            {
                EventDispatcher result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getEventDispatcher();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public Dimension2D getViewportSize() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getViewportSize();
            }
            class Query implements Runnable
            {
                Dimension2D result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getViewportSize();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public void displayError(final Exception ex) {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.displayError(ex);
            }
            else {
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        BridgeUserAgentWrapper.this.userAgent.displayError(ex);
                    }
                });
            }
        }
        
        @Override
        public void displayMessage(final String message) {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.displayMessage(message);
            }
            else {
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        BridgeUserAgentWrapper.this.userAgent.displayMessage(message);
                    }
                });
            }
        }
        
        @Override
        public void showAlert(final String message) {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.showAlert(message);
            }
            else {
                this.invokeAndWait(new Runnable() {
                    @Override
                    public void run() {
                        BridgeUserAgentWrapper.this.userAgent.showAlert(message);
                    }
                });
            }
        }
        
        @Override
        public String showPrompt(final String message) {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.showPrompt(message);
            }
            class Query implements Runnable
            {
                String result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.showPrompt(message);
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public String showPrompt(final String message, final String defaultValue) {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.showPrompt(message, defaultValue);
            }
            class Query implements Runnable
            {
                String result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.showPrompt(message, defaultValue);
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public boolean showConfirm(final String message) {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.showConfirm(message);
            }
            class Query implements Runnable
            {
                boolean result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.showConfirm(message);
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public float getPixelUnitToMillimeter() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getPixelUnitToMillimeter();
            }
            class Query implements Runnable
            {
                float result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getPixelUnitToMillimeter();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public float getPixelToMM() {
            return this.getPixelUnitToMillimeter();
        }
        
        @Override
        public String getDefaultFontFamily() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getDefaultFontFamily();
            }
            class Query implements Runnable
            {
                String result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getDefaultFontFamily();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public float getMediumFontSize() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getMediumFontSize();
            }
            class Query implements Runnable
            {
                float result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getMediumFontSize();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public float getLighterFontWeight(final float f) {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getLighterFontWeight(f);
            }
            final float ff = f;
            class Query implements Runnable
            {
                float result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getLighterFontWeight(ff);
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public float getBolderFontWeight(final float f) {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getBolderFontWeight(f);
            }
            final float ff = f;
            class Query implements Runnable
            {
                float result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getBolderFontWeight(ff);
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public String getLanguages() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getLanguages();
            }
            class Query implements Runnable
            {
                String result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getLanguages();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public String getUserStyleSheetURI() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getUserStyleSheetURI();
            }
            class Query implements Runnable
            {
                String result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getUserStyleSheetURI();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public void openLink(final SVGAElement elt) {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.openLink(elt);
            }
            else {
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        BridgeUserAgentWrapper.this.userAgent.openLink(elt);
                    }
                });
            }
        }
        
        @Override
        public void setSVGCursor(final Cursor cursor) {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.setSVGCursor(cursor);
            }
            else {
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        BridgeUserAgentWrapper.this.userAgent.setSVGCursor(cursor);
                    }
                });
            }
        }
        
        @Override
        public void setTextSelection(final Mark start, final Mark end) {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.setTextSelection(start, end);
            }
            else {
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        BridgeUserAgentWrapper.this.userAgent.setTextSelection(start, end);
                    }
                });
            }
        }
        
        @Override
        public void deselectAll() {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.deselectAll();
            }
            else {
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        BridgeUserAgentWrapper.this.userAgent.deselectAll();
                    }
                });
            }
        }
        
        @Override
        public String getXMLParserClassName() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getXMLParserClassName();
            }
            class Query implements Runnable
            {
                String result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getXMLParserClassName();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public boolean isXMLParserValidating() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.isXMLParserValidating();
            }
            class Query implements Runnable
            {
                boolean result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.isXMLParserValidating();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public AffineTransform getTransform() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getTransform();
            }
            class Query implements Runnable
            {
                AffineTransform result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getTransform();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public void setTransform(final AffineTransform at) {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.setTransform(at);
            }
            else {
                final AffineTransform affine = at;
                class Query implements Runnable
                {
                    @Override
                    public void run() {
                        BridgeUserAgentWrapper.this.userAgent.setTransform(affine);
                    }
                }
                final Query q = new Query();
                this.invokeAndWait(q);
            }
        }
        
        @Override
        public String getMedia() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getMedia();
            }
            class Query implements Runnable
            {
                String result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getMedia();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public String getAlternateStyleSheet() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getAlternateStyleSheet();
            }
            class Query implements Runnable
            {
                String result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getAlternateStyleSheet();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public Point getClientAreaLocationOnScreen() {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getClientAreaLocationOnScreen();
            }
            class Query implements Runnable
            {
                Point result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getClientAreaLocationOnScreen();
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public boolean hasFeature(final String s) {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.hasFeature(s);
            }
            class Query implements Runnable
            {
                boolean result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.hasFeature(s);
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public boolean supportExtension(final String s) {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.supportExtension(s);
            }
            class Query implements Runnable
            {
                boolean result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.supportExtension(s);
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public void registerExtension(final BridgeExtension ext) {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.registerExtension(ext);
            }
            else {
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        BridgeUserAgentWrapper.this.userAgent.registerExtension(ext);
                    }
                });
            }
        }
        
        @Override
        public void handleElement(final Element elt, final Object data) {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.handleElement(elt, data);
            }
            else {
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        BridgeUserAgentWrapper.this.userAgent.handleElement(elt, data);
                    }
                });
            }
        }
        
        @Override
        public ScriptSecurity getScriptSecurity(final String scriptType, final ParsedURL scriptPURL, final ParsedURL docPURL) {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getScriptSecurity(scriptType, scriptPURL, docPURL);
            }
            final String st = scriptType;
            final ParsedURL sPURL = scriptPURL;
            final ParsedURL dPURL = docPURL;
            class Query implements Runnable
            {
                ScriptSecurity result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getScriptSecurity(st, sPURL, dPURL);
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public void checkLoadScript(final String scriptType, final ParsedURL scriptPURL, final ParsedURL docPURL) throws SecurityException {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.checkLoadScript(scriptType, scriptPURL, docPURL);
            }
            else {
                final String st = scriptType;
                final ParsedURL sPURL = scriptPURL;
                final ParsedURL dPURL = docPURL;
                class Query implements Runnable
                {
                    SecurityException se;
                    
                    Query() {
                        this.se = null;
                    }
                    
                    @Override
                    public void run() {
                        try {
                            BridgeUserAgentWrapper.this.userAgent.checkLoadScript(st, sPURL, dPURL);
                        }
                        catch (final SecurityException se) {
                            this.se = se;
                        }
                    }
                }
                final Query q = new Query();
                this.invokeAndWait(q);
                if (q.se != null) {
                    q.se.fillInStackTrace();
                    throw q.se;
                }
            }
        }
        
        @Override
        public ExternalResourceSecurity getExternalResourceSecurity(final ParsedURL resourcePURL, final ParsedURL docPURL) {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getExternalResourceSecurity(resourcePURL, docPURL);
            }
            final ParsedURL rPURL = resourcePURL;
            final ParsedURL dPURL = docPURL;
            class Query implements Runnable
            {
                ExternalResourceSecurity result;
                
                @Override
                public void run() {
                    this.result = BridgeUserAgentWrapper.this.userAgent.getExternalResourceSecurity(rPURL, dPURL);
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            return q.result;
        }
        
        @Override
        public void checkLoadExternalResource(final ParsedURL resourceURL, final ParsedURL docURL) throws SecurityException {
            if (EventQueue.isDispatchThread()) {
                this.userAgent.checkLoadExternalResource(resourceURL, docURL);
            }
            else {
                final ParsedURL rPURL = resourceURL;
                final ParsedURL dPURL = docURL;
                class Query implements Runnable
                {
                    SecurityException se;
                    
                    @Override
                    public void run() {
                        try {
                            BridgeUserAgentWrapper.this.userAgent.checkLoadExternalResource(rPURL, dPURL);
                        }
                        catch (final SecurityException se) {
                            this.se = se;
                        }
                    }
                }
                final Query q = new Query();
                this.invokeAndWait(q);
                if (q.se != null) {
                    q.se.fillInStackTrace();
                    throw q.se;
                }
            }
        }
        
        @Override
        public SVGDocument getBrokenLinkDocument(final Element e, final String url, final String msg) {
            if (EventQueue.isDispatchThread()) {
                return this.userAgent.getBrokenLinkDocument(e, url, msg);
            }
            class Query implements Runnable
            {
                SVGDocument doc;
                RuntimeException rex;
                
                Query() {
                    this.rex = null;
                }
                
                @Override
                public void run() {
                    try {
                        this.doc = BridgeUserAgentWrapper.this.userAgent.getBrokenLinkDocument(e, url, msg);
                    }
                    catch (final RuntimeException re) {
                        this.rex = re;
                    }
                }
            }
            final Query q = new Query();
            this.invokeAndWait(q);
            if (q.rex != null) {
                throw q.rex;
            }
            return q.doc;
        }
        
        protected void invokeAndWait(final Runnable r) {
            try {
                EventQueue.invokeAndWait(r);
            }
            catch (final Exception ex) {}
        }
        
        @Override
        public void loadDocument(final String url) {
            this.userAgent.loadDocument(url);
        }
        
        @Override
        public FontFamilyResolver getFontFamilyResolver() {
            return this.userAgent.getFontFamilyResolver();
        }
    }
    
    protected class BridgeUserAgent implements UserAgent
    {
        protected Map extensions;
        
        protected BridgeUserAgent() {
            this.extensions = new HashMap();
        }
        
        @Override
        public Dimension2D getViewportSize() {
            return JSVGComponent.this.getSize();
        }
        
        @Override
        public EventDispatcher getEventDispatcher() {
            return JSVGComponent.this.eventDispatcher;
        }
        
        public void displayError(final String message) {
            if (JSVGComponent.this.svgUserAgent != null) {
                JSVGComponent.this.svgUserAgent.displayError(message);
            }
        }
        
        @Override
        public void displayError(final Exception ex) {
            if (JSVGComponent.this.svgUserAgent != null) {
                JSVGComponent.this.svgUserAgent.displayError(ex);
            }
        }
        
        @Override
        public void displayMessage(final String message) {
            if (JSVGComponent.this.svgUserAgent != null) {
                JSVGComponent.this.svgUserAgent.displayMessage(message);
            }
        }
        
        @Override
        public void showAlert(final String message) {
            if (JSVGComponent.this.svgUserAgent != null) {
                JSVGComponent.this.svgUserAgent.showAlert(message);
                return;
            }
            JSVGComponent.this.showAlert(message);
        }
        
        @Override
        public String showPrompt(final String message) {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.showPrompt(message);
            }
            return JSVGComponent.this.showPrompt(message);
        }
        
        @Override
        public String showPrompt(final String message, final String defaultValue) {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.showPrompt(message, defaultValue);
            }
            return JSVGComponent.this.showPrompt(message, defaultValue);
        }
        
        @Override
        public boolean showConfirm(final String message) {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.showConfirm(message);
            }
            return JSVGComponent.this.showConfirm(message);
        }
        
        @Override
        public float getPixelUnitToMillimeter() {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getPixelUnitToMillimeter();
            }
            return 0.26458332f;
        }
        
        @Override
        public float getPixelToMM() {
            return this.getPixelUnitToMillimeter();
        }
        
        @Override
        public String getDefaultFontFamily() {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getDefaultFontFamily();
            }
            return "Arial, Helvetica, sans-serif";
        }
        
        @Override
        public float getMediumFontSize() {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getMediumFontSize();
            }
            return 228.59999f / (72.0f * this.getPixelUnitToMillimeter());
        }
        
        @Override
        public float getLighterFontWeight(final float f) {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getLighterFontWeight(f);
            }
            final int weight = (int)((f + 50.0f) / 100.0f) * 100;
            switch (weight) {
                case 100: {
                    return 100.0f;
                }
                case 200: {
                    return 100.0f;
                }
                case 300: {
                    return 200.0f;
                }
                case 400: {
                    return 300.0f;
                }
                case 500: {
                    return 400.0f;
                }
                case 600: {
                    return 400.0f;
                }
                case 700: {
                    return 400.0f;
                }
                case 800: {
                    return 400.0f;
                }
                case 900: {
                    return 400.0f;
                }
                default: {
                    throw new IllegalArgumentException("Bad Font Weight: " + f);
                }
            }
        }
        
        @Override
        public float getBolderFontWeight(final float f) {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getBolderFontWeight(f);
            }
            final int weight = (int)((f + 50.0f) / 100.0f) * 100;
            switch (weight) {
                case 100: {
                    return 600.0f;
                }
                case 200: {
                    return 600.0f;
                }
                case 300: {
                    return 600.0f;
                }
                case 400: {
                    return 600.0f;
                }
                case 500: {
                    return 600.0f;
                }
                case 600: {
                    return 700.0f;
                }
                case 700: {
                    return 800.0f;
                }
                case 800: {
                    return 900.0f;
                }
                case 900: {
                    return 900.0f;
                }
                default: {
                    throw new IllegalArgumentException("Bad Font Weight: " + f);
                }
            }
        }
        
        @Override
        public String getLanguages() {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getLanguages();
            }
            return "en";
        }
        
        @Override
        public String getUserStyleSheetURI() {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getUserStyleSheetURI();
            }
            return null;
        }
        
        @Override
        public void openLink(final SVGAElement elt) {
            final String show = XLinkSupport.getXLinkShow(elt);
            String href = elt.getHref().getAnimVal();
            if (show.equals("new")) {
                this.fireLinkActivatedEvent(elt, href);
                if (JSVGComponent.this.svgUserAgent != null) {
                    final String oldURI = JSVGComponent.this.svgDocument.getURL();
                    ParsedURL newURI = null;
                    if (elt.getOwnerDocument() != JSVGComponent.this.svgDocument) {
                        final SVGDocument doc = (SVGDocument)elt.getOwnerDocument();
                        href = new ParsedURL(doc.getURL(), href).toString();
                    }
                    newURI = new ParsedURL(oldURI, href);
                    href = newURI.toString();
                    JSVGComponent.this.svgUserAgent.openLink(href, true);
                }
                else {
                    JSVGComponent.this.loadSVGDocument(href);
                }
                return;
            }
            final ParsedURL newURI2 = new ParsedURL(((SVGDocument)elt.getOwnerDocument()).getURL(), href);
            href = newURI2.toString();
            if (JSVGComponent.this.svgDocument != null) {
                final ParsedURL oldURI2 = new ParsedURL(JSVGComponent.this.svgDocument.getURL());
                if (newURI2.sameFile(oldURI2)) {
                    final String s = newURI2.getRef();
                    if (JSVGComponent.this.fragmentIdentifier != s && (s == null || !s.equals(JSVGComponent.this.fragmentIdentifier))) {
                        JSVGComponent.this.fragmentIdentifier = s;
                        if (JSVGComponent.this.computeRenderingTransform()) {
                            JGVTComponent.this.scheduleGVTRendering();
                        }
                    }
                    this.fireLinkActivatedEvent(elt, href);
                    return;
                }
            }
            this.fireLinkActivatedEvent(elt, href);
            if (JSVGComponent.this.svgUserAgent != null) {
                JSVGComponent.this.svgUserAgent.openLink(href, false);
            }
            else {
                JSVGComponent.this.loadSVGDocument(href);
            }
        }
        
        protected void fireLinkActivatedEvent(final SVGAElement elt, final String href) {
            final Object[] ll = JSVGComponent.this.linkActivationListeners.toArray();
            if (ll.length > 0) {
                final LinkActivationEvent ev = new LinkActivationEvent(JSVGComponent.this, elt, href);
                for (final Object aLl : ll) {
                    final LinkActivationListener l = (LinkActivationListener)aLl;
                    l.linkActivated(ev);
                }
            }
        }
        
        @Override
        public void setSVGCursor(final Cursor cursor) {
            if (cursor != JSVGComponent.this.getCursor()) {
                JSVGComponent.this.setCursor(cursor);
            }
        }
        
        @Override
        public void setTextSelection(final Mark start, final Mark end) {
            JSVGComponent.this.select(start, end);
        }
        
        @Override
        public void deselectAll() {
            JSVGComponent.this.deselectAll();
        }
        
        @Override
        public String getXMLParserClassName() {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getXMLParserClassName();
            }
            return XMLResourceDescriptor.getXMLParserClassName();
        }
        
        @Override
        public boolean isXMLParserValidating() {
            return JSVGComponent.this.svgUserAgent != null && JSVGComponent.this.svgUserAgent.isXMLParserValidating();
        }
        
        @Override
        public AffineTransform getTransform() {
            return JSVGComponent.this.renderingTransform;
        }
        
        @Override
        public void setTransform(final AffineTransform at) {
            JSVGComponent.this.setRenderingTransform(at);
        }
        
        @Override
        public String getMedia() {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getMedia();
            }
            return "screen";
        }
        
        @Override
        public String getAlternateStyleSheet() {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getAlternateStyleSheet();
            }
            return null;
        }
        
        @Override
        public Point getClientAreaLocationOnScreen() {
            return JSVGComponent.this.getLocationOnScreen();
        }
        
        @Override
        public boolean hasFeature(final String s) {
            return JSVGComponent.FEATURES.contains(s);
        }
        
        @Override
        public boolean supportExtension(final String s) {
            return (JSVGComponent.this.svgUserAgent != null && JSVGComponent.this.svgUserAgent.supportExtension(s)) || this.extensions.containsKey(s);
        }
        
        @Override
        public void registerExtension(final BridgeExtension ext) {
            final Iterator i = ext.getImplementedExtensions();
            while (i.hasNext()) {
                this.extensions.put(i.next(), ext);
            }
        }
        
        @Override
        public void handleElement(final Element elt, final Object data) {
            if (JSVGComponent.this.svgUserAgent != null) {
                JSVGComponent.this.svgUserAgent.handleElement(elt, data);
            }
        }
        
        @Override
        public ScriptSecurity getScriptSecurity(final String scriptType, final ParsedURL scriptURL, final ParsedURL docURL) {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getScriptSecurity(scriptType, scriptURL, docURL);
            }
            return new DefaultScriptSecurity(scriptType, scriptURL, docURL);
        }
        
        @Override
        public void checkLoadScript(final String scriptType, final ParsedURL scriptURL, final ParsedURL docURL) throws SecurityException {
            if (JSVGComponent.this.svgUserAgent != null) {
                JSVGComponent.this.svgUserAgent.checkLoadScript(scriptType, scriptURL, docURL);
            }
            else {
                final ScriptSecurity s = this.getScriptSecurity(scriptType, scriptURL, docURL);
                if (s != null) {
                    s.checkLoadScript();
                }
            }
        }
        
        @Override
        public ExternalResourceSecurity getExternalResourceSecurity(final ParsedURL resourceURL, final ParsedURL docURL) {
            if (JSVGComponent.this.svgUserAgent != null) {
                return JSVGComponent.this.svgUserAgent.getExternalResourceSecurity(resourceURL, docURL);
            }
            return new RelaxedExternalResourceSecurity(resourceURL, docURL);
        }
        
        @Override
        public void checkLoadExternalResource(final ParsedURL resourceURL, final ParsedURL docURL) throws SecurityException {
            if (JSVGComponent.this.svgUserAgent != null) {
                JSVGComponent.this.svgUserAgent.checkLoadExternalResource(resourceURL, docURL);
            }
            else {
                final ExternalResourceSecurity s = this.getExternalResourceSecurity(resourceURL, docURL);
                if (s != null) {
                    s.checkLoadExternalResource();
                }
            }
        }
        
        @Override
        public SVGDocument getBrokenLinkDocument(final Element e, final String url, final String message) {
            final Class cls = JSVGComponent.class;
            final URL blURL = cls.getResource("resources/BrokenLink.svg");
            if (blURL == null) {
                throw new BridgeException(JSVGComponent.this.bridgeContext, e, "uri.image.broken", new Object[] { url, message });
            }
            final DocumentLoader loader = JSVGComponent.this.bridgeContext.getDocumentLoader();
            SVGDocument doc = null;
            try {
                doc = (SVGDocument)loader.loadDocument(blURL.toString());
                if (doc == null) {
                    return doc;
                }
                final DOMImplementation impl = SVGDOMImplementation.getDOMImplementation();
                doc = (SVGDocument)DOMUtilities.deepCloneDocument(doc, impl);
                final Element infoE = doc.getElementById("__More_About");
                if (infoE == null) {
                    return doc;
                }
                final Element titleE = doc.createElementNS("http://www.w3.org/2000/svg", "title");
                final String title = Messages.formatMessage("broken.link.title", null);
                titleE.appendChild(doc.createTextNode(title));
                final Element descE = doc.createElementNS("http://www.w3.org/2000/svg", "desc");
                descE.appendChild(doc.createTextNode(message));
                infoE.insertBefore(descE, infoE.getFirstChild());
                infoE.insertBefore(titleE, descE);
            }
            catch (final Exception ex) {
                throw new BridgeException(JSVGComponent.this.bridgeContext, e, ex, "uri.image.broken", new Object[] { url, message });
            }
            return doc;
        }
        
        @Override
        public void loadDocument(final String url) {
            JSVGComponent.this.loadSVGDocument(url);
        }
        
        @Override
        public FontFamilyResolver getFontFamilyResolver() {
            return DefaultFontFamilyResolver.SINGLETON;
        }
    }
}
