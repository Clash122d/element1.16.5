// 
// Decompiled by Procyon v0.6.0
// 

package javax.xml.datatype;

import java.net.URL;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.io.File;
import java.util.Properties;

final class FactoryFinder
{
    private static final String CLASS_NAME = "javax.xml.datatype.FactoryFinder";
    private static boolean debug;
    private static Properties cacheProps;
    private static boolean firstTime;
    private static final int DEFAULT_LINE_LENGTH = 80;
    
    private FactoryFinder() {
    }
    
    private static void debugPrintln(final String str) {
        if (FactoryFinder.debug) {
            System.err.println("javax.xml.datatype.FactoryFinder:" + str);
        }
    }
    
    private static ClassLoader findClassLoader() throws ConfigurationError {
        ClassLoader classLoader = SecuritySupport.getContextClassLoader();
        if (FactoryFinder.debug) {
            debugPrintln("Using context class loader: " + classLoader);
        }
        if (classLoader == null) {
            classLoader = FactoryFinder.class.getClassLoader();
            if (FactoryFinder.debug) {
                debugPrintln("Using the class loader of FactoryFinder: " + classLoader);
            }
        }
        return classLoader;
    }
    
    static Object newInstance(final String str, final ClassLoader classLoader) throws ConfigurationError {
        try {
            Class<?> clazz;
            if (classLoader == null) {
                clazz = Class.forName(str);
            }
            else {
                clazz = classLoader.loadClass(str);
            }
            if (FactoryFinder.debug) {
                debugPrintln("Loaded " + str + " from " + which(clazz));
            }
            return clazz.newInstance();
        }
        catch (final ClassNotFoundException ex) {
            throw new ConfigurationError("Provider " + str + " not found", ex);
        }
        catch (final Exception obj) {
            throw new ConfigurationError("Provider " + str + " could not be instantiated: " + obj, obj);
        }
    }
    
    static Object find(final String str, final String str2) throws ConfigurationError {
        final ClassLoader classLoader = findClassLoader();
        try {
            final String systemProperty = SecuritySupport.getSystemProperty(str);
            if (systemProperty != null && systemProperty.length() > 0) {
                if (FactoryFinder.debug) {
                    debugPrintln("found " + systemProperty + " in the system property " + str);
                }
                return newInstance(systemProperty, classLoader);
            }
        }
        catch (final SecurityException ex) {}
        try {
            final String string = SecuritySupport.getSystemProperty("java.home") + File.separator + "lib" + File.separator + "jaxp.properties";
            if (FactoryFinder.firstTime) {
                synchronized (FactoryFinder.cacheProps) {
                    if (FactoryFinder.firstTime) {
                        final File obj = new File(string);
                        FactoryFinder.firstTime = false;
                        if (SecuritySupport.doesFileExist(obj)) {
                            if (FactoryFinder.debug) {
                                debugPrintln("Read properties file " + obj);
                            }
                            FactoryFinder.cacheProps.load(SecuritySupport.getFileInputStream(obj));
                        }
                    }
                }
            }
            final String property = FactoryFinder.cacheProps.getProperty(str);
            if (FactoryFinder.debug) {
                debugPrintln("found " + property + " in $java.home/jaxp.properties");
            }
            if (property != null) {
                return newInstance(property, classLoader);
            }
        }
        catch (final Exception ex2) {
            if (FactoryFinder.debug) {
                ex2.printStackTrace();
            }
        }
        final Object jarServiceProvider = findJarServiceProvider(str);
        if (jarServiceProvider != null) {
            return jarServiceProvider;
        }
        if (str2 == null) {
            throw new ConfigurationError("Provider for " + str + " cannot be found", null);
        }
        if (FactoryFinder.debug) {
            debugPrintln("loaded from fallback value: " + str2);
        }
        return newInstance(str2, classLoader);
    }
    
    private static Object findJarServiceProvider(final String str) throws ConfigurationError {
        final String string = "META-INF/services/" + str;
        ClassLoader obj = SecuritySupport.getContextClassLoader();
        InputStream inputStream;
        if (obj != null) {
            inputStream = SecuritySupport.getResourceAsStream(obj, string);
            if (inputStream == null) {
                obj = FactoryFinder.class.getClassLoader();
                inputStream = SecuritySupport.getResourceAsStream(obj, string);
            }
        }
        else {
            obj = FactoryFinder.class.getClassLoader();
            inputStream = SecuritySupport.getResourceAsStream(obj, string);
        }
        if (inputStream == null) {
            return null;
        }
        if (FactoryFinder.debug) {
            debugPrintln("found jar resource=" + string + " using ClassLoader: " + obj);
        }
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"), 80);
        }
        catch (final UnsupportedEncodingException ex) {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 80);
        }
        String line = null;
        try {
            line = bufferedReader.readLine();
        }
        catch (final IOException ex2) {
            return null;
        }
        finally {
            try {
                bufferedReader.close();
            }
            catch (final IOException ex3) {}
        }
        if (line != null && !"".equals(line)) {
            if (FactoryFinder.debug) {
                debugPrintln("found in resource, value=" + line);
            }
            return newInstance(line, obj);
        }
        return null;
    }
    
    private static String which(final Class clazz) {
        try {
            final String string = clazz.getName().replace('.', '/') + ".class";
            final ClassLoader classLoader = clazz.getClassLoader();
            URL url;
            if (classLoader != null) {
                url = classLoader.getResource(string);
            }
            else {
                url = ClassLoader.getSystemResource(string);
            }
            if (url != null) {
                return url.toString();
            }
        }
        catch (final VirtualMachineError virtualMachineError) {
            throw virtualMachineError;
        }
        catch (final ThreadDeath threadDeath) {
            throw threadDeath;
        }
        catch (final Throwable t) {
            if (FactoryFinder.debug) {
                t.printStackTrace();
            }
        }
        return "unknown location";
    }
    
    static {
        FactoryFinder.debug = false;
        FactoryFinder.cacheProps = new Properties();
        FactoryFinder.firstTime = true;
        try {
            final String systemProperty = SecuritySupport.getSystemProperty("jaxp.debug");
            FactoryFinder.debug = (systemProperty != null && !"false".equals(systemProperty));
        }
        catch (final Exception ex) {
            FactoryFinder.debug = false;
        }
    }
    
    static class ConfigurationError extends Error
    {
        private static final long serialVersionUID = -3644413026244211347L;
        private Exception exception;
        
        ConfigurationError(final String message, final Exception exception) {
            super(message);
            this.exception = exception;
        }
        
        Exception getException() {
            return this.exception;
        }
    }
}
