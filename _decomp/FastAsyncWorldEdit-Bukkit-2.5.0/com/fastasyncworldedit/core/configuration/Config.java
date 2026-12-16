// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.configuration;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.lang.reflect.Modifier;
import java.util.Locale;
import java.util.Arrays;
import java.lang.invoke.MethodHandles;
import java.util.Map;
import java.lang.reflect.ParameterizedType;
import java.util.HashMap;
import com.fastasyncworldedit.core.util.StringMan;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import com.fastasyncworldedit.core.configuration.file.YamlConfiguration;
import java.io.File;
import java.lang.reflect.Field;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.ByteArrayOutputStream;
import org.apache.logging.log4j.Logger;

public class Config
{
    private static final Logger LOGGER;
    
    public Config() {
        this.save(new PrintWriter(new ByteArrayOutputStream(0)), this.getClass(), this, 0);
    }
    
    private <T> T get(final String key, final Class<?> root) {
        final String[] split = key.split("\\.");
        final Object instance = this.getInstance(split, root);
        if (instance != null) {
            final Field field = this.getField(split, instance);
            if (field != null) {
                try {
                    return (T)field.get(instance);
                }
                catch (final IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
        Config.LOGGER.error("Failed to get config option: {}", (Object)key);
        return null;
    }
    
    private void set(final String key, Object value, final Class<?> root) {
        final String[] split = key.split("\\.");
        final Object instance = this.getInstance(split, root);
        if (instance != null) {
            final Field field = this.getField(split, instance);
            if (field != null) {
                try {
                    if (field.getAnnotation(Final.class) != null) {
                        return;
                    }
                    if (field.getType() == String.class && !(value instanceof String)) {
                        value = "" + value;
                    }
                    field.set(instance, value);
                    return;
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        Config.LOGGER.error("Failed to set config option: {}: {} | {} | {}.yml", (Object)key, value, instance, (Object)root.getSimpleName());
    }
    
    public boolean load(final File file) {
        if (!file.exists()) {
            return false;
        }
        final YamlConfiguration yml = YamlConfiguration.loadConfiguration(file);
        for (final String key : yml.getKeys(true)) {
            final Object value = yml.get(key);
            if (value instanceof MemorySection) {
                continue;
            }
            this.set(key, value, this.getClass());
        }
        return true;
    }
    
    public void save(final File file) {
        try {
            if (!file.exists()) {
                final File parent = file.getParentFile();
                if (parent != null) {
                    file.getParentFile().mkdirs();
                }
                file.createNewFile();
            }
            final PrintWriter writer = new PrintWriter(file);
            final Object instance = this;
            this.save(writer, this.getClass(), instance, 0);
            writer.close();
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    private String toYamlString(final Object value, final String spacing) {
        if (value instanceof List) {
            final Collection<?> listValue = (Collection<?>)value;
            if (listValue.isEmpty()) {
                return "[]";
            }
            final StringBuilder m = new StringBuilder();
            for (final Object obj : listValue) {
                m.append(System.lineSeparator()).append(spacing).append("- ").append(this.toYamlString(obj, spacing));
            }
            return m.toString();
        }
        else {
            if (!(value instanceof String)) {
                return (value != null) ? value.toString() : "null";
            }
            final String stringValue = (String)value;
            if (stringValue.isEmpty()) {
                return "''";
            }
            return "\"" + stringValue;
        }
    }
    
    private void save(final PrintWriter writer, final Class<?> clazz, final Object instance, final int indent) {
        try {
            final String CTRF = System.lineSeparator();
            final String spacing = StringMan.repeat(" ", indent);
            final HashMap<Class<?>, Object> instances = new HashMap<Class<?>, Object>();
            final Field[] fields = clazz.getFields();
            for (int length = fields.length, i = 0; i < length; ++i) {
                final Field field = fields[i];
                if (field.getAnnotation(Ignore.class) == null) {
                    Class<?> current = field.getType();
                    if (field.getAnnotation(Ignore.class) == null) {
                        Comment comment = field.getAnnotation(Comment.class);
                        if (comment != null) {
                            final String[] value2 = comment.value();
                            for (int length2 = value2.length, j = 0; j < length2; ++j) {
                                final String commentLine = value2[j];
                                writer.write(spacing + "# " + commentLine + CTRF);
                            }
                        }
                        if (current == ConfigBlock.class) {
                            current = (Class)((ParameterizedType)field.getGenericType()).getActualTypeArguments()[0];
                            comment = current.getAnnotation(Comment.class);
                            if (comment != null) {
                                final String[] value3 = comment.value();
                                for (int length3 = value3.length, k = 0; k < length3; ++k) {
                                    final String commentLine = value3[k];
                                    writer.write(spacing + "# " + commentLine + CTRF);
                                }
                            }
                            final BlockName blockNames = current.getAnnotation(BlockName.class);
                            if (blockNames != null) {
                                writer.write(spacing + this.toNodeName(current.getSimpleName()) + ":" + CTRF);
                                ConfigBlock configBlock = (ConfigBlock)field.get(instance);
                                if (configBlock == null || configBlock.getInstances().isEmpty()) {
                                    configBlock = new ConfigBlock();
                                    field.set(instance, configBlock);
                                    for (final String blockName : blockNames.value()) {
                                        configBlock.put(blockName, current.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]));
                                    }
                                }
                                for (Map.Entry<String, Object> entry : configBlock.getRaw().entrySet()) {
                                    final String key = entry.getKey();
                                    writer.write(spacing + "  " + this.toNodeName(key) + ":" + CTRF);
                                    this.save(writer, current, entry.getValue(), indent + 4);
                                }
                            }
                        }
                        else {
                            final Create create = field.getAnnotation(Create.class);
                            if (create != null) {
                                Object value = field.get(instance);
                                this.setAccessible(field);
                                if (indent == 0) {
                                    writer.write(CTRF);
                                }
                                comment = current.getAnnotation(Comment.class);
                                if (comment != null) {
                                    final String[] value5 = comment.value();
                                    for (int length5 = value5.length, n = 0; n < length5; ++n) {
                                        final String commentLine2 = value5[n];
                                        writer.write(spacing + "# " + commentLine2 + CTRF);
                                    }
                                }
                                writer.write(spacing + this.toNodeName(current.getSimpleName()) + ":" + CTRF);
                                if (value == null) {
                                    field.set(instance, value = current.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]));
                                    instances.put(current, value);
                                }
                                this.save(writer, current, value, indent + 2);
                            }
                            else {
                                writer.write(spacing + this.toNodeName(field.getName() + ": ") + this.toYamlString(field.get(instance), spacing) + CTRF);
                            }
                        }
                    }
                }
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    private Field getField(final String[] split, final Object instance) {
        try {
            final Field field = instance.getClass().getField(this.toFieldName(split[split.length - 1]));
            this.setAccessible(field);
            return field;
        }
        catch (final Throwable ignored) {
            Config.LOGGER.warn("Invalid config field: {} for {}", (Object)StringMan.join(split, "."), (Object)this.toNodeName(instance.getClass().getSimpleName()));
            return null;
        }
    }
    
    private Object getInstance(String[] split, final Class<?> root) {
        try {
            Class<?> clazz = (root == null) ? MethodHandles.lookup().lookupClass() : root;
            Object instance = this;
            while (split.length > 0) {
                if (split.length == 1) {
                    return instance;
                }
                Class<?> found = null;
                final Class<?>[] declaredClasses;
                final Class<?>[] classes = declaredClasses = clazz.getDeclaredClasses();
                for (final Class<?> current : declaredClasses) {
                    if (StringMan.isEqual(current.getSimpleName(), this.toFieldName(split[0]))) {
                        found = current;
                        break;
                    }
                }
                try {
                    final Field instanceField = clazz.getDeclaredField(this.toFieldName(split[0]));
                    this.setAccessible(instanceField);
                    if (instanceField.getType() != ConfigBlock.class) {
                        Object value = instanceField.get(instance);
                        if (value == null) {
                            value = found.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                            instanceField.set(instance, value);
                        }
                        clazz = found;
                        instance = value;
                        split = Arrays.copyOfRange(split, 1, split.length);
                        continue;
                    }
                    ConfigBlock value2 = (ConfigBlock)instanceField.get(instance);
                    if (value2 == null) {
                        value2 = new ConfigBlock();
                        instanceField.set(instance, value2);
                    }
                    instance = value2.get(split[1]);
                    if (instance == null) {
                        instance = found.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                        value2.put(split[1], instance);
                    }
                    clazz = found;
                    split = Arrays.copyOfRange(split, 2, split.length);
                    continue;
                }
                catch (final NoSuchFieldException ex) {
                    if (found != null) {
                        split = Arrays.copyOfRange(split, 1, split.length);
                        clazz = found;
                        instance = clazz.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                        continue;
                    }
                    return null;
                }
                break;
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private String toFieldName(final String node) {
        return node.toUpperCase(Locale.ROOT).replaceAll("-", "_");
    }
    
    private String toNodeName(final String field) {
        return field.toLowerCase(Locale.ROOT).replace("_", "-");
    }
    
    private void setAccessible(final Field field) throws NoSuchFieldException, IllegalAccessException {
        field.setAccessible(true);
        if (Modifier.isFinal(field.getModifiers())) {
            final Field modifiersField = Field.class.getDeclaredField("modifiers");
            modifiersField.setAccessible(true);
            modifiersField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
    
    @Ignore
    public static class ConfigBlock<T>
    {
        private final HashMap<String, T> INSTANCES;
        
        public ConfigBlock() {
            this.INSTANCES = new HashMap<String, T>();
        }
        
        public T remove(final String key) {
            return this.INSTANCES.remove(key);
        }
        
        public T get(final String key) {
            return this.INSTANCES.get(key);
        }
        
        public void put(final String key, final T value) {
            this.INSTANCES.put(key, value);
        }
        
        public Collection<T> getInstances() {
            return this.INSTANCES.values();
        }
        
        public Collection<String> getSections() {
            return this.INSTANCES.keySet();
        }
        
        private Map<String, T> getRaw() {
            return this.INSTANCES;
        }
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface Final {
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD, ElementType.TYPE })
    public @interface Ignore {
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD, ElementType.TYPE })
    public @interface Comment {
        String[] value();
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD, ElementType.TYPE })
    public @interface BlockName {
        String[] value();
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface Create {
    }
}
