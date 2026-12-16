// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import com.twelvemonkeys.util.regex.WildcardStringParser;
import java.io.File;
import java.io.FilenameFilter;

@Deprecated
public class FilenameMaskFilter implements FilenameFilter
{
    private String[] filenameMasksForInclusion;
    private String[] filenameMasksForExclusion;
    private boolean inclusion;
    
    public FilenameMaskFilter() {
        this.inclusion = true;
    }
    
    public FilenameMaskFilter(final String s) {
        this.inclusion = true;
        this.setFilenameMasksForInclusion(new String[] { s });
    }
    
    public FilenameMaskFilter(final String[] array) {
        this(array, false);
    }
    
    public FilenameMaskFilter(final String s, final boolean b) {
        this.inclusion = true;
        final String[] array = { s };
        if (b) {
            this.setFilenameMasksForExclusion(array);
        }
        else {
            this.setFilenameMasksForInclusion(array);
        }
    }
    
    public FilenameMaskFilter(final String[] array, final boolean b) {
        this.inclusion = true;
        if (b) {
            this.setFilenameMasksForExclusion(array);
        }
        else {
            this.setFilenameMasksForInclusion(array);
        }
    }
    
    public void setFilenameMasksForInclusion(final String[] filenameMasksForInclusion) {
        this.filenameMasksForInclusion = filenameMasksForInclusion;
    }
    
    public String[] getFilenameMasksForInclusion() {
        return this.filenameMasksForInclusion.clone();
    }
    
    public void setFilenameMasksForExclusion(final String[] filenameMasksForExclusion) {
        this.filenameMasksForExclusion = filenameMasksForExclusion;
        this.inclusion = false;
    }
    
    public String[] getFilenameMasksForExclusion() {
        return this.filenameMasksForExclusion.clone();
    }
    
    @Override
    public boolean accept(final File file, final String s) {
        if (this.inclusion) {
            final String[] filenameMasksForInclusion = this.filenameMasksForInclusion;
            for (int length = filenameMasksForInclusion.length, i = 0; i < length; ++i) {
                if (new WildcardStringParser(filenameMasksForInclusion[i]).parseString(s)) {
                    return true;
                }
            }
            return false;
        }
        final String[] filenameMasksForExclusion = this.filenameMasksForExclusion;
        for (int length2 = filenameMasksForExclusion.length, j = 0; j < length2; ++j) {
            if (new WildcardStringParser(filenameMasksForExclusion[j]).parseString(s)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        if (this.inclusion) {
            if (this.filenameMasksForInclusion == null) {
                sb.append("No filename masks set - property filenameMasksForInclusion is null!");
            }
            else {
                sb.append(this.filenameMasksForInclusion.length);
                sb.append(" filename mask(s) - ");
                for (int i = 0; i < this.filenameMasksForInclusion.length; ++i) {
                    sb.append("\"");
                    sb.append(this.filenameMasksForInclusion[i]);
                    sb.append("\", \"");
                }
            }
        }
        else if (this.filenameMasksForExclusion == null) {
            sb.append("No filename masks set - property filenameMasksForExclusion is null!");
        }
        else {
            sb.append(this.filenameMasksForExclusion.length);
            sb.append(" exclusion filename mask(s) - ");
            for (int j = 0; j < this.filenameMasksForExclusion.length; ++j) {
                sb.append("\"");
                sb.append(this.filenameMasksForExclusion[j]);
                sb.append("\", \"");
            }
        }
        return sb.toString();
    }
}
