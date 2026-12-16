// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.util;

import javax.imageio.ImageIO;
import com.twelvemonkeys.lang.StringUtil;
import com.twelvemonkeys.io.FileUtil;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import javax.swing.filechooser.FileFilter;

public final class ReaderFileSuffixFilter extends FileFilter implements java.io.FileFilter
{
    private final String description;
    private final Map<String, Boolean> knownSuffixes;
    
    public ReaderFileSuffixFilter() {
        this("Images (all supported input formats)");
    }
    
    public ReaderFileSuffixFilter(final String description) {
        this.knownSuffixes = new HashMap<String, Boolean>(32);
        this.description = description;
    }
    
    @Override
    public boolean accept(final File file) {
        if (file.isDirectory()) {
            return true;
        }
        final String extension = FileUtil.getExtension(file);
        return !StringUtil.isEmpty(extension) && this.hasReaderForSuffix(extension);
    }
    
    private boolean hasReaderForSuffix(final String fileSuffix) {
        if (this.knownSuffixes.get(fileSuffix) == Boolean.TRUE) {
            return true;
        }
        try {
            if (ImageIO.getImageReadersBySuffix(fileSuffix).hasNext()) {
                this.knownSuffixes.put(fileSuffix, Boolean.TRUE);
                return true;
            }
            this.knownSuffixes.put(fileSuffix, Boolean.FALSE);
            return false;
        }
        catch (final IllegalArgumentException ex) {
            return false;
        }
    }
    
    @Override
    public String getDescription() {
        return this.description;
    }
}
