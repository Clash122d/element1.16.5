// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanParameters;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.Scanner;

public class DisabledScanner implements Scanner
{
    private static final ScanResult emptyScanResult;
    
    @Override
    public ScanResult scan(final ScanEnvironment environment, final ScanOptions options, final ScanParameters parameters) {
        return DisabledScanner.emptyScanResult;
    }
    
    static {
        emptyScanResult = new ScanResultImpl(Collections.emptySet(), Collections.emptySet(), Collections.emptySet());
    }
}
