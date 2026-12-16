// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.awt.Stroke;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.Shape;
import org.apache.batik.swing.gvt.Overlay;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;
import org.apache.batik.swing.gvt.GVTTreeRendererEvent;
import org.apache.batik.swing.gvt.GVTTreeRendererAdapter;
import java.awt.geom.Point2D;
import java.awt.event.MouseEvent;
import javax.swing.event.MouseInputAdapter;
import org.apache.batik.swing.svg.SVGDocumentLoaderEvent;
import org.apache.batik.swing.svg.SVGDocumentLoaderAdapter;
import java.util.Locale;
import java.awt.geom.Dimension2D;
import org.w3c.dom.svg.SVGSVGElement;
import org.w3c.dom.svg.SVGDocument;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.AffineTransform;
import org.apache.batik.bridge.BridgeContext;
import org.w3c.dom.Element;
import org.apache.batik.bridge.ViewBox;
import java.util.List;
import org.apache.batik.gvt.CompositeGraphicsNode;
import org.apache.batik.gvt.CanvasGraphicsNode;
import org.apache.batik.gvt.GraphicsNode;
import java.awt.Component;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseListener;
import java.awt.Dimension;
import java.awt.event.ComponentListener;
import org.apache.batik.swing.svg.SVGDocumentLoaderListener;
import org.apache.batik.swing.gvt.GVTTreeRendererListener;
import java.awt.event.WindowListener;
import java.awt.Frame;
import org.apache.batik.swing.gvt.JGVTComponent;
import org.apache.batik.swing.JSVGCanvas;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import javax.swing.JDialog;

public class ThumbnailDialog extends JDialog
{
    protected static final String RESOURCES = "org.apache.batik.apps.svgbrowser.resources.ThumbnailDialog";
    protected static ResourceBundle bundle;
    protected static ResourceManager resources;
    protected JSVGCanvas svgCanvas;
    protected JGVTComponent svgThumbnailCanvas;
    protected boolean documentChanged;
    protected AreaOfInterestOverlay overlay;
    protected AreaOfInterestListener aoiListener;
    protected boolean interactionEnabled;
    
    public ThumbnailDialog(final Frame owner, final JSVGCanvas svgCanvas) {
        super(owner, ThumbnailDialog.resources.getString("Dialog.title"));
        this.interactionEnabled = true;
        this.addWindowListener(new ThumbnailListener());
        (this.svgCanvas = svgCanvas).addGVTTreeRendererListener(new ThumbnailGVTListener());
        svgCanvas.addSVGDocumentLoaderListener(new ThumbnailDocumentListener());
        svgCanvas.addComponentListener(new ThumbnailCanvasComponentListener());
        this.svgThumbnailCanvas = new JGVTComponent();
        this.overlay = new AreaOfInterestOverlay();
        this.svgThumbnailCanvas.getOverlays().add(this.overlay);
        this.svgThumbnailCanvas.setPreferredSize(new Dimension(150, 150));
        this.svgThumbnailCanvas.addComponentListener(new ThumbnailComponentListener());
        this.aoiListener = new AreaOfInterestListener();
        this.svgThumbnailCanvas.addMouseListener(this.aoiListener);
        this.svgThumbnailCanvas.addMouseMotionListener(this.aoiListener);
        this.getContentPane().add(this.svgThumbnailCanvas, "Center");
    }
    
    public void setInteractionEnabled(final boolean b) {
        if (b == this.interactionEnabled) {
            return;
        }
        this.interactionEnabled = b;
        if (b) {
            this.svgThumbnailCanvas.addMouseListener(this.aoiListener);
            this.svgThumbnailCanvas.addMouseMotionListener(this.aoiListener);
        }
        else {
            this.svgThumbnailCanvas.removeMouseListener(this.aoiListener);
            this.svgThumbnailCanvas.removeMouseMotionListener(this.aoiListener);
        }
    }
    
    public boolean getInteractionEnabled() {
        return this.interactionEnabled;
    }
    
