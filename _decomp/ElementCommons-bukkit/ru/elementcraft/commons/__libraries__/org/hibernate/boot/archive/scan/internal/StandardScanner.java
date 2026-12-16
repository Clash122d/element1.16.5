// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal.StandardArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.AbstractScannerImpl;

public class StandardScanner extends AbstractScannerImpl
{
    public StandardScanner() {
        this(StandardArchiveDescriptorFactory.INSTANCE);
    }
    
    public StandardScanner(final ArchiveDescriptorFactory value) {
        super(value);
    }
}
