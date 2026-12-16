// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.pipeline;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.LinkedList;
import org.apache.xmlgraphics.util.dijkstra.Vertex;
import org.apache.xmlgraphics.util.dijkstra.EdgeDirectory;
import org.apache.xmlgraphics.util.dijkstra.DijkstraAlgorithm;
import org.apache.xmlgraphics.image.loader.spi.ImageLoaderFactory;
import java.util.List;
import org.apache.xmlgraphics.image.loader.impl.CompositeImageLoader;
import org.apache.xmlgraphics.image.loader.spi.ImageLoader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Arrays;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import org.apache.xmlgraphics.image.loader.Image;
import java.util.Iterator;
import java.util.Collection;
import org.apache.xmlgraphics.image.loader.spi.ImageImplRegistry;
import org.apache.xmlgraphics.util.dijkstra.Edge;
import org.apache.xmlgraphics.image.loader.util.Penalty;
import org.apache.xmlgraphics.image.loader.spi.ImageConverter;
import org.apache.xmlgraphics.util.dijkstra.DefaultEdgeDirectory;
import org.apache.xmlgraphics.image.loader.ImageManager;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PipelineFactory
{
    protected static final Log log;
    private ImageManager manager;
    private int converterEdgeDirectoryVersion;
    private DefaultEdgeDirectory converterEdgeDirectory;
    
    public PipelineFactory(final ImageManager manager) {
        this.converterEdgeDirectoryVersion = -1;
        this.manager = manager;
    }
    
    private DefaultEdgeDirectory getEdgeDirectory() {
        final ImageImplRegistry registry = this.manager.getRegistry();
        if (registry.getImageConverterModifications() != this.converterEdgeDirectoryVersion) {
            final Collection converters = registry.getImageConverters();
            final DefaultEdgeDirectory dir = new DefaultEdgeDirectory();
            for (final Object converter1 : converters) {
                final ImageConverter converter2 = (ImageConverter)converter1;
                Penalty penalty = Penalty.toPenalty(converter2.getConversionPenalty());
                penalty = penalty.add(registry.getAdditionalPenalty(converter2.getClass().getName()));
                dir.addEdge(new ImageConversionEdge(converter2, penalty));
            }
            this.converterEdgeDirectoryVersion = registry.getImageConverterModifications();
            this.converterEdgeDirectory = dir;
        }
        return this.converterEdgeDirectory;
    }
    
    public ImageProviderPipeline newImageConverterPipeline(final Image originalImage, final ImageFlavor targetFlavor) {
        final DefaultEdgeDirectory dir = this.getEdgeDirectory();
        final ImageRepresentation destination = new ImageRepresentation(targetFlavor);
        final ImageProviderPipeline pipeline = this.findPipeline(dir, originalImage.getFlavor(), destination);
        return pipeline;
    }
    
    public ImageProviderPipeline newImageConverterPipeline(final ImageInfo imageInfo, final ImageFlavor targetFlavor) {
        final ImageProviderPipeline[] candidates = this.determineCandidatePipelines(imageInfo, targetFlavor);
        if (candidates.length > 0) {
            Arrays.sort(candidates, new PipelineComparator());
            final ImageProviderPipeline pipeline = candidates[0];
            if (pipeline != null && PipelineFactory.log.isDebugEnabled()) {
                PipelineFactory.log.debug("Pipeline: " + pipeline + " with penalty " + pipeline.getConversionPenalty());
            }
            return pipeline;
        }
        return null;
    }
    
    public ImageProviderPipeline[] determineCandidatePipelines(final ImageInfo imageInfo, final ImageFlavor targetFlavor) {
        final String originalMime = imageInfo.getMimeType();
        final ImageImplRegistry registry = this.manager.getRegistry();
        final List candidates = new ArrayList();
        final DefaultEdgeDirectory dir = this.getEdgeDirectory();
        ImageLoaderFactory[] loaderFactories = registry.getImageLoaderFactories(imageInfo, targetFlavor);
        if (loaderFactories != null) {
            ImageLoader loader;
            if (loaderFactories.length == 1) {
                loader = loaderFactories[0].newImageLoader(targetFlavor);
            }
            else {
                final int count = loaderFactories.length;
                final ImageLoader[] loaders = new ImageLoader[count];
                for (int i = 0; i < count; ++i) {
                    loaders[i] = loaderFactories[i].newImageLoader(targetFlavor);
                }
                loader = new CompositeImageLoader(loaders);
            }
            final ImageProviderPipeline pipeline = new ImageProviderPipeline(this.manager.getCache(), loader);
            candidates.add(pipeline);
        }
        else {
            if (PipelineFactory.log.isTraceEnabled()) {
                PipelineFactory.log.trace("No ImageLoaderFactory found that can load this format (" + targetFlavor + ") directly. Trying ImageConverters instead...");
            }
            final ImageRepresentation destination = new ImageRepresentation(targetFlavor);
            loaderFactories = registry.getImageLoaderFactories(originalMime);
            if (loaderFactories != null) {
                for (final ImageLoaderFactory loaderFactory : loaderFactories) {
                    final ImageFlavor[] supportedFlavors;
                    final ImageFlavor[] flavors = supportedFlavors = loaderFactory.getSupportedFlavors(originalMime);
                    for (final ImageFlavor flavor : supportedFlavors) {
                        final ImageProviderPipeline pipeline2 = this.findPipeline(dir, flavor, destination);
                        if (pipeline2 != null) {
                            final ImageLoader loader2 = loaderFactory.newImageLoader(flavor);
                            pipeline2.setImageLoader(loader2);
                            candidates.add(pipeline2);
                        }
                    }
                }
            }
        }
        return candidates.toArray(new ImageProviderPipeline[candidates.size()]);
    }
    
    private ImageProviderPipeline findPipeline(final DefaultEdgeDirectory dir, final ImageFlavor originFlavor, final ImageRepresentation destination) {
        final DijkstraAlgorithm dijkstra = new DijkstraAlgorithm(dir);
        final ImageRepresentation origin = new ImageRepresentation(originFlavor);
        dijkstra.execute(origin, destination);
        if (PipelineFactory.log.isTraceEnabled()) {
            PipelineFactory.log.trace("Lowest penalty: " + dijkstra.getLowestPenalty(destination));
        }
        Vertex prev = destination;
        Vertex pred = dijkstra.getPredecessor(destination);
        if (pred == null) {
            if (PipelineFactory.log.isTraceEnabled()) {
                PipelineFactory.log.trace("No route found!");
            }
            return null;
        }
        final LinkedList stops = new LinkedList();
        while ((pred = dijkstra.getPredecessor(prev)) != null) {
            final ImageConversionEdge edge = (ImageConversionEdge)dir.getBestEdge(pred, prev);
            stops.addFirst(edge);
            prev = pred;
        }
        final ImageProviderPipeline pipeline = new ImageProviderPipeline(this.manager.getCache(), null);
        for (final Object stop : stops) {
            final ImageConversionEdge edge2 = (ImageConversionEdge)stop;
            pipeline.addConverter(edge2.getImageConverter());
        }
        return pipeline;
    }
    
    public ImageProviderPipeline[] determineCandidatePipelines(final ImageInfo imageInfo, final ImageFlavor[] flavors) {
        final List candidates = new ArrayList();
        for (final ImageFlavor flavor : flavors) {
            final ImageProviderPipeline pipeline = this.newImageConverterPipeline(imageInfo, flavor);
            if (pipeline != null) {
                final Penalty p = pipeline.getConversionPenalty(this.manager.getRegistry());
                if (!p.isInfinitePenalty()) {
                    candidates.add(pipeline);
                }
            }
        }
        return candidates.toArray(new ImageProviderPipeline[candidates.size()]);
    }
    
    public ImageProviderPipeline[] determineCandidatePipelines(final Image sourceImage, final ImageFlavor[] flavors) {
        final List candidates = new ArrayList();
        for (final ImageFlavor flavor : flavors) {
            final ImageProviderPipeline pipeline = this.newImageConverterPipeline(sourceImage, flavor);
            if (pipeline != null) {
                candidates.add(pipeline);
            }
        }
        return candidates.toArray(new ImageProviderPipeline[candidates.size()]);
    }
    
    static {
        log = LogFactory.getLog(PipelineFactory.class);
    }
    
    private static class PipelineComparator implements Comparator, Serializable
    {
        private static final long serialVersionUID = 1161513617996198090L;
        
        @Override
        public int compare(final Object o1, final Object o2) {
            final ImageProviderPipeline p1 = (ImageProviderPipeline)o1;
            final ImageProviderPipeline p2 = (ImageProviderPipeline)o2;
            return p1.getConversionPenalty() - p2.getConversionPenalty();
        }
    }
}
