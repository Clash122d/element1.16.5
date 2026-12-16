// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.mem;

import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;

public class FilePathMemLZF extends FilePathMem
{
    @Override
    public FilePathMem getPath(final String s) {
        final FilePathMemLZF filePathMemLZF = new FilePathMemLZF();
        filePathMemLZF.name = FilePathMem.getCanonicalPath(s);
        return filePathMemLZF;
    }
    
    @Override
    boolean compressed() {
        return true;
    }
    
    @Override
    public String getScheme() {
        return "memLZF";
    }
}