    protected void updateThumbnailGraphicsNode() {
        this.svgThumbnailCanvas.setGraphicsNode(this.svgCanvas.getGraphicsNode());
        this.updateThumbnailRenderingTransform();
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
        gn = cgn.getChildren().get(0);
        if (!(gn instanceof CanvasGraphicsNode)) {
            return null;
        }
        return (CanvasGraphicsNode)gn;
    }
    
    protected void updateThumbnailRenderingTransform() {
        final SVGDocument svgDocument = this.svgCanvas.getSVGDocument();
        if (svgDocument != null) {
            final SVGSVGElement elt = svgDocument.getRootElement();
            final Dimension dim = this.svgThumbnailCanvas.getSize();
            final String viewBox = elt.getAttributeNS(null, "viewBox");
            AffineTransform Tx;
            if (viewBox.length() != 0) {
                final String aspectRatio = elt.getAttributeNS(null, "preserveAspectRatio");
                Tx = ViewBox.getPreserveAspectRatioTransform(elt, viewBox, aspectRatio, (float)dim.width, (float)dim.height, null);
            }
            else {
                final Dimension2D docSize = this.svgCanvas.getSVGDocumentSize();
                final double sx = dim.width / docSize.getWidth();
                final double sy = dim.height / docSize.getHeight();
                final double s = Math.min(sx, sy);
                Tx = AffineTransform.getScaleInstance(s, s);
            }
            final GraphicsNode gn = this.svgCanvas.getGraphicsNode();
            final CanvasGraphicsNode cgn = this.getCanvasGraphicsNode(gn);
            if (cgn != null) {
                final AffineTransform vTx = cgn.getViewingTransform();
                if (vTx != null && !vTx.isIdentity()) {
                    try {
                        final AffineTransform invVTx = vTx.createInverse();
                        Tx.concatenate(invVTx);
                    }
                    catch (final NoninvertibleTransformException ex) {}
                }
            }
            this.svgThumbnailCanvas.setRenderingTransform(Tx);
            this.overlay.synchronizeAreaOfInterest();
        }
    }
    
    static {
        ThumbnailDialog.bundle = ResourceBundle.getBundle("org.apache.batik.apps.svgbrowser.resources.ThumbnailDialog", Locale.getDefault());
        ThumbnailDialog.resources = new ResourceManager(ThumbnailDialog.bundle);
    }
    
    protected class ThumbnailDocumentListener extends SVGDocumentLoaderAdapter
    {
        @Override
        public void documentLoadingStarted(final SVGDocumentLoaderEvent e) {
            ThumbnailDialog.this.documentChanged = true;
        }
    }
    
    protected class AreaOfInterestListener extends MouseInputAdapter
    {
        protected int sx;
        protected int sy;
        protected boolean in;
        
        @Override
        public void mousePressed(final MouseEvent evt) {
            this.sx = evt.getX();
            this.sy = evt.getY();
            this.in = ThumbnailDialog.this.overlay.contains(this.sx, this.sy);
            ThumbnailDialog.this.overlay.setPaintingTransform(new AffineTransform());
        }
        
        @Override
        public void mouseDragged(final MouseEvent evt) {
            if (this.in) {
                final int dx = evt.getX() - this.sx;
                final int dy = evt.getY() - this.sy;
                ThumbnailDialog.this.overlay.setPaintingTransform(AffineTransform.getTranslateInstance(dx, dy));
                ThumbnailDialog.this.svgThumbnailCanvas.repaint();
            }
        }
        
        @Override
        public void mouseReleased(final MouseEvent evt) {
            if (this.in) {
                this.in = false;
                final int dx = evt.getX() - this.sx;
                final int dy = evt.getY() - this.sy;
                AffineTransform at = ThumbnailDialog.this.overlay.getOverlayTransform();
                final Point2D pt0 = new Point2D.Float(0.0f, 0.0f);
                final Point2D pt2 = new Point2D.Float((float)dx, (float)dy);
                try {
                    at.inverseTransform(pt0, pt0);
                    at.inverseTransform(pt2, pt2);
                    final double tx = pt0.getX() - pt2.getX();
                    final double ty = pt0.getY() - pt2.getY();
                    at = ThumbnailDialog.this.svgCanvas.getRenderingTransform();
                    at.preConcatenate(AffineTransform.getTranslateInstance(tx, ty));
                    ThumbnailDialog.this.svgCanvas.setRenderingTransform(at);
                }
                catch (final NoninvertibleTransformException ex) {}
            }
        }
    }
    
