// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.MappingFileDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ClassDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.PackageDescriptor;
import java.util.Set;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanResult;

public class ScanResultImpl implements ScanResult, Serializable
{
    private final Set<PackageDescriptor> packageDescriptorSet;
    private final Set<ClassDescriptor> classDescriptorSet;
    private final Set<MappingFileDescriptor> mappingFileSet;
    
    public ScanResultImpl(final Set<PackageDescriptor> packageDescriptorSet, final Set<ClassDescriptor> classDescriptorSet, final Set<MappingFileDescriptor> mappingFileSet) {
        this.packageDescriptorSet = packageDescriptorSet;
        this.classDescriptorSet = classDescriptorSet;
        this.mappingFileSet = mappingFileSet;
    }
    
    @Override
    public Set<PackageDescriptor> getLocatedPackages() {
        return this.packageDescriptorSet;
    }
    
    @Override
    public Set<ClassDescriptor> getLocatedClasses() {
        return this.classDescriptorSet;
    }
    
    @Override
    public Set<MappingFileDescriptor> getLocatedMappingFiles() {
        return this.mappingFileSet;
    }
}
