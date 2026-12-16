// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import org.apache.batik.bridge.NoLoadExternalResourceSecurity;
import org.apache.batik.bridge.EmbededExternalResourceSecurity;
import org.apache.batik.bridge.DefaultExternalResourceSecurity;
import org.apache.batik.bridge.RelaxedExternalResourceSecurity;
import org.apache.batik.bridge.ExternalResourceSecurity;
import org.apache.batik.bridge.EmbededScriptSecurity;
import org.apache.batik.bridge.DefaultScriptSecurity;
import org.apache.batik.bridge.RelaxedScriptSecurity;
import org.apache.batik.bridge.NoLoadScriptSecurity;
import org.apache.batik.bridge.ScriptSecurity;
import org.apache.batik.util.gui.JErrorPane;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import org.apache.batik.util.gui.MemoryMonitor;
import javax.swing.AbstractButton;
import org.apache.batik.anim.dom.SVGOMDocument;
import javax.swing.JRadioButtonMenuItem;
import org.apache.batik.dom.StyleSheetProcessingInstruction;
import javax.swing.ButtonGroup;
import java.io.Reader;
import java.io.InputStream;
import javax.swing.text.AttributeSet;
import org.apache.batik.xml.XMLUtilities;
import org.apache.batik.util.gui.xmleditor.XMLDocument;
import javax.swing.JScrollPane;
import java.awt.Font;
import org.apache.batik.util.gui.xmleditor.XMLTextEditor;
import org.apache.batik.transcoder.image.TIFFTranscoder;
import org.apache.batik.transcoder.image.PNGTranscoder;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.apache.batik.transcoder.image.ImageTranscoder;
import java.awt.image.BufferedImageOp;
import java.awt.Color;
import org.apache.batik.bridge.UpdateManager;
import java.io.OutputStream;
import org.w3c.dom.Element;
import java.awt.EventQueue;
import org.apache.batik.dom.util.DOMUtilities;
import java.io.Writer;
import org.apache.batik.transcoder.svg2svg.SVGTranscoder;
import java.io.OutputStreamWriter;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.awt.print.PrinterException;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.image.JPEGTranscoder;
import org.apache.batik.transcoder.print.PrintTranscoder;
import javax.swing.JComponent;
import java.util.LinkedList;
import java.util.List;
import org.apache.batik.util.gui.resource.JComponentModifier;
import java.awt.Rectangle;
import org.apache.batik.swing.svg.SVGFileFilter;
import java.net.MalformedURLException;
import javax.swing.filechooser.FileFilter;
import javax.swing.filechooser.FileSystemView;
import javax.swing.JFileChooser;
import java.io.FilenameFilter;
import java.awt.FileDialog;
import org.apache.batik.util.Platform;
import java.awt.Frame;
import javax.swing.JMenu;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import org.w3c.dom.Node;
import org.apache.batik.swing.gvt.Overlay;
import java.util.Locale;
import org.apache.batik.bridge.UpdateManagerEvent;
import org.apache.batik.swing.svg.LinkActivationEvent;
import org.apache.batik.swing.gvt.GVTTreeRendererEvent;
import org.apache.batik.swing.svg.SVGLoadEventDispatcherEvent;
import org.apache.batik.swing.svg.GVTTreeBuilderEvent;
import org.w3c.dom.Document;
import org.w3c.dom.css.ViewCSS;
import org.apache.batik.swing.svg.SVGDocumentLoaderEvent;
import org.apache.batik.util.gui.resource.MissingListenerException;
import org.apache.batik.util.Service;
import java.util.Iterator;
import org.apache.batik.swing.JSVGCanvas;
import javax.swing.JToolBar;
import javax.swing.JMenuBar;
import javax.swing.InputMap;
import java.awt.event.ActionListener;
import org.apache.batik.util.ParsedURL;
import java.io.IOException;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import java.awt.event.ComponentListener;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.MouseListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseMotionListener;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.MissingResourceException;
import javax.swing.BorderFactory;
import javax.swing.JSeparator;
import java.awt.Component;
import org.apache.batik.util.gui.resource.ToolBarFactory;
import java.awt.LayoutManager;
import java.awt.BorderLayout;
import org.apache.batik.util.gui.resource.MenuFactory;
import javax.swing.KeyStroke;
import javax.swing.Action;
import java.awt.Toolkit;
import java.awt.Dimension;
import java.awt.event.WindowListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;
import java.util.HashMap;
import java.util.Map;
import org.apache.batik.util.gui.LocationBar;
import org.apache.batik.ext.swing.JAffineTransformChooser;
import org.apache.batik.util.gui.URIChooser;
import org.w3c.dom.svg.SVGDocument;
import org.apache.batik.swing.svg.SVGUserAgent;
import java.io.File;
import javax.swing.JWindow;
import javax.swing.JPanel;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import java.util.Vector;
import java.awt.Cursor;
import org.apache.batik.bridge.UpdateManagerListener;
import org.apache.batik.swing.svg.LinkActivationListener;
import org.apache.batik.swing.gvt.GVTTreeRendererListener;
import org.apache.batik.swing.svg.SVGLoadEventDispatcherListener;
import org.apache.batik.swing.svg.GVTTreeBuilderListener;
import org.apache.batik.swing.svg.SVGDocumentLoaderListener;
import org.apache.batik.util.gui.resource.ActionMap;
import javax.swing.JFrame;

public class JSVGViewerFrame extends JFrame implements ActionMap, SVGDocumentLoaderListener, GVTTreeBuilderListener, SVGLoadEventDispatcherListener, GVTTreeRendererListener, LinkActivationListener, UpdateManagerListener
{
    private static String EOL;
    protected static boolean priorJDK1_4;
    protected static final String JDK_1_4_PRESENCE_TEST_CLASS = "java.util.logging.LoggingPermission";
    public static final String RESOURCES = "org.apache.batik.apps.svgbrowser.resources.GUI";
    public static final String ABOUT_ACTION = "AboutAction";
    public static final String OPEN_ACTION = "OpenAction";
    public static final String OPEN_LOCATION_ACTION = "OpenLocationAction";
    public static final String NEW_WINDOW_ACTION = "NewWindowAction";
    public static final String RELOAD_ACTION = "ReloadAction";
    public static final String SAVE_AS_ACTION = "SaveAsAction";
    public static final String BACK_ACTION = "BackAction";
    public static final String FORWARD_ACTION = "ForwardAction";
    public static final String FULL_SCREEN_ACTION = "FullScreenAction";
    public static final String PRINT_ACTION = "PrintAction";
    public static final String EXPORT_AS_JPG_ACTION = "ExportAsJPGAction";
    public static final String EXPORT_AS_PNG_ACTION = "ExportAsPNGAction";
    public static final String EXPORT_AS_TIFF_ACTION = "ExportAsTIFFAction";
    public static final String PREFERENCES_ACTION = "PreferencesAction";
    public static final String CLOSE_ACTION = "CloseAction";
    public static final String VIEW_SOURCE_ACTION = "ViewSourceAction";
    public static final String EXIT_ACTION = "ExitAction";
    public static final String RESET_TRANSFORM_ACTION = "ResetTransformAction";
    public static final String ZOOM_IN_ACTION = "ZoomInAction";
    public static final String ZOOM_OUT_ACTION = "ZoomOutAction";
    public static final String PREVIOUS_TRANSFORM_ACTION = "PreviousTransformAction";
    public static final String NEXT_TRANSFORM_ACTION = "NextTransformAction";
    public static final String USE_STYLESHEET_ACTION = "UseStylesheetAction";
    public static final String PLAY_ACTION = "PlayAction";
    public static final String PAUSE_ACTION = "PauseAction";
    public static final String STOP_ACTION = "StopAction";
    public static final String MONITOR_ACTION = "MonitorAction";
    public static final String DOM_VIEWER_ACTION = "DOMViewerAction";
    public static final String SET_TRANSFORM_ACTION = "SetTransformAction";
    public static final String FIND_DIALOG_ACTION = "FindDialogAction";
    public static final String THUMBNAIL_DIALOG_ACTION = "ThumbnailDialogAction";
    public static final String FLUSH_ACTION = "FlushAction";
    public static final String TOGGLE_DEBUGGER_ACTION = "ToggleDebuggerAction";
    public static final Cursor WAIT_CURSOR;
    public static final Cursor DEFAULT_CURSOR;
    public static final String PROPERTY_OS_NAME;
    public static final String PROPERTY_OS_NAME_DEFAULT;
    public static final String PROPERTY_OS_WINDOWS_PREFIX;
    protected static final String OPEN_TITLE = "Open.title";
    protected static Vector handlers;
    protected static SquiggleInputHandler defaultHandler;
    protected static ResourceBundle bundle;
    protected static ResourceManager resources;
    protected Application application;
    protected Canvas svgCanvas;
    protected JPanel svgCanvasPanel;
    protected JWindow window;
    protected static JFrame memoryMonitorFrame;
    protected File currentPath;
    protected File currentSavePath;
    protected BackAction backAction;
    protected ForwardAction forwardAction;
    protected PlayAction playAction;
    protected PauseAction pauseAction;
    protected StopAction stopAction;
    protected PreviousTransformAction previousTransformAction;
    protected NextTransformAction nextTransformAction;
    protected UseStylesheetAction useStylesheetAction;
    protected boolean debug;
    protected boolean autoAdjust;
    protected boolean managerStopped;
    protected SVGUserAgent userAgent;
    protected SVGDocument svgDocument;
    protected URIChooser uriChooser;
    protected DOMViewer domViewer;
    protected FindDialog findDialog;
    protected ThumbnailDialog thumbnailDialog;
    protected JAffineTransformChooser.Dialog transformDialog;
    protected LocationBar locationBar;
    protected StatusBar statusBar;
    protected String title;
    protected LocalHistory localHistory;
    protected TransformHistory transformHistory;
    protected String alternateStyleSheet;
    protected Debugger debugger;
    protected Map listeners;
    long time;
    
