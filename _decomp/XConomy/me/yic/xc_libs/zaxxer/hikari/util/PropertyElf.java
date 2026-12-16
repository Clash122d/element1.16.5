// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.zaxxer.hikari.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.HashSet;
import java.util.Set;
import java.lang.reflect.Method;
import java.util.List;
import me.yic.xc_libs.zaxxer.hikari.HikariConfig;
import java.util.Arrays;
import java.util.Properties;
import java.util.regex.Pattern;

public final class PropertyElf
{
    private static final Pattern GETTER_PATTERN;
    
    private PropertyElf() {
    }
    
    public static void setTargetFromProperties(final Object target, final Properties properties) {
        if (target == null || properties == null) {
            return;
        }
        final List<Method> methods = Arrays.asList(target.getClass().getMethods());
        properties.forEach((key, value) -> {
            if (target instanceof HikariConfig && key.toString().startsWith("dataSource.")) {
                ((HikariConfig)target).addDataSourceProperty(key.toString().substring("dataSource.".length()), value);
            }
            else {
                setProperty(target, key.toString(), value, methods);
            }
        });
    }
    
    public static Set<String> getPropertyNames(final Class<?> targetClass) {
        final HashSet<String> set = new HashSet<String>();
        final Matcher matcher = PropertyElf.GETTER_PATTERN.matcher("");
        final Method[] methods = targetClass.getMethods();
        for (int length = methods.length, i = 0; i < length; ++i) {
            final Method method = methods[i];
            String name = method.getName();
            if (method.getParameterTypes().length == 0 && matcher.reset(name).matches()) {
                name = name.replaceFirst("(get|is)", "");
                try {
                    if (targetClass.getMethod("set" + name, method.getReturnType()) != null) {
                        name = Character.toLowerCase(name.charAt(0)) + name.substring(1);
                        set.add(name);
                    }
                }
                catch (final Exception ex) {}
            }
        }
        return set;
    }
    
    public static Object getProperty(final String propName, final Object target) {
        try {
            final String capitalized = "get" + propName.substring(0, 1).toUpperCase(Locale.ENGLISH) + propName.substring(1);
            final Method method = target.getClass().getMethod(capitalized, (Class<?>[])new Class[0]);
            return method.invoke(target, new Object[0]);
        }
        catch (final Exception e) {
            try {
                final String capitalized2 = "is" + propName.substring(0, 1).toUpperCase(Locale.ENGLISH) + propName.substring(1);
                final Method method2 = target.getClass().getMethod(capitalized2, (Class<?>[])new Class[0]);
                return method2.invoke(target, new Object[0]);
            }
            catch (final Exception e2) {
                return null;
            }
        }
    }
    
    public static Properties copyProperties(final Properties props) {
        final Properties copy = new Properties();
        props.forEach((key, value) -> copy.setProperty(key.toString(), value.toString()));
        return copy;
    }
    
    private static void setProperty(final Object target, final String propName, final Object propValue, final List<Method> methods) {
        final Logger logger = LoggerFactory.getLogger((Class)PropertyElf.class);
        final String methodName = "set" + propName.substring(0, 1).toUpperCase(Locale.ENGLISH) + propName.substring(1);
        Method writeMethod = methods.stream().filter(m -> m.getName().equals(methodName) && m.getParameterCount() == 1).findFirst().orElse(null);
        if (writeMethod == null) {
            final String methodName2 = "set" + propName.toUpperCase(Locale.ENGLISH);
            writeMethod = methods.stream().filter(m -> m.getName().equals(methodName2) && m.getParameterCount() == 1).findFirst().orElse(null);
        }
        if (writeMethod == null) {
            logger.error("Property {} does not exist on target {}", (Object)propName, (Object)target.getClass());
            throw new RuntimeException(String.format("Property %s does not exist on target %s", propName, target.getClass()));
        }
        try {
            final Class<?> paramClass = writeMethod.getParameterTypes()[0];
            if (paramClass == Integer.TYPE) {
                writeMethod.invoke(target, Integer.parseInt(propValue.toString()));
            }
            else if (paramClass == Long.TYPE) {
                writeMethod.invoke(target, Long.parseLong(propValue.toString()));
            }
            else if (paramClass == Short.TYPE) {
                writeMethod.invoke(target, Short.parseShort(propValue.toString()));
            }
            else if (paramClass == Boolean.TYPE || paramClass == Boolean.class) {
                writeMethod.invoke(target, Boolean.parseBoolean(propValue.toString()));
            }
            else if (paramClass == String.class) {
                writeMethod.invoke(target, propValue.toString());
            }
            else {
                try {
                    logger.debug("Try to create a new instance of \"{}\"", propValue);
                    writeMethod.invoke(target, Class.forName(propValue.toString()).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]));
                }
                catch (final InstantiationException | ClassNotFoundException e) {
                    logger.debug("Class \"{}\" not found or could not instantiate it (Default constructor)", propValue);
                    writeMethod.invoke(target, propValue);
                }
            }
        }
        catch (final Exception e2) {
            logger.error("Failed to set property {} on target {}", new Object[] { propName, target.getClass(), e2 });
            throw new RuntimeException(e2);
        }
    }
    
    static {
        GETTER_PATTERN = Pattern.compile("(get|is)[A-Z].+");
    }
}
