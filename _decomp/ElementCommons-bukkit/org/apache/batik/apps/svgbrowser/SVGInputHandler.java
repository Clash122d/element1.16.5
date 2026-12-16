// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.io.File;
import org.apache.batik.util.ParsedURL;

public class SVGInputHandler implements SquiggleInputHandler
{
    public static final String[] SVG_MIME_TYPES;
    public static final String[] SVG_FILE_EXTENSIONS;
    
    @Override
    public String[] getHandledMimeTypes() {
        return SVGInputHandler.SVG_MIME_TYPES;
    }
    
    @Override
    public String[] getHandledExtensions() {
        return SVGInputHandler.SVG_FILE_EXTENSIONS;
    }
    
    @Override
    public String getDescription() {
        return "";
    }
    
    @Override
    public void handle(final ParsedURL purl, final JSVGViewerFrame svgViewerFrame) {
        svgViewerFrame.getJSVGCanvas().loadSVGDocument(purl.toString());
    }
    
    @Override
    public boolean accept(final File f) {
        return f != null && f.isFile() && this.accept(f.getPath());
    }
    
    @Override
    public boolean accept(final ParsedURL purl) {
        if (purl == null) {
            return false;
        }
        final String path = purl.getPath();
        return path != null && this.accept(path);
    }
    
    public boolean accept(final String path) {
        if (path == null) {
            return false;
        }
        for (final String SVG_FILE_EXTENSION : SVGInputHandler.SVG_FILE_EXTENSIONS) {
            if (path.endsWith(SVG_FILE_EXTENSION)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        SVG_MIME_TYPES = new String[] { "image/svg+xml" };
        SVG_FILE_EXTENSIONS = new String[] { ".svg", ".svgz" };
    }
}
