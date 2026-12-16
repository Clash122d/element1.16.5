// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi;

public interface ScanOptions
{
    boolean canDetectUnlistedClassesInRoot();
    
    boolean canDetectUnlistedClassesInNonRoot();
    
    @Deprecated
    boolean canDetectHibernateMappingFiles();
}
