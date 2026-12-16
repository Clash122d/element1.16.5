// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.xml.bind;

import java.security.AccessController;
import java.io.IOException;
import org.w3c.dom.Node;
import java.util.Map;
import java.util.Collections;

public abstract class JAXBContext
{
    public static final String JAXB_CONTEXT_FACTORY = "ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContextFactory";
    
    protected JAXBContext() {
    }
    
    public static JAXBContext newInstance(final String contextPath) throws JAXBException {
        return newInstance(contextPath, getContextClassLoader());
    }
    
    public static JAXBContext newInstance(final String contextPath, final ClassLoader classLoader) throws JAXBException {
        return newInstance(contextPath, classLoader, Collections.emptyMap());
    }
    
    public static JAXBContext newInstance(final String contextPath, final ClassLoader classLoader, final Map<String, ?> properties) throws JAXBException {
        return ContextFinder.find("ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContextFactory", contextPath, classLoader, properties);
    }
    
    public static JAXBContext newInstance(final Class<?>... classesToBeBound) throws JAXBException {
        return newInstance(classesToBeBound, Collections.emptyMap());
    }
    
    public static JAXBContext newInstance(final Class<?>[] classesToBeBound, final Map<String, ?> properties) throws JAXBException {
        if (classesToBeBound == null) {
            throw new IllegalArgumentException();
        }
        for (int i = classesToBeBound.length - 1; i >= 0; --i) {
            if (classesToBeBound[i] == null) {
                throw new IllegalArgumentException();
            }
        }
        return ContextFinder.find(classesToBeBound, properties);
    }
    
    public abstract Unmarshaller createUnmarshaller() throws JAXBException;
    
    public abstract Marshaller createMarshaller() throws JAXBException;
    
    public <T> Binder<T> createBinder(final Class<T> domType) {
        throw new UnsupportedOperationException();
    }
    
    public Binder<Node> createBinder() {
        return this.createBinder(Node.class);
    }
    
    public JAXBIntrospector createJAXBIntrospector() {
        throw new UnsupportedOperationException();
    }
    
    public void generateSchema(final SchemaOutputResolver outputResolver) throws IOException {
        throw new UnsupportedOperationException();
    }
    
    private static ClassLoader getContextClassLoader() {
        if (System.getSecurityManager() == null) {
            return Thread.currentThread().getContextClassLoader();
        }
        return AccessController.doPrivileged(() -> Thread.currentThread().getContextClassLoader());
    }
}
