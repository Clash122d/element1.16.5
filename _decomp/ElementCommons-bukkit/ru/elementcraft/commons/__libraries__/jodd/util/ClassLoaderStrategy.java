// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.lang.reflect.Array;
import java.util.Arrays;

@FunctionalInterface
public interface ClassLoaderStrategy
{
    Class loadClass(final String p0, final ClassLoader p1) throws ClassNotFoundException;
    
    public static class DefaultClassLoaderStrategy implements ClassLoaderStrategy
    {
        public static final String[] PRIMITIVE_TYPE_NAMES;
        public static final Class[] PRIMITIVE_TYPES;
        public static final char[] PRIMITIVE_BYTECODE_NAME;
        protected boolean loadArrayClassByComponentTypes;
        
        public DefaultClassLoaderStrategy() {
            this.loadArrayClassByComponentTypes = false;
        }
        
        public boolean isLoadArrayClassByComponentTypes() {
            return this.loadArrayClassByComponentTypes;
        }
        
        public void setLoadArrayClassByComponentTypes(final boolean loadArrayClassByComponentTypes) {
            this.loadArrayClassByComponentTypes = loadArrayClassByComponentTypes;
        }
        
        public static String prepareArrayClassnameForLoading(String className) {
            final int bracketCount = StringUtil.count(className, '[');
            if (bracketCount == 0) {
                return null;
            }
            final String brackets = StringUtil.repeat('[', bracketCount);
            final int bracketIndex = className.indexOf(91);
            className = className.substring(0, bracketIndex);
            final int primitiveNdx = getPrimitiveClassNameIndex(className);
            if (primitiveNdx >= 0) {
                className = String.valueOf(DefaultClassLoaderStrategy.PRIMITIVE_BYTECODE_NAME[primitiveNdx]);
                return brackets + className;
            }
            return brackets + 'L' + className + ';';
        }
        
        private static int getPrimitiveClassNameIndex(final String className) {
            final int dotIndex = className.indexOf(46);
            if (dotIndex != -1) {
                return -1;
            }
            return Arrays.binarySearch(DefaultClassLoaderStrategy.PRIMITIVE_TYPE_NAMES, className);
        }
        
        @Override
        public Class loadClass(final String className, final ClassLoader classLoader) throws ClassNotFoundException {
            final String arrayClassName = prepareArrayClassnameForLoading(className);
            if (className.indexOf(46) == -1 && arrayClassName == null) {
                final int primitiveNdx = getPrimitiveClassNameIndex(className);
                if (primitiveNdx >= 0) {
                    return DefaultClassLoaderStrategy.PRIMITIVE_TYPES[primitiveNdx];
                }
            }
            if (classLoader != null) {
                final Class klass = this.loadClass(className, arrayClassName, classLoader);
                if (klass != null) {
                    return klass;
                }
            }
            final ClassLoader currentThreadClassLoader = Thread.currentThread().getContextClassLoader();
            if (currentThreadClassLoader != null && currentThreadClassLoader != classLoader) {
                final Class klass2 = this.loadClass(className, arrayClassName, currentThreadClassLoader);
                if (klass2 != null) {
                    return klass2;
                }
            }
            final Class callerClass = ClassUtil.getCallerClass();
            final ClassLoader callerClassLoader = callerClass.getClassLoader();
            if (callerClassLoader != classLoader && callerClassLoader != currentThreadClassLoader) {
                final Class klass3 = this.loadClass(className, arrayClassName, callerClassLoader);
                if (klass3 != null) {
                    return klass3;
                }
            }
            if (arrayClassName != null) {
                try {
                    return this.loadArrayClassByComponentType(className, classLoader);
                }
                catch (final ClassNotFoundException ex) {}
            }
            throw new ClassNotFoundException("Class not found: " + className);
        }
        
        protected Class loadClass(final String className, final String arrayClassName, final ClassLoader classLoader) {
            if (arrayClassName != null) {
                try {
                    if (this.loadArrayClassByComponentTypes) {
                        return this.loadArrayClassByComponentType(className, classLoader);
                    }
                    return Class.forName(arrayClassName, true, classLoader);
                }
                catch (final ClassNotFoundException ex) {}
            }
            try {
                return classLoader.loadClass(className);
            }
            catch (final ClassNotFoundException ex2) {
                return null;
            }
        }
        
        protected Class loadArrayClassByComponentType(final String className, final ClassLoader classLoader) throws ClassNotFoundException {
            final int ndx = className.indexOf(91);
            final int multi = StringUtil.count(className, '[');
            final String componentTypeName = className.substring(0, ndx);
            final Class componentType = this.loadClass(componentTypeName, classLoader);
            if (multi == 1) {
                return Array.newInstance(componentType, 0).getClass();
            }
            int[] multiSizes;
            if (multi == 2) {
                multiSizes = new int[] { 0, 0 };
            }
            else if (multi == 3) {
                multiSizes = new int[] { 0, 0, 0 };
            }
            else {
                multiSizes = (int[])Array.newInstance(Integer.TYPE, multi);
            }
            return Array.newInstance(componentType, multiSizes).getClass();
        }
        
        static {
            PRIMITIVE_TYPE_NAMES = new String[] { "boolean", "byte", "char", "double", "float", "int", "long", "short" };
            PRIMITIVE_TYPES = new Class[] { Boolean.TYPE, Byte.TYPE, Character.TYPE, Double.TYPE, Float.TYPE, Integer.TYPE, Long.TYPE, Short.TYPE };
            PRIMITIVE_BYTECODE_NAME = new char[] { 'Z', 'B', 'C', 'D', 'F', 'I', 'J', 'S' };
        }
    }
}
