// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.spi;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import java.util.Collection;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import java.util.Collections;
import org.apache.xmlgraphics.image.loader.util.Penalty;
import java.util.Comparator;
import java.util.Iterator;
import org.apache.xmlgraphics.util.Service;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class ImageImplRegistry
{
    protected static final Log log;
    public static final int INFINITE_PENALTY = Integer.MAX_VALUE;
    private List preloaders;
    private int lastPreloaderIdentifier;
    private int lastPreloaderSort;
    private Map loaders;
    private List converters;
    private int converterModifications;
    private Map additionalPenalties;
    private static ImageImplRegistry defaultInstance;
    
    public ImageImplRegistry(final boolean discover) {
        this.preloaders = new ArrayList();
        this.loaders = new HashMap();
        this.converters = new ArrayList();
        this.additionalPenalties = new HashMap();
        if (discover) {
            this.discoverClasspathImplementations();
        }
    }
    
    public ImageImplRegistry() {
        this(true);
    }
    
    public static ImageImplRegistry getDefaultInstance() {
        return ImageImplRegistry.defaultInstance;
    }
    
    public void discoverClasspathImplementations() {
        Iterator iter = Service.providers(ImagePreloader.class);
        while (iter.hasNext()) {
            this.registerPreloader(iter.next());
        }
        iter = Service.providers(ImageLoaderFactory.class);
        while (iter.hasNext()) {
            this.registerLoaderFactory(iter.next());
        }
        iter = Service.providers(ImageConverter.class);
        while (iter.hasNext()) {
            this.registerConverter(iter.next());
        }
    }
    
    public void registerPreloader(final ImagePreloader preloader) {
        if (ImageImplRegistry.log.isDebugEnabled()) {
            ImageImplRegistry.log.debug("Registered " + preloader.getClass().getName() + " with priority " + preloader.getPriority());
        }
        this.preloaders.add(this.newPreloaderHolder(preloader));
    }
    
    private synchronized PreloaderHolder newPreloaderHolder(final ImagePreloader preloader) {
        final PreloaderHolder holder = new PreloaderHolder();
        holder.preloader = preloader;
        holder.identifier = ++this.lastPreloaderIdentifier;
        return holder;
    }
    
    private synchronized void sortPreloaders() {
        if (this.lastPreloaderIdentifier != this.lastPreloaderSort) {
            Collections.sort((List<Object>)this.preloaders, new Comparator() {
                @Override
                public int compare(final Object o1, final Object o2) {
                    final PreloaderHolder h1 = (PreloaderHolder)o1;
                    long p1 = h1.preloader.getPriority();
                    p1 += ImageImplRegistry.this.getAdditionalPenalty(h1.preloader.getClass().getName()).getValue();
                    final PreloaderHolder h2 = (PreloaderHolder)o2;
                    int p2 = h2.preloader.getPriority();
                    p2 += ImageImplRegistry.this.getAdditionalPenalty(h2.preloader.getClass().getName()).getValue();
                    int diff = Penalty.truncate(p1 - p2);
                    if (diff != 0) {
                        return diff;
                    }
                    diff = h1.identifier - h2.identifier;
                    return diff;
                }
            });
            this.lastPreloaderSort = this.lastPreloaderIdentifier;
        }
    }
    
    public void registerLoaderFactory(final ImageLoaderFactory loaderFactory) {
        if (!loaderFactory.isAvailable()) {
            if (ImageImplRegistry.log.isDebugEnabled()) {
                ImageImplRegistry.log.debug("ImageLoaderFactory reports not available: " + loaderFactory.getClass().getName());
            }
            return;
        }
        final String[] supportedMIMETypes;
        final String[] mimes = supportedMIMETypes = loaderFactory.getSupportedMIMETypes();
        for (final String mime : supportedMIMETypes) {
            synchronized (this.loaders) {
                Map flavorMap = this.loaders.get(mime);
                if (flavorMap == null) {
                    flavorMap = new HashMap();
                    this.loaders.put(mime, flavorMap);
                }
                final ImageFlavor[] supportedFlavors;
                final ImageFlavor[] flavors = supportedFlavors = loaderFactory.getSupportedFlavors(mime);
                for (final ImageFlavor flavor : supportedFlavors) {
                    List factoryList = flavorMap.get(flavor);
                    if (factoryList == null) {
                        factoryList = new ArrayList();
                        flavorMap.put(flavor, factoryList);
                    }
                    factoryList.add(loaderFactory);
                    if (ImageImplRegistry.log.isDebugEnabled()) {
                        ImageImplRegistry.log.debug("Registered " + loaderFactory.getClass().getName() + ": MIME = " + mime + ", Flavor = " + flavor);
                    }
                }
            }
        }
    }
    
    public Collection getImageConverters() {
        return Collections.unmodifiableList((List<?>)this.converters);
    }
    
    public int getImageConverterModifications() {
        return this.converterModifications;
    }
    
    public void registerConverter(final ImageConverter converter) {
        this.converters.add(converter);
        ++this.converterModifications;
        if (ImageImplRegistry.log.isDebugEnabled()) {
            ImageImplRegistry.log.debug("Registered: " + converter.getClass().getName());
        }
    }
    
    public Iterator getPreloaderIterator() {
        this.sortPreloaders();
        final Iterator iter = this.preloaders.iterator();
        final MyIterator i = new MyIterator();
        i.iter = iter;
        return i;
    }
    
    public ImageLoaderFactory getImageLoaderFactory(final ImageInfo imageInfo, final ImageFlavor flavor) {
        final String mime = imageInfo.getMimeType();
        final Map flavorMap = this.loaders.get(mime);
        if (flavorMap != null) {
            final List factoryList = flavorMap.get(flavor);
            if (factoryList != null && factoryList.size() > 0) {
                final Iterator iter = factoryList.iterator();
                int bestPenalty = Integer.MAX_VALUE;
                ImageLoaderFactory bestFactory = null;
                while (iter.hasNext()) {
                    final ImageLoaderFactory factory = iter.next();
                    if (!factory.isSupported(imageInfo)) {
                        continue;
                    }
                    final ImageLoader loader = factory.newImageLoader(flavor);
                    final int penalty = loader.getUsagePenalty();
                    if (penalty >= bestPenalty) {
                        continue;
                    }
                    bestPenalty = penalty;
                    bestFactory = factory;
                }
                return bestFactory;
            }
        }
        return null;
    }
    
    public ImageLoaderFactory[] getImageLoaderFactories(final ImageInfo imageInfo, final ImageFlavor flavor) {
        final String mime = imageInfo.getMimeType();
        final Collection matches = new TreeSet(new ImageLoaderFactoryComparator(flavor));
        final Map flavorMap = this.loaders.get(mime);
        if (flavorMap != null) {
            for (final Object i : flavorMap.entrySet()) {
                final Map.Entry e = (Map.Entry)i;
                final ImageFlavor checkFlavor = e.getKey();
                if (checkFlavor.isCompatible(flavor)) {
                    final List factoryList = e.getValue();
                    if (factoryList == null || factoryList.size() <= 0) {
                        continue;
                    }
                    for (final Object aFactoryList : factoryList) {
                        final ImageLoaderFactory factory = (ImageLoaderFactory)aFactoryList;
                        if (factory.isSupported(imageInfo)) {
                            matches.add(factory);
                        }
                    }
                }
            }
        }
        if (matches.size() == 0) {
            return null;
        }
        return matches.toArray(new ImageLoaderFactory[matches.size()]);
    }
    
    public ImageLoaderFactory[] getImageLoaderFactories(final String mime) {
        final Map flavorMap = this.loaders.get(mime);
        if (flavorMap != null) {
            final Set factories = new HashSet();
            for (final Object o : flavorMap.values()) {
                final List factoryList = (List)o;
                factories.addAll(factoryList);
            }
            final int factoryCount = factories.size();
            if (factoryCount > 0) {
                return factories.toArray(new ImageLoaderFactory[factoryCount]);
            }
        }
        return new ImageLoaderFactory[0];
    }
    
    public void setAdditionalPenalty(final String className, final Penalty penalty) {
        if (penalty != null) {
            this.additionalPenalties.put(className, penalty);
        }
        else {
            this.additionalPenalties.remove(className);
        }
        this.lastPreloaderSort = -1;
    }
    
    public Penalty getAdditionalPenalty(final String className) {
        final Penalty p = this.additionalPenalties.get(className);
        return (p != null) ? p : Penalty.ZERO_PENALTY;
    }
    
    static {
        log = LogFactory.getLog(ImageImplRegistry.class);
        ImageImplRegistry.defaultInstance = new ImageImplRegistry();
    }
    
    private static class PreloaderHolder
    {
        private ImagePreloader preloader;
        private int identifier;
        
        @Override
        public String toString() {
            return this.preloader + " " + this.identifier;
        }
    }
    
    static class MyIterator implements Iterator
    {
        Iterator iter;
        
        @Override
        public boolean hasNext() {
            return this.iter.hasNext();
        }
        
        @Override
        public Object next() {
            final Object obj = this.iter.next();
            if (obj != null) {
                return ((PreloaderHolder)obj).preloader;
            }
            return null;
        }
        
        @Override
        public void remove() {
            this.iter.remove();
        }
    }
    
    private class ImageLoaderFactoryComparator implements Comparator
    {
        private ImageFlavor targetFlavor;
        
        public ImageLoaderFactoryComparator(final ImageFlavor targetFlavor) {
            this.targetFlavor = targetFlavor;
        }
        
        @Override
        public int compare(final Object o1, final Object o2) {
            final ImageLoaderFactory f1 = (ImageLoaderFactory)o1;
            final ImageLoader l1 = f1.newImageLoader(this.targetFlavor);
            long p1 = l1.getUsagePenalty();
            p1 += ImageImplRegistry.this.getAdditionalPenalty(l1.getClass().getName()).getValue();
            final ImageLoaderFactory f2 = (ImageLoaderFactory)o2;
            final ImageLoader l2 = f2.newImageLoader(this.targetFlavor);
            final long p2 = ImageImplRegistry.this.getAdditionalPenalty(l2.getClass().getName()).getValue();
            return Penalty.truncate(p1 - p2);
        }
    }
}
