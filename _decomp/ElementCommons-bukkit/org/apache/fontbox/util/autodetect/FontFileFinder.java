// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.util.autodetect;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Locale;
import java.util.Iterator;
import java.io.File;
import java.util.ArrayList;
import java.net.URI;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class FontFileFinder
{
    private static final Log LOG;
    private FontDirFinder fontDirFinder;
    
    public FontFileFinder() {
        this.fontDirFinder = null;
    }
    
    private FontDirFinder determineDirFinder() {
        final String osName = System.getProperty("os.name");
        if (osName.startsWith("Windows")) {
            return new WindowsFontDirFinder();
        }
        if (osName.startsWith("Mac")) {
            return new MacFontDirFinder();
        }
        if (osName.startsWith("OS/400")) {
            return new OS400FontDirFinder();
        }
        return new UnixFontDirFinder();
    }
    
    public List<URI> find() {
        if (this.fontDirFinder == null) {
            this.fontDirFinder = this.determineDirFinder();
        }
        final List<File> fontDirs = this.fontDirFinder.find();
        final List<URI> results = new ArrayList<URI>();
        for (final File dir : fontDirs) {
            this.walk(dir, results);
        }
        return results;
    }
    
    public List<URI> find(final String dir) {
        final List<URI> results = new ArrayList<URI>();
        final File directory = new File(dir);
        if (directory.isDirectory()) {
            this.walk(directory, results);
        }
        return results;
    }
    
    private void walk(final File directory, final List<URI> results) {
        if (!directory.isDirectory()) {
            return;
        }
        final File[] filelist = directory.listFiles();
        if (filelist == null) {
            return;
        }
        for (final File file : filelist) {
            if (file.isDirectory()) {
                if (!file.getName().startsWith(".")) {
                    this.walk(file, results);
                }
            }
            else {
                if (FontFileFinder.LOG.isDebugEnabled()) {
                    FontFileFinder.LOG.debug("checkFontfile check " + file);
                }
                if (this.checkFontfile(file)) {
                    if (FontFileFinder.LOG.isDebugEnabled()) {
                        FontFileFinder.LOG.debug("checkFontfile found " + file);
                    }
                    results.add(file.toURI());
                }
            }
        }
    }
    
    private boolean checkFontfile(final File file) {
        final String name = file.getName().toLowerCase(Locale.US);
        return (name.endsWith(".ttf") || name.endsWith(".otf") || name.endsWith(".pfb") || name.endsWith(".ttc")) && !name.startsWith("fonts.");
    }
    
    static {
        LOG = LogFactory.getLog(FontFileFinder.class);
    }
}
