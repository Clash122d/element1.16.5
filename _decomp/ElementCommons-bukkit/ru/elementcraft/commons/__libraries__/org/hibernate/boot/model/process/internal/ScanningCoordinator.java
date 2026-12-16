// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal;

import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.PackageDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ClassBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ClassDescriptor;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal.UrlInputStreamAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.SourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.MappingFileDescriptor;
import java.util.Collection;
import java.util.HashSet;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal.StandardArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.StandardScanner;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.Scanner;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanParameters;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal.StandardScanParameters;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ClassLoaderAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.XmlMappingBinderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class ScanningCoordinator
{
    private static final Logger log;
    public static final ScanningCoordinator INSTANCE;
    private static final Class<?>[] SINGLE_ARG;
    
    private ScanningCoordinator() {
    }
    
    public void coordinateScan(final ManagedResourcesImpl managedResources, final BootstrapContext bootstrapContext, final XmlMappingBinderAccess xmlMappingBinderAccess) {
        if (bootstrapContext.getScanEnvironment() == null) {
            return;
        }
        final ClassLoaderAccess classLoaderAccess = new ClassLoaderAccessImpl(bootstrapContext.getJpaTempClassLoader(), bootstrapContext.getServiceRegistry().requireService(ClassLoaderService.class));
        final Scanner scanner = buildScanner(bootstrapContext, classLoaderAccess);
        final ScanResult scanResult = scanner.scan(bootstrapContext.getScanEnvironment(), bootstrapContext.getScanOptions(), StandardScanParameters.INSTANCE);
        this.applyScanResultsToManagedResources(managedResources, scanResult, bootstrapContext, xmlMappingBinderAccess);
    }
    
    private static Scanner buildScanner(final BootstrapContext bootstrapContext, final ClassLoaderAccess classLoaderAccess) {
        final Object scannerSetting = bootstrapContext.getScanner();
        final ArchiveDescriptorFactory archiveDescriptorFactory = bootstrapContext.getArchiveDescriptorFactory();
        if (scannerSetting == null) {
            if (archiveDescriptorFactory == null) {
                return new StandardScanner();
            }
            return new StandardScanner(archiveDescriptorFactory);
        }
        else if (scannerSetting instanceof Scanner) {
            if (archiveDescriptorFactory != null) {
                throw new IllegalStateException("A Scanner instance and an ArchiveDescriptorFactory were both specified; please specify one or the other, or if you need to supply both, Scanner class to use (assuming it has a constructor accepting a ArchiveDescriptorFactory).  Alternatively, just pass the ArchiveDescriptorFactory during your own Scanner constructor assuming it is statically known.");
            }
            return (Scanner)scannerSetting;
        }
        else {
            Class<? extends Scanner> scannerImplClass;
            if (scannerSetting instanceof Class) {
                scannerImplClass = (Class)scannerSetting;
            }
            else {
                scannerImplClass = classLoaderAccess.classForName(scannerSetting.toString());
            }
            if (archiveDescriptorFactory != null) {
                try {
                    final Constructor<? extends Scanner> constructor = scannerImplClass.getConstructor(ScanningCoordinator.SINGLE_ARG);
                    try {
                        return (Scanner)constructor.newInstance(archiveDescriptorFactory);
                    }
                    catch (final Exception e) {
                        throw new IllegalStateException("Error trying to instantiate custom specified Scanner [" + scannerImplClass.getName(), (Throwable)e);
                    }
                }
                catch (final NoSuchMethodException e2) {
                    throw new IllegalArgumentException("Configuration named a custom Scanner and a custom ArchiveDescriptorFactory, but Scanner impl did not define a constructor accepting ArchiveDescriptorFactory");
                }
            }
            try {
                final Constructor<? extends Scanner> constructor = scannerImplClass.getConstructor(ScanningCoordinator.SINGLE_ARG);
                try {
                    return (Scanner)constructor.newInstance(StandardArchiveDescriptorFactory.INSTANCE);
                }
                catch (final Exception e) {
                    throw new IllegalStateException("Error trying to instantiate custom specified Scanner [" + scannerImplClass.getName(), (Throwable)e);
                }
            }
            catch (final NoSuchMethodException e2) {
                try {
                    final Constructor<? extends Scanner> constructor2 = scannerImplClass.getConstructor((Class<?>[])new Class[0]);
                    try {
                        return (Scanner)constructor2.newInstance(new Object[0]);
                    }
                    catch (final Exception e3) {
                        throw new IllegalStateException("Error trying to instantiate custom specified Scanner [" + scannerImplClass.getName(), (Throwable)e3);
                    }
                }
                catch (final NoSuchMethodException ignore) {
                    throw new IllegalArgumentException("Configuration named a custom Scanner, but we were unable to locate an appropriate constructor");
                }
            }
        }
    }
    
    public void applyScanResultsToManagedResources(final ManagedResourcesImpl managedResources, final ScanResult scanResult, final BootstrapContext bootstrapContext, final XmlMappingBinderAccess xmlMappingBinderAccess) {
        final ScanEnvironment scanEnvironment = bootstrapContext.getScanEnvironment();
        final ClassLoaderService classLoaderService = bootstrapContext.getServiceRegistry().requireService(ClassLoaderService.class);
        final Set<String> nonLocatedMappingFileNames = new HashSet<String>();
        final List<String> explicitMappingFileNames = scanEnvironment.getExplicitlyListedMappingFiles();
        if (explicitMappingFileNames != null) {
            nonLocatedMappingFileNames.addAll(explicitMappingFileNames);
        }
        if (xmlMappingBinderAccess != null) {
            for (final MappingFileDescriptor mappingFileDescriptor : scanResult.getLocatedMappingFiles()) {
                managedResources.addXmlBinding(xmlMappingBinderAccess.bind(mappingFileDescriptor.getStreamAccess()));
                nonLocatedMappingFileNames.remove(mappingFileDescriptor.getName());
            }
            for (final String name : nonLocatedMappingFileNames) {
                final URL url = classLoaderService.locateResource(name);
                if (url == null) {
                    throw new MappingException("Unable to resolve explicitly named mapping-file : " + name, new Origin(SourceType.RESOURCE, name));
                }
                final UrlInputStreamAccess inputStreamAccess = new UrlInputStreamAccess(url);
                managedResources.addXmlBinding(xmlMappingBinderAccess.bind(inputStreamAccess));
            }
        }
        final List<String> unresolvedListedClassNames = (scanEnvironment.getExplicitlyListedClassNames() == null) ? new ArrayList<String>() : new ArrayList<String>(scanEnvironment.getExplicitlyListedClassNames());
        for (final ClassDescriptor classDescriptor : scanResult.getLocatedClasses()) {
            if (classDescriptor.getCategorization() == ClassDescriptor.Categorization.CONVERTER) {
                managedResources.addAttributeConverterDefinition(new ClassBasedConverterDescriptor(classLoaderService.classForName(classDescriptor.getName()), bootstrapContext.getClassmateContext()));
            }
            else if (classDescriptor.getCategorization() == ClassDescriptor.Categorization.MODEL) {
                managedResources.addAnnotatedClassName(classDescriptor.getName());
            }
            unresolvedListedClassNames.remove(classDescriptor.getName());
        }
        for (final PackageDescriptor packageDescriptor : scanResult.getLocatedPackages()) {
            managedResources.addAnnotatedPackageName(packageDescriptor.getName());
            unresolvedListedClassNames.remove(packageDescriptor.getName());
        }
        for (String unresolvedListedClassName : unresolvedListedClassNames) {
            final String classFileName = unresolvedListedClassName.replace('.', '/') + ".class";
            final URL classFileUrl = classLoaderService.locateResource(classFileName);
            if (classFileUrl != null) {
                managedResources.addAnnotatedClassName(unresolvedListedClassName);
            }
            else {
                final String packageInfoFileName = unresolvedListedClassName.replace('.', '/') + "/package-info.class";
                final URL packageInfoFileUrl = classLoaderService.locateResource(packageInfoFileName);
                if (packageInfoFileUrl != null) {
                    managedResources.addAnnotatedPackageName(unresolvedListedClassName);
                }
                else {
                    try {
                        final Class<?> clazz = classLoaderService.classForName(unresolvedListedClassName);
                        managedResources.addAnnotatedClassReference(clazz);
                    }
                    catch (final ClassLoadingException ex) {
                        if (!ScanningCoordinator.log.isDebugEnabled()) {
                            continue;
                        }
                        ScanningCoordinator.log.debugf("Unable to resolve class [%s] named in persistence unit [%s]", unresolvedListedClassName, scanEnvironment.getRootUrl());
                    }
                }
            }
        }
    }
    
    static {
        log = Logger.getLogger(ScanningCoordinator.class);
        INSTANCE = new ScanningCoordinator();
        SINGLE_ARG = new Class[] { ArchiveDescriptorFactory.class };
    }
}
