// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanResult;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanParameters;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.MappingFileDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.PackageDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ClassDescriptor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanEnvironment;

public class ScanResultCollector
{
    private final ScanEnvironment environment;
    private final ScanOptions options;
    private final Set<ClassDescriptor> discoveredClasses;
    private final Set<PackageDescriptor> discoveredPackages;
    private final Set<MappingFileDescriptor> discoveredMappingFiles;
    
    public ScanResultCollector(final ScanEnvironment environment, final ScanOptions options, final ScanParameters parameters) {
        this.environment = environment;
        this.options = options;
        if (environment.getExplicitlyListedClassNames() == null) {
            throw new IllegalArgumentException("ScanEnvironment#getExplicitlyListedClassNames should not return null");
        }
        if (environment.getExplicitlyListedMappingFiles() == null) {
            throw new IllegalArgumentException("ScanEnvironment#getExplicitlyListedMappingFiles should not return null");
        }
        this.discoveredPackages = new HashSet<PackageDescriptor>();
        this.discoveredClasses = new HashSet<ClassDescriptor>();
        this.discoveredMappingFiles = new HashSet<MappingFileDescriptor>();
    }
    
    public void handleClass(final ClassDescriptor classDescriptor, final boolean rootUrl) {
        if (!this.isListedOrDetectable(classDescriptor.getName(), rootUrl)) {
            return;
        }
        this.discoveredClasses.add(classDescriptor);
    }
    
    protected boolean isListedOrDetectable(final String name, final boolean rootUrl) {
        if (rootUrl) {
            return this.options.canDetectUnlistedClassesInRoot() || this.environment.getExplicitlyListedClassNames().contains(name);
        }
        return this.options.canDetectUnlistedClassesInNonRoot() || this.environment.getExplicitlyListedClassNames().contains(name);
    }
    
    public void handlePackage(final PackageDescriptor packageDescriptor, final boolean rootUrl) {
        if (!this.isListedOrDetectable(packageDescriptor.getName(), rootUrl)) {
            return;
        }
        this.discoveredPackages.add(packageDescriptor);
    }
    
    public void handleMappingFile(final MappingFileDescriptor mappingFileDescriptor, final boolean rootUrl) {
        if (this.acceptAsMappingFile(mappingFileDescriptor, rootUrl)) {
            this.discoveredMappingFiles.add(mappingFileDescriptor);
        }
    }
    
    private boolean acceptAsMappingFile(final MappingFileDescriptor mappingFileDescriptor, final boolean rootUrl) {
        if (mappingFileDescriptor.getName().endsWith("hbm.xml")) {
            return this.options.canDetectHibernateMappingFiles();
        }
        if (mappingFileDescriptor.getName().endsWith("META-INF/orm.xml")) {
            return !this.environment.getExplicitlyListedMappingFiles().contains("META-INF/orm.xml") || rootUrl;
        }
        return this.environment.getExplicitlyListedMappingFiles().contains(mappingFileDescriptor.getName());
    }
    
    public ScanResult toScanResult() {
        return new ScanResultImpl(Collections.unmodifiableSet((Set<? extends PackageDescriptor>)this.discoveredPackages), Collections.unmodifiableSet((Set<? extends ClassDescriptor>)this.discoveredClasses), Collections.unmodifiableSet((Set<? extends MappingFileDescriptor>)this.discoveredMappingFiles));
    }
}
