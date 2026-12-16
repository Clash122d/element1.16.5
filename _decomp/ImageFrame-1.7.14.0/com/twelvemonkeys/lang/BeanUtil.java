// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.lang;

import java.util.Iterator;
import java.util.Map;
import com.twelvemonkeys.util.convert.ConversionException;
import com.twelvemonkeys.util.convert.Converter;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public final class BeanUtil
{
    private BeanUtil() {
    }
    
    public static Object getPropertyValue(final Object o, final String str) {
        if (o == null || str == null || str.length() < 1) {
            return null;
        }
        Class<?> clazz = o.getClass();
        Object invoke = o;
        int index;
        int n = index = 0;
        while (n < str.length() && n >= 0) {
            index = str.indexOf(46, index + 1);
            String s;
            if (index > 0) {
                s = str.substring(n, index);
                n = index + 1;
            }
            else {
                s = str.substring(n);
                n = -1;
            }
            Object[] array = null;
            Class[] parameterTypes = new Class[0];
            final int index2;
            if ((index2 = s.indexOf(91)) > 0) {
                if (!s.endsWith("]")) {
                    return null;
                }
                final String substring = s.substring(index2 + 1, s.length() - 1);
                s = s.substring(0, index2);
                array = new Object[] { null };
                parameterTypes = new Class[] { null };
                if (StringUtil.isNumber(substring)) {
                    try {
                        array[0] = Integer.valueOf(substring);
                        parameterTypes[0] = Integer.TYPE;
                    }
                    catch (final NumberFormatException ex) {}
                }
                else {
                    array[0] = substring.toLowerCase();
                    parameterTypes[0] = String.class;
                }
            }
            final String string = "get" + StringUtil.capitalize(s);
            Method method;
            try {
                method = clazz.getMethod(string, (Class<?>[])parameterTypes);
            }
            catch (final NoSuchMethodException ex2) {
                System.err.print("No method named \"" + string + "()\"");
                if (parameterTypes.length > 0 && parameterTypes[0] != null) {
                    System.err.print(" with the parameter " + parameterTypes[0].getName());
                }
                System.err.println(" in class " + clazz.getName() + "!");
                return null;
            }
            if (method == null) {
                return null;
            }
            try {
                invoke = method.invoke(invoke, array);
            }
            catch (final InvocationTargetException ex3) {
                System.err.println("property=" + str + " & result=" + invoke + " & param=" + Arrays.toString(array));
                ex3.getTargetException().printStackTrace();
                ex3.printStackTrace();
                return null;
            }
            catch (final IllegalAccessException ex4) {
                ex4.printStackTrace();
                return null;
            }
            catch (final NullPointerException ex5) {
                System.err.println(clazz.getName() + "." + method.getName() + "(" + ((parameterTypes.length > 0 && parameterTypes[0] != null) ? parameterTypes[0].getName() : "") + ")");
                ex5.printStackTrace();
                return null;
            }
            if (invoke == null) {
                return null;
            }
            clazz = invoke.getClass();
        }
        return invoke;
    }
    
    public static void setPropertyValue(final Object o, final String s, final Object o2) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        final Class<?> clazz = (o2 != null) ? o2.getClass() : Object.class;
        Object propertyValue = o;
        String substring = s;
        final int index = substring.indexOf(46);
        if (index >= 0) {
            propertyValue = getPropertyValue(propertyValue, substring.substring(0, index));
            substring = substring.substring(index + 1);
        }
        final Object[] args = { o2 };
        getMethodMayModifyParams(propertyValue, "set" + StringUtil.capitalize(substring), new Class[] { clazz }, args).invoke(propertyValue, args);
    }
    
    private static Method getMethodMayModifyParams(final Object o, final String s, final Class[] parameterTypes, final Object[] array) throws NoSuchMethodException {
        Method method = null;
        Class superclass = parameterTypes[0];
        try {
            method = o.getClass().getMethod(s, (Class<?>[])parameterTypes);
        }
        catch (final NoSuchMethodException ex) {
            if (ReflectUtil.isPrimitiveWrapper(superclass)) {
                parameterTypes[0] = ReflectUtil.unwrapType(superclass);
            }
            try {
                method = o.getClass().getMethod(s, (Class<?>[])parameterTypes);
            }
            catch (final Throwable t) {}
            if (method == null) {
                while ((superclass = superclass.getSuperclass()) != null) {
                    parameterTypes[0] = superclass;
                    try {
                        method = o.getClass().getMethod(s, (Class<?>[])parameterTypes);
                    }
                    catch (final Throwable t2) {
                        continue;
                    }
                    break;
                }
            }
            if (method == null) {
                for (final Method method2 : o.getClass().getMethods()) {
                    Label_0215: {
                        if (Modifier.isPublic(method2.getModifiers()) && method2.getName().equals(s) && method2.getReturnType() == Void.TYPE && method2.getParameterTypes().length == 1) {
                            final Class<?> clazz = method2.getParameterTypes()[0];
                            try {
                                array[0] = convertValueToType(array[0], clazz);
                            }
                            catch (final Throwable t3) {
                                break Label_0215;
                            }
                            method = method2;
                            break;
                        }
                    }
                }
            }
            if (method == null) {
                throw ex;
            }
        }
        return method;
    }
    
    private static Object convertValueToType(final Object o, final Class<?> clazz) throws ConversionException {
        if (clazz.isPrimitive()) {
            if (clazz == Boolean.TYPE && o instanceof Boolean) {
                return o;
            }
            if (clazz == Byte.TYPE && o instanceof Byte) {
                return o;
            }
            if (clazz == Character.TYPE && o instanceof Character) {
                return o;
            }
            if (clazz == Double.TYPE && o instanceof Double) {
                return o;
            }
            if (clazz == Float.TYPE && o instanceof Float) {
                return o;
            }
            if (clazz == Integer.TYPE && o instanceof Integer) {
                return o;
            }
            if (clazz == Long.TYPE && o instanceof Long) {
                return o;
            }
            if (clazz == Short.TYPE && o instanceof Short) {
                return o;
            }
        }
        if (o instanceof String) {
            return Converter.getInstance().toObject((String)o, clazz);
        }
        if (clazz == String.class) {
            return Converter.getInstance().toString(o);
        }
        throw new ConversionException("Cannot convert " + o.getClass().getName() + " to " + clazz.getName());
    }
    
    public static <T> T createInstance(final Class<T> clazz, final Object o) throws InvocationTargetException {
        return createInstance(clazz, new Object[] { o });
    }
    
    public static <T> T createInstance(final Class<T> clazz, final Object... initargs) throws InvocationTargetException {
        T instance;
        try {
            Class<?>[] parameterTypes = null;
            if (initargs != null && initargs.length > 0) {
                parameterTypes = new Class[initargs.length];
                for (int i = 0; i < initargs.length; ++i) {
                    parameterTypes[i] = initargs[i].getClass();
                }
            }
            instance = clazz.getConstructor(parameterTypes).newInstance(initargs);
        }
        catch (final NoSuchMethodException ex) {
            return null;
        }
        catch (final IllegalAccessException ex2) {
            return null;
        }
        catch (final IllegalArgumentException ex3) {
            return null;
        }
        catch (final InstantiationException ex4) {
            return null;
        }
        catch (final ExceptionInInitializerError exceptionInInitializerError) {
            return null;
        }
        return instance;
    }
    
    public static Object invokeStaticMethod(final Class<?> clazz, final String s, final Object o) throws InvocationTargetException {
        return invokeStaticMethod(clazz, s, new Object[] { o });
    }
    
    public static Object invokeStaticMethod(final Class<?> clazz, final String name, final Object... args) throws InvocationTargetException {
        Object invoke = null;
        try {
            final Class[] parameterTypes = new Class[args.length];
            for (int i = 0; i < args.length; ++i) {
                parameterTypes[i] = args[i].getClass();
            }
            final Method method = clazz.getMethod(name, (Class[])parameterTypes);
            if (Modifier.isPublic(method.getModifiers()) && Modifier.isStatic(method.getModifiers())) {
                invoke = method.invoke(null, args);
            }
        }
        catch (final NoSuchMethodException ex) {
            return null;
        }
        catch (final IllegalAccessException ex2) {
            return null;
        }
        catch (final IllegalArgumentException ex3) {
            return null;
        }
        return invoke;
    }
    
    public static void configure(final Object o, final Map<String, ?> map) throws InvocationTargetException {
        configure(o, map, false);
    }
    
    public static void configure(final Object o, final Map<String, ?> map, final boolean b) throws InvocationTargetException {
        for (final Map.Entry entry : map.entrySet()) {
            try {
                final String value = StringUtil.valueOf(entry.getKey());
                try {
                    setPropertyValue(o, value, entry.getValue());
                }
                catch (final NoSuchMethodException ex) {
                    if (!b || value.indexOf(45) <= 0) {
                        continue;
                    }
                    setPropertyValue(o, StringUtil.lispToCamel(value, false), entry.getValue());
                }
            }
            catch (final NoSuchMethodException ex2) {}
            catch (final IllegalAccessException ex3) {}
        }
    }
}