    public JSVGViewerFrame(final Application app) {
        this.currentPath = new File("");
        this.currentSavePath = new File("");
        this.backAction = new BackAction();
        this.forwardAction = new ForwardAction();
        this.playAction = new PlayAction();
        this.pauseAction = new PauseAction();
        this.stopAction = new StopAction();
        this.previousTransformAction = new PreviousTransformAction();
        this.nextTransformAction = new NextTransformAction();
        this.useStylesheetAction = new UseStylesheetAction();
        this.autoAdjust = true;
        this.userAgent = new UserAgent();
        this.transformHistory = new TransformHistory();
        this.listeners = new HashMap();
        this.application = app;
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(final WindowEvent e) {
                JSVGViewerFrame.this.application.closeJSVGViewerFrame(JSVGViewerFrame.this);
            }
        });
        this.svgCanvas = new Canvas(this.userAgent, true, true) {
            Dimension screenSize;
            
            {
                this.setMaximumSize(this.screenSize = Toolkit.getDefaultToolkit().getScreenSize());
            }
            
            @Override
            public Dimension getPreferredSize() {
                final Dimension s = super.getPreferredSize();
                if (s.width > this.screenSize.width) {
                    s.width = this.screenSize.width;
                }
                if (s.height > this.screenSize.height) {
                    s.height = this.screenSize.height;
                }
                return s;
            }
            
            @Override
            public void setMySize(final Dimension d) {
                this.setPreferredSize(d);
                this.invalidate();
                if (JSVGViewerFrame.this.autoAdjust) {
                    JSVGViewerFrame.this.setExtendedState(JSVGViewerFrame.this.getExtendedState() & 0xFFFFFFF9);
                    JSVGViewerFrame.this.pack();
                }
            }
            
            @Override
            public void setDisableInteractions(final boolean b) {
                super.setDisableInteractions(b);
                JSVGViewerFrame.this.listeners.get("SetTransformAction").setEnabled(!b);
                if (JSVGViewerFrame.this.thumbnailDialog != null) {
                    JSVGViewerFrame.this.thumbnailDialog.setInteractionEnabled(!b);
                }
            }
        };
        final javax.swing.ActionMap map = this.svgCanvas.getActionMap();
        map.put("FullScreenAction", new FullScreenAction());
        final InputMap imap = this.svgCanvas.getInputMap(0);
        KeyStroke key = KeyStroke.getKeyStroke(122, 0);
        imap.put(key, "FullScreenAction");
        this.svgCanvas.setDoubleBufferedRendering(true);
        this.listeners.put("AboutAction", new AboutAction());
        this.listeners.put("OpenAction", new OpenAction());
        this.listeners.put("OpenLocationAction", new OpenLocationAction());
        this.listeners.put("NewWindowAction", new NewWindowAction());
        this.listeners.put("ReloadAction", new ReloadAction());
        this.listeners.put("SaveAsAction", new SaveAsAction());
        this.listeners.put("BackAction", this.backAction);
        this.listeners.put("ForwardAction", this.forwardAction);
        this.listeners.put("PrintAction", new PrintAction());
        this.listeners.put("ExportAsJPGAction", new ExportAsJPGAction());
        this.listeners.put("ExportAsPNGAction", new ExportAsPNGAction());
        this.listeners.put("ExportAsTIFFAction", new ExportAsTIFFAction());
        this.listeners.put("PreferencesAction", new PreferencesAction());
        this.listeners.put("CloseAction", new CloseAction());
        this.listeners.put("ExitAction", this.application.createExitAction(this));
        this.listeners.put("ViewSourceAction", new ViewSourceAction());
        final javax.swing.ActionMap cMap = this.svgCanvas.getActionMap();
        this.listeners.put("ResetTransformAction", cMap.get("ResetTransform"));
        this.listeners.put("ZoomInAction", cMap.get("ZoomIn"));
        this.listeners.put("ZoomOutAction", cMap.get("ZoomOut"));
        this.listeners.put("PreviousTransformAction", this.previousTransformAction);
        key = KeyStroke.getKeyStroke(75, 128);
        imap.put(key, this.previousTransformAction);
        this.listeners.put("NextTransformAction", this.nextTransformAction);
        key = KeyStroke.getKeyStroke(76, 128);
        imap.put(key, this.nextTransformAction);
        this.listeners.put("UseStylesheetAction", this.useStylesheetAction);
        this.listeners.put("PlayAction", this.playAction);
        this.listeners.put("PauseAction", this.pauseAction);
        this.listeners.put("StopAction", this.stopAction);
        this.listeners.put("MonitorAction", new MonitorAction());
        this.listeners.put("DOMViewerAction", new DOMViewerAction());
        this.listeners.put("SetTransformAction", new SetTransformAction());
        this.listeners.put("FindDialogAction", new FindDialogAction());
        this.listeners.put("ThumbnailDialogAction", new ThumbnailDialogAction());
        this.listeners.put("FlushAction", new FlushAction());
        this.listeners.put("ToggleDebuggerAction", new ToggleDebuggerAction());
        JPanel p = null;
        try {
            final MenuFactory mf = new MenuFactory(JSVGViewerFrame.bundle, this);
            final JMenuBar mb = mf.createJMenuBar("MenuBar", this.application.getUISpecialization());
            this.setJMenuBar(mb);
            this.localHistory = new LocalHistory(mb, this);
            final String[] visitedURIs;
            final String[] uri = visitedURIs = this.application.getVisitedURIs();
            for (final String anUri : visitedURIs) {
                if (anUri != null && !"".equals(anUri)) {
                    this.localHistory.update(anUri);
                }
            }
            p = new JPanel(new BorderLayout());
            final ToolBarFactory tbf = new ToolBarFactory(JSVGViewerFrame.bundle, this);
            final JToolBar tb = tbf.createJToolBar("ToolBar");
            tb.setFloatable(false);
            this.getContentPane().add(p, "North");
            p.add(tb, "North");
            p.add(new JSeparator(), "Center");
            p.add(this.locationBar = new LocationBar(), "South");
            this.locationBar.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        }
        catch (final MissingResourceException e) {
            System.out.println(e.getMessage());
            System.exit(0);
        }
        (this.svgCanvasPanel = new JPanel(new BorderLayout())).setBorder(BorderFactory.createEtchedBorder());
        this.svgCanvasPanel.add(this.svgCanvas, "Center");
        p = new JPanel(new BorderLayout());
        p.add(this.svgCanvasPanel, "Center");
        p.add(this.statusBar = new StatusBar(), "South");
        this.getContentPane().add(p, "Center");
        this.svgCanvas.addSVGDocumentLoaderListener(this);
        this.svgCanvas.addGVTTreeBuilderListener(this);
        this.svgCanvas.addSVGLoadEventDispatcherListener(this);
        this.svgCanvas.addGVTTreeRendererListener(this);
        this.svgCanvas.addLinkActivationListener(this);
        this.svgCanvas.addUpdateManagerListener(this);
        this.svgCanvas.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(final MouseEvent e) {
                if (JSVGViewerFrame.this.svgDocument == null) {
                    JSVGViewerFrame.this.statusBar.setXPosition((float)e.getX());
                    JSVGViewerFrame.this.statusBar.setYPosition((float)e.getY());
                }
                else {
                    try {
                        AffineTransform at = JSVGViewerFrame.this.svgCanvas.getViewBoxTransform();
                        if (at != null) {
                            at = at.createInverse();
                            final Point2D p2d = at.transform(new Point2D.Float((float)e.getX(), (float)e.getY()), null);
                            JSVGViewerFrame.this.statusBar.setXPosition((float)p2d.getX());
                            JSVGViewerFrame.this.statusBar.setYPosition((float)p2d.getY());
                            return;
                        }
                    }
                    catch (final NoninvertibleTransformException ex) {}
                    JSVGViewerFrame.this.statusBar.setXPosition((float)e.getX());
                    JSVGViewerFrame.this.statusBar.setYPosition((float)e.getY());
                }
            }
        });
        this.svgCanvas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(final MouseEvent e) {
                final Dimension dim = JSVGViewerFrame.this.svgCanvas.getSize();
                if (JSVGViewerFrame.this.svgDocument == null) {
                    JSVGViewerFrame.this.statusBar.setWidth((float)dim.width);
                    JSVGViewerFrame.this.statusBar.setHeight((float)dim.height);
                }
                else {
                    try {
                        AffineTransform at = JSVGViewerFrame.this.svgCanvas.getViewBoxTransform();
                        if (at != null) {
                            at = at.createInverse();
                            final Point2D o = at.transform(new Point2D.Float(0.0f, 0.0f), null);
                            final Point2D p2d = at.transform(new Point2D.Float((float)dim.width, (float)dim.height), null);
                            JSVGViewerFrame.this.statusBar.setWidth((float)(p2d.getX() - o.getX()));
                            JSVGViewerFrame.this.statusBar.setHeight((float)(p2d.getY() - o.getY()));
                            return;
                        }
                    }
                    catch (final NoninvertibleTransformException ex) {}
                    JSVGViewerFrame.this.statusBar.setWidth((float)dim.width);
                    JSVGViewerFrame.this.statusBar.setHeight((float)dim.height);
                }
            }
        });
        this.svgCanvas.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(final ComponentEvent e) {
                final Dimension dim = JSVGViewerFrame.this.svgCanvas.getSize();
                if (JSVGViewerFrame.this.svgDocument == null) {
                    JSVGViewerFrame.this.statusBar.setWidth((float)dim.width);
                    JSVGViewerFrame.this.statusBar.setHeight((float)dim.height);
                }
                else {
                    try {
                        AffineTransform at = JSVGViewerFrame.this.svgCanvas.getViewBoxTransform();
                        if (at != null) {
                            at = at.createInverse();
                            final Point2D o = at.transform(new Point2D.Float(0.0f, 0.0f), null);
                            final Point2D p2d = at.transform(new Point2D.Float((float)dim.width, (float)dim.height), null);
                            JSVGViewerFrame.this.statusBar.setWidth((float)(p2d.getX() - o.getX()));
                            JSVGViewerFrame.this.statusBar.setHeight((float)(p2d.getY() - o.getY()));
                            return;
                        }
                    }
                    catch (final NoninvertibleTransformException ex) {}
                    JSVGViewerFrame.this.statusBar.setWidth((float)dim.width);
                    JSVGViewerFrame.this.statusBar.setHeight((float)dim.height);
                }
            }
        });
        this.locationBar.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                String st = JSVGViewerFrame.this.locationBar.getText().trim();
                final int i = st.indexOf(35);
                String t = "";
                if (i != -1) {
                    t = st.substring(i + 1);
                    st = st.substring(0, i);
                }
                if (st.equals("")) {
                    return;
                }
                try {
                    final File f = new File(st);
                    if (f.exists()) {
                        if (f.isDirectory()) {
                            return;
                        }
                        try {
                            st = f.getCanonicalPath();
                            if (st.startsWith("/")) {
                                st = "file:" + st;
                            }
                            else {
                                st = "file:/" + st;
                            }
                        }
                        catch (final IOException ex) {}
                    }
                }
                catch (final SecurityException ex2) {}
                String fi = JSVGViewerFrame.this.svgCanvas.getFragmentIdentifier();
                if (JSVGViewerFrame.this.svgDocument != null) {
                    final ParsedURL docPURL = new ParsedURL(JSVGViewerFrame.this.svgDocument.getURL());
                    final ParsedURL purl = new ParsedURL(docPURL, st);
                    fi = ((fi == null) ? "" : fi);
                    if (docPURL.equals(purl) && t.equals(fi)) {
                        return;
                    }
                }
                if (t.length() != 0) {
                    st = st + '#' + t;
                }
                JSVGViewerFrame.this.locationBar.setText(st);
                JSVGViewerFrame.this.locationBar.addToHistory(st);
                JSVGViewerFrame.this.showSVGDocument(st);
            }
        });
    }
    
    @Override
    public void dispose() {
        this.hideDebugger();
        this.svgCanvas.dispose();
        super.dispose();
    }
    
    public void setDebug(final boolean b) {
        this.debug = b;
    }
    
    public void setAutoAdjust(final boolean b) {
        this.autoAdjust = b;
    }
    
    public JSVGCanvas getJSVGCanvas() {
        return this.svgCanvas;
    }
    
    private static File makeAbsolute(final File f) {
        if (!f.isAbsolute()) {
            return f.getAbsoluteFile();
        }
        return f;
    }
    
    public void showDebugger() {
        if (this.debugger == null && Debugger.isPresent) {
            (this.debugger = new Debugger(this, this.locationBar.getText())).initialize();
        }
    }
    
    public void hideDebugger() {
        if (this.debugger != null) {
            this.debugger.clearAllBreakpoints();
            this.debugger.go();
            this.debugger.dispose();
            this.debugger = null;
        }
    }
    
    public void showSVGDocument(final String uri) {
        try {
            final ParsedURL purl = new ParsedURL(uri);
            final SquiggleInputHandler handler = this.getInputHandler(purl);
            handler.handle(purl, this);
        }
        catch (final Exception e) {
            if (this.userAgent != null) {
                this.userAgent.displayError(e);
            }
        }
    }
    
    public SquiggleInputHandler getInputHandler(final ParsedURL purl) throws IOException {
        final Iterator iter = getHandlers().iterator();
        SquiggleInputHandler handler = null;
        while (iter.hasNext()) {
            final SquiggleInputHandler curHandler = iter.next();
            if (curHandler.accept(purl)) {
                handler = curHandler;
                break;
            }
        }
        if (handler == null) {
            handler = JSVGViewerFrame.defaultHandler;
        }
        return handler;
    }
    
    protected static Vector getHandlers() {
        if (JSVGViewerFrame.handlers != null) {
            return JSVGViewerFrame.handlers;
        }
        JSVGViewerFrame.handlers = new Vector();
        registerHandler(new SVGInputHandler());
        final Iterator iter = Service.providers(SquiggleInputHandler.class);
        while (iter.hasNext()) {
            final SquiggleInputHandler handler = iter.next();
            registerHandler(handler);
        }
        return JSVGViewerFrame.handlers;
    }
    
    public static synchronized void registerHandler(final SquiggleInputHandler handler) {
        final Vector handlers = getHandlers();
        handlers.addElement(handler);
    }
    
    @Override
    public Action getAction(final String key) throws MissingListenerException {
        final Action result = this.listeners.get(key);
        if (result == null) {
            throw new MissingListenerException("Can't find action.", "org.apache.batik.apps.svgbrowser.resources.GUI", key);
        }
        return result;
    }
    
    @Override
    public void documentLoadingStarted(final SVGDocumentLoaderEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.documentLoad");
        if (this.debug) {
            System.out.println(msg);
            this.time = System.currentTimeMillis();
        }
        this.statusBar.setMainMessage(msg);
        this.stopAction.update(true);
        this.svgCanvas.setCursor(JSVGViewerFrame.WAIT_CURSOR);
    }
    
    @Override
    public void documentLoadingCompleted(final SVGDocumentLoaderEvent e) {
        if (this.debug) {
            System.out.print(JSVGViewerFrame.resources.getString("Message.documentLoadTime"));
            System.out.println(System.currentTimeMillis() - this.time + " ms");
        }
        this.setSVGDocument(e.getSVGDocument(), e.getSVGDocument().getURL(), e.getSVGDocument().getTitle());
    }
    
    public void setSVGDocument(final SVGDocument svgDocument, final String svgDocumentURL, final String svgDocumentTitle) {
        this.svgDocument = svgDocument;
        if (this.domViewer != null) {
            if (this.domViewer.isVisible() && svgDocument != null) {
                this.domViewer.setDocument(svgDocument, (ViewCSS)svgDocument.getDocumentElement());
            }
            else {
                this.domViewer.dispose();
                this.domViewer = null;
            }
        }
        this.stopAction.update(false);
        this.svgCanvas.setCursor(JSVGViewerFrame.DEFAULT_CURSOR);
        final String s = svgDocumentURL;
        this.locationBar.setText(s);
        if (this.debugger != null) {
            this.debugger.detach();
            this.debugger.setDocumentURL(s);
        }
        if (this.title == null) {
            this.title = this.getTitle();
        }
        final String dt = svgDocumentTitle;
        if (dt.length() != 0) {
            this.setTitle(this.title + ": " + dt);
        }
        else {
            int i = s.lastIndexOf("/");
            if (i == -1) {
                i = s.lastIndexOf("\\");
            }
            if (i == -1) {
                this.setTitle(this.title + ": " + s);
            }
            else {
                this.setTitle(this.title + ": " + s.substring(i + 1));
            }
        }
        this.localHistory.update(s);
        this.application.addVisitedURI(s);
        this.backAction.update();
        this.forwardAction.update();
        this.transformHistory = new TransformHistory();
        this.previousTransformAction.update();
        this.nextTransformAction.update();
        this.useStylesheetAction.update();
    }
    
    @Override
    public void documentLoadingCancelled(final SVGDocumentLoaderEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.documentCancelled");
        if (this.debug) {
            System.out.println(msg);
        }
        this.statusBar.setMainMessage("");
        this.statusBar.setMessage(msg);
        this.stopAction.update(false);
        this.svgCanvas.setCursor(JSVGViewerFrame.DEFAULT_CURSOR);
    }
    
    @Override
    public void documentLoadingFailed(final SVGDocumentLoaderEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.documentFailed");
        if (this.debug) {
            System.out.println(msg);
        }
        this.statusBar.setMainMessage("");
        this.statusBar.setMessage(msg);
        this.stopAction.update(false);
        this.svgCanvas.setCursor(JSVGViewerFrame.DEFAULT_CURSOR);
    }
    
    @Override
    public void gvtBuildStarted(final GVTTreeBuilderEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.treeBuild");
        if (this.debug) {
            System.out.println(msg);
            this.time = System.currentTimeMillis();
        }
        this.statusBar.setMainMessage(msg);
        this.stopAction.update(true);
        this.svgCanvas.setCursor(JSVGViewerFrame.WAIT_CURSOR);
    }
    
    @Override
    public void gvtBuildCompleted(final GVTTreeBuilderEvent e) {
        if (this.debug) {
            System.out.print(JSVGViewerFrame.resources.getString("Message.treeBuildTime"));
            System.out.println(System.currentTimeMillis() - this.time + " ms");
        }
        if (this.findDialog != null) {
            if (this.findDialog.isVisible()) {
                this.findDialog.setGraphicsNode(this.svgCanvas.getGraphicsNode());
            }
            else {
                this.findDialog.dispose();
                this.findDialog = null;
            }
        }
        this.stopAction.update(false);
        this.svgCanvas.setCursor(JSVGViewerFrame.DEFAULT_CURSOR);
        this.svgCanvas.setSelectionOverlayXORMode(this.application.isSelectionOverlayXORMode());
        this.svgCanvas.requestFocus();
        if (this.debugger != null) {
            this.debugger.attach();
        }
    }
    
    @Override
    public void gvtBuildCancelled(final GVTTreeBuilderEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.treeCancelled");
        if (this.debug) {
            System.out.println(msg);
        }
        this.statusBar.setMainMessage("");
        this.statusBar.setMessage(msg);
        this.stopAction.update(false);
        this.svgCanvas.setCursor(JSVGViewerFrame.DEFAULT_CURSOR);
        this.svgCanvas.setSelectionOverlayXORMode(this.application.isSelectionOverlayXORMode());
    }
    
    @Override
    public void gvtBuildFailed(final GVTTreeBuilderEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.treeFailed");
        if (this.debug) {
            System.out.println(msg);
        }
        this.statusBar.setMainMessage("");
        this.statusBar.setMessage(msg);
        this.stopAction.update(false);
        this.svgCanvas.setCursor(JSVGViewerFrame.DEFAULT_CURSOR);
        this.svgCanvas.setSelectionOverlayXORMode(this.application.isSelectionOverlayXORMode());
        if (this.autoAdjust) {
            this.pack();
        }
    }
    
    @Override
    public void svgLoadEventDispatchStarted(final SVGLoadEventDispatcherEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.onload");
        if (this.debug) {
            System.out.println(msg);
            this.time = System.currentTimeMillis();
        }
        this.stopAction.update(true);
        this.statusBar.setMainMessage(msg);
    }
    
    @Override
    public void svgLoadEventDispatchCompleted(final SVGLoadEventDispatcherEvent e) {
        if (this.debug) {
            System.out.print(JSVGViewerFrame.resources.getString("Message.onloadTime"));
            System.out.println(System.currentTimeMillis() - this.time + " ms");
        }
        this.stopAction.update(false);
        this.statusBar.setMainMessage("");
        this.statusBar.setMessage(JSVGViewerFrame.resources.getString("Message.done"));
    }
    
    @Override
    public void svgLoadEventDispatchCancelled(final SVGLoadEventDispatcherEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.onloadCancelled");
        if (this.debug) {
            System.out.println(msg);
        }
        this.stopAction.update(false);
        this.statusBar.setMainMessage("");
        this.statusBar.setMessage(msg);
    }
    
    @Override
    public void svgLoadEventDispatchFailed(final SVGLoadEventDispatcherEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.onloadFailed");
        if (this.debug) {
            System.out.println(msg);
        }
        this.stopAction.update(false);
        this.statusBar.setMainMessage("");
        this.statusBar.setMessage(msg);
    }
    
    @Override
    public void gvtRenderingPrepare(final GVTTreeRendererEvent e) {
        if (this.debug) {
            final String msg = JSVGViewerFrame.resources.getString("Message.treeRenderingPrep");
            System.out.println(msg);
            this.time = System.currentTimeMillis();
        }
        this.stopAction.update(true);
        this.svgCanvas.setCursor(JSVGViewerFrame.WAIT_CURSOR);
        this.statusBar.setMainMessage(JSVGViewerFrame.resources.getString("Message.treeRendering"));
    }
    
    @Override
    public void gvtRenderingStarted(final GVTTreeRendererEvent e) {
        if (this.debug) {
            String msg = JSVGViewerFrame.resources.getString("Message.treeRenderingPrepTime");
            System.out.print(msg);
            System.out.println(System.currentTimeMillis() - this.time + " ms");
            this.time = System.currentTimeMillis();
            msg = JSVGViewerFrame.resources.getString("Message.treeRenderingStart");
            System.out.println(msg);
        }
    }
    
    @Override
    public void gvtRenderingCompleted(final GVTTreeRendererEvent e) {
        if (this.debug) {
            final String msg = JSVGViewerFrame.resources.getString("Message.treeRenderingTime");
            System.out.print(msg);
            System.out.println(System.currentTimeMillis() - this.time + " ms");
        }
        this.statusBar.setMainMessage("");
        this.statusBar.setMessage(JSVGViewerFrame.resources.getString("Message.done"));
        if (!this.svgCanvas.isDynamic() || this.managerStopped) {
            this.stopAction.update(false);
        }
        this.svgCanvas.setCursor(JSVGViewerFrame.DEFAULT_CURSOR);
        this.transformHistory.update(this.svgCanvas.getRenderingTransform());
        this.previousTransformAction.update();
        this.nextTransformAction.update();
    }
    
    @Override
    public void gvtRenderingCancelled(final GVTTreeRendererEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.treeRenderingCancelled");
        if (this.debug) {
            System.out.println(msg);
        }
        this.statusBar.setMainMessage("");
        this.statusBar.setMessage(msg);
        if (!this.svgCanvas.isDynamic()) {
            this.stopAction.update(false);
        }
        this.svgCanvas.setCursor(JSVGViewerFrame.DEFAULT_CURSOR);
    }
    
    @Override
    public void gvtRenderingFailed(final GVTTreeRendererEvent e) {
        final String msg = JSVGViewerFrame.resources.getString("Message.treeRenderingFailed");
        if (this.debug) {
            System.out.println(msg);
        }
        this.statusBar.setMainMessage("");
        this.statusBar.setMessage(msg);
        if (!this.svgCanvas.isDynamic()) {
            this.stopAction.update(false);
        }
        this.svgCanvas.setCursor(JSVGViewerFrame.DEFAULT_CURSOR);
    }
    
    @Override
    public void linkActivated(final LinkActivationEvent e) {
        final String s = e.getReferencedURI();
        if (this.svgDocument != null) {
            final ParsedURL docURL = new ParsedURL(this.svgDocument.getURL());
            final ParsedURL url = new ParsedURL(docURL, s);
            if (!url.sameFile(docURL)) {
                return;
            }
            if (s.indexOf(35) != -1) {
                this.localHistory.update(s);
                this.locationBar.setText(s);
                if (this.debugger != null) {
                    this.debugger.detach();
                    this.debugger.setDocumentURL(s);
                }
                this.application.addVisitedURI(s);
                this.backAction.update();
                this.forwardAction.update();
                this.transformHistory = new TransformHistory();
                this.previousTransformAction.update();
                this.nextTransformAction.update();
            }
        }
    }
    
    @Override
    public void managerStarted(final UpdateManagerEvent e) {
        if (this.debug) {
            final String msg = JSVGViewerFrame.resources.getString("Message.updateManagerStarted");
            System.out.println(msg);
        }
        this.managerStopped = false;
        this.playAction.update(false);
        this.pauseAction.update(true);
        this.stopAction.update(true);
    }
    
    @Override
    public void managerSuspended(final UpdateManagerEvent e) {
        if (this.debug) {
            final String msg = JSVGViewerFrame.resources.getString("Message.updateManagerSuspended");
            System.out.println(msg);
        }
        this.playAction.update(true);
        this.pauseAction.update(false);
    }
    
    @Override
    public void managerResumed(final UpdateManagerEvent e) {
        if (this.debug) {
            final String msg = JSVGViewerFrame.resources.getString("Message.updateManagerResumed");
            System.out.println(msg);
        }
        this.playAction.update(false);
        this.pauseAction.update(true);
    }
    
    @Override
    public void managerStopped(final UpdateManagerEvent e) {
        if (this.debug) {
            final String msg = JSVGViewerFrame.resources.getString("Message.updateManagerStopped");
            System.out.println(msg);
        }
        this.managerStopped = true;
        this.playAction.update(false);
        this.pauseAction.update(false);
        this.stopAction.update(false);
    }
    
    @Override
    public void updateStarted(final UpdateManagerEvent e) {
    }
    
    @Override
    public void updateCompleted(final UpdateManagerEvent e) {
    }
    
    @Override
    public void updateFailed(final UpdateManagerEvent e) {
    }
    
    static {
        try {
            JSVGViewerFrame.EOL = System.getProperty("line.separator", "\n");
        }
        catch (final SecurityException e) {
            JSVGViewerFrame.EOL = "\n";
        }
        JSVGViewerFrame.priorJDK1_4 = true;
        try {
            Class.forName("java.util.logging.LoggingPermission");
            JSVGViewerFrame.priorJDK1_4 = false;
        }
        catch (final ClassNotFoundException ex) {}
        WAIT_CURSOR = new Cursor(3);
        DEFAULT_CURSOR = new Cursor(0);
        PROPERTY_OS_NAME = Resources.getString("JSVGViewerFrame.property.os.name");
        PROPERTY_OS_NAME_DEFAULT = Resources.getString("JSVGViewerFrame.property.os.name.default");
        PROPERTY_OS_WINDOWS_PREFIX = Resources.getString("JSVGViewerFrame.property.os.windows.prefix");
        JSVGViewerFrame.defaultHandler = new SVGInputHandler();
        JSVGViewerFrame.bundle = ResourceBundle.getBundle("org.apache.batik.apps.svgbrowser.resources.GUI", Locale.getDefault());
        JSVGViewerFrame.resources = new ResourceManager(JSVGViewerFrame.bundle);
    }
    
    protected class Canvas extends JSVGCanvas
    {
        public Canvas(final SVGUserAgent ua, final boolean eventsEnabled, final boolean selectableText) {
            super(ua, eventsEnabled, selectableText);
        }
        
        public Object getRhinoInterpreter() {
            if (this.bridgeContext == null) {
                return null;
            }
            return this.bridgeContext.getInterpreter("text/ecmascript");
        }
        
        protected class JSVGViewerDOMViewerController implements DOMViewerController
        {
            @Override
            public boolean canEdit() {
                return Canvas.this.getUpdateManager() != null;
            }
            
            @Override
            public ElementOverlayManager createSelectionManager() {
                if (this.canEdit()) {
                    return new ElementOverlayManager(Canvas.this);
                }
                return null;
            }
            
            @Override
            public Document getDocument() {
                return Canvas.this.svgDocument;
            }
            
            @Override
            public void performUpdate(final Runnable r) {
                if (this.canEdit()) {
                    Canvas.this.getUpdateManager().getUpdateRunnableQueue().invokeLater(r);
                }
                else {
                    r.run();
                }
            }
            
            @Override
            public void removeSelectionOverlay(final Overlay selectionOverlay) {
                Canvas.this.getOverlays().remove(selectionOverlay);
            }
            
            @Override
            public void selectNode(final Node node) {
                final DOMViewerAction dViewerAction = (DOMViewerAction)JSVGViewerFrame.this.getAction("DOMViewerAction");
                dViewerAction.openDOMViewer();
                JSVGViewerFrame.this.domViewer.selectNode(node);
            }
        }
    }
    
    protected static class Debugger
    {
        protected static boolean isPresent;
        protected static Class debuggerClass;
        protected static Class contextFactoryClass;
        protected static final int CLEAR_ALL_BREAKPOINTS_METHOD = 0;
        protected static final int GO_METHOD = 1;
        protected static final int SET_EXIT_ACTION_METHOD = 2;
        protected static final int ATTACH_TO_METHOD = 3;
        protected static final int DETACH_METHOD = 4;
        protected static final int DISPOSE_METHOD = 5;
        protected static final int GET_DEBUG_FRAME_METHOD = 6;
        protected static Constructor debuggerConstructor;
        protected static Method[] debuggerMethods;
        protected static Class rhinoInterpreterClass;
        protected static Method getContextFactoryMethod;
        protected Object debuggerInstance;
        protected JSVGViewerFrame svgFrame;
        
        public Debugger(final JSVGViewerFrame frame, final String url) {
            this.svgFrame = frame;
            try {
                this.debuggerInstance = Debugger.debuggerConstructor.newInstance("JavaScript Debugger - " + url);
            }
            catch (final IllegalAccessException iae) {
                throw new RuntimeException(iae.getMessage());
            }
            catch (final InvocationTargetException ite) {
                ite.printStackTrace();
                throw new RuntimeException(ite.getMessage());
            }
            catch (final InstantiationException ie) {
                throw new RuntimeException(ie.getMessage());
            }
        }
        
        public void setDocumentURL(final String url) {
            this.getDebugFrame().setTitle("JavaScript Debugger - " + url);
        }
        
        public void initialize() {
            final JFrame debugGui = this.getDebugFrame();
            final JMenuBar menuBar = debugGui.getJMenuBar();
            final JMenu menu = menuBar.getMenu(0);
            menu.getItem(0).setEnabled(false);
            menu.getItem(1).setEnabled(false);
            menu.getItem(3).setText(Resources.getString("Close.text"));
            menu.getItem(3).setAccelerator(KeyStroke.getKeyStroke(87, 128));
            debugGui.setSize(600, 460);
            debugGui.pack();
            this.setExitAction(new Runnable() {
                @Override
                public void run() {
                    Debugger.this.svgFrame.hideDebugger();
                }
            });
            final WindowAdapter wa = new WindowAdapter() {
                @Override
                public void windowClosing(final WindowEvent e) {
                    Debugger.this.svgFrame.hideDebugger();
                }
            };
            debugGui.addWindowListener(wa);
            debugGui.setVisible(true);
            this.attach();
        }
        
        public void attach() {
            final Object interpreter = this.svgFrame.svgCanvas.getRhinoInterpreter();
            if (interpreter != null) {
                this.attachTo(this.getContextFactory(interpreter));
            }
        }
        
        protected JFrame getDebugFrame() {
            try {
                return (JFrame)Debugger.debuggerMethods[6].invoke(this.debuggerInstance, (Object[])null);
            }
            catch (final InvocationTargetException ite) {
                throw new RuntimeException(ite.getMessage());
            }
            catch (final IllegalAccessException iae) {
                throw new RuntimeException(iae.getMessage());
            }
        }
        
        protected void setExitAction(final Runnable r) {
            try {
                Debugger.debuggerMethods[2].invoke(this.debuggerInstance, r);
            }
            catch (final InvocationTargetException ite) {
                throw new RuntimeException(ite.getMessage());
            }
            catch (final IllegalAccessException iae) {
                throw new RuntimeException(iae.getMessage());
            }
        }
        
        public void attachTo(final Object contextFactory) {
            try {
                Debugger.debuggerMethods[3].invoke(this.debuggerInstance, contextFactory);
            }
            catch (final InvocationTargetException ite) {
                throw new RuntimeException(ite.getMessage());
            }
            catch (final IllegalAccessException iae) {
                throw new RuntimeException(iae.getMessage());
            }
        }
        
        public void detach() {
            try {
                Debugger.debuggerMethods[4].invoke(this.debuggerInstance, (Object[])null);
            }
            catch (final InvocationTargetException ite) {
                throw new RuntimeException(ite.getMessage());
            }
            catch (final IllegalAccessException iae) {
                throw new RuntimeException(iae.getMessage());
            }
        }
        
        public void go() {
            try {
                Debugger.debuggerMethods[1].invoke(this.debuggerInstance, (Object[])null);
            }
            catch (final InvocationTargetException ite) {
                throw new RuntimeException(ite.getMessage());
            }
            catch (final IllegalAccessException iae) {
                throw new RuntimeException(iae.getMessage());
            }
        }
        
        public void clearAllBreakpoints() {
            try {
                Debugger.debuggerMethods[0].invoke(this.debuggerInstance, (Object[])null);
            }
            catch (final InvocationTargetException ite) {
                throw new RuntimeException(ite.getMessage());
            }
            catch (final IllegalAccessException iae) {
                throw new RuntimeException(iae.getMessage());
            }
        }
        
        public void dispose() {
            try {
                Debugger.debuggerMethods[5].invoke(this.debuggerInstance, (Object[])null);
            }
            catch (final InvocationTargetException ite) {
                throw new RuntimeException(ite.getMessage());
            }
            catch (final IllegalAccessException iae) {
                throw new RuntimeException(iae.getMessage());
            }
        }
        
        protected Object getContextFactory(final Object rhinoInterpreter) {
            try {
                return Debugger.getContextFactoryMethod.invoke(rhinoInterpreter, (Object[])null);
            }
            catch (final InvocationTargetException ite) {
                throw new RuntimeException(ite.getMessage());
            }
            catch (final IllegalAccessException iae) {
                throw new RuntimeException(iae.getMessage());
            }
        }
        
        static {
            try {
                final Class dc = Class.forName("org.mozilla.javascript.tools.debugger.Main");
                final Class cfc = Class.forName("org.mozilla.javascript.ContextFactory");
                Debugger.rhinoInterpreterClass = Class.forName("org.apache.batik.script.rhino.RhinoInterpreter");
                Debugger.debuggerConstructor = dc.getConstructor(String.class);
                Debugger.debuggerMethods = new Method[] { dc.getMethod("clearAllBreakpoints", (Class[])null), dc.getMethod("go", (Class[])null), dc.getMethod("setExitAction", Runnable.class), dc.getMethod("attachTo", cfc), dc.getMethod("detach", (Class[])null), dc.getMethod("dispose", (Class[])null), dc.getMethod("getDebugFrame", (Class[])null) };
                Debugger.getContextFactoryMethod = Debugger.rhinoInterpreterClass.getMethod("getContextFactory", (Class[])null);
                Debugger.debuggerClass = dc;
                Debugger.isPresent = true;
            }
            catch (final ClassNotFoundException cnfe) {}
            catch (final NoSuchMethodException nsme) {}
            catch (final SecurityException ex) {}
        }
    }
    
    public class AboutAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final AboutDialog dlg = new AboutDialog(JSVGViewerFrame.this);
            dlg.setSize(dlg.getPreferredSize());
            dlg.setLocationRelativeTo(JSVGViewerFrame.this);
            dlg.setVisible(true);
            dlg.toFront();
        }
    }
    
    public class OpenAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            File f = null;
            if (Platform.isOSX) {
                final FileDialog fileDialog = new FileDialog(JSVGViewerFrame.this, Resources.getString("Open.title"));
                fileDialog.setFilenameFilter(new FilenameFilter() {
                    @Override
                    public boolean accept(final File dir, final String name) {
                        for (final Object o : JSVGViewerFrame.getHandlers()) {
                            final SquiggleInputHandler handler = (SquiggleInputHandler)o;
                            if (handler.accept(new File(dir, name))) {
                                return true;
                            }
                        }
                        return false;
                    }
                });
                fileDialog.setVisible(true);
                final String filename = fileDialog.getFile();
                if (fileDialog != null) {
                    final String dirname = fileDialog.getDirectory();
                    f = new File(dirname, filename);
                }
            }
            else {
                JFileChooser fileChooser = null;
                final String os = System.getProperty(JSVGViewerFrame.PROPERTY_OS_NAME, JSVGViewerFrame.PROPERTY_OS_NAME_DEFAULT);
                final SecurityManager sm = System.getSecurityManager();
                if (JSVGViewerFrame.priorJDK1_4 && sm != null && os.indexOf(JSVGViewerFrame.PROPERTY_OS_WINDOWS_PREFIX) != -1) {
                    fileChooser = new JFileChooser(makeAbsolute(JSVGViewerFrame.this.currentPath), new WindowsAltFileSystemView());
                }
                else {
                    fileChooser = new JFileChooser(makeAbsolute(JSVGViewerFrame.this.currentPath));
                }
                fileChooser.setFileHidingEnabled(false);
                fileChooser.setFileSelectionMode(0);
                for (final Object o : JSVGViewerFrame.getHandlers()) {
                    final SquiggleInputHandler handler = (SquiggleInputHandler)o;
                    fileChooser.addChoosableFileFilter(new SquiggleInputHandlerFilter(handler));
                }
                final int choice = fileChooser.showOpenDialog(JSVGViewerFrame.this);
                if (choice == 0) {
                    f = fileChooser.getSelectedFile();
                    JSVGViewerFrame.this.currentPath = f;
                }
            }
            if (f != null) {
                try {
                    final String furl = f.toURI().toURL().toString();
                    JSVGViewerFrame.this.showSVGDocument(furl);
                }
                catch (final MalformedURLException ex) {
                    if (JSVGViewerFrame.this.userAgent != null) {
                        JSVGViewerFrame.this.userAgent.displayError(ex);
                    }
                }
            }
        }
    }
    
    public class OpenLocationAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.uriChooser == null) {
                (JSVGViewerFrame.this.uriChooser = new URIChooser(JSVGViewerFrame.this)).setFileFilter(new SVGFileFilter());
                JSVGViewerFrame.this.uriChooser.pack();
                final Rectangle fr = JSVGViewerFrame.this.getBounds();
                final Dimension sd = JSVGViewerFrame.this.uriChooser.getSize();
                JSVGViewerFrame.this.uriChooser.setLocation(fr.x + (fr.width - sd.width) / 2, fr.y + (fr.height - sd.height) / 2);
            }
            if (JSVGViewerFrame.this.uriChooser.showDialog() == 0) {
                String s = JSVGViewerFrame.this.uriChooser.getText();
                if (s == null) {
                    return;
                }
                final int i = s.indexOf(35);
                String t = "";
                if (i != -1) {
                    t = s.substring(i + 1);
                    s = s.substring(0, i);
                }
                if (!s.equals("")) {
                    final File f = new File(s);
                    if (f.exists()) {
                        if (f.isDirectory()) {
                            s = null;
                        }
                        else {
                            try {
                                s = f.getCanonicalPath();
                                if (s.startsWith("/")) {
                                    s = "file:" + s;
                                }
                                else {
                                    s = "file:/" + s;
                                }
                            }
                            catch (final IOException ex) {}
                        }
                    }
                    if (s != null) {
                        if (JSVGViewerFrame.this.svgDocument != null) {
                            final ParsedURL docPURL = new ParsedURL(JSVGViewerFrame.this.svgDocument.getURL());
                            final ParsedURL purl = new ParsedURL(docPURL, s);
                            final String fi = JSVGViewerFrame.this.svgCanvas.getFragmentIdentifier();
                            if (docPURL.equals(purl) && t.equals(fi)) {
                                return;
                            }
                        }
                        if (t.length() != 0) {
                            s = s + '#' + t;
                        }
                        JSVGViewerFrame.this.showSVGDocument(s);
                    }
                }
            }
        }
    }
    
    public class NewWindowAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final JSVGViewerFrame vf = JSVGViewerFrame.this.application.createAndShowJSVGViewerFrame();
            vf.autoAdjust = JSVGViewerFrame.this.autoAdjust;
            vf.debug = JSVGViewerFrame.this.debug;
            vf.svgCanvas.setProgressivePaint(JSVGViewerFrame.this.svgCanvas.getProgressivePaint());
            vf.svgCanvas.setDoubleBufferedRendering(JSVGViewerFrame.this.svgCanvas.getDoubleBufferedRendering());
        }
    }
    
    public class PreferencesAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            JSVGViewerFrame.this.application.showPreferenceDialog(JSVGViewerFrame.this);
        }
    }
    
    public class CloseAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            JSVGViewerFrame.this.application.closeJSVGViewerFrame(JSVGViewerFrame.this);
        }
    }
    
    public class ReloadAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if ((e.getModifiers() & 0x1) == 0x1) {
                JSVGViewerFrame.this.svgCanvas.flushImageCache();
            }
            if (JSVGViewerFrame.this.svgDocument != null) {
                JSVGViewerFrame.this.localHistory.reload();
            }
        }
    }
    
    public class BackAction extends AbstractAction implements JComponentModifier
    {
        List components;
        
        public BackAction() {
            this.components = new LinkedList();
        }
        
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.localHistory.canGoBack()) {
                JSVGViewerFrame.this.localHistory.back();
            }
        }
        
        @Override
        public void addJComponent(final JComponent c) {
            this.components.add(c);
            c.setEnabled(false);
        }
        
        protected void update() {
            final boolean b = JSVGViewerFrame.this.localHistory.canGoBack();
            for (final Object component : this.components) {
                ((JComponent)component).setEnabled(b);
            }
        }
    }
    
    public class ForwardAction extends AbstractAction implements JComponentModifier
    {
        List components;
        
        public ForwardAction() {
            this.components = new LinkedList();
        }
        
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.localHistory.canGoForward()) {
                JSVGViewerFrame.this.localHistory.forward();
            }
        }
        
        @Override
        public void addJComponent(final JComponent c) {
            this.components.add(c);
            c.setEnabled(false);
        }
        
        protected void update() {
            final boolean b = JSVGViewerFrame.this.localHistory.canGoForward();
            for (final Object component : this.components) {
                ((JComponent)component).setEnabled(b);
            }
        }
    }
    
    public class PrintAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.svgDocument != null) {
                final SVGDocument doc = JSVGViewerFrame.this.svgDocument;
                new Thread() {
                    @Override
                    public void run() {
                        String uri = doc.getURL();
                        final String fragment = JSVGViewerFrame.this.svgCanvas.getFragmentIdentifier();
                        if (fragment != null) {
                            uri = uri + '#' + fragment;
                        }
                        final PrintTranscoder pt = new PrintTranscoder();
                        if (JSVGViewerFrame.this.application.getXMLParserClassName() != null) {
                            pt.addTranscodingHint(JPEGTranscoder.KEY_XML_PARSER_CLASSNAME, JSVGViewerFrame.this.application.getXMLParserClassName());
                        }
                        pt.addTranscodingHint(PrintTranscoder.KEY_SHOW_PAGE_DIALOG, Boolean.TRUE);
                        pt.addTranscodingHint(PrintTranscoder.KEY_SHOW_PRINTER_DIALOG, Boolean.TRUE);
                        pt.transcode(new TranscoderInput(uri), null);
                        try {
                            pt.print();
                        }
                        catch (final PrinterException ex) {
                            JSVGViewerFrame.this.userAgent.displayError(ex);
                        }
                    }
                }.start();
            }
        }
    }
    
    public class SaveAsAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final JFileChooser fileChooser = new JFileChooser(makeAbsolute(JSVGViewerFrame.this.currentSavePath));
            fileChooser.setDialogTitle(JSVGViewerFrame.resources.getString("SaveAs.title"));
            fileChooser.setFileHidingEnabled(false);
            fileChooser.setFileSelectionMode(0);
            fileChooser.addChoosableFileFilter(new ImageFileFilter(".svg"));
            final int choice = fileChooser.showSaveDialog(JSVGViewerFrame.this);
            if (choice != 0) {
                return;
            }
            final File f = fileChooser.getSelectedFile();
            SVGOptionPanel sop = SVGOptionPanel.showDialog(JSVGViewerFrame.this);
            final boolean useXMLBase = sop.getUseXMLBase();
            final boolean prettyPrint = sop.getPrettyPrint();
            sop = null;
            final SVGDocument svgDoc = JSVGViewerFrame.this.svgCanvas.getSVGDocument();
            if (svgDoc == null) {
                return;
            }
            JSVGViewerFrame.this.statusBar.setMessage(JSVGViewerFrame.resources.getString("Message.saveAs"));
            JSVGViewerFrame.this.currentSavePath = f;
            OutputStreamWriter w = null;
            try {
                OutputStream tos = null;
                tos = new FileOutputStream(f);
                tos = new BufferedOutputStream(tos);
                w = new OutputStreamWriter(tos, "utf-8");
            }
            catch (final Exception ex) {
                JSVGViewerFrame.this.userAgent.displayError(ex);
                return;
            }
            final OutputStreamWriter writer = w;
            final Runnable doneRun = new Runnable() {
                @Override
                public void run() {
                    final String doneStr = JSVGViewerFrame.resources.getString("Message.done");
                    JSVGViewerFrame.this.statusBar.setMessage(doneStr);
                }
            };
            final Runnable r = new Runnable() {
                @Override
                public void run() {
                    try {
                        writer.write("<?xml version=\"1.0\" encoding=\"utf-8\"?>");
                        writer.write(JSVGViewerFrame.EOL);
                        final Node fc = svgDoc.getFirstChild();
                        if (fc.getNodeType() != 10) {
                            writer.write("<!DOCTYPE svg PUBLIC '");
                            writer.write("-//W3C//DTD SVG 1.0//EN");
                            writer.write("' '");
                            writer.write("http://www.w3.org/TR/2001/REC-SVG-20010904/DTD/svg10.dtd");
                            writer.write("'>");
                            writer.write(JSVGViewerFrame.EOL);
                            writer.write(JSVGViewerFrame.EOL);
                        }
                        final Element root = svgDoc.getRootElement();
                        boolean doXMLBase = useXMLBase;
                        if (root.hasAttributeNS("http://www.w3.org/XML/1998/namespace", "base")) {
                            doXMLBase = false;
                        }
                        if (doXMLBase) {
                            root.setAttributeNS("http://www.w3.org/XML/1998/namespace", "xml:base", svgDoc.getURL());
                        }
                        if (prettyPrint) {
                            final SVGTranscoder trans = new SVGTranscoder();
                            trans.transcode(new TranscoderInput(svgDoc), new TranscoderOutput(writer));
                        }
                        else {
                            DOMUtilities.writeDocument(svgDoc, writer);
                        }
                        writer.close();
                        if (doXMLBase) {
                            root.removeAttributeNS("http://www.w3.org/XML/1998/namespace", "xml:base");
                        }
                        if (EventQueue.isDispatchThread()) {
                            doneRun.run();
                        }
                        else {
                            EventQueue.invokeLater(doneRun);
                        }
                    }
                    catch (final Exception ex) {
                        JSVGViewerFrame.this.userAgent.displayError(ex);
                    }
                }
            };
            final UpdateManager um = JSVGViewerFrame.this.svgCanvas.getUpdateManager();
            if (um != null && um.isRunning()) {
                um.getUpdateRunnableQueue().invokeLater(r);
            }
            else {
                r.run();
            }
        }
    }
    
    public class ExportAsJPGAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final JFileChooser fileChooser = new JFileChooser(makeAbsolute(JSVGViewerFrame.this.currentSavePath));
            fileChooser.setDialogTitle(JSVGViewerFrame.resources.getString("ExportAsJPG.title"));
            fileChooser.setFileHidingEnabled(false);
            fileChooser.setFileSelectionMode(0);
            fileChooser.addChoosableFileFilter(new ImageFileFilter(".jpg"));
            final int choice = fileChooser.showSaveDialog(JSVGViewerFrame.this);
            if (choice == 0) {
                final float quality = JPEGOptionPanel.showDialog(JSVGViewerFrame.this);
                final File f = fileChooser.getSelectedFile();
                final BufferedImage buffer = JSVGViewerFrame.this.svgCanvas.getOffScreen();
                if (buffer != null) {
                    JSVGViewerFrame.this.statusBar.setMessage(JSVGViewerFrame.resources.getString("Message.exportAsJPG"));
                    final int w = buffer.getWidth();
                    final int h = buffer.getHeight();
                    final ImageTranscoder trans = new JPEGTranscoder();
                    if (JSVGViewerFrame.this.application.getXMLParserClassName() != null) {
                        trans.addTranscodingHint(JPEGTranscoder.KEY_XML_PARSER_CLASSNAME, JSVGViewerFrame.this.application.getXMLParserClassName());
                    }
                    trans.addTranscodingHint(JPEGTranscoder.KEY_QUALITY, quality);
                    final BufferedImage img = trans.createImage(w, h);
                    final Graphics2D g2d = img.createGraphics();
                    g2d.setColor(Color.white);
                    g2d.fillRect(0, 0, w, h);
                    g2d.drawImage(buffer, null, 0, 0);
                    new Thread() {
                        @Override
                        public void run() {
                            try {
                                JSVGViewerFrame.this.currentSavePath = f;
                                final OutputStream ostream = new BufferedOutputStream(new FileOutputStream(f));
                                trans.writeImage(img, new TranscoderOutput(ostream));
                                ostream.close();
                            }
                            catch (final Exception ex) {}
                            JSVGViewerFrame.this.statusBar.setMessage(JSVGViewerFrame.resources.getString("Message.done"));
                        }
                    }.start();
                }
            }
        }
    }
    
    public class ExportAsPNGAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final JFileChooser fileChooser = new JFileChooser(makeAbsolute(JSVGViewerFrame.this.currentSavePath));
            fileChooser.setDialogTitle(JSVGViewerFrame.resources.getString("ExportAsPNG.title"));
            fileChooser.setFileHidingEnabled(false);
            fileChooser.setFileSelectionMode(0);
            fileChooser.addChoosableFileFilter(new ImageFileFilter(".png"));
            final int choice = fileChooser.showSaveDialog(JSVGViewerFrame.this);
            if (choice == 0) {
                final boolean isIndexed = PNGOptionPanel.showDialog(JSVGViewerFrame.this);
                final File f = fileChooser.getSelectedFile();
                final BufferedImage buffer = JSVGViewerFrame.this.svgCanvas.getOffScreen();
                if (buffer != null) {
                    JSVGViewerFrame.this.statusBar.setMessage(JSVGViewerFrame.resources.getString("Message.exportAsPNG"));
                    final int w = buffer.getWidth();
                    final int h = buffer.getHeight();
                    final ImageTranscoder trans = new PNGTranscoder();
                    if (JSVGViewerFrame.this.application.getXMLParserClassName() != null) {
                        trans.addTranscodingHint(JPEGTranscoder.KEY_XML_PARSER_CLASSNAME, JSVGViewerFrame.this.application.getXMLParserClassName());
                    }
                    trans.addTranscodingHint(PNGTranscoder.KEY_FORCE_TRANSPARENT_WHITE, Boolean.TRUE);
                    if (isIndexed) {
                        trans.addTranscodingHint(PNGTranscoder.KEY_INDEXED, 8);
                    }
                    final BufferedImage img = trans.createImage(w, h);
                    final Graphics2D g2d = img.createGraphics();
                    g2d.drawImage(buffer, null, 0, 0);
                    new Thread() {
                        @Override
                        public void run() {
                            try {
                                JSVGViewerFrame.this.currentSavePath = f;
                                final OutputStream ostream = new BufferedOutputStream(new FileOutputStream(f));
                                trans.writeImage(img, new TranscoderOutput(ostream));
                                ostream.close();
                            }
                            catch (final Exception ex) {}
                            JSVGViewerFrame.this.statusBar.setMessage(JSVGViewerFrame.resources.getString("Message.done"));
                        }
                    }.start();
                }
            }
        }
    }
    
    public class ExportAsTIFFAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final JFileChooser fileChooser = new JFileChooser(makeAbsolute(JSVGViewerFrame.this.currentSavePath));
            fileChooser.setDialogTitle(JSVGViewerFrame.resources.getString("ExportAsTIFF.title"));
            fileChooser.setFileHidingEnabled(false);
            fileChooser.setFileSelectionMode(0);
            fileChooser.addChoosableFileFilter(new ImageFileFilter(".tiff"));
            final int choice = fileChooser.showSaveDialog(JSVGViewerFrame.this);
            if (choice == 0) {
                final File f = fileChooser.getSelectedFile();
                final BufferedImage buffer = JSVGViewerFrame.this.svgCanvas.getOffScreen();
                if (buffer != null) {
                    JSVGViewerFrame.this.statusBar.setMessage(JSVGViewerFrame.resources.getString("Message.exportAsTIFF"));
                    final int w = buffer.getWidth();
                    final int h = buffer.getHeight();
                    final ImageTranscoder trans = new TIFFTranscoder();
                    if (JSVGViewerFrame.this.application.getXMLParserClassName() != null) {
                        trans.addTranscodingHint(JPEGTranscoder.KEY_XML_PARSER_CLASSNAME, JSVGViewerFrame.this.application.getXMLParserClassName());
                    }
                    final BufferedImage img = trans.createImage(w, h);
                    final Graphics2D g2d = img.createGraphics();
                    g2d.drawImage(buffer, null, 0, 0);
                    new Thread() {
                        @Override
                        public void run() {
                            try {
                                JSVGViewerFrame.this.currentSavePath = f;
                                final OutputStream ostream = new BufferedOutputStream(new FileOutputStream(f));
                                trans.writeImage(img, new TranscoderOutput(ostream));
                                ostream.close();
                            }
                            catch (final Exception ex) {}
                            JSVGViewerFrame.this.statusBar.setMessage(JSVGViewerFrame.resources.getString("Message.done"));
                        }
                    }.start();
                }
            }
        }
    }
    
    public class ViewSourceAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.svgDocument == null) {
                return;
            }
            final ParsedURL u = new ParsedURL(JSVGViewerFrame.this.svgDocument.getURL());
            final JFrame fr = new JFrame(u.toString());
            fr.setSize(JSVGViewerFrame.resources.getInteger("ViewSource.width"), JSVGViewerFrame.resources.getInteger("ViewSource.height"));
            final XMLTextEditor ta = new XMLTextEditor();
            ta.setFont(new Font("monospaced", 0, 12));
            final JScrollPane scroll = new JScrollPane();
            scroll.getViewport().add(ta);
            scroll.setVerticalScrollBarPolicy(22);
            fr.getContentPane().add(scroll, "Center");
            new Thread() {
                @Override
                public void run() {
                    final char[] buffer = new char[4096];
                    try {
                        final javax.swing.text.Document doc = new XMLDocument();
                        final ParsedURL purl = new ParsedURL(JSVGViewerFrame.this.svgDocument.getURL());
                        final InputStream is = u.openStream(JSVGViewerFrame.this.getInputHandler(purl).getHandledMimeTypes());
                        final Reader in = XMLUtilities.createXMLDocumentReader(is);
                        int len;
                        while ((len = in.read(buffer, 0, buffer.length)) != -1) {
                            doc.insertString(doc.getLength(), new String(buffer, 0, len), null);
                        }
                        ta.setDocument(doc);
                        ta.setEditable(false);
                        fr.setVisible(true);
                    }
                    catch (final Exception ex) {
                        JSVGViewerFrame.this.userAgent.displayError(ex);
                    }
                }
            }.start();
        }
    }
    
    public class FlushAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            JSVGViewerFrame.this.svgCanvas.flush();
            JSVGViewerFrame.this.svgCanvas.setRenderingTransform(JSVGViewerFrame.this.svgCanvas.getRenderingTransform());
        }
    }
    
    public class ToggleDebuggerAction extends AbstractAction
    {
        public ToggleDebuggerAction() {
            super("Toggle Debugger Action");
        }
        
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.debugger == null) {
                JSVGViewerFrame.this.showDebugger();
            }
            else {
                JSVGViewerFrame.this.hideDebugger();
            }
        }
    }
    
    public class PreviousTransformAction extends AbstractAction implements JComponentModifier
    {
        List components;
        
        public PreviousTransformAction() {
            this.components = new LinkedList();
        }
        
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.transformHistory.canGoBack()) {
                JSVGViewerFrame.this.transformHistory.back();
                this.update();
                JSVGViewerFrame.this.nextTransformAction.update();
                JSVGViewerFrame.this.svgCanvas.setRenderingTransform(JSVGViewerFrame.this.transformHistory.currentTransform());
            }
        }
        
        @Override
        public void addJComponent(final JComponent c) {
            this.components.add(c);
            c.setEnabled(false);
        }
        
        protected void update() {
            final boolean b = JSVGViewerFrame.this.transformHistory.canGoBack();
            for (final Object component : this.components) {
                ((JComponent)component).setEnabled(b);
            }
        }
    }
    
    public class NextTransformAction extends AbstractAction implements JComponentModifier
    {
        List components;
        
        public NextTransformAction() {
            this.components = new LinkedList();
        }
        
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.transformHistory.canGoForward()) {
                JSVGViewerFrame.this.transformHistory.forward();
                this.update();
                JSVGViewerFrame.this.previousTransformAction.update();
                JSVGViewerFrame.this.svgCanvas.setRenderingTransform(JSVGViewerFrame.this.transformHistory.currentTransform());
            }
        }
        
        @Override
        public void addJComponent(final JComponent c) {
            this.components.add(c);
            c.setEnabled(false);
        }
        
        protected void update() {
            final boolean b = JSVGViewerFrame.this.transformHistory.canGoForward();
            for (final Object component : this.components) {
                ((JComponent)component).setEnabled(b);
            }
        }
    }
    
    public class UseStylesheetAction extends AbstractAction implements JComponentModifier
    {
        List components;
        
        public UseStylesheetAction() {
            this.components = new LinkedList();
        }
        
        @Override
        public void actionPerformed(final ActionEvent e) {
        }
        
        @Override
        public void addJComponent(final JComponent c) {
            this.components.add(c);
            c.setEnabled(false);
        }
        
        protected void update() {
            JSVGViewerFrame.this.alternateStyleSheet = null;
            final Iterator it = this.components.iterator();
            final SVGDocument doc = JSVGViewerFrame.this.svgCanvas.getSVGDocument();
            while (it.hasNext()) {
                final JComponent stylesheetMenu = it.next();
                stylesheetMenu.removeAll();
                stylesheetMenu.setEnabled(false);
                final ButtonGroup buttonGroup = new ButtonGroup();
                for (Node n = doc.getFirstChild(); n != null && n.getNodeType() != 1; n = n.getNextSibling()) {
                    if (n instanceof StyleSheetProcessingInstruction) {
                        final StyleSheetProcessingInstruction sspi = (StyleSheetProcessingInstruction)n;
                        final HashMap<String, String> attrs = sspi.getPseudoAttributes();
                        final String title = attrs.get("title");
                        final String alt = attrs.get("alternate");
                        if (title != null && "yes".equals(alt)) {
                            final JRadioButtonMenuItem button = new JRadioButtonMenuItem(title);
                            button.addActionListener(new ActionListener() {
                                @Override
                                public void actionPerformed(final ActionEvent e) {
                                    final SVGOMDocument doc = (SVGOMDocument)JSVGViewerFrame.this.svgCanvas.getSVGDocument();
                                    doc.clearViewCSS();
                                    JSVGViewerFrame.this.alternateStyleSheet = title;
                                    JSVGViewerFrame.this.svgCanvas.setSVGDocument(doc);
                                }
                            });
                            buttonGroup.add(button);
                            stylesheetMenu.add(button);
                            stylesheetMenu.setEnabled(true);
                        }
                    }
                }
            }
        }
    }
    
    public class PlayAction extends AbstractAction implements JComponentModifier
    {
        List components;
        
        public PlayAction() {
            this.components = new LinkedList();
        }
        
        @Override
        public void actionPerformed(final ActionEvent e) {
            JSVGViewerFrame.this.svgCanvas.resumeProcessing();
        }
        
        @Override
        public void addJComponent(final JComponent c) {
            this.components.add(c);
            c.setEnabled(false);
        }
        
        public void update(final boolean enabled) {
            for (final Object component : this.components) {
                ((JComponent)component).setEnabled(enabled);
            }
        }
    }
    
    public class PauseAction extends AbstractAction implements JComponentModifier
    {
        List components;
        
        public PauseAction() {
            this.components = new LinkedList();
        }
        
        @Override
        public void actionPerformed(final ActionEvent e) {
            JSVGViewerFrame.this.svgCanvas.suspendProcessing();
        }
        
        @Override
        public void addJComponent(final JComponent c) {
            this.components.add(c);
            c.setEnabled(false);
        }
        
        public void update(final boolean enabled) {
            for (final Object component : this.components) {
                ((JComponent)component).setEnabled(enabled);
            }
        }
    }
    
    public class StopAction extends AbstractAction implements JComponentModifier
    {
        List components;
        
        public StopAction() {
            this.components = new LinkedList();
        }
        
        @Override
        public void actionPerformed(final ActionEvent e) {
            JSVGViewerFrame.this.svgCanvas.stopProcessing();
        }
        
        @Override
        public void addJComponent(final JComponent c) {
            this.components.add(c);
            c.setEnabled(false);
        }
        
        public void update(final boolean enabled) {
            for (final Object component : this.components) {
                ((JComponent)component).setEnabled(enabled);
            }
        }
    }
    
    public class SetTransformAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.transformDialog == null) {
                JSVGViewerFrame.this.transformDialog = JAffineTransformChooser.createDialog(JSVGViewerFrame.this, JSVGViewerFrame.resources.getString("SetTransform.title"));
            }
            final AffineTransform txf = JSVGViewerFrame.this.transformDialog.showDialog();
            if (txf != null) {
                AffineTransform at = JSVGViewerFrame.this.svgCanvas.getRenderingTransform();
                if (at == null) {
                    at = new AffineTransform();
                }
                txf.concatenate(at);
                JSVGViewerFrame.this.svgCanvas.setRenderingTransform(txf);
            }
        }
    }
    
    public class MonitorAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.memoryMonitorFrame == null) {
                JSVGViewerFrame.memoryMonitorFrame = new MemoryMonitor();
                final Rectangle fr = JSVGViewerFrame.this.getBounds();
                final Dimension md = JSVGViewerFrame.memoryMonitorFrame.getSize();
                JSVGViewerFrame.memoryMonitorFrame.setLocation(fr.x + (fr.width - md.width) / 2, fr.y + (fr.height - md.height) / 2);
            }
            JSVGViewerFrame.memoryMonitorFrame.setVisible(true);
        }
    }
    
    public class FindDialogAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.findDialog == null) {
                (JSVGViewerFrame.this.findDialog = new FindDialog(JSVGViewerFrame.this, JSVGViewerFrame.this.svgCanvas)).setGraphicsNode(JSVGViewerFrame.this.svgCanvas.getGraphicsNode());
                JSVGViewerFrame.this.findDialog.pack();
                final Rectangle fr = JSVGViewerFrame.this.getBounds();
                final Dimension td = JSVGViewerFrame.this.findDialog.getSize();
                JSVGViewerFrame.this.findDialog.setLocation(fr.x + (fr.width - td.width) / 2, fr.y + (fr.height - td.height) / 2);
            }
            JSVGViewerFrame.this.findDialog.setVisible(true);
        }
    }
    
    public class ThumbnailDialogAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.thumbnailDialog == null) {
                (JSVGViewerFrame.this.thumbnailDialog = new ThumbnailDialog(JSVGViewerFrame.this, JSVGViewerFrame.this.svgCanvas)).pack();
                final Rectangle fr = JSVGViewerFrame.this.getBounds();
                final Dimension td = JSVGViewerFrame.this.thumbnailDialog.getSize();
                JSVGViewerFrame.this.thumbnailDialog.setLocation(fr.x + (fr.width - td.width) / 2, fr.y + (fr.height - td.height) / 2);
            }
            JSVGViewerFrame.this.thumbnailDialog.setInteractionEnabled(!JSVGViewerFrame.this.svgCanvas.getDisableInteractions());
            JSVGViewerFrame.this.thumbnailDialog.setVisible(true);
        }
    }
    
    public class FullScreenAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (JSVGViewerFrame.this.window == null || !JSVGViewerFrame.this.window.isVisible()) {
                if (JSVGViewerFrame.this.window == null) {
                    JSVGViewerFrame.this.window = new JWindow(JSVGViewerFrame.this);
                    final Dimension size = Toolkit.getDefaultToolkit().getScreenSize();
                    JSVGViewerFrame.this.window.setSize(size);
                }
                JSVGViewerFrame.this.svgCanvas.getParent().remove(JSVGViewerFrame.this.svgCanvas);
                JSVGViewerFrame.this.window.getContentPane().add(JSVGViewerFrame.this.svgCanvas);
                JSVGViewerFrame.this.window.setVisible(true);
                JSVGViewerFrame.this.window.toFront();
                JSVGViewerFrame.this.svgCanvas.requestFocus();
            }
            else {
                JSVGViewerFrame.this.svgCanvas.getParent().remove(JSVGViewerFrame.this.svgCanvas);
                JSVGViewerFrame.this.svgCanvasPanel.add(JSVGViewerFrame.this.svgCanvas, "Center");
                JSVGViewerFrame.this.window.setVisible(false);
            }
        }
    }
    
    public class DOMViewerAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            this.openDOMViewer();
        }
        
        public void openDOMViewer() {
            if (JSVGViewerFrame.this.domViewer == null || JSVGViewerFrame.this.domViewer.isDisplayable()) {
                JSVGViewerFrame.this.domViewer = new DOMViewer(JSVGViewerFrame.this.svgCanvas.new JSVGViewerDOMViewerController());
                final Rectangle fr = JSVGViewerFrame.this.getBounds();
                final Dimension td = JSVGViewerFrame.this.domViewer.getSize();
                JSVGViewerFrame.this.domViewer.setLocation(fr.x + (fr.width - td.width) / 2, fr.y + (fr.height - td.height) / 2);
            }
            JSVGViewerFrame.this.domViewer.setVisible(true);
        }
        
        public DOMViewer getDOMViewer() {
            return JSVGViewerFrame.this.domViewer;
        }
    }
    
    protected class UserAgent implements SVGUserAgent
    {
        @Override
        public void displayError(final String message) {
            if (JSVGViewerFrame.this.debug) {
                System.err.println(message);
            }
            final JOptionPane pane = new JOptionPane(message, 0);
            final JDialog dialog = pane.createDialog(JSVGViewerFrame.this, "ERROR");
            dialog.setModal(false);
            dialog.setVisible(true);
        }
        
        @Override
        public void displayError(final Exception ex) {
            if (JSVGViewerFrame.this.debug) {
                ex.printStackTrace();
            }
            final JErrorPane pane = new JErrorPane(ex, 0);
            final JDialog dialog = pane.createDialog(JSVGViewerFrame.this, "ERROR");
            dialog.setModal(false);
            dialog.setVisible(true);
        }
        
        @Override
        public void displayMessage(final String message) {
            JSVGViewerFrame.this.statusBar.setMessage(message);
        }
        
        @Override
        public void showAlert(final String message) {
            JSVGViewerFrame.this.svgCanvas.showAlert(message);
        }
        
        @Override
        public String showPrompt(final String message) {
            return JSVGViewerFrame.this.svgCanvas.showPrompt(message);
        }
        
        @Override
        public String showPrompt(final String message, final String defaultValue) {
            return JSVGViewerFrame.this.svgCanvas.showPrompt(message, defaultValue);
        }
        
        @Override
        public boolean showConfirm(final String message) {
            return JSVGViewerFrame.this.svgCanvas.showConfirm(message);
        }
        
        @Override
        public float getPixelUnitToMillimeter() {
            return 0.26458332f;
        }
        
        @Override
        public float getPixelToMM() {
            return this.getPixelUnitToMillimeter();
        }
        
        @Override
        public String getDefaultFontFamily() {
            return JSVGViewerFrame.this.application.getDefaultFontFamily();
        }
        
        @Override
        public float getMediumFontSize() {
            return 228.59999f / (72.0f * this.getPixelUnitToMillimeter());
        }
        
        @Override
        public float getLighterFontWeight(final float f) {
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
            return JSVGViewerFrame.this.application.getLanguages();
        }
        
        @Override
        public String getUserStyleSheetURI() {
            return JSVGViewerFrame.this.application.getUserStyleSheetURI();
        }
        
        @Override
        public String getXMLParserClassName() {
            return JSVGViewerFrame.this.application.getXMLParserClassName();
        }
        
        @Override
        public boolean isXMLParserValidating() {
            return JSVGViewerFrame.this.application.isXMLParserValidating();
        }
        
        @Override
        public String getMedia() {
            return JSVGViewerFrame.this.application.getMedia();
        }
        
        @Override
        public String getAlternateStyleSheet() {
            return JSVGViewerFrame.this.alternateStyleSheet;
        }
        
        @Override
        public void openLink(final String uri, final boolean newc) {
            if (newc) {
                JSVGViewerFrame.this.application.openLink(uri);
            }
            else {
                JSVGViewerFrame.this.showSVGDocument(uri);
            }
        }
        
        @Override
        public boolean supportExtension(final String s) {
            return false;
        }
        
        @Override
        public void handleElement(final Element elt, final Object data) {
        }
        
        @Override
        public ScriptSecurity getScriptSecurity(final String scriptType, final ParsedURL scriptURL, final ParsedURL docURL) {
            if (!JSVGViewerFrame.this.application.canLoadScriptType(scriptType)) {
                return new NoLoadScriptSecurity(scriptType);
            }
            switch (JSVGViewerFrame.this.application.getAllowedScriptOrigin()) {
                case 1: {
                    return new RelaxedScriptSecurity(scriptType, scriptURL, docURL);
                }
                case 2: {
                    return new DefaultScriptSecurity(scriptType, scriptURL, docURL);
                }
                case 4: {
                    return new EmbededScriptSecurity(scriptType, scriptURL, docURL);
                }
                default: {
                    return new NoLoadScriptSecurity(scriptType);
                }
            }
        }
        
        @Override
        public void checkLoadScript(final String scriptType, final ParsedURL scriptURL, final ParsedURL docURL) throws SecurityException {
            final ScriptSecurity s = this.getScriptSecurity(scriptType, scriptURL, docURL);
            if (s != null) {
                s.checkLoadScript();
            }
        }
        
        @Override
        public ExternalResourceSecurity getExternalResourceSecurity(final ParsedURL resourceURL, final ParsedURL docURL) {
            switch (JSVGViewerFrame.this.application.getAllowedExternalResourceOrigin()) {
                case 1: {
                    return new RelaxedExternalResourceSecurity(resourceURL, docURL);
                }
                case 2: {
                    return new DefaultExternalResourceSecurity(resourceURL, docURL);
                }
                case 4: {
                    return new EmbededExternalResourceSecurity(resourceURL);
                }
                default: {
                    return new NoLoadExternalResourceSecurity();
                }
            }
        }
        
        @Override
        public void checkLoadExternalResource(final ParsedURL resourceURL, final ParsedURL docURL) throws SecurityException {
            final ExternalResourceSecurity s = this.getExternalResourceSecurity(resourceURL, docURL);
            if (s != null) {
                s.checkLoadExternalResource();
            }
        }
    }
    
    protected static class ImageFileFilter extends FileFilter
    {
        protected String extension;
        
        public ImageFileFilter(final String extension) {
            this.extension = extension;
        }
        
        @Override
        public boolean accept(final File f) {
            boolean accept = false;
            String fileName = null;
            if (f != null) {
                if (f.isDirectory()) {
                    accept = true;
                }
                else {
                    fileName = f.getPath().toLowerCase();
                    if (fileName.endsWith(this.extension)) {
                        accept = true;
                    }
                }
            }
            return accept;
        }
        
        @Override
        public String getDescription() {
            return this.extension;
        }
    }
}
