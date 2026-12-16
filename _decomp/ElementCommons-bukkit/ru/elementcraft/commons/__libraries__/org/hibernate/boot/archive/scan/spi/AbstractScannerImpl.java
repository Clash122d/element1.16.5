// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.NoopEntryHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntryHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.JarFileEntryUrlAdjuster;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.ScanResultCollector;
import java.util.HashMap;
import java.net.URL;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;

public abstract class AbstractScannerImpl implements Scanner
{
    private final ArchiveDescriptorFactory archiveDescriptorFactory;
    private final Map<URL, ArchiveDescriptorInfo> archiveDescriptorCache;
    
    protected AbstractScannerImpl(final ArchiveDescriptorFactory archiveDescriptorFactory) {
        this.archiveDescriptorCache = new HashMap<URL, ArchiveDescriptorInfo>();
        this.archiveDescriptorFactory = archiveDescriptorFactory;
    }
    
    @Override
    public ScanResult scan(final ScanEnvironment environment, final ScanOptions options, final ScanParameters parameters) {
        final ScanResultCollector collector = new ScanResultCollector(environment, options, parameters);
        if (environment.getNonRootUrls() != null) {
            final ArchiveContext context = new ArchiveContextImpl(false, collector);
            for (final URL url : environment.getNonRootUrls()) {
                final ArchiveDescriptor descriptor = this.buildArchiveDescriptor(url, environment, false);
                descriptor.visitArchive(context);
            }
        }
        if (environment.getRootUrl() != null) {
            final ArchiveContext context = new ArchiveContextImpl(true, collector);
            final ArchiveDescriptor descriptor2 = this.buildArchiveDescriptor(environment.getRootUrl(), environment, true);
            descriptor2.visitArchive(context);
        }
        return collector.toScanResult();
    }
    
    private ArchiveDescriptor buildArchiveDescriptor(URL url, final ScanEnvironment environment, final boolean isRootUrl) {
        final ArchiveDescriptorInfo descriptorInfo = this.archiveDescriptorCache.get(url);
        ArchiveDescriptor descriptor;
        if (descriptorInfo == null) {
            if (!isRootUrl && this.archiveDescriptorFactory instanceof JarFileEntryUrlAdjuster) {
                url = ((JarFileEntryUrlAdjuster)this.archiveDescriptorFactory).adjustJarFileEntryUrl(url, environment.getRootUrl());
            }
            descriptor = this.archiveDescriptorFactory.buildArchiveDescriptor(url);
            this.archiveDescriptorCache.put(url, new ArchiveDescriptorInfo(descriptor, isRootUrl));
        }
        else {
            this.validateReuse(descriptorInfo, isRootUrl);
            descriptor = descriptorInfo.archiveDescriptor;
        }
        return descriptor;
    }
    
    protected URL resolveNonRootUrl(final URL url) {
        return null;
    }
    
    protected void validateReuse(final ArchiveDescriptorInfo descriptor, final boolean root) {
        throw new IllegalStateException("ArchiveDescriptor reused; can URLs be processed multiple times?");
    }
    
    protected static class ArchiveDescriptorInfo
    {
        public final ArchiveDescriptor archiveDescriptor;
        public final boolean isRoot;
        
        public ArchiveDescriptorInfo(final ArchiveDescriptor archiveDescriptor, final boolean isRoot) {
            this.archiveDescriptor = archiveDescriptor;
            this.isRoot = isRoot;
        }
    }
    
    public static class ArchiveContextImpl implements ArchiveContext
    {
        private final boolean isRootUrl;
        private final ClassFileArchiveEntryHandler classEntryHandler;
        private final PackageInfoArchiveEntryHandler packageEntryHandler;
        private final ArchiveEntryHandler fileEntryHandler;
        
        public ArchiveContextImpl(final boolean isRootUrl, final ScanResultCollector scanResultCollector) {
            this.isRootUrl = isRootUrl;
            this.classEntryHandler = new ClassFileArchiveEntryHandler(scanResultCollector);
            this.packageEntryHandler = new PackageInfoArchiveEntryHandler(scanResultCollector);
            this.fileEntryHandler = new NonClassFileArchiveEntryHandler(scanResultCollector);
        }
        
        @Override
        public boolean isRootUrl() {
            return this.isRootUrl;
        }
        
        @Override
        public ArchiveEntryHandler obtainArchiveEntryHandler(final ArchiveEntry entry) {
            final String nameWithinArchive = entry.getNameWithinArchive();
            if (nameWithinArchive.endsWith("package-info.class")) {
                return this.packageEntryHandler;
            }
            if (nameWithinArchive.endsWith("module-info.class")) {
                return NoopEntryHandler.NOOP_INSTANCE;
            }
            if (nameWithinArchive.endsWith(".class")) {
                return this.classEntryHandler;
            }
            return this.fileEntryHandler;
        }
    }
}
