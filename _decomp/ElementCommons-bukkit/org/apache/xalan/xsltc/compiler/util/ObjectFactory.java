// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.compiler.util;

import java.io.UnsupportedEncodingException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.File;
import java.util.Properties;

final class ObjectFactory
{
    private static final String DEFAULT_PROPERTIES_FILENAME = "xalan.properties";
    private static final String SERVICES_PATH = "META-INF/services/";
    private static final boolean DEBUG = false;
    private static Properties fXalanProperties;
    private static long fLastModified;
    static /* synthetic */ Class class$org$apache$xalan$xsltc$compiler$util$ObjectFactory;
    
    static Object createObject(final String factoryId, final String fallbackClassName) throws ConfigurationError {
        return createObject(factoryId, null, fallbackClassName);
    }
    
    static Object createObject(final String factoryId, final String propertiesFilename, final String fallbackClassName) throws ConfigurationError {
        final Class factoryClass = lookUpFactoryClass(factoryId, propertiesFilename, fallbackClassName);
        if (factoryClass == null) {
            throw new ConfigurationError("Provider for " + factoryId + " cannot be found", null);
        }
        try {
            final Object instance = factoryClass.newInstance();
            debugPrintln("created new instance of factory " + factoryId);
            return instance;
        }
        catch (final Exception x) {
            throw new ConfigurationError("Provider for factory " + factoryId + " could not be instantiated: " + x, x);
        }
    }
    
    static Class lookUpFactoryClass(final String factoryId) throws ConfigurationError {
        return lookUpFactoryClass(factoryId, null, null);
    }
    
    static Class lookUpFactoryClass(final String factoryId, final String propertiesFilename, final String fallbackClassName) throws ConfigurationError {
        String factoryClassName = lookUpFactoryClassName(factoryId, propertiesFilename, fallbackClassName);
        final ClassLoader cl = findClassLoader();
        if (factoryClassName == null) {
            factoryClassName = fallbackClassName;
        }
        try {
            final Class providerClass = findProviderClass(factoryClassName, cl, true);
            debugPrintln("created new instance of " + providerClass + " using ClassLoader: " + cl);
            return providerClass;
        }
        catch (final ClassNotFoundException x) {
            throw new ConfigurationError("Provider " + factoryClassName + " not found", x);
        }
        catch (final Exception x2) {
            throw new ConfigurationError("Provider " + factoryClassName + " could not be instantiated: " + x2, x2);
        }
    }
    
    static String lookUpFactoryClassName(final String factoryId, String propertiesFilename, final String fallbackClassName) {
        try {
            final String systemProp = SecuritySupport.getSystemProperty(factoryId);
            if (systemProp != null) {
                debugPrintln("found system property, value=" + systemProp);
                return systemProp;
            }
        }
        catch (final SecurityException ex) {}
        String factoryClassName = null;
        if (propertiesFilename == null) {
            File propertiesFile = null;
            boolean propertiesFileExists = false;
            try {
                final String javah = SecuritySupport.getSystemProperty("java.home");
                propertiesFilename = javah + File.separator + "lib" + File.separator + "xalan.properties";
                propertiesFile = new File(propertiesFilename);
                propertiesFileExists = SecuritySupport.getFileExists(propertiesFile);
            }
            catch (final SecurityException e) {
                ObjectFactory.fLastModified = -1L;
                ObjectFactory.fXalanProperties = null;
            }
            Class class$;
            Class class$org$apache$xalan$xsltc$compiler$util$ObjectFactory;
            if (ObjectFactory.class$org$apache$xalan$xsltc$compiler$util$ObjectFactory == null) {
                class$org$apache$xalan$xsltc$compiler$util$ObjectFactory = (ObjectFactory.class$org$apache$xalan$xsltc$compiler$util$ObjectFactory = (class$ = class$("org.apache.xalan.xsltc.compiler.util.ObjectFactory")));
            }
            else {
                class$ = (class$org$apache$xalan$xsltc$compiler$util$ObjectFactory = ObjectFactory.class$org$apache$xalan$xsltc$compiler$util$ObjectFactory);
            }
            final Class clazz = class$org$apache$xalan$xsltc$compiler$util$ObjectFactory;
            synchronized (class$) {
                boolean loadProperties = false;
                FileInputStream fis = null;
                try {
                    if (ObjectFactory.fLastModified >= 0L) {
                        if (propertiesFileExists && ObjectFactory.fLastModified < (ObjectFactory.fLastModified = SecuritySupport.getLastModified(propertiesFile))) {
                            loadProperties = true;
                        }
                        else if (!propertiesFileExists) {
                            ObjectFactory.fLastModified = -1L;
                            ObjectFactory.fXalanProperties = null;
                        }
                    }
                    else if (propertiesFileExists) {
                        loadProperties = true;
                        ObjectFactory.fLastModified = SecuritySupport.getLastModified(propertiesFile);
                    }
                    if (loadProperties) {
                        ObjectFactory.fXalanProperties = new Properties();
                        fis = SecuritySupport.getFileInputStream(propertiesFile);
                        ObjectFactory.fXalanProperties.load(fis);
                    }
                }
                catch (final Exception x) {
                    ObjectFactory.fXalanProperties = null;
                    ObjectFactory.fLastModified = -1L;
                }
                finally {
                    if (fis != null) {
                        try {
                            fis.close();
                        }
                        catch (final IOException ex2) {}
                    }
                }
            }
            if (ObjectFactory.fXalanProperties != null) {
                factoryClassName = ObjectFactory.fXalanProperties.getProperty(factoryId);
            }
        }
        else {
            FileInputStream fis2 = null;
            try {
                fis2 = SecuritySupport.getFileInputStream(new File(propertiesFilename));
                final Properties props = new Properties();
                props.load(fis2);
                factoryClassName = props.getProperty(factoryId);
            }
            catch (final Exception x2) {}
            finally {
                if (fis2 != null) {
                    try {
                        fis2.close();
                    }
                    catch (final IOException ex3) {}
                }
            }
        }
        if (factoryClassName != null) {
            debugPrintln("found in " + propertiesFilename + ", value=" + factoryClassName);
            return factoryClassName;
        }
        return findJarServiceProviderName(factoryId);
    }
    
