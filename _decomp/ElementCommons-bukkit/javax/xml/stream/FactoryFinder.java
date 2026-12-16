// 
// Decompiled by Procyon v0.6.0
// 

package javax.xml.stream;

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
    private static boolean debug;
    private static Properties cacheProps;
    private static boolean firstTime;
    private static final int DEFAULT_LINE_LENGTH = 80;
    
    private FactoryFinder() {
    }
    
    private static void dPrint(final String str) {
        if (FactoryFinder.debug) {
            System.err.println("JAXP: " + str);
        }
    }
    
    private static Object newInstance(final String s, ClassLoader classLoader, final boolean b) throws ConfigurationError {
        try {
            Class<?> obj;
            if (classLoader == null) {
                obj = Class.forName(s);
            }
            else {
                try {
                    obj = classLoader.loadClass(s);
                }
                catch (final ClassNotFoundException ex) {
                    if (!b) {
                        throw ex;
                    }
                    classLoader = FactoryFinder.class.getClassLoader();
                    if (classLoader != null) {
                        obj = classLoader.loadClass(s);
                    }
                    else {
                        obj = Class.forName(s);
                    }
                }
            }
            final Object instance = obj.newInstance();
            if (FactoryFinder.debug) {
                dPrint("created new instance of " + obj + " using ClassLoader: " + classLoader);
            }
            return instance;
        }
        catch (final ClassNotFoundException ex2) {
            throw new ConfigurationError("Provider " + s + " not found", ex2);
        }
        catch (final Exception obj2) {
            throw new ConfigurationError("Provider " + s + " could not be instantiated: " + obj2, obj2);
        }
    }
    
    static Object find(final String s, final String s2) throws ConfigurationError {
        ClassLoader classLoader = SecuritySupport.getContextClassLoader();
        if (classLoader == null) {
            classLoader = FactoryFinder.class.getClassLoader();
        }
        return find(s, classLoader, s2);
    }
    
    static Object find(final String str, final ClassLoader classLoader, final String str2) throws ConfigurationError {
        if (FactoryFinder.debug) {
            dPrint("find factoryId =" + str);
        }
        try {
            final String systemProperty = SecuritySupport.getSystemProperty(str);
            if (systemProperty != null && systemProperty.length() > 0) {
                if (FactoryFinder.debug) {
                    dPrint("found system property, value=" + systemProperty);
                }
                return newInstance(systemProperty, classLoader, true);
            }
        }
        catch (final SecurityException ex) {}
        try {
            final String string = SecuritySupport.getSystemProperty("java.home") + File.separator + "lib" + File.separator + "stax.properties";
            if (FactoryFinder.firstTime) {
                synchronized (FactoryFinder.cacheProps) {
                    if (FactoryFinder.firstTime) {
                        final File obj = new File(string);
                        FactoryFinder.firstTime = false;
                        if (SecuritySupport.doesFileExist(obj)) {
                            if (FactoryFinder.debug) {
                                dPrint("Read properties file " + obj);
                            }
                            FactoryFinder.cacheProps.load(SecuritySupport.getFileInputStream(obj));
                        }
                    }
                }
            }
            final String property = FactoryFinder.cacheProps.getProperty(str);
            if (property != null) {
                if (FactoryFinder.debug) {
                    dPrint("found in $java.home/stax.properties, value=" + property);
                }
                return newInstance(property, classLoader, true);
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
            dPrint("loaded from fallback value: " + str2);
        }
        return newInstance(str2, classLoader, true);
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
            dPrint("found jar resource=" + string + " using ClassLoader: " + obj);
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
                dPrint("found in resource, value=" + line);
            }
            return newInstance(line, obj, false);
        }
        return null;
    }
    
    static {
        FactoryFinder.debug = false;
        FactoryFinder.cacheProps = new Properties();
        FactoryFinder.firstTime = true;
        try {
            final String systemProperty = SecuritySupport.getSystemProperty("jaxp.debug");
            FactoryFinder.debug = (systemProperty != null && !"false".equals(systemProperty));
        }
        catch (final SecurityException ex) {
            FactoryFinder.debug = false;
        }
    }
    
    static class ConfigurationError extends Error
    {
        private static final long serialVersionUID = 1L;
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
