// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;
import java.awt.Font;
import java.net.URLDecoder;
import java.util.StringTokenizer;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import org.apache.batik.util.XMLResourceDescriptor;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Action;
import java.util.Iterator;
import javax.swing.JOptionPane;
import java.io.IOException;
import java.io.Writer;
import java.io.FileWriter;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.apache.batik.util.ParsedURL;
import org.apache.batik.swing.JSVGCanvas;
import java.awt.Dimension;
import org.apache.batik.swing.gvt.GVTTreeRendererListener;
import org.apache.batik.swing.gvt.GVTTreeRendererEvent;
import org.apache.batik.swing.gvt.GVTTreeRendererAdapter;
import org.apache.batik.swing.svg.GVTTreeBuilderListener;
import org.apache.batik.swing.svg.GVTTreeBuilderEvent;
import org.apache.batik.swing.svg.GVTTreeBuilderAdapter;
import org.apache.batik.swing.svg.SVGDocumentLoaderListener;
import org.apache.batik.swing.svg.SVGDocumentLoaderEvent;
import org.apache.batik.swing.svg.SVGDocumentLoaderAdapter;
import java.awt.Component;
import javax.swing.JProgressBar;
import java.awt.BorderLayout;
import java.net.Authenticator;
import org.apache.batik.util.PreferenceManager;
import java.io.File;
import java.util.Locale;
import java.lang.reflect.Proxy;
import java.awt.Frame;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;
import org.apache.batik.util.Platform;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.batik.util.ApplicationSecurityEnforcer;
import java.util.Vector;
import javax.swing.ImageIcon;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;

public class Main implements Application
{
    public static final String UNKNOWN_SCRIPT_TYPE_LOAD_KEY_EXTENSION = ".load";
    public static final String PROPERTY_USER_HOME = "user.home";
    public static final String PROPERTY_JAVA_SECURITY_POLICY = "java.security.policy";
    public static final String BATIK_CONFIGURATION_SUBDIRECTORY = ".batik";
    public static final String SQUIGGLE_CONFIGURATION_FILE = "preferences.xml";
    public static final String SQUIGGLE_POLICY_FILE = "__svgbrowser.policy";
    public static final String POLICY_GRANT_SCRIPT_NETWORK_ACCESS = "grant {\n  permission java.net.SocketPermission \"*\", \"listen, connect, resolve, accept\";\n};\n\n";
    public static final String POLICY_GRANT_SCRIPT_FILE_ACCESS = "grant {\n  permission java.io.FilePermission \"<<ALL FILES>>\", \"read\";\n};\n\n";
    public static final String PREFERENCE_KEY_VISITED_URI_LIST = "preference.key.visited.uri.list";
    public static final String PREFERENCE_KEY_VISITED_URI_LIST_LENGTH = "preference.key.visited.uri.list.length";
    public static final String URI_SEPARATOR = " ";
    public static final String DEFAULT_DEFAULT_FONT_FAMILY = "Arial, Helvetica, sans-serif";
    public static final String SVG_INITIALIZATION = "resources/init.svg";
    protected String svgInitializationURI;
    public static final String RESOURCES = "org.apache.batik.apps.svgbrowser.resources.Main";
    public static final String SQUIGGLE_SECURITY_POLICY = "org/apache/batik/apps/svgbrowser/resources/svgbrowser.policy";
    protected static ResourceBundle bundle;
    protected static ResourceManager resources;
    protected static ImageIcon frameIcon;
    protected XMLPreferenceManager preferenceManager;
    public static final int MAX_VISITED_URIS = 10;
    protected Vector lastVisited;
    protected int maxVisitedURIs;
    protected String[] arguments;
    protected boolean overrideSecurityPolicy;
    protected ApplicationSecurityEnforcer securityEnforcer;
    protected Map handlers;
    protected List viewerFrames;
    protected PreferenceDialog preferenceDialog;
    protected String uiSpecialization;
    
    public static void main(final String[] args) {
        new Main(args);
    }
    
