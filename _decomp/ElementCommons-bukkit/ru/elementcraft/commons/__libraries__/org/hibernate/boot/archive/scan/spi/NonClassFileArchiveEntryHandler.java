// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.MappingFileDescriptorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.ScanResultCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntryHandler;

public class NonClassFileArchiveEntryHandler implements ArchiveEntryHandler
{
    private final ScanResultCollector resultCollector;
    
    public NonClassFileArchiveEntryHandler(final ScanResultCollector resultCollector) {
        this.resultCollector = resultCollector;
    }
    
    @Override
    public void handleEntry(final ArchiveEntry entry, final ArchiveContext context) {
        this.resultCollector.handleMappingFile(new MappingFileDescriptorImpl(entry.getNameWithinArchive(), entry.getStreamAccess()), context.isRootUrl());
    }
}
