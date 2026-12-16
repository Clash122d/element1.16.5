// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.PackageDescriptorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.ScanResultCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntryHandler;

public class PackageInfoArchiveEntryHandler implements ArchiveEntryHandler
{
    private final ScanResultCollector resultCollector;
    
    public PackageInfoArchiveEntryHandler(final ScanResultCollector resultCollector) {
        this.resultCollector = resultCollector;
    }
    
    @Override
    public void handleEntry(final ArchiveEntry entry, final ArchiveContext context) {
        if (entry.getNameWithinArchive().equals("package-info.class")) {
            return;
        }
        this.resultCollector.handlePackage(this.toPackageDescriptor(entry), context.isRootUrl());
    }
    
    protected PackageDescriptor toPackageDescriptor(final ArchiveEntry entry) {
        final String packageInfoFilePath = entry.getNameWithinArchive();
        final String packageName = packageInfoFilePath.substring(0, packageInfoFilePath.lastIndexOf(47)).replace('/', '.');
        return new PackageDescriptorImpl(packageName, entry.getStreamAccess());
    }
}
