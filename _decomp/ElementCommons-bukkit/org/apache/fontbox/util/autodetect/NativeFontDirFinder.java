// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.util.autodetect;

import java.util.ArrayList;
import java.io.File;
import java.util.List;

public abstract class NativeFontDirFinder implements FontDirFinder
{
    @Override
    public List<File> find() {
        final List<File> fontDirList = new ArrayList<File>();
        final String[] searchableDirectories = this.getSearchableDirectories();
        if (searchableDirectories != null) {
            for (final String searchableDirectorie : searchableDirectories) {
                final File fontDir = new File(searchableDirectorie);
                try {
                    if (fontDir.exists() && fontDir.canRead()) {
                        fontDirList.add(fontDir);
                    }
                }
                catch (final SecurityException ex) {}
            }
        }
        return fontDirList;
    }
    
    protected abstract String[] getSearchableDirectories();
}
