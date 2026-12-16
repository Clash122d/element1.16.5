// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.util.List;
import java.util.ArrayList;
import java.io.IOException;
import java.io.File;
import javax.swing.filechooser.FileSystemView;

class WindowsAltFileSystemView extends FileSystemView
{
    public static final String EXCEPTION_CONTAINING_DIR_NULL = "AltFileSystemView.exception.containing.dir.null";
    public static final String EXCEPTION_DIRECTORY_ALREADY_EXISTS = "AltFileSystemView.exception.directory.already.exists";
    public static final String NEW_FOLDER_NAME = " AltFileSystemView.new.folder.name";
    public static final String FLOPPY_DRIVE = "AltFileSystemView.floppy.drive";
    
    @Override
    public boolean isRoot(final File f) {
        if (!f.isAbsolute()) {
            return false;
        }
        final String parentPath = f.getParent();
        if (parentPath == null) {
            return true;
        }
        final File parent = new File(parentPath);
        return parent.equals(f);
    }
    
    @Override
    public File createNewFolder(final File containingDir) throws IOException {
        if (containingDir == null) {
            throw new IOException(Resources.getString("AltFileSystemView.exception.containing.dir.null"));
        }
        File newFolder = null;
        newFolder = this.createFileObject(containingDir, Resources.getString(" AltFileSystemView.new.folder.name"));
        for (int i = 2; newFolder.exists() && i < 100; newFolder = this.createFileObject(containingDir, Resources.getString(" AltFileSystemView.new.folder.name") + " (" + i + ')'), ++i) {}
        if (newFolder.exists()) {
            throw new IOException(Resources.formatMessage("AltFileSystemView.exception.directory.already.exists", new Object[] { newFolder.getAbsolutePath() }));
        }
        newFolder.mkdirs();
        return newFolder;
    }
    
    @Override
    public boolean isHiddenFile(final File f) {
        return false;
    }
    
    @Override
    public File[] getRoots() {
        final List rootsVector = new ArrayList();
        final FileSystemRoot floppy = new FileSystemRoot(Resources.getString("AltFileSystemView.floppy.drive") + "\\");
        rootsVector.add(floppy);
        for (char c = 'C'; c <= 'Z'; ++c) {
            final char[] device = { c, ':', '\\' };
            final String deviceName = new String(device);
            final File deviceFile = new FileSystemRoot(deviceName);
            if (deviceFile != null && deviceFile.exists()) {
                rootsVector.add(deviceFile);
            }
        }
        final File[] roots = new File[rootsVector.size()];
        rootsVector.toArray(roots);
        return roots;
    }
    
    static class FileSystemRoot extends File
    {
        public FileSystemRoot(final File f) {
            super(f, "");
        }
        
        public FileSystemRoot(final String s) {
            super(s);
        }
        
        @Override
        public boolean isDirectory() {
            return true;
        }
    }
}
