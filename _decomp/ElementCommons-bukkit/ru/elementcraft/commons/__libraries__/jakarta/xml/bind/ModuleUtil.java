// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.xml.bind;

import java.io.InputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.logging.Level;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Logger;

class ModuleUtil
{
    private static final Logger LOGGER;
    
    static Class<?>[] getClassesFromContextPath(final String contextPath, final ClassLoader classLoader) throws JAXBException {
        final List<Class<?>> classes = new ArrayList<Class<?>>();
        if (contextPath == null || contextPath.isEmpty()) {
            return classes.toArray(new Class[0]);
        }
        final String[] split;
        final String[] tokens = split = contextPath.split(":");
        for (int length = split.length, i = 0; i < length; ++i) {
            final String pkg = split[i];
            try {
                final Class<?> o = classLoader.loadClass(pkg + ".ObjectFactory");
                classes.add(o);
            }
            catch (final ClassNotFoundException ex) {
                try {
                    final Class<?> firstByJaxbIndex = findFirstByJaxbIndex(pkg, classLoader);
                    if (firstByJaxbIndex != null) {
                        classes.add(firstByJaxbIndex);
                    }
                }
                catch (final IOException e) {
                    throw new JAXBException(e);
                }
            }
        }
        if (ModuleUtil.LOGGER.isLoggable(Level.FINE)) {
            ModuleUtil.LOGGER.log(Level.FINE, "Resolved classes from context path: {0}", classes);
        }
        return classes.toArray(new Class[0]);
    }
    
    static Class<?> findFirstByJaxbIndex(final String pkg, final ClassLoader classLoader) throws IOException, JAXBException {
        final String resource = pkg.replace('.', '/') + "/jaxb.index";
        final InputStream resourceAsStream = classLoader.getResourceAsStream(resource);
        if (resourceAsStream == null) {
            return null;
        }
        final BufferedReader in = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
        try {
            for (String className = in.readLine(); className != null; className = in.readLine()) {
                className = className.trim();
                if (!className.startsWith("#") && className.length() != 0) {
                    try {
                        final Class<?> loadClass = classLoader.loadClass(pkg + "." + className);
                        in.close();
                        return loadClass;
                    }
                    catch (final ClassNotFoundException e) {
                        throw new JAXBException(Messages.format("ContextFinder.ErrorLoadClass", className, pkg), e);
                    }
                    break;
                }
            }
            in.close();
        }
        catch (final Throwable t) {
            try {
                in.close();
            }
            catch (final Throwable exception) {
                t.addSuppressed(exception);
            }
            throw t;
        }
        return null;
    }
    
    public static void delegateAddOpensToImplModule(final Class<?>[] classes, final Class<?> factorySPI) throws JAXBException {
        final Module implModule = factorySPI.getModule();
        final Module jaxbModule = JAXBContext.class.getModule();
        if (!jaxbModule.isNamed()) {
            if (ModuleUtil.LOGGER.isLoggable(Level.FINE)) {
                ModuleUtil.LOGGER.log(Level.FINE, "Using jakarta.xml.bind-api on the class path.");
            }
            return;
        }
        for (final Class<?> cls : classes) {
            final Class<?> jaxbClass = cls.isArray() ? cls.getComponentType() : cls;
            final Module classModule = jaxbClass.getModule();
            final String packageName = jaxbClass.getPackageName();
            if (classModule.isNamed()) {
                if (!classModule.getName().equals("java.base")) {
                    if (!classModule.isOpen(packageName, jaxbModule)) {
                        throw new JAXBException(Messages.format("JAXBClasses.notOpen", packageName, jaxbClass.getName(), classModule.getName()));
                    }
                    classModule.addOpens(packageName, implModule);
                    if (ModuleUtil.LOGGER.isLoggable(Level.FINE)) {
                        ModuleUtil.LOGGER.log(Level.FINE, "Propagating openness of package {0} in {1} to {2}.", new String[] { packageName, classModule.getName(), implModule.getName() });
                    }
                }
            }
        }
    }
    
    static {
        LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.jakarta.xml.bind");
    }
}
