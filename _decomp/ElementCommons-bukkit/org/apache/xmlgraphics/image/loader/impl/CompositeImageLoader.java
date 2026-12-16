// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import org.apache.xmlgraphics.image.loader.spi.ImageLoader;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class CompositeImageLoader extends AbstractImageLoader
{
    protected static final Log log;
    private ImageLoader[] loaders;
    
    public CompositeImageLoader(final ImageLoader[] loaders) {
        if (loaders == null || loaders.length == 0) {
            throw new IllegalArgumentException("Must at least pass one ImageLoader as parameter");
        }
        for (int i = 1, c = loaders.length; i < c; ++i) {
            if (!loaders[0].getTargetFlavor().equals(loaders[i].getTargetFlavor())) {
                throw new IllegalArgumentException("All ImageLoaders must produce the same target flavor");
            }
        }
        this.loaders = loaders;
    }
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return this.loaders[0].getTargetFlavor();
    }
    
    @Override
    public int getUsagePenalty() {
        int maxPenalty = 0;
        for (int i = 1, c = this.loaders.length; i < c; ++i) {
            maxPenalty = Math.max(maxPenalty, this.loaders[i].getUsagePenalty());
        }
        return maxPenalty;
    }
    
    @Override
    public Image loadImage(final ImageInfo info, final Map hints, final ImageSessionContext session) throws ImageException, IOException {
        ImageException firstException = null;
        final ImageLoader[] loaders = this.loaders;
        final int length = loaders.length;
        int i = 0;
        while (i < length) {
            final ImageLoader loader = loaders[i];
            try {
                final Image img = loader.loadImage(info, hints, session);
                if (img != null && firstException != null) {
                    CompositeImageLoader.log.debug("First ImageLoader failed (" + firstException.getMessage() + "). Fallback was successful.");
                }
                return img;
            }
            catch (final ImageException ie) {
                if (firstException == null) {
                    firstException = ie;
                }
                ++i;
                continue;
            }
            break;
        }
        throw firstException;
    }
    
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("[");
        for (int i = 0; i < this.loaders.length; ++i) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(this.loaders[i].toString());
        }
        sb.append("]");
        return sb.toString();
    }
    
    static {
        log = LogFactory.getLog(CompositeImageLoader.class);
    }
}
