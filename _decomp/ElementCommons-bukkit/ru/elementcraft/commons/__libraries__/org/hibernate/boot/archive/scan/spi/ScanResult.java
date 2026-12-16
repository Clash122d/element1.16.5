// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi;

import java.util.Set;

public interface ScanResult
{
    Set<PackageDescriptor> getLocatedPackages();
    
    Set<ClassDescriptor> getLocatedClasses();
    
    Set<MappingFileDescriptor> getLocatedMappingFiles();
}
