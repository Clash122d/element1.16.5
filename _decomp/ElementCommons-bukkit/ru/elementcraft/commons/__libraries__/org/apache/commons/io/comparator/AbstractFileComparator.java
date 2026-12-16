// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.io.comparator;

import java.util.List;
import java.util.Arrays;
import java.io.File;
import java.util.Comparator;

abstract class AbstractFileComparator implements Comparator<File>
{
    public File[] sort(final File... files) {
        if (files != null) {
            Arrays.sort(files, this);
        }
        return files;
    }
    
    public List<File> sort(final List<File> files) {
        if (files != null) {
            files.sort(this);
        }
        return files;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
}
