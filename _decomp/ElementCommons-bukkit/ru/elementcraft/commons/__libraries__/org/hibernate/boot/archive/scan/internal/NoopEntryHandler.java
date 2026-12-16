// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntryHandler;

public final class NoopEntryHandler implements ArchiveEntryHandler
{
    public static final ArchiveEntryHandler NOOP_INSTANCE;
    
    private NoopEntryHandler() {
    }
    
    @Override
    public void handleEntry(final ArchiveEntry entry, final ArchiveContext context) {
    }
    
    static {
        NOOP_INSTANCE = new NoopEntryHandler();
    }
}
