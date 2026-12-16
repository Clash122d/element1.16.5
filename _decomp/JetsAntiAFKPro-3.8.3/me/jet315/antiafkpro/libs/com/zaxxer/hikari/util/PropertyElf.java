// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.com.zaxxer.hikari.util;

import me.jet315.antiafkpro.libs.org.slf4j.Logger;
import me.jet315.antiafkpro.libs.org.slf4j.LoggerFactory;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.HashSet;
import java.util.Set;
import java.lang.reflect.Method;
import java.util.List;
import me.jet315.antiafkpro.libs.com.zaxxer.hikari.HikariConfig;
import java.util.Arrays;
import java.util.Properties;
import java.util.regex.Pattern;

public final class PropertyElf
{
    private static final Pattern GETTER_PATTERN;
    
    private PropertyElf() {
    }
    
    public static void setTargetFromProperties(final Object o2, final Properties properties) {
        if (o2 == null || properties == null) {
            return;
        }
        properties.forEach((o4, o5) -> {
            Arrays.asList(o2.getClass().getMethods());
            if (o3 instanceof HikariConfig && o4.toString().startsWith("dataSource.")) {
                ((HikariConfig)o3).addDataSourceProperty(o4.toString().substring("dataSource.".length()), o5);
            }
            else {
                setProperty(o3, o4.toString(), o5, list);
            }
        });
    }
    
    public static Set<String> getPropertyNames(final Class<?> clazz) {
        final HashSet set = new HashSet();
        final Matcher matcher = PropertyElf.GETTER_PATTERN.matcher("");
        for (final Method method : clazz.getMethods()) {
            final String name = method.getName();
            if (method.getParameterTypes().length == 0 && matcher.reset(name).matches()) {
                final String replaceFirst = name.replaceFirst("(get|is)", "");
                try {
                    if (clazz.getMethod("set" + replaceFirst, method.getReturnType()) != null) {
                        set.add(Character.toLowerCase(replaceFirst.charAt(0)) + replaceFirst.substring(1));
                    }
                }
                catch (final Exception ex) {}
            }
        }
        return set;
    }
    
    public static Object getProperty(final String s, final Object o) {
        try {
            return o.getClass().getMethod("get" + s.substring(0, 1).toUpperCase(Locale.ENGLISH) + s.substring(1), (Class<?>[])new Class[0]).invoke(o, new Object[0]);
        }
        catch (final Exception ex) {
            try {
                return o.getClass().getMethod("is" + s.substring(0, 1).toUpperCase(Locale.ENGLISH) + s.substring(1), (Class<?>[])new Class[0]).invoke(o, new Object[0]);
            }
            catch (final Exception ex2) {
                return null;
            }
        }
    }
    
    public static Properties copyProperties(final Properties properties) {
        final Properties properties2 = new Properties();
        properties.forEach((o, o2) -> properties3.setProperty(o.toString(), o2.toString()));
        return properties2;
    }
    
    private static void setProperty(final Object obj, final String s3, final Object o, final List<Method> list) {
        final Logger logger = LoggerFactory.getLogger(PropertyElf.class);
        Method method = list.stream().filter(method2 -> {
            new StringBuilder().append("set").append(s3.substring(0, 1).toUpperCase(Locale.ENGLISH)).append(s3.substring(1)).toString();
            return method2.getName().equals(anObject) && method2.getParameterCount() == 1;
        }).findFirst().orElse(null);
        if (method == null) {
            method = list.stream().filter(method3 -> {
                new StringBuilder().append("set").append(s3.toUpperCase(Locale.ENGLISH)).toString();
                return method3.getName().equals(anObject2) && method3.getParameterCount() == 1;
            }).findFirst().orElse(null);
        }
        if (method == null) {
            logger.error("Property {} does not exist on target {}", s3, obj.getClass());
            throw new RuntimeException(String.format("Property %s does not exist on target %s", s3, obj.getClass()));
        }
        try {
            final Class<?> clazz = method.getParameterTypes()[0];
            if (clazz == Integer.TYPE) {
                method.invoke(obj, Integer.parseInt(o.toString()));
            }
            else if (clazz == Long.TYPE) {
                method.invoke(obj, Long.parseLong(o.toString()));
            }
            else if (clazz == Short.TYPE) {
                method.invoke(obj, Short.parseShort(o.toString()));
            }
            else if (clazz == Boolean.TYPE || clazz == Boolean.class) {
                method.invoke(obj, Boolean.parseBoolean(o.toString()));
            }
            else if (clazz == String.class) {
                method.invoke(obj, o.toString());
            }
            else {
                try {
                    logger.debug("Try to create a new instance of \"{}\"", o);
                    method.invoke(obj, Class.forName(o.toString()).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]));
                }
                catch (final InstantiationException | ClassNotFoundException ex) {
                    logger.debug("Class \"{}\" not found or could not instantiate it (Default constructor)", o);
                    method.invoke(obj, o);
                }
            }
        }
        catch (final Exception cause) {
            logger.error("Failed to set property {} on target {}", s3, obj.getClass(), cause);
            throw new RuntimeException(cause);
        }
    }
    
    static {
        GETTER_PATTERN = Pattern.compile("(get|is)[A-Z].+");
    }
}
