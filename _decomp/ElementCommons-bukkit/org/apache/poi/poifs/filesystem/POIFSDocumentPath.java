// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.filesystem;

import org.apache.poi.util.POILogFactory;
import java.io.File;
import java.util.Arrays;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.Objects;
import org.apache.poi.util.POILogger;

public class POIFSDocumentPath
{
    private static final POILogger log;
    private final String[] components;
    private int hashcode;
    
    public POIFSDocumentPath() {
        this.components = new String[0];
    }
    
    public POIFSDocumentPath(final String[] components) throws IllegalArgumentException {
        this(null, components);
    }
    
    public POIFSDocumentPath(final POIFSDocumentPath path, final String[] components) throws IllegalArgumentException {
        final String[] s1 = (path == null) ? new String[0] : path.components;
        final String[] s2 = (components == null) ? new String[0] : components;
        final Predicate<String> p = (path != null) ? Objects::isNull : (s -> s == null || s.isEmpty());
        if (Stream.of(s2).anyMatch(p)) {
            throw new IllegalArgumentException("components cannot contain null or empty strings");
        }
        this.components = Stream.concat((Stream<?>)Stream.of((T[])s1), (Stream<?>)Stream.of((T[])s2)).toArray(String[]::new);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o != null && o.getClass() == this.getClass()) {
            final POIFSDocumentPath path = (POIFSDocumentPath)o;
            return Arrays.equals(this.components, path.components);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.hashcode == 0) ? (this.hashcode = Arrays.hashCode(this.components)) : this.hashcode;
    }
    
    public int length() {
        return this.components.length;
    }
    
    public String getComponent(final int n) throws ArrayIndexOutOfBoundsException {
        return this.components[n];
    }
    
    public POIFSDocumentPath getParent() {
        return (this.components.length == 0) ? null : new POIFSDocumentPath(Arrays.copyOf(this.components, this.components.length - 1));
    }
    
    public String getName() {
        return (this.components.length == 0) ? "" : this.components[this.components.length - 1];
    }
    
    @Override
    public String toString() {
        return File.separatorChar + String.join(String.valueOf(File.separatorChar), (CharSequence[])this.components);
    }
    
    static {
        log = POILogFactory.getLogger(POIFSDocumentPath.class);
    }
}