    private static void debugPrintln(final String msg) {
    }
    
    static ClassLoader findClassLoader() throws ConfigurationError {
        ClassLoader context;
        ClassLoader chain;
        ClassLoader system;
        for (context = SecuritySupport.getContextClassLoader(), system = (chain = SecuritySupport.getSystemClassLoader()); context != chain; chain = SecuritySupport.getParentClassLoader(chain)) {
            if (chain == null) {
                return context;
            }
        }
        ClassLoader current;
        for (current = ObjectFactory.class.getClassLoader(), chain = system; current != chain; chain = SecuritySupport.getParentClassLoader(chain)) {
            if (chain == null) {
                return current;
            }
        }
        return system;
    }
    
    static Object newInstance(final String className, final ClassLoader cl, final boolean doFallback) throws ConfigurationError {
        try {
            final Class providerClass = findProviderClass(className, cl, doFallback);
            final Object instance = providerClass.newInstance();
            debugPrintln("created new instance of " + providerClass + " using ClassLoader: " + cl);
            return instance;
        }
        catch (final ClassNotFoundException x) {
            throw new ConfigurationError("Provider " + className + " not found", x);
        }
        catch (final Exception x2) {
            throw new ConfigurationError("Provider " + className + " could not be instantiated: " + x2, x2);
        }
    }
    
    static Class findProviderClass(final String className, ClassLoader cl, final boolean doFallback) throws ClassNotFoundException, ConfigurationError {
        final SecurityManager security = System.getSecurityManager();
        try {
            if (security != null) {
                final int lastDot = className.lastIndexOf(46);
                String packageName = className;
                if (lastDot != -1) {
                    packageName = className.substring(0, lastDot);
                }
                security.checkPackageAccess(packageName);
            }
        }
        catch (final SecurityException e) {
            throw e;
        }
        Class providerClass;
        if (cl == null) {
            providerClass = Class.forName(className);
        }
        else {
            try {
                providerClass = cl.loadClass(className);
            }
            catch (final ClassNotFoundException x) {
                if (!doFallback) {
                    throw x;
                }
                final ClassLoader current = ObjectFactory.class.getClassLoader();
                if (current == null) {
                    providerClass = Class.forName(className);
                }
                else {
                    if (cl == current) {
                        throw x;
                    }
                    cl = current;
                    providerClass = cl.loadClass(className);
                }
            }
        }
        return providerClass;
    }
    
    private static String findJarServiceProviderName(final String factoryId) {
        final String serviceId = "META-INF/services/" + factoryId;
        InputStream is = null;
        ClassLoader cl = findClassLoader();
        is = SecuritySupport.getResourceAsStream(cl, serviceId);
        if (is == null) {
            final ClassLoader current = ObjectFactory.class.getClassLoader();
            if (cl != current) {
                cl = current;
                is = SecuritySupport.getResourceAsStream(cl, serviceId);
            }
        }
        if (is == null) {
            return null;
        }
        debugPrintln("found jar resource=" + serviceId + " using ClassLoader: " + cl);
        BufferedReader rd;
        try {
            rd = new BufferedReader(new InputStreamReader(is, "UTF-8"));
        }
        catch (final UnsupportedEncodingException e) {
            rd = new BufferedReader(new InputStreamReader(is));
        }
        String factoryClassName = null;
        try {
            factoryClassName = rd.readLine();
        }
        catch (final IOException x) {
            return null;
        }
        finally {
            try {
                rd.close();
            }
            catch (final IOException ex) {}
        }
        if (factoryClassName != null && !"".equals(factoryClassName)) {
            debugPrintln("found in resource, value=" + factoryClassName);
            return factoryClassName;
        }
        return null;
    }
    
    static /* synthetic */ Class class$(final String x0) {
        try {
            return Class.forName(x0);
        }
        catch (final ClassNotFoundException x) {
            throw new NoClassDefFoundError(x.getMessage());
        }
    }
    
    static {
        ObjectFactory.fXalanProperties = null;
        ObjectFactory.fLastModified = -1L;
    }
    
    static class ConfigurationError extends Error
    {
        static final long serialVersionUID = -4417969773510154215L;
        private Exception exception;
        
        ConfigurationError(final String msg, final Exception x) {
            super(msg);
            this.exception = x;
        }
        
        Exception getException() {
            return this.exception;
        }
    }
}
