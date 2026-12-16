// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps;

import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import org.apache.xmlgraphics.java2d.color.ColorUtil;
import java.awt.color.ColorSpace;
import org.apache.xmlgraphics.java2d.color.ColorWithAlternatives;
import java.awt.Color;
import java.awt.geom.Rectangle2D;
import java.awt.geom.AffineTransform;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.xmlgraphics.util.DoubleFormatUtil;
import java.io.IOException;
import javax.xml.transform.stream.StreamSource;
import javax.xml.transform.Source;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.xmlgraphics.ps.dsc.ResourceTracker;
import java.util.Stack;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PSGenerator implements PSCommandMap
{
    public static final int DEFAULT_LANGUAGE_LEVEL = 3;
    @Deprecated
    public static final Object ATEND;
    public static final char LF = '\n';
    private static final String IDENTITY_H = "Identity-H";
    private Log log;
    private OutputStream out;
    private int psLevel;
    private boolean acrobatDownsample;
    private boolean commentsEnabled;
    private boolean compactMode;
    private PSCommandMap commandMap;
    private Stack<PSState> graphicsStateStack;
    private PSState currentState;
    private StringBuffer doubleBuffer;
    private StringBuffer tempBuffer;
    private boolean identityHEmbedded;
    private PSResource procsetCIDInitResource;
    private PSResource identityHCMapResource;
    private ResourceTracker resTracker;
    
    public PSGenerator(final OutputStream out) {
        this.log = LogFactory.getLog(this.getClass());
        this.psLevel = 3;
        this.commentsEnabled = true;
        this.compactMode = true;
        this.commandMap = PSProcSets.STD_COMMAND_MAP;
        this.graphicsStateStack = new Stack<PSState>();
        this.doubleBuffer = new StringBuffer(16);
        this.tempBuffer = new StringBuffer(256);
        this.resTracker = new ResourceTracker();
        this.out = out;
        this.resetGraphicsState();
    }
    
    public boolean isCompactMode() {
        return this.compactMode;
    }
    
    public void setCompactMode(final boolean value) {
        this.compactMode = value;
    }
    
    public boolean isCommentsEnabled() {
        return this.commentsEnabled;
    }
    
    public void setCommentsEnabled(final boolean value) {
        this.commentsEnabled = value;
    }
    
    private void resetGraphicsState() {
        if (!this.graphicsStateStack.isEmpty()) {
            throw new IllegalStateException("Graphics state stack should be empty at this point");
        }
        this.currentState = new PSState();
    }
    
    public OutputStream getOutputStream() {
        return this.out;
    }
    
    public int getPSLevel() {
        return this.psLevel;
    }
    
    public void setPSLevel(final int level) {
        this.psLevel = level;
    }
    
    public boolean isAcrobatDownsample() {
        return this.acrobatDownsample;
    }
    
    public void setAcrobatDownsample(final boolean b) {
        this.acrobatDownsample = b;
    }
    
    public Source resolveURI(final String uri) {
        return new StreamSource(uri);
    }
    
    public final void newLine() throws IOException {
        this.out.write(10);
    }
    
    public String formatDouble(final double value) {
        this.doubleBuffer.setLength(0);
        DoubleFormatUtil.formatDouble(value, 3, 3, this.doubleBuffer);
        return this.doubleBuffer.toString();
    }
    
    public String formatDouble5(final double value) {
        this.doubleBuffer.setLength(0);
        DoubleFormatUtil.formatDouble(value, 5, 5, this.doubleBuffer);
        return this.doubleBuffer.toString();
    }
    
    public void write(final String cmd) throws IOException {
        this.out.write(cmd.getBytes("US-ASCII"));
    }
    
    public void write(final int n) throws IOException {
        this.write(Integer.toString(n));
    }
    
    public void writeln(final String cmd) throws IOException {
        this.write(cmd);
        this.newLine();
    }
    
    public void commentln(final String comment) throws IOException {
        if (this.isCommentsEnabled()) {
            this.writeln(comment);
        }
    }
    
    @Override
    public String mapCommand(final String command) {
        if (this.isCompactMode()) {
            return this.commandMap.mapCommand(command);
        }
        return command;
    }
    
    public void writeByteArr(final byte[] cmd) throws IOException {
        this.out.write(cmd);
        this.newLine();
    }
    
    public void flush() throws IOException {
        this.out.flush();
    }
    
    public static final void escapeChar(final char c, final StringBuffer target) {
        switch (c) {
            case '\n': {
                target.append("\\n");
                break;
            }
            case '\r': {
                target.append("\\r");
                break;
            }
            case '\t': {
                target.append("\\t");
                break;
            }
            case '\b': {
                target.append("\\b");
                break;
            }
            case '\f': {
                target.append("\\f");
                break;
            }
            case '\\': {
                target.append("\\\\");
                break;
            }
            case '(': {
                target.append("\\(");
                break;
            }
            case ')': {
                target.append("\\)");
                break;
            }
            default: {
                if (c > '\u00ff') {
                    target.append('?');
                    break;
                }
                if (c < ' ' || c > '\u007f') {
                    target.append('\\');
                    target.append((char)(48 + (c >> 6)));
                    target.append((char)(48 + (c >> 3) % 8));
                    target.append((char)(48 + c % '\b'));
                    break;
                }
                target.append(c);
                break;
            }
        }
    }
    
    public static final String convertStringToDSC(final String text) {
        return convertStringToDSC(text, false);
    }
    
    public static final String convertRealToDSC(final float value) {
        return Float.toString(value);
    }
    
    public static final String convertStringToDSC(final String text, final boolean forceParentheses) {
        if (text == null || text.length() == 0) {
            return "()";
        }
        int initialSize = text.length();
        initialSize += initialSize / 2;
        final StringBuffer sb = new StringBuffer(initialSize);
        if (text.indexOf(32) >= 0 || forceParentheses) {
            sb.append('(');
            for (int i = 0; i < text.length(); ++i) {
                final char c = text.charAt(i);
                escapeChar(c, sb);
            }
            sb.append(')');
            return sb.toString();
        }
        for (int i = 0; i < text.length(); ++i) {
            final char c = text.charAt(i);
            escapeChar(c, sb);
        }
        return sb.toString();
    }
    
    public void writeDSCComment(final String name) throws IOException {
        this.writeln("%%" + name);
    }
    
    public void writeDSCComment(final String name, final Object param) throws IOException {
        this.writeDSCComment(name, new Object[] { param });
    }
    
    public void writeDSCComment(final String name, final Object[] params) throws IOException {
        this.tempBuffer.setLength(0);
        this.tempBuffer.append("%%");
        this.tempBuffer.append(name);
        if (params != null && params.length > 0) {
            this.tempBuffer.append(": ");
            for (int i = 0; i < params.length; ++i) {
                if (i > 0) {
                    this.tempBuffer.append(" ");
                }
                if (params[i] instanceof String) {
                    this.tempBuffer.append(convertStringToDSC((String)params[i]));
                }
                else if (params[i] == DSCConstants.ATEND) {
                    this.tempBuffer.append(DSCConstants.ATEND);
                }
                else if (params[i] instanceof Double) {
                    this.tempBuffer.append(this.formatDouble((double)params[i]));
                }
                else if (params[i] instanceof Number) {
                    this.tempBuffer.append(params[i].toString());
                }
                else if (params[i] instanceof Date) {
                    final DateFormat datef = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
                    this.tempBuffer.append(convertStringToDSC(datef.format((Date)params[i])));
                }
                else {
                    if (!(params[i] instanceof PSResource)) {
                        throw new IllegalArgumentException("Unsupported parameter type: " + params[i].getClass().getName());
                    }
                    this.tempBuffer.append(((PSResource)params[i]).getResourceSpecification());
                }
            }
        }
        this.writeln(this.tempBuffer.toString());
    }
    
    public void saveGraphicsState() throws IOException {
        this.writeln(this.mapCommand("gsave"));
        final PSState state = new PSState(this.currentState, false);
        this.graphicsStateStack.push(this.currentState);
        this.currentState = state;
    }
    
    public boolean restoreGraphicsState() throws IOException {
        if (this.graphicsStateStack.size() > 0) {
            this.writeln(this.mapCommand("grestore"));
            this.currentState = this.graphicsStateStack.pop();
            return true;
        }
        return false;
    }
    
    public PSState getCurrentState() {
        return this.currentState;
    }
    
    public void showPage() throws IOException {
        this.writeln("showpage");
        this.resetGraphicsState();
    }
    
    public void concatMatrix(final double a, final double b, final double c, final double d, final double e, final double f) throws IOException {
        final AffineTransform at = new AffineTransform(a, b, c, d, e, f);
        this.concatMatrix(at);
    }
    
    public void concatMatrix(final double[] matrix) throws IOException {
        this.concatMatrix(matrix[0], matrix[1], matrix[2], matrix[3], matrix[4], matrix[5]);
    }
    
    public String formatMatrix(final AffineTransform at) {
        final double[] matrix = new double[6];
        at.getMatrix(matrix);
        return "[" + this.formatDouble5(matrix[0]) + " " + this.formatDouble5(matrix[1]) + " " + this.formatDouble5(matrix[2]) + " " + this.formatDouble5(matrix[3]) + " " + this.formatDouble5(matrix[4]) + " " + this.formatDouble5(matrix[5]) + "]";
    }
    
    public void concatMatrix(final AffineTransform at) throws IOException {
        this.getCurrentState().concatMatrix(at);
        this.writeln(this.formatMatrix(at) + " " + this.mapCommand("concat"));
    }
    
    public String formatRectangleToArray(final Rectangle2D rect) {
        return "[" + this.formatDouble(rect.getX()) + " " + this.formatDouble(rect.getY()) + " " + this.formatDouble(rect.getWidth()) + " " + this.formatDouble(rect.getHeight()) + "]";
    }
    
    public void defineRect(final double x, final double y, final double w, final double h) throws IOException {
        this.writeln(this.formatDouble(x) + " " + this.formatDouble(y) + " " + this.formatDouble(w) + " " + this.formatDouble(h) + " re");
    }
    
    public void useLineCap(final int linecap) throws IOException {
        if (this.getCurrentState().useLineCap(linecap)) {
            this.writeln(linecap + " " + this.mapCommand("setlinecap"));
        }
    }
    
    public void useLineJoin(final int linejoin) throws IOException {
        if (this.getCurrentState().useLineJoin(linejoin)) {
            this.writeln(linejoin + " " + this.mapCommand("setlinejoin"));
        }
    }
    
    public void useMiterLimit(final float miterlimit) throws IOException {
        if (this.getCurrentState().useMiterLimit(miterlimit)) {
            this.writeln(miterlimit + " " + this.mapCommand("setmiterlimit"));
        }
    }
    
    public void useLineWidth(final double width) throws IOException {
        if (this.getCurrentState().useLineWidth(width)) {
            this.writeln(this.formatDouble(width) + " " + this.mapCommand("setlinewidth"));
        }
    }
    
    public void useDash(String pattern) throws IOException {
        if (pattern == null) {
            pattern = "[] 0";
        }
        if (this.getCurrentState().useDash(pattern)) {
            this.writeln(pattern + " " + this.mapCommand("setdash"));
        }
    }
    
    @Deprecated
    public void useRGBColor(final Color col) throws IOException {
        this.useColor(col);
    }
    
    public void useColor(final Color col) throws IOException {
        if (this.getCurrentState().useColor(col)) {
            this.writeln(this.convertColorToPS(col));
        }
    }
    
    private String convertColorToPS(final Color color) {
        final StringBuffer codeBuffer = new StringBuffer();
        boolean established = false;
        if (color instanceof ColorWithAlternatives) {
            final ColorWithAlternatives colExt = (ColorWithAlternatives)color;
            final Color[] alternativeColors;
            final Color[] alt = alternativeColors = colExt.getAlternativeColors();
            for (final Color col : alternativeColors) {
                established = this.establishColorFromColor(codeBuffer, col);
                if (established) {
                    break;
                }
            }
            if (this.log.isDebugEnabled() && alt.length > 0) {
                this.log.debug("None of the alternative colors are supported. Using fallback: " + color);
            }
        }
        if (!established) {
            established = this.establishColorFromColor(codeBuffer, color);
        }
        if (!established) {
            this.establishFallbackRGB(codeBuffer, color);
        }
        return codeBuffer.toString();
    }
    
    private boolean establishColorFromColor(final StringBuffer codeBuffer, final Color color) {
        final float[] comps = color.getColorComponents(null);
        if (color.getColorSpace().getType() == 9) {
            this.writeSetColor(codeBuffer, comps, "setcmykcolor");
            return true;
        }
        return false;
    }
    
    private void writeSetColor(final StringBuffer codeBuffer, final float[] comps, final String command) {
        for (int i = 0, c = comps.length; i < c; ++i) {
            if (i > 0) {
                codeBuffer.append(" ");
            }
            codeBuffer.append(this.formatDouble(comps[i]));
        }
        codeBuffer.append(" ").append(this.mapCommand(command));
    }
    
    private void establishFallbackRGB(final StringBuffer codeBuffer, final Color color) {
        float[] comps;
        if (color.getColorSpace().isCS_sRGB()) {
            comps = color.getColorComponents(null);
        }
        else {
            if (this.log.isDebugEnabled()) {
                this.log.debug("Converting color to sRGB as a fallback: " + color);
            }
            final ColorSpace sRGB = ColorSpace.getInstance(1000);
            comps = color.getColorComponents(sRGB, null);
        }
        assert comps.length == 3;
        final boolean gray = ColorUtil.isGray(color);
        if (gray) {
            comps = new float[] { comps[0] };
        }
        this.writeSetColor(codeBuffer, comps, gray ? "setgray" : "setrgbcolor");
    }
    
    public void useFont(final String name, final float size) throws IOException {
        if (this.getCurrentState().useFont(name, size)) {
            this.writeln(name + " " + this.formatDouble(size) + " F");
        }
    }
    
    public ResourceTracker getResourceTracker() {
        return this.resTracker;
    }
    
    public void setResourceTracker(final ResourceTracker resTracker) {
        this.resTracker = resTracker;
    }
    
    @Deprecated
    public void notifyStartNewPage() {
        this.getResourceTracker().notifyStartNewPage();
    }
    
    @Deprecated
    public void notifyResourceUsage(final PSResource res, final boolean needed) {
        this.getResourceTracker().notifyResourceUsageOnPage(res);
    }
    
    @Deprecated
    public void writeResources(final boolean pageLevel) throws IOException {
        this.getResourceTracker().writeResources(pageLevel, this);
    }
    
    @Deprecated
    public boolean isResourceSupplied(final PSResource res) {
        return this.getResourceTracker().isResourceSupplied(res);
    }
    
    public boolean embedIdentityH() throws IOException {
        if (this.identityHEmbedded) {
            return false;
        }
        this.resTracker.registerNeededResource(this.getProcsetCIDInitResource());
        this.writeDSCComment("BeginDocument", "Identity-H");
        final InputStream cmap = PSGenerator.class.getResourceAsStream("Identity-H");
        try {
            IOUtils.copyLarge(cmap, this.out);
        }
        finally {
            IOUtils.closeQuietly(cmap);
        }
        this.writeDSCComment("EndDocument");
        this.resTracker.registerSuppliedResource(this.getIdentityHCMapResource());
        return this.identityHEmbedded = true;
    }
    
    public PSResource getIdentityHCMapResource() {
        if (this.identityHCMapResource == null) {
            this.identityHCMapResource = new PSResource("cmap", "Identity-H");
        }
        return this.identityHCMapResource;
    }
    
    public PSResource getProcsetCIDInitResource() {
        if (this.procsetCIDInitResource == null) {
            this.procsetCIDInitResource = new PSResource("procset", "CIDInit");
        }
        return this.procsetCIDInitResource;
    }
    
    public void includeProcsetCIDInitResource() throws IOException {
        this.writeDSCComment("IncludeResource", this.getProcsetCIDInitResource());
    }
    
    static {
        ATEND = DSCConstants.ATEND;
    }
}
