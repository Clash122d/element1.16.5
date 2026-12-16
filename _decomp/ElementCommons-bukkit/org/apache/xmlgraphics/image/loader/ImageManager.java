// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.xmlgraphics.image.loader.util.Penalty;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.pipeline.ImageProviderPipeline;
import org.apache.xmlgraphics.io.XmlSourceUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;
import org.apache.xmlgraphics.image.loader.spi.ImagePreloader;
import javax.xml.transform.Source;
import java.io.IOException;
import org.apache.xmlgraphics.image.loader.pipeline.PipelineFactory;
import org.apache.xmlgraphics.image.loader.cache.ImageCache;
import org.apache.xmlgraphics.image.loader.spi.ImageImplRegistry;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class ImageManager
{
    protected static final Log log;
    private ImageImplRegistry registry;
    private ImageContext imageContext;
    private ImageCache cache;
    private PipelineFactory pipelineFactory;
    
    public ImageManager(final ImageContext context) {
        this(ImageImplRegistry.getDefaultInstance(), context);
    }
    
    public ImageManager(final ImageImplRegistry registry, final ImageContext context) {
        this.cache = new ImageCache();
        this.pipelineFactory = new PipelineFactory(this);
        this.registry = registry;
        this.imageContext = context;
    }
    
    public ImageImplRegistry getRegistry() {
        return this.registry;
    }
    
    public ImageContext getImageContext() {
        return this.imageContext;
    }
    
    public ImageCache getCache() {
        return this.cache;
    }
    
    public PipelineFactory getPipelineFactory() {
        return this.pipelineFactory;
    }
    
    public ImageInfo getImageInfo(final String uri, final ImageSessionContext session) throws ImageException, IOException {
        if (this.getCache() != null) {
            return this.getCache().needImageInfo(uri, session, this);
        }
        return this.preloadImage(uri, session);
    }
    
    public ImageInfo preloadImage(final String uri, final ImageSessionContext session) throws ImageException, IOException {
        final Source src = session.needSource(uri);
        final ImageInfo info = this.preloadImage(uri, src);
        session.returnSource(uri, src);
        return info;
    }
    
    public ImageInfo preloadImage(final String uri, final Source src) throws ImageException, IOException {
        final Iterator iter = this.registry.getPreloaderIterator();
        while (iter.hasNext()) {
            final ImagePreloader preloader = iter.next();
            final ImageInfo info = preloader.preloadImage(uri, src, this.imageContext);
            if (info != null) {
                return info;
            }
        }
        throw new ImageException("The file format is not supported. No ImagePreloader found for " + uri);
    }
    
    private Map prepareHints(final Map hints, final ImageSessionContext sessionContext) {
        final Map newHints = new HashMap();
        if (hints != null) {
            newHints.putAll(hints);
        }
        if (!newHints.containsKey(ImageProcessingHints.IMAGE_SESSION_CONTEXT) && sessionContext != null) {
            newHints.put(ImageProcessingHints.IMAGE_SESSION_CONTEXT, sessionContext);
        }
        if (!newHints.containsKey(ImageProcessingHints.IMAGE_MANAGER)) {
            newHints.put(ImageProcessingHints.IMAGE_MANAGER, this);
        }
        return newHints;
    }
    
    public Image getImage(final ImageInfo info, final ImageFlavor flavor, Map hints, final ImageSessionContext session) throws ImageException, IOException {
        hints = this.prepareHints(hints, session);
        Image img = null;
        final ImageProviderPipeline pipeline = this.getPipelineFactory().newImageConverterPipeline(info, flavor);
        if (pipeline != null) {
            img = pipeline.execute(info, hints, session);
        }
        if (img == null) {
            throw new ImageException("Cannot load image (no suitable loader/converter combination available) for " + info);
        }
        XmlSourceUtil.closeQuietly(session.getSource(info.getOriginalURI()));
        return img;
    }
    
    public Image getImage(final ImageInfo info, final ImageFlavor[] flavors, Map hints, final ImageSessionContext session) throws ImageException, IOException {
        hints = this.prepareHints(hints, session);
        Image img = null;
        final ImageProviderPipeline[] candidates = this.getPipelineFactory().determineCandidatePipelines(info, flavors);
        final ImageProviderPipeline pipeline = this.choosePipeline(candidates);
        if (pipeline != null) {
            img = pipeline.execute(info, hints, session);
        }
        if (img == null) {
            throw new ImageException("Cannot load image (no suitable loader/converter combination available) for " + info);
        }
        XmlSourceUtil.closeQuietly(session.getSource(info.getOriginalURI()));
        return img;
    }
    
    public Image getImage(final ImageInfo info, final ImageFlavor flavor, final ImageSessionContext session) throws ImageException, IOException {
        return this.getImage(info, flavor, ImageUtil.getDefaultHints(session), session);
    }
    
    public Image getImage(final ImageInfo info, final ImageFlavor[] flavors, final ImageSessionContext session) throws ImageException, IOException {
        return this.getImage(info, flavors, ImageUtil.getDefaultHints(session), session);
    }
    
    public void closeImage(final String uri, final ImageSessionContext session) {
        XmlSourceUtil.closeQuietly(session.getSource(uri));
    }
    
    public Image convertImage(final Image image, final ImageFlavor[] flavors, Map hints) throws ImageException, IOException {
        hints = this.prepareHints(hints, null);
        final ImageInfo info = image.getInfo();
        Image img = null;
        for (final ImageFlavor flavor : flavors) {
            if (image.getFlavor().equals(flavor)) {
                return image;
            }
        }
        final ImageProviderPipeline[] candidates = this.getPipelineFactory().determineCandidatePipelines(image, flavors);
        final ImageProviderPipeline pipeline = this.choosePipeline(candidates);
        if (pipeline != null) {
            img = pipeline.execute(info, image, hints, null);
        }
        if (img == null) {
            throw new ImageException("Cannot convert image " + image + " (no suitable converter combination available)");
        }
        return img;
    }
    
    public Image convertImage(final Image image, final ImageFlavor[] flavors) throws ImageException, IOException {
        return this.convertImage(image, flavors, null);
    }
    
    public ImageProviderPipeline choosePipeline(final ImageProviderPipeline[] candidates) {
        ImageProviderPipeline pipeline = null;
        int minPenalty = Integer.MAX_VALUE;
        final int count = candidates.length;
        if (ImageManager.log.isTraceEnabled()) {
            ImageManager.log.trace("Candidate Pipelines:");
            for (int i = 0; i < count; ++i) {
                if (candidates[i] != null) {
                    ImageManager.log.trace("  " + i + ": " + candidates[i].getConversionPenalty(this.getRegistry()) + " for " + candidates[i]);
                }
            }
        }
        for (int i = count - 1; i >= 0; --i) {
            if (candidates[i] != null) {
                final Penalty penalty = candidates[i].getConversionPenalty(this.getRegistry());
                if (!penalty.isInfinitePenalty()) {
                    if (penalty.getValue() <= minPenalty) {
                        pipeline = candidates[i];
                        minPenalty = penalty.getValue();
                    }
                }
            }
        }
        if (ImageManager.log.isDebugEnabled()) {
            ImageManager.log.debug("Chosen pipeline: " + pipeline);
        }
        return pipeline;
    }
    
    static {
        log = LogFactory.getLog(ImageManager.class);
    }
}