    protected class ThumbnailGVTListener extends GVTTreeRendererAdapter
    {
        @Override
        public void gvtRenderingCompleted(final GVTTreeRendererEvent e) {
            if (ThumbnailDialog.this.documentChanged) {
                ThumbnailDialog.this.updateThumbnailGraphicsNode();
                ThumbnailDialog.this.documentChanged = false;
            }
            else {
                ThumbnailDialog.this.overlay.synchronizeAreaOfInterest();
                ThumbnailDialog.this.svgThumbnailCanvas.repaint();
            }
        }
        
        @Override
        public void gvtRenderingCancelled(final GVTTreeRendererEvent e) {
            if (ThumbnailDialog.this.documentChanged) {
                ThumbnailDialog.this.svgThumbnailCanvas.setGraphicsNode(null);
                ThumbnailDialog.this.svgThumbnailCanvas.setRenderingTransform(new AffineTransform());
            }
        }
        
        @Override
        public void gvtRenderingFailed(final GVTTreeRendererEvent e) {
            if (ThumbnailDialog.this.documentChanged) {
                ThumbnailDialog.this.svgThumbnailCanvas.setGraphicsNode(null);
                ThumbnailDialog.this.svgThumbnailCanvas.setRenderingTransform(new AffineTransform());
            }
        }
    }
    
    protected class ThumbnailListener extends WindowAdapter
    {
        @Override
        public void windowOpened(final WindowEvent evt) {
            ThumbnailDialog.this.updateThumbnailGraphicsNode();
        }
    }
    
    protected class ThumbnailComponentListener extends ComponentAdapter
    {
        @Override
        public void componentResized(final ComponentEvent e) {
            ThumbnailDialog.this.updateThumbnailRenderingTransform();
        }
    }
    
    protected class ThumbnailCanvasComponentListener extends ComponentAdapter
    {
        @Override
        public void componentResized(final ComponentEvent e) {
            ThumbnailDialog.this.updateThumbnailRenderingTransform();
        }
    }
    
    protected class AreaOfInterestOverlay implements Overlay
    {
        protected Shape s;
        protected AffineTransform at;
        protected AffineTransform paintingTransform;
        
        protected AreaOfInterestOverlay() {
            this.paintingTransform = new AffineTransform();
        }
        
        public boolean contains(final int x, final int y) {
            return this.s != null && this.s.contains(x, y);
        }
        
        public AffineTransform getOverlayTransform() {
            return this.at;
        }
        
        public void setPaintingTransform(final AffineTransform rt) {
            this.paintingTransform = rt;
        }
        
        public AffineTransform getPaintingTransform() {
            return this.paintingTransform;
        }
        
        public void synchronizeAreaOfInterest() {
            this.paintingTransform = new AffineTransform();
            Dimension dim = ThumbnailDialog.this.svgCanvas.getSize();
            this.s = new Rectangle2D.Float(0.0f, 0.0f, (float)dim.width, (float)dim.height);
            try {
                (this.at = ThumbnailDialog.this.svgCanvas.getRenderingTransform().createInverse()).preConcatenate(ThumbnailDialog.this.svgThumbnailCanvas.getRenderingTransform());
                this.s = this.at.createTransformedShape(this.s);
            }
            catch (final NoninvertibleTransformException ex) {
                dim = ThumbnailDialog.this.svgThumbnailCanvas.getSize();
                this.s = new Rectangle2D.Float(0.0f, 0.0f, (float)dim.width, (float)dim.height);
            }
        }
        
        @Override
        public void paint(final Graphics g) {
            if (this.s != null) {
                final Graphics2D g2d = (Graphics2D)g;
                g2d.transform(this.paintingTransform);
                g2d.setColor(new Color(255, 255, 255, 128));
                g2d.fill(this.s);
                g2d.setColor(Color.black);
                g2d.setStroke(new BasicStroke());
                g2d.draw(this.s);
            }
        }
    }
}
