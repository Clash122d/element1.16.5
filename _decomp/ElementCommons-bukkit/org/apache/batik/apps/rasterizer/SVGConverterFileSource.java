// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.rasterizer;

import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.io.File;

public class SVGConverterFileSource implements SVGConverterSource
{
    File file;
    String ref;
    
    public SVGConverterFileSource(final File file) {
        this.file = file;
    }
    
    public SVGConverterFileSource(final File file, final String ref) {
        this.file = file;
        this.ref = ref;
    }
    
    @Override
    public String getName() {
        String name = this.file.getName();
        if (this.ref != null && !"".equals(this.ref)) {
            name = name + '#' + this.ref;
        }
        return name;
    }
    
    public File getFile() {
        return this.file;
    }
    
    @Override
    public String toString() {
        return this.getName();
    }
    
    @Override
    public String getURI() {
        try {
            String uri = this.file.toURI().toURL().toString();
            if (this.ref != null && !"".equals(this.ref)) {
                uri = uri + '#' + this.ref;
            }
            return uri;
        }
        catch (final MalformedURLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        return o != null && o instanceof SVGConverterFileSource && this.file.equals(((SVGConverterFileSource)o).file);
    }
    
    @Override
    public int hashCode() {
        return this.file.hashCode();
    }
    
    @Override
    public InputStream openStream() throws FileNotFoundException {
        return new FileInputStream(this.file);
    }
    
    @Override
    public boolean isSameAs(final String srcStr) {
        return this.file.toString().equals(srcStr);
    }
    
    @Override
    public boolean isReadable() {
        return this.file.canRead();
    }
}
