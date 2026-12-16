// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.pipeline;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import org.apache.xmlgraphics.image.loader.util.Penalty;
import org.apache.xmlgraphics.image.loader.spi.ImageImplRegistry;
import java.io.InputStream;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import java.io.ByteArrayOutputStream;
import org.apache.xmlgraphics.image.loader.impl.ImageRawStream;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import org.apache.xmlgraphics.image.loader.spi.ImageConverter;
import java.util.Collections;
import java.io.IOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import java.util.ArrayList;
import java.util.List;
import org.apache.xmlgraphics.image.loader.spi.ImageLoader;
import org.apache.xmlgraphics.image.loader.cache.ImageCache;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class ImageProviderPipeline
{
    protected static final Log log;
    private ImageCache cache;
    private ImageLoader loader;
    private List converters;
    
    public ImageProviderPipeline(final ImageCache cache, final ImageLoader loader) {
        this.converters = new ArrayList();
        this.cache = cache;
        this.setImageLoader(loader);
    }
    
    public ImageProviderPipeline(final ImageLoader loader) {
        this(null, loader);
    }
    
    public ImageProviderPipeline() {
        this(null, null);
    }
    
    public Image execute(final ImageInfo info, final Map hints, final ImageSessionContext context) throws ImageException, IOException {
        return this.execute(info, null, hints, context);
    }
    
    public Image execute(final ImageInfo info, final Image originalImage, Map hints, final ImageSessionContext context) throws ImageException, IOException {
        if (hints == null) {
            hints = Collections.EMPTY_MAP;
        }
        long start = System.currentTimeMillis();
        Image img = null;
        Image lastCacheableImage = null;
        final int converterCount = this.converters.size();
        int startingPoint = 0;
        if (this.cache != null) {
            for (int i = converterCount - 1; i >= 0; --i) {
                final ImageConverter converter = this.getConverter(i);
                final ImageFlavor flavor = converter.getTargetFlavor();
                img = this.cache.getImage(info, flavor);
                if (img != null) {
                    startingPoint = i + 1;
                    break;
                }
            }
            if (img == null && this.loader != null) {
                final ImageFlavor flavor2 = this.loader.getTargetFlavor();
                img = this.cache.getImage(info, flavor2);
            }
        }
        if (img == null && originalImage != null) {
            img = originalImage;
        }
        boolean entirelyInCache = true;
        if (img == null && this.loader != null) {
            img = this.loader.loadImage(info, hints, context);
            if (ImageProviderPipeline.log.isTraceEnabled()) {
                final long duration = System.currentTimeMillis() - start;
                ImageProviderPipeline.log.trace("Image loading using " + this.loader + " took " + duration + " ms.");
            }
            entirelyInCache = false;
            if (img.isCacheable()) {
                lastCacheableImage = img;
            }
        }
        if (img == null) {
            throw new ImageException("Pipeline fails. No ImageLoader and no original Image available.");
        }
        if (converterCount > 0) {
            for (int j = startingPoint; j < converterCount; ++j) {
                final ImageConverter converter2 = this.getConverter(j);
                start = System.currentTimeMillis();
                img = converter2.convert(img, hints);
                if (ImageProviderPipeline.log.isTraceEnabled()) {
                    final long duration = System.currentTimeMillis() - start;
                    ImageProviderPipeline.log.trace("Image conversion using " + converter2 + " took " + duration + " ms.");
                }
                entirelyInCache = false;
                if (img.isCacheable()) {
                    lastCacheableImage = img;
                }
            }
        }
        if (this.cache != null && !entirelyInCache) {
            if (lastCacheableImage == null) {
                lastCacheableImage = this.forceCaching(img);
            }
            if (lastCacheableImage != null) {
                if (ImageProviderPipeline.log.isTraceEnabled()) {
                    ImageProviderPipeline.log.trace("Caching image: " + lastCacheableImage);
                }
                this.cache.putImage(lastCacheableImage);
            }
        }
        return img;
    }
    
    private ImageConverter getConverter(final int index) {
        return this.converters.get(index);
    }
    
    protected Image forceCaching(final Image img) throws IOException {
        if (img instanceof ImageRawStream) {
            final ImageRawStream raw = (ImageRawStream)img;
            if (ImageProviderPipeline.log.isDebugEnabled()) {
                ImageProviderPipeline.log.debug("Image is made cacheable: " + img.getInfo());
            }
            final ByteArrayOutputStream baout = new ByteArrayOutputStream();
            final InputStream in = raw.createInputStream();
            try {
                IOUtils.copy(in, baout);
            }
            finally {
                IOUtils.closeQuietly(in);
            }
            final byte[] data = baout.toByteArray();
            raw.setInputStreamFactory(new ImageRawStream.ByteArrayStreamFactory(data));
            return raw;
        }
        return null;
    }
    
    public void setImageLoader(final ImageLoader imageLoader) {
        this.loader = imageLoader;
    }
    
    public void addConverter(final ImageConverter converter) {
        this.converters.add(converter);
    }
    
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer();
        sb.append("Loader: ").append(this.loader);
        if (this.converters.size() > 0) {
            sb.append(" Converters: ");
            sb.append(this.converters);
        }
        return sb.toString();
    }
    
    public int getConversionPenalty() {
        return this.getConversionPenalty(null).getValue();
    }
    
    public Penalty getConversionPenalty(final ImageImplRegistry registry) {
        Penalty penalty = Penalty.ZERO_PENALTY;
        if (this.loader != null) {
            penalty = penalty.add(this.loader.getUsagePenalty());
            if (registry != null) {
                penalty = penalty.add(registry.getAdditionalPenalty(this.loader.getClass().getName()));
            }
        }
        for (final Object converter1 : this.converters) {
            final ImageConverter converter2 = (ImageConverter)converter1;
            penalty = penalty.add(converter2.getConversionPenalty());
            if (registry != null) {
                penalty = penalty.add(registry.getAdditionalPenalty(converter2.getClass().getName()));
            }
        }
        return penalty;
    }
    
    public ImageFlavor getTargetFlavor() {
        if (this.converters.size() > 0) {
            return this.getConverter(this.converters.size() - 1).getTargetFlavor();
        }
        if (this.loader != null) {
            return this.loader.getTargetFlavor();
        }
        return null;
    }
    
    static {
        log = LogFactory.getLog(ImageProviderPipeline.class);
    }
}