    public Main(final String[] args) {
        this.lastVisited = new Vector();
        this.maxVisitedURIs = 10;
        this.overrideSecurityPolicy = false;
        (this.handlers = new HashMap()).put("-font-size", new FontSizeHandler());
        this.viewerFrames = new LinkedList();
        this.arguments = args;
        if (Platform.isOSX) {
            this.uiSpecialization = "OSX";
            System.setProperty("apple.laf.useScreenMenuBar", "true");
            try {
                final Class Application = Class.forName("com.apple.eawt.Application");
                final Class ApplicationListener = Class.forName("com.apple.eawt.ApplicationListener");
                final Class ApplicationEvent = Class.forName("com.apple.eawt.ApplicationEvent");
                final Method getApplication = Application.getMethod("getApplication", (Class[])new Class[0]);
                final Method addApplicationListener = Application.getMethod("addApplicationListener", ApplicationListener);
                final Method setHandled = ApplicationEvent.getMethod("setHandled", Boolean.TYPE);
                final Method setEnabledPreferencesMenu = Application.getMethod("setEnabledPreferencesMenu", Boolean.TYPE);
                final InvocationHandler listenerHandler = new InvocationHandler() {
                    @Override
                    public Object invoke(final Object proxy, final Method method, final Object[] args) {
                        final String name = method.getName();
                        if (name.equals("handleAbout")) {
                            final JSVGViewerFrame relativeTo = Main.this.viewerFrames.get(0);
                            final AboutDialog dlg = new AboutDialog(relativeTo);
                            dlg.setSize(dlg.getPreferredSize());
                            dlg.setLocationRelativeTo(relativeTo);
                            dlg.setVisible(true);
                            dlg.toFront();
                        }
                        else if (name.equals("handlePreferences")) {
                            final JSVGViewerFrame relativeTo = Main.this.viewerFrames.get(0);
                            Main.this.showPreferenceDialog(relativeTo);
                        }
                        else if (!name.equals("handleQuit")) {
                            return null;
                        }
                        try {
                            setHandled.invoke(args[0], Boolean.TRUE);
                        }
                        catch (final Exception ex) {}
                        return null;
                    }
                };
                final Object application = getApplication.invoke(null, (Object[])null);
                setEnabledPreferencesMenu.invoke(application, Boolean.TRUE);
                final Object listener = Proxy.newProxyInstance(Main.class.getClassLoader(), new Class[] { ApplicationListener }, listenerHandler);
                addApplicationListener.invoke(application, listener);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
                this.uiSpecialization = null;
            }
        }
        final Map defaults = new HashMap(11);
        defaults.put("preference.key.languages", Locale.getDefault().getLanguage());
        defaults.put("preference.key.show.rendering", Boolean.FALSE);
        defaults.put("preference.key.auto.adjust.window", Boolean.TRUE);
        defaults.put("preference.key.selection.xor.mode", Boolean.FALSE);
        defaults.put("preference.key.enable.double.buffering", Boolean.TRUE);
        defaults.put("preference.key.show.debug.trace", Boolean.FALSE);
        defaults.put("preference.key.proxy.host", "");
        defaults.put("preference.key.proxy.port", "");
        defaults.put("preference.key.cssmedia", "screen");
        defaults.put("preference.key.default.font.family", "Arial, Helvetica, sans-serif");
        defaults.put("preference.key.is.xml.parser.validating", Boolean.FALSE);
        defaults.put("preference.key.enforce.secure.scripting", Boolean.TRUE);
        defaults.put("preference.key.grant.script.file.access", Boolean.FALSE);
        defaults.put("preference.key.grant.script.network.access", Boolean.FALSE);
        defaults.put("preference.key.load.java.script", Boolean.TRUE);
        defaults.put("preference.key.load.ecmascript", Boolean.TRUE);
        defaults.put("preference.key.allowed.script.origin", 2);
        defaults.put("preference.key.allowed.external.resource.origin", 1);
        defaults.put("preference.key.visited.uri.list", "");
        defaults.put("preference.key.visited.uri.list.length", 10);
        defaults.put("preference.key.animation.rate.limiting.mode", 1);
        defaults.put("preference.key.animation.rate.limiting.cpu", 0.75f);
        defaults.put("preference.key.animation.rate.limiting.fps", 10.0f);
        defaults.put("preference.key.user.stylesheet.enabled", Boolean.TRUE);
        this.securityEnforcer = new ApplicationSecurityEnforcer(this.getClass(), "org/apache/batik/apps/svgbrowser/resources/svgbrowser.policy");
        try {
            this.preferenceManager = new XMLPreferenceManager("preferences.xml", defaults);
            final String dir = System.getProperty("user.home");
            final File f = new File(dir, ".batik");
            f.mkdir();
            PreferenceManager.setPreferenceDirectory(f.getCanonicalPath());
            this.preferenceManager.load();
            this.setPreferences();
            this.initializeLastVisited();
            Authenticator.setDefault(new JAuthenticator());
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        final AboutDialog initDialog = new AboutDialog();
        ((BorderLayout)initDialog.getContentPane().getLayout()).setVgap(8);
        final JProgressBar pb = new JProgressBar(0, 3);
        initDialog.getContentPane().add(pb, "South");
        final Dimension ss = initDialog.getToolkit().getScreenSize();
        final Dimension ds = initDialog.getPreferredSize();
        initDialog.setLocation((ss.width - ds.width) / 2, (ss.height - ds.height) / 2);
        initDialog.setSize(ds);
        initDialog.setVisible(true);
        final JSVGViewerFrame v = new JSVGViewerFrame(this);
        final JSVGCanvas c = v.getJSVGCanvas();
        c.addSVGDocumentLoaderListener(new SVGDocumentLoaderAdapter() {
            @Override
            public void documentLoadingStarted(final SVGDocumentLoaderEvent e) {
                pb.setValue(1);
            }
            
            @Override
            public void documentLoadingCompleted(final SVGDocumentLoaderEvent e) {
                pb.setValue(2);
            }
        });
        c.addGVTTreeBuilderListener(new GVTTreeBuilderAdapter() {
            @Override
            public void gvtBuildCompleted(final GVTTreeBuilderEvent e) {
                pb.setValue(3);
            }
        });
        c.addGVTTreeRendererListener(new GVTTreeRendererAdapter() {
            @Override
            public void gvtRenderingCompleted(final GVTTreeRendererEvent e) {
                initDialog.dispose();
                v.dispose();
                System.gc();
                Main.this.run();
            }
        });
        c.setSize(100, 100);
        c.loadSVGDocument(this.svgInitializationURI = Main.class.getResource("resources/init.svg").toString());
    }
    
    public void installCustomPolicyFile() throws IOException {
        final String securityPolicyProperty = System.getProperty("java.security.policy");
        if (this.overrideSecurityPolicy || securityPolicyProperty == null || "".equals(securityPolicyProperty)) {
            final ParsedURL policyURL = new ParsedURL(this.securityEnforcer.getPolicyURL());
            final String dir = System.getProperty("user.home");
            final File batikConfigDir = new File(dir, ".batik");
            final File policyFile = new File(batikConfigDir, "__svgbrowser.policy");
            final Reader r = new BufferedReader(new InputStreamReader(policyURL.openStream()));
            final Writer w = new FileWriter(policyFile);
            final char[] buf = new char[1024];
            int n = 0;
            while ((n = r.read(buf, 0, buf.length)) != -1) {
                w.write(buf, 0, n);
            }
            r.close();
            final boolean grantScriptNetworkAccess = this.preferenceManager.getBoolean("preference.key.grant.script.network.access");
            final boolean grantScriptFileAccess = this.preferenceManager.getBoolean("preference.key.grant.script.file.access");
            if (grantScriptNetworkAccess) {
                w.write("grant {\n  permission java.net.SocketPermission \"*\", \"listen, connect, resolve, accept\";\n};\n\n");
            }
            if (grantScriptFileAccess) {
                w.write("grant {\n  permission java.io.FilePermission \"<<ALL FILES>>\", \"read\";\n};\n\n");
            }
            w.close();
            this.overrideSecurityPolicy = true;
            System.setProperty("java.security.policy", policyFile.toURI().toURL().toString());
        }
    }
    
    public void run() {
        try {
            int i;
            OptionHandler oh;
            for (i = 0; i < this.arguments.length; i = oh.handleOption(i), ++i) {
                oh = this.handlers.get(this.arguments[i]);
                if (oh == null) {
                    break;
                }
            }
            JSVGViewerFrame frame = this.createAndShowJSVGViewerFrame();
            while (i < this.arguments.length) {
                if (this.arguments[i].length() == 0) {
                    ++i;
                }
                else {
                    final File file = new File(this.arguments[i]);
                    String uri = null;
                    try {
                        if (file.canRead()) {
                            uri = file.toURI().toURL().toString();
                        }
                    }
                    catch (final SecurityException ex) {}
                    if (uri == null) {
                        uri = this.arguments[i];
                        ParsedURL purl = null;
                        purl = new ParsedURL(this.arguments[i]);
                        if (!purl.complete()) {
                            uri = null;
                        }
                    }
                    if (uri != null) {
                        if (frame == null) {
                            frame = this.createAndShowJSVGViewerFrame();
                        }
                        frame.showSVGDocument(uri);
                        frame = null;
                    }
                    else {
                        JOptionPane.showMessageDialog(frame, Main.resources.getString("Error.skipping.file") + this.arguments[i]);
                    }
                    ++i;
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
            this.printUsage();
        }
    }
    
    protected void printUsage() {
        System.out.println();
        System.out.println(Main.resources.getString("Command.header"));
        System.out.println(Main.resources.getString("Command.syntax"));
        System.out.println();
        System.out.println(Main.resources.getString("Command.options"));
        for (final Object o : this.handlers.keySet()) {
            final String s = (String)o;
            System.out.println(this.handlers.get(s).getDescription());
        }
    }
    
    @Override
    public JSVGViewerFrame createAndShowJSVGViewerFrame() {
        final JSVGViewerFrame mainFrame = new JSVGViewerFrame(this);
        mainFrame.setSize(Main.resources.getInteger("Frame.width"), Main.resources.getInteger("Frame.height"));
        mainFrame.setIconImage(Main.frameIcon.getImage());
        mainFrame.setTitle(Main.resources.getString("Frame.title"));
        mainFrame.setVisible(true);
        this.viewerFrames.add(mainFrame);
        this.setPreferences(mainFrame);
        return mainFrame;
    }
    
    @Override
    public void closeJSVGViewerFrame(final JSVGViewerFrame f) {
        f.getJSVGCanvas().stopProcessing();
        this.viewerFrames.remove(f);
        if (this.viewerFrames.size() == 0) {
            System.exit(0);
        }
        f.dispose();
    }
    
    @Override
    public Action createExitAction(final JSVGViewerFrame vf) {
        return new AbstractAction() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                System.exit(0);
            }
        };
    }
    
    @Override
    public void openLink(final String url) {
        final JSVGViewerFrame f = this.createAndShowJSVGViewerFrame();
        f.getJSVGCanvas().loadSVGDocument(url);
    }
    
    @Override
    public String getXMLParserClassName() {
        return XMLResourceDescriptor.getXMLParserClassName();
    }
    
    @Override
    public boolean isXMLParserValidating() {
        return this.preferenceManager.getBoolean("preference.key.is.xml.parser.validating");
    }
    
    @Override
    public void showPreferenceDialog(final JSVGViewerFrame f) {
        if (this.preferenceDialog == null) {
            this.preferenceDialog = new PreferenceDialog(f, this.preferenceManager);
        }
        if (this.preferenceDialog.showDialog() == 0) {
            try {
                this.preferenceManager.save();
                this.setPreferences();
            }
            catch (final Exception ex) {}
        }
    }
    
    private void setPreferences() throws IOException {
        for (final Object viewerFrame : this.viewerFrames) {
            this.setPreferences((JSVGViewerFrame)viewerFrame);
        }
        System.setProperty("proxyHost", this.preferenceManager.getString("preference.key.proxy.host"));
        System.setProperty("proxyPort", this.preferenceManager.getString("preference.key.proxy.port"));
        this.installCustomPolicyFile();
        this.securityEnforcer.enforceSecurity(this.preferenceManager.getBoolean("preference.key.enforce.secure.scripting"));
    }
    
    private void setPreferences(final JSVGViewerFrame vf) {
        final boolean db = this.preferenceManager.getBoolean("preference.key.enable.double.buffering");
        vf.getJSVGCanvas().setDoubleBufferedRendering(db);
        final boolean sr = this.preferenceManager.getBoolean("preference.key.show.rendering");
        vf.getJSVGCanvas().setProgressivePaint(sr);
        final boolean d = this.preferenceManager.getBoolean("preference.key.show.debug.trace");
        vf.setDebug(d);
        final boolean aa = this.preferenceManager.getBoolean("preference.key.auto.adjust.window");
        vf.setAutoAdjust(aa);
        final boolean dd = this.preferenceManager.getBoolean("preference.key.selection.xor.mode");
        vf.getJSVGCanvas().setSelectionOverlayXORMode(dd);
        int al = this.preferenceManager.getInteger("preference.key.animation.rate.limiting.mode");
        if (al < 0 || al > 2) {
            al = 1;
        }
        switch (al) {
            case 0: {
                vf.getJSVGCanvas().setAnimationLimitingNone();
                break;
            }
            case 1: {
                float pc = this.preferenceManager.getFloat("preference.key.animation.rate.limiting.cpu");
                if (pc <= 0.0f || pc > 1.0f) {
                    pc = 0.75f;
                }
                vf.getJSVGCanvas().setAnimationLimitingCPU(pc);
                break;
            }
            case 2: {
                float fps = this.preferenceManager.getFloat("preference.key.animation.rate.limiting.fps");
                if (fps <= 0.0f) {
                    fps = 10.0f;
                }
                vf.getJSVGCanvas().setAnimationLimitingFPS(fps);
                break;
            }
        }
    }
    
    @Override
    public String getLanguages() {
        final String s = this.preferenceManager.getString("preference.key.languages");
        return (s == null) ? Locale.getDefault().getLanguage() : s;
    }
    
    @Override
    public String getUserStyleSheetURI() {
        final boolean enabled = this.preferenceManager.getBoolean("preference.key.user.stylesheet.enabled");
        final String ssPath = this.preferenceManager.getString("preference.key.user.stylesheet");
        if (!enabled || ssPath.length() == 0) {
            return null;
        }
        try {
            final File f = new File(ssPath);
            if (f.exists()) {
                return f.toURI().toURL().toString();
            }
        }
        catch (final IOException ex) {}
        return ssPath;
    }
    
    @Override
    public String getDefaultFontFamily() {
        return this.preferenceManager.getString("preference.key.default.font.family");
    }
    
    @Override
    public String getMedia() {
        final String s = this.preferenceManager.getString("preference.key.cssmedia");
        return (s == null) ? "screen" : s;
    }
    
    @Override
    public boolean isSelectionOverlayXORMode() {
        return this.preferenceManager.getBoolean("preference.key.selection.xor.mode");
    }
    
    @Override
    public boolean canLoadScriptType(final String scriptType) {
        if ("text/ecmascript".equals(scriptType) || "application/ecmascript".equals(scriptType) || "text/javascript".equals(scriptType) || "application/javascript".equals(scriptType)) {
            return this.preferenceManager.getBoolean("preference.key.load.ecmascript");
        }
        if ("application/java-archive".equals(scriptType)) {
            return this.preferenceManager.getBoolean("preference.key.load.java.script");
        }
        return this.preferenceManager.getBoolean(scriptType + ".load");
    }
    
    @Override
    public int getAllowedScriptOrigin() {
        final int ret = this.preferenceManager.getInteger("preference.key.allowed.script.origin");
        return ret;
    }
    
    @Override
    public int getAllowedExternalResourceOrigin() {
        final int ret = this.preferenceManager.getInteger("preference.key.allowed.external.resource.origin");
        return ret;
    }
    
    @Override
    public void addVisitedURI(final String uri) {
        if (this.svgInitializationURI.equals(uri)) {
            return;
        }
        int maxVisitedURIs = this.preferenceManager.getInteger("preference.key.visited.uri.list.length");
        if (maxVisitedURIs < 0) {
            maxVisitedURIs = 0;
        }
        if (this.lastVisited.contains(uri)) {
            this.lastVisited.removeElement(uri);
        }
        while (this.lastVisited.size() > 0 && this.lastVisited.size() > maxVisitedURIs - 1) {
            this.lastVisited.removeElementAt(0);
        }
        if (maxVisitedURIs > 0) {
            this.lastVisited.addElement(uri);
        }
        final StringBuffer lastVisitedBuffer = new StringBuffer(this.lastVisited.size() * 8);
        for (final Object aLastVisited : this.lastVisited) {
            try {
                lastVisitedBuffer.append(URLEncoder.encode(aLastVisited.toString(), Charset.defaultCharset().name()));
            }
            catch (final UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
            lastVisitedBuffer.append(" ");
        }
        this.preferenceManager.setString("preference.key.visited.uri.list", lastVisitedBuffer.toString());
        try {
            this.preferenceManager.save();
        }
        catch (final Exception ex) {}
    }
    
    @Override
    public String[] getVisitedURIs() {
        final String[] visitedURIs = new String[this.lastVisited.size()];
        this.lastVisited.toArray(visitedURIs);
        return visitedURIs;
    }
    
    @Override
    public String getUISpecialization() {
        return this.uiSpecialization;
    }
    
    protected void initializeLastVisited() {
        final String lastVisitedStr = this.preferenceManager.getString("preference.key.visited.uri.list");
        final StringTokenizer st = new StringTokenizer(lastVisitedStr, " ");
        int n = st.countTokens();
        final int maxVisitedURIs = this.preferenceManager.getInteger("preference.key.visited.uri.list.length");
        if (n > maxVisitedURIs) {
            n = maxVisitedURIs;
        }
        for (int i = 0; i < n; ++i) {
            try {
                this.lastVisited.addElement(URLDecoder.decode(st.nextToken(), Charset.defaultCharset().name()));
            }
            catch (final UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    static {
        Main.bundle = ResourceBundle.getBundle("org.apache.batik.apps.svgbrowser.resources.Main", Locale.getDefault());
        Main.resources = new ResourceManager(Main.bundle);
        Main.frameIcon = new ImageIcon(Main.class.getResource(Main.resources.getString("Frame.icon")));
    }
    
    protected class FontSizeHandler implements OptionHandler
    {
        @Override
        public int handleOption(int i) {
            final int size = Integer.parseInt(Main.this.arguments[++i]);
            final Font font = new Font("Dialog", 0, size);
            final FontUIResource fontRes = new FontUIResource(font);
            UIManager.put("CheckBox.font", fontRes);
            UIManager.put("PopupMenu.font", fontRes);
            UIManager.put("TextPane.font", fontRes);
            UIManager.put("MenuItem.font", fontRes);
            UIManager.put("ComboBox.font", fontRes);
            UIManager.put("Button.font", fontRes);
            UIManager.put("Tree.font", fontRes);
            UIManager.put("ScrollPane.font", fontRes);
            UIManager.put("TabbedPane.font", fontRes);
            UIManager.put("EditorPane.font", fontRes);
            UIManager.put("TitledBorder.font", fontRes);
            UIManager.put("Menu.font", fontRes);
            UIManager.put("TextArea.font", fontRes);
            UIManager.put("OptionPane.font", fontRes);
            UIManager.put("DesktopIcon.font", fontRes);
            UIManager.put("MenuBar.font", fontRes);
            UIManager.put("ToolBar.font", fontRes);
            UIManager.put("RadioButton.font", fontRes);
            UIManager.put("RadioButtonMenuItem.font", fontRes);
            UIManager.put("ToggleButton.font", fontRes);
            UIManager.put("ToolTip.font", fontRes);
            UIManager.put("ProgressBar.font", fontRes);
            UIManager.put("TableHeader.font", fontRes);
            UIManager.put("Panel.font", fontRes);
            UIManager.put("List.font", fontRes);
            UIManager.put("ColorChooser.font", fontRes);
            UIManager.put("PasswordField.font", fontRes);
            UIManager.put("TextField.font", fontRes);
            UIManager.put("Table.font", fontRes);
            UIManager.put("Label.font", fontRes);
            UIManager.put("InternalFrameTitlePane.font", fontRes);
            UIManager.put("CheckBoxMenuItem.font", fontRes);
            return i;
        }
        
        @Override
        public String getDescription() {
            return Main.resources.getString("Command.font-size");
        }
    }
    
    protected interface OptionHandler
    {
        int handleOption(final int p0);
        
        String getDescription();
    }
}
