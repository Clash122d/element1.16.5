// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.placeholder.auto;

import org.slf4j.LoggerFactory;
import org.by1337.blib.chat.placeholder.auto.name.CamelCaseToSnakeCaseNameFactory;
import org.by1337.blib.chat.placeholder.auto.annotations.CustomPlaceholderNameFactory;
import org.by1337.blib.chat.placeholder.auto.annotations.PlaceholderName;
import org.by1337.blib.util.invoke.LambdaMetafactoryUtil;
import java.lang.reflect.Field;
import org.by1337.blib.chat.placeholder.auto.annotations.ExcludeFromPlaceholders;
import org.by1337.blib.chat.placeholder.auto.annotations.IncludeInPlaceholders;
import java.lang.reflect.Modifier;
import org.by1337.blib.chat.placeholder.auto.annotations.IncludeAllInPlaceholders;
import java.lang.annotation.Annotation;
import org.by1337.blib.chat.placeholder.auto.annotations.AutoPlaceholderGeneration;
import java.util.HashMap;
import java.util.function.Supplier;
import org.by1337.blib.chat.placeholder.Placeholder;
import java.util.function.Function;
import org.by1337.blib.util.Pair;
import java.util.Map;
import org.slf4j.Logger;

public class PlaceholderFinder
{
    private static final Logger LOGGER;
    private static final Map<Class<?>, PlaceholderNameFactory> typeToNameFactory;
    private static final Map<String, Pair<ClassLoader, Map<String, Function<Object, Object>>>> CACHE;
    
    public static Map<String, Supplier<Object>> findPlaceholders(final Placeholder instance, final Class<?> in) {
        final Map<String, Function<Object, Object>> raw = findPlaceholders(in);
        if (raw.isEmpty()) {
            return Map.of();
        }
        final Map<String, Supplier<Object>> result = new HashMap<String, Supplier<Object>>();
        raw.forEach((k, f) -> result.put(k, () -> f.apply(instance)));
        return result;
    }
    
    private static Map<String, Function<Object, Object>> findPlaceholders(final Class<?> in) {
        if (!in.isAnnotationPresent(AutoPlaceholderGeneration.class)) {
            return Map.of();
        }
        final Pair<ClassLoader, Map<String, Function<Object, Object>>> cached = PlaceholderFinder.CACHE.get(in.getCanonicalName());
        if (cached != null && cached.getLeft() == in.getClassLoader()) {
            return cached.getRight();
        }
        final boolean includeAll = in.isAnnotationPresent(IncludeAllInPlaceholders.class);
        final Map<String, Function<Object, Object>> placeholders = new HashMap<String, Function<Object, Object>>();
        final PlaceholderNameFactory nameFactory = getNameFactory(in);
        for (final Field field : in.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                if (includeAll || field.isAnnotationPresent(IncludeInPlaceholders.class)) {
                    if (!field.isAnnotationPresent(ExcludeFromPlaceholders.class)) {
                        processField(field, placeholders, nameFactory);
                    }
                }
            }
        }
        PlaceholderFinder.CACHE.put(in.getCanonicalName(), Pair.of(in.getClassLoader(), placeholders));
        return placeholders;
    }
    
    private static void processField(final Field field, final Map<String, Function<Object, Object>> map, final PlaceholderNameFactory nameFactory) {
        try {
            field.setAccessible(true);
            final Function<Object, Object> getter = LambdaMetafactoryUtil.getterOf(field);
            String name;
            if (field.isAnnotationPresent(PlaceholderName.class)) {
                name = field.getAnnotation(PlaceholderName.class).name();
            }
            else {
                name = nameFactory.toName(field);
            }
            map.put("{" + name, getter);
        }
        catch (final Throwable e) {
            PlaceholderFinder.LOGGER.error("Error processing field {}", (Object)field.getName(), (Object)e);
        }
    }
    
    private static PlaceholderNameFactory getNameFactory(final Class<?> in) {
        if (in.isAnnotationPresent(CustomPlaceholderNameFactory.class)) {
            final Class<?> type = in.getAnnotation(CustomPlaceholderNameFactory.class).value();
            return PlaceholderFinder.typeToNameFactory.computeIfAbsent(type, k -> {
                try {
                    return (PlaceholderNameFactory)type.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                }
                catch (final Throwable t) {
                    PlaceholderFinder.LOGGER.error("Failed to create placeholder name factory {}", (Object)type.getCanonicalName(), (Object)t);
                    return (PlaceholderNameFactory)CamelCaseToSnakeCaseNameFactory.INSTANCE;
                }
            });
        }
        return CamelCaseToSnakeCaseNameFactory.INSTANCE;
    }
    
    static {
        LOGGER = LoggerFactory.getLogger("BLib");
        typeToNameFactory = new HashMap<Class<?>, PlaceholderNameFactory>();
        CACHE = new HashMap<String, Pair<ClassLoader, Map<String, Function<Object, Object>>>>();
    }
}
