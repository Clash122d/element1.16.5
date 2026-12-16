// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import com.sk89q.util.StringUtil;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Set;
import java.awt.Component;
import javax.swing.filechooser.FileFilter;
import javax.swing.JFileChooser;
import java.io.File;

public final class FileDialogUtil
{
    private FileDialogUtil() {
    }
    
    public static File showSaveDialog(final String[] exts) {
        final JFileChooser dialog = new JFileChooser();
        if (exts != null) {
            dialog.setFileFilter(new ExtensionFilter(exts));
        }
        final int returnVal = dialog.showSaveDialog(null);
        if (returnVal == 0) {
            return dialog.getSelectedFile();
        }
        return null;
    }
    
    public static File showOpenDialog(final String[] exts) {
        final JFileChooser dialog = new JFileChooser();
        if (exts != null) {
            dialog.setFileFilter(new ExtensionFilter(exts));
        }
        final int returnVal = dialog.showOpenDialog(null);
        if (returnVal == 0) {
            return dialog.getSelectedFile();
        }
        return null;
    }
    
    private static class ExtensionFilter extends FileFilter
    {
        private final Set<String> exts;
        private final String desc;
        
        private ExtensionFilter(final String[] exts) {
            this.exts = new HashSet<String>(Arrays.asList(exts));
            this.desc = StringUtil.joinString(exts, ",");
        }
        
        @Override
        public boolean accept(final File f) {
            if (f.isDirectory()) {
                return true;
            }
            final String path = f.getPath();
            final int index = path.lastIndexOf(46);
            return index != -1 && index != path.length() - 1 && this.exts.contains(path.substring(index + 1));
        }
        
        @Override
        public String getDescription() {
            return this.desc;
        }
    }
}
