// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.lang;

import java.io.FilterInputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Map;
import java.util.HashMap;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Array;
import java.io.IOException;
import java.util.Properties;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.File;
import java.io.InputStream;

public final class SystemUtil
{
    public static String XML_PROPERTIES;
    public static String STD_PROPERTIES;
    
    private SystemUtil() {
    }
    
    private static InputStream getResourceAsStream(final ClassLoader classLoader, final String str, final boolean b) {
        InputStream inputStream;
        if (!b) {
            inputStream = classLoader.getResourceAsStream(str);
            if (inputStream != null && str.endsWith(SystemUtil.XML_PROPERTIES)) {
                inputStream = new XMLPropertiesInputStream(inputStream);
            }
        }
        else {
            inputStream = classLoader.getResourceAsStream(str + SystemUtil.STD_PROPERTIES);
            if (inputStream == null) {
                inputStream = classLoader.getResourceAsStream(str + SystemUtil.XML_PROPERTIES);
                if (inputStream != null) {
                    inputStream = new XMLPropertiesInputStream(inputStream);
                }
            }
        }
        return inputStream;
    }
    
    private static InputStream getFileAsStream(final String str, final boolean b) {
        InputStream inputStream = null;
        try {
            if (!b) {
                final File file = new File(str);
                if (file.exists()) {
                    inputStream = new FileInputStream(file);
                    if (str.endsWith(SystemUtil.XML_PROPERTIES)) {
                        inputStream = new XMLPropertiesInputStream(inputStream);
                    }
                }
            }
            else {
                final File file2 = new File(str + SystemUtil.STD_PROPERTIES);
                if (file2.exists()) {
                    inputStream = new FileInputStream(file2);
                }
                else {
                    final File file3 = new File(str + SystemUtil.XML_PROPERTIES);
                    if (file3.exists()) {
                        inputStream = new XMLPropertiesInputStream(new FileInputStream(file3));
                    }
                }
            }
        }
        catch (final FileNotFoundException ex) {}
        return inputStream;
    }
    
    public static Properties loadProperties(final Class clazz, final String s) throws IOException {
        final String s2 = StringUtil.isEmpty(s) ? clazz.getName().replace('.', '/') : s;
        final boolean b = s == null || s.indexOf(46) < 0;
        InputStream inputStream;
        if (clazz == null || (inputStream = getResourceAsStream(clazz.getClassLoader(), s2, b)) == null) {
            if ((inputStream = getResourceAsStream(ClassLoader.getSystemClassLoader(), s2, b)) == null) {
                if ((inputStream = getFileAsStream(s2, b)) == null) {
                    if (b) {
                        throw new FileNotFoundException(s2 + ".properties or " + s2 + ".xml");
                    }
                    throw new FileNotFoundException(s2);
                }
            }
        }
        try {
            return loadProperties(inputStream);
        }
        finally {
            try {
                inputStream.close();
            }
            catch (final IOException ex) {}
        }
    }
    
    public static Properties loadProperties(final Class clazz) throws IOException {
        return loadProperties(clazz, null);
    }
    
    public static Properties loadProperties(final String s) throws IOException {
        return loadProperties(null, s);
    }
    
    private static Properties loadProperties(final InputStream inStream) throws IOException {
        if (inStream == null) {
            throw new IllegalArgumentException("InputStream == null!");
        }
        final Properties properties = new Properties();
        properties.load(inStream);
        return properties;
    }
    
