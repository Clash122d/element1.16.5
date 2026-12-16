// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanParameters;

public class StandardScanParameters implements ScanParameters
{
    public static final StandardScanParameters INSTANCE;
    
    private StandardScanParameters() {
    }
    
    static {
        INSTANCE = new StandardScanParameters();
    }
}
