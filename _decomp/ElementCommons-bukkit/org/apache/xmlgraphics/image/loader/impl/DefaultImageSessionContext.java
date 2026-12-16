// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.io.IOException;
import java.net.MalformedURLException;
import javax.xml.transform.stream.StreamSource;
import java.net.URL;
import javax.xml.transform.Source;
import java.io.File;
import org.apache.xmlgraphics.image.loader.ImageContext;

public class DefaultImageSessionContext extends AbstractImageSessionContext
{
    private ImageContext context;
    private File baseDir;
    
    public DefaultImageSessionContext(final ImageContext context, final File baseDir) {
        this.context = context;
        this.baseDir = baseDir;
    }
    
    @Override
    public ImageContext getParentContext() {
        return this.context;
    }
    
    public File getBaseDir() {
        return this.baseDir;
    }
    
    @Override
    protected Source resolveURI(final String uri) {
        try {
            final URL url = new URL(uri);
            return new StreamSource(url.openStream(), url.toExternalForm());
        }
        catch (final MalformedURLException e) {
            final File f = new File(this.baseDir, uri);
            if (f.isFile()) {
                return new StreamSource(f);
            }
            return null;
        }
        catch (final IOException ioe) {
            return null;
        }
    }
    
    @Override
    public float getTargetResolution() {
        return this.getParentContext().getSourceResolution();
    }
}
