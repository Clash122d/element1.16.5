// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.InputStreamXmlSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.FileXmlSource;
import java.io.File;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.UrlXmlSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.SourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceStreamLocator;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.MappingBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class XmlMappingBinderAccess
{
    private static final Logger LOG;
    private final ClassLoaderService classLoaderService;
    private final MappingBinder mappingBinder;
    
    public XmlMappingBinderAccess(final ServiceRegistry serviceRegistry) {
        this.classLoaderService = serviceRegistry.getService(ClassLoaderService.class);
        this.mappingBinder = new MappingBinder(serviceRegistry);
    }
    
    public XmlMappingBinderAccess(final ServiceRegistry serviceRegistry, final Function<String, Object> configAccess) {
        this.classLoaderService = serviceRegistry.getService(ClassLoaderService.class);
        this.mappingBinder = new MappingBinder(this.classLoaderService, configAccess);
    }
    
    public MappingBinder getMappingBinder() {
        return this.mappingBinder;
    }
    
    public <X extends BindableMappingDescriptor> Binding<X> bind(final String resource) {
        XmlMappingBinderAccess.LOG.tracef("reading mappings from resource : %s", resource);
        final Origin origin = new Origin(SourceType.RESOURCE, resource);
        final URL url = this.classLoaderService.locateResource(resource);
        if (url == null) {
            throw new MappingNotFoundException(origin);
        }
        return new UrlXmlSource(origin, url).doBind(this.getMappingBinder());
    }
    
    public <X extends BindableMappingDescriptor> Binding<X> bind(final File file) {
        final Origin origin = new Origin(SourceType.FILE, file.getPath());
        XmlMappingBinderAccess.LOG.tracef("reading mappings from file : %s", origin.getName());
        if (!file.exists()) {
            throw new MappingNotFoundException(origin);
        }
        return new FileXmlSource(origin, file).doBind(this.getMappingBinder());
    }
    
    public <X extends BindableMappingDescriptor> Binding<X> bind(final InputStreamAccess xmlInputStreamAccess) {
        XmlMappingBinderAccess.LOG.tracef("reading mappings from InputStreamAccess : %s", xmlInputStreamAccess.getStreamName());
        final Origin origin = new Origin(SourceType.INPUT_STREAM, xmlInputStreamAccess.getStreamName());
        final InputStream xmlInputStream = xmlInputStreamAccess.accessInputStream();
        try {
            return new InputStreamXmlSource(origin, xmlInputStream, false).doBind(this.mappingBinder);
        }
        finally {
            try {
                xmlInputStream.close();
            }
            catch (final IOException e) {
                XmlMappingBinderAccess.LOG.debugf("Unable to close InputStream obtained from InputStreamAccess : %s", xmlInputStreamAccess.getStreamName());
            }
        }
    }
    
    public <X extends BindableMappingDescriptor> Binding<X> bind(final InputStream xmlInputStream) {
        XmlMappingBinderAccess.LOG.trace("reading mappings from InputStream");
        final Origin origin = new Origin(SourceType.INPUT_STREAM, null);
        return new InputStreamXmlSource(origin, xmlInputStream, false).doBind(this.getMappingBinder());
    }
    
    public <X extends BindableMappingDescriptor> Binding<X> bind(final URL url) {
        final String urlExternalForm = url.toExternalForm();
        XmlMappingBinderAccess.LOG.debugf("Reading mapping document from URL : %s", urlExternalForm);
        final Origin origin = new Origin(SourceType.URL, urlExternalForm);
        return new UrlXmlSource(origin, url).doBind(this.getMappingBinder());
    }
    
    static {
        LOG = Logger.getLogger(XmlMappingBinderAccess.class);
    }
}