    public static Object clone(final Cloneable obj) throws CloneNotSupportedException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Object[]) {
            return ((Object[])(Object)obj).clone();
        }
        if (obj.getClass().isArray()) {
            final int length = Array.getLength(obj);
            final Object instance = Array.newInstance(obj.getClass().getComponentType(), length);
            System.arraycopy(obj, 0, instance, 0, length);
            return instance;
        }
        try {
            Method declaredMethod = null;
            Class<? extends Cloneable> clazz = obj.getClass();
            while (true) {
                try {
                    declaredMethod = clazz.getDeclaredMethod("clone", (Class<?>[])new Class[0]);
                }
                catch (final NoSuchMethodException ex) {
                    if ((clazz = (Class<? extends Cloneable>)clazz.getSuperclass()) != null) {
                        continue;
                    }
                }
                break;
            }
            if (declaredMethod == null) {
                throw new CloneNotSupportedException(obj.getClass().getName());
            }
            if (!declaredMethod.isAccessible()) {
                declaredMethod.setAccessible(true);
            }
            return declaredMethod.invoke(obj, new Object[0]);
        }
        catch (final SecurityException cause) {
            final CloneNotSupportedException ex2 = new CloneNotSupportedException(obj.getClass().getName());
            ex2.initCause(cause);
            throw ex2;
        }
        catch (final IllegalAccessException ex3) {
            throw new CloneNotSupportedException(obj.getClass().getName());
        }
        catch (final InvocationTargetException ex4) {
            if (ex4.getTargetException() instanceof CloneNotSupportedException) {
                throw (CloneNotSupportedException)ex4.getTargetException();
            }
            if (ex4.getTargetException() instanceof RuntimeException) {
                throw (RuntimeException)ex4.getTargetException();
            }
            if (ex4.getTargetException() instanceof Error) {
                throw (Error)ex4.getTargetException();
            }
            throw new CloneNotSupportedException(obj.getClass().getName());
        }
    }
    
    public static void main(final String[] array) throws CloneNotSupportedException {
        System.out.println("clone: " + array.clone().length + " (" + array.length + ")");
        System.out.println("copy: " + ((String[])clone(array)).length + " (" + array.length + ")");
        final int[] array2 = { 1, 2, 3 };
        System.out.println("Copies: " + ((int[])clone(array2)).length + " (" + array2.length + ")");
        final int[][] array3 = { { 1 }, { 2, 3 }, { 4, 5, 6 } };
        final int[][] array4 = (int[][])clone(array3);
        System.out.println("Copies: " + array4.length + " (" + array3.length + ")");
        System.out.println("Copies0: " + array4[0].length + " (" + array3[0].length + ")");
        System.out.println("Copies1: " + array4[1].length + " (" + array3[1].length + ")");
        System.out.println("Copies2: " + array4[2].length + " (" + array3[2].length + ")");
        final HashMap obj = new HashMap();
        for (final String s : array) {
            obj.put(s, s);
        }
        final Map obj2 = (Map)clone(obj);
        System.out.println("Map : " + obj);
        System.out.println("Copy: " + obj2);
        final Cloneable obj3 = new Cloneable() {};
        final Cloneable obj4 = (Cloneable)clone(obj3);
        System.out.println("cloneable: " + obj3);
        System.out.println("clone: " + obj4);
        AccessController.doPrivileged((PrivilegedAction<Object>)new PrivilegedAction<Void>() {
            @Override
            public Void run() {
                return null;
            }
        }, AccessController.getContext());
    }
    
    public static boolean isClassAvailable(final String s) {
        return isClassAvailable(s, (ClassLoader)null);
    }
    
    public static boolean isClassAvailable(final String s, final Class clazz) {
        return isClassAvailable(s, (clazz != null) ? clazz.getClassLoader() : null);
    }
    
    private static boolean isClassAvailable(final String s, final ClassLoader classLoader) {
        try {
            getClass(s, true, classLoader);
            return true;
        }
        catch (final SecurityException ex) {}
        catch (final ClassNotFoundException ex2) {}
        catch (final LinkageError linkageError) {}
        return false;
    }
    
    public static boolean isFieldAvailable(final String s, final String s2) {
        return isFieldAvailable(s, s2, (ClassLoader)null);
    }
    
    public static boolean isFieldAvailable(final String s, final String s2, final Class clazz) {
        return isFieldAvailable(s, s2, (clazz != null) ? clazz.getClassLoader() : null);
    }
    
    private static boolean isFieldAvailable(final String s, final String name, final ClassLoader classLoader) {
        try {
            if (getClass(s, false, classLoader).getField(name) != null) {
                return true;
            }
        }
        catch (final ClassNotFoundException ex) {}
        catch (final LinkageError linkageError) {}
        catch (final NoSuchFieldException ex2) {}
        return false;
    }
    
    public static boolean isMethodAvailable(final String s, final String s2) {
        return isMethodAvailable(s, s2, null, (ClassLoader)null);
    }
    
    public static boolean isMethodAvailable(final String s, final String s2, final Class[] array) {
        return isMethodAvailable(s, s2, array, (ClassLoader)null);
    }
    
    public static boolean isMethodAvailable(final String s, final String s2, final Class[] array, final Class clazz) {
        return isMethodAvailable(s, s2, array, (clazz != null) ? clazz.getClassLoader() : null);
    }
    
    private static boolean isMethodAvailable(final String s, final String name, final Class[] parameterTypes, final ClassLoader classLoader) {
        try {
            if (getClass(s, false, classLoader).getMethod(name, (Class[])parameterTypes) != null) {
                return true;
            }
        }
        catch (final ClassNotFoundException ex) {}
        catch (final LinkageError linkageError) {}
        catch (final NoSuchMethodException ex2) {}
        return false;
    }
    
    private static Class getClass(final String name, final boolean initialize, final ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(name, initialize, (classLoader != null) ? classLoader : Thread.currentThread().getContextClassLoader());
    }
    
    static {
        SystemUtil.XML_PROPERTIES = ".xml";
        SystemUtil.STD_PROPERTIES = ".properties";
    }
    
    private static class XMLPropertiesInputStream extends FilterInputStream
    {
        public XMLPropertiesInputStream(final InputStream in) {
            super(in);
        }
    }
}
