// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader;

import org.apache.xmlgraphics.image.loader.util.ImageInputStreamAdapter;
import java.io.InputStream;
import javax.imageio.stream.ImageInputStream;
import javax.xml.transform.Source;

public class ImageSource implements Source
{
    private String systemId;
    private ImageInputStream iin;
    private boolean fastSource;
    
    public ImageSource(final ImageInputStream in, final String systemId, final boolean fastSource) {
        assert in != null : "InputStream is null";
        this.iin = in;
        this.systemId = systemId;
        this.fastSource = fastSource;
    }
    
    public InputStream getInputStream() {
        if (this.iin == null) {
            return null;
        }
        return new ImageInputStreamAdapter(this.iin);
    }
    
    public ImageInputStream getImageInputStream() {
        return this.iin;
    }
    
    public void setImageInputStream(final ImageInputStream in) {
        this.iin = in;
    }
    
    @Override
    public String getSystemId() {
        return this.systemId;
    }
    
    @Override
    public void setSystemId(final String systemId) {
        this.systemId = systemId;
    }
    
    public boolean isFastSource() {
        return this.fastSource;
    }
    
    @Override
    public String toString() {
        return (this.isFastSource() ? "FAST " : "") + "ImageSource: " + this.getSystemId() + " " + this.getImageInputStream();
    }
}
