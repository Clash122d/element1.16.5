// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.niomem;

import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;

public class FilePathNioMemLZF extends FilePathNioMem
{
    @Override
    boolean compressed() {
        return true;
    }
    
    @Override
    public FilePathNioMem getPath(final String str) {
        if (!str.startsWith(this.getScheme())) {
            throw new IllegalArgumentException(str + " doesn't start with " + this.getScheme());
        }
        final int index = str.indexOf(58);
        final int lastIndex = str.lastIndexOf(58);
        final FilePathNioMemLZF filePathNioMemLZF = new FilePathNioMemLZF();
        if (index != -1 && index != lastIndex) {
            filePathNioMemLZF.compressLaterCachePercent = Float.parseFloat(str.substring(index + 1, lastIndex));
        }
        filePathNioMemLZF.name = FilePathNioMem.getCanonicalPath(str);
        return filePathNioMemLZF;
    }
    
    @Override
    protected boolean isRoot() {
        return this.name.lastIndexOf(58) == this.name.length() - 1;
    }
    
    @Override
    public String getScheme() {
        return "nioMemLZF";
    }
}
