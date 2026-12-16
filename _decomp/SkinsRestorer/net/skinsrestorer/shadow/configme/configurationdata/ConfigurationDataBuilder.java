// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.configurationdata;

import java.util.function.Function;
import java.util.ArrayList;
import java.util.stream.Stream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.exception.ConfigMeException;
import java.lang.reflect.Modifier;
import net.skinsrestorer.shadow.configme.Comment;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Collections;
import net.skinsrestorer.shadow.configme.properties.Property;
import java.util.List;
import java.util.Arrays;
import net.skinsrestorer.shadow.configme.SettingsHolder;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class ConfigurationDataBuilder
{
    @NotNull
    protected PropertyListBuilder propertyListBuilder;
    @NotNull
    protected CommentsConfiguration commentsConfiguration;
    
    protected ConfigurationDataBuilder() {
        this.propertyListBuilder = new PropertyListBuilder();
        this.commentsConfiguration = new CommentsConfiguration();
    }
    
    @SafeVarargs
    @NotNull
    public static ConfigurationData createConfiguration(@NotNull final Class<? extends SettingsHolder>... classes) {
        return createConfiguration(Arrays.asList(classes));
    }
    
    @NotNull
    public static ConfigurationData createConfiguration(@NotNull final Iterable<Class<? extends SettingsHolder>> classes) {
        final ConfigurationDataBuilder builder = new ConfigurationDataBuilder();
        return builder.collectData(classes);
    }
    
    @NotNull
    public static ConfigurationData createConfiguration(@NotNull final List<? extends Property<?>> properties) {
        return new ConfigurationDataImpl(properties, Collections.emptyMap(), Collections.emptyList());
    }
    
    @NotNull
    public static ConfigurationData createConfiguration(@NotNull final List<? extends Property<?>> properties, @NotNull final CommentsConfiguration commentsConfiguration) {
        return new ConfigurationDataImpl(properties, commentsConfiguration.getAllComments(), commentsConfiguration.getFooterComments());
    }
    
    @NotNull
    protected ConfigurationData collectData(@NotNull final Iterable<Class<? extends SettingsHolder>> classes) {
        for (final Class<? extends SettingsHolder> clazz : classes) {
            this.collectProperties(clazz);
            this.collectSectionComments(clazz);
        }
        return new ConfigurationDataImpl(this.propertyListBuilder.create(), this.commentsConfiguration.getAllComments(), this.commentsConfiguration.getFooterComments());
    }
    
    protected void collectProperties(@NotNull final Class<?> clazz) {
        this.findFieldsToProcess(clazz).forEach(field -> {
            final Property<?> property = this.getPropertyField(field);
            if (property != null) {
                this.propertyListBuilder.add(property);
                this.setCommentForPropertyField(field, property.getPath());
            }
        });
    }
    
    protected void setCommentForPropertyField(@NotNull final Field field, @NotNull final String path) {
        final Comment commentAnnotation = field.getAnnotation(Comment.class);
        if (commentAnnotation != null) {
            this.commentsConfiguration.setComment(path, commentAnnotation.value());
        }
    }
    
    @Nullable
    protected Property<?> getPropertyField(@NotNull final Field field) {
        if (Property.class.isAssignableFrom(field.getType()) && Modifier.isStatic(field.getModifiers())) {
            try {
                return (Property)field.get(null);
            }
            catch (final IllegalAccessException e) {
                throw new ConfigMeException("Could not fetch field '" + field.getName() + "' from class '" + field.getDeclaringClass().getSimpleName() + "'. Is it maybe not public?", e);
            }
        }
        return null;
    }
    
    protected void collectSectionComments(@NotNull final Class<? extends SettingsHolder> clazz) {
        final SettingsHolder settingsHolder = this.createSettingsHolderInstance(clazz);
        settingsHolder.registerComments(this.commentsConfiguration);
    }
    
    @NotNull
    protected <T extends SettingsHolder> T createSettingsHolderInstance(@NotNull final Class<T> clazz) {
        try {
            final Constructor<T> constructor = clazz.getDeclaredConstructor((Class<?>[])new Class[0]);
            constructor.setAccessible(true);
            return constructor.newInstance(new Object[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new ConfigMeException("Expected no-args constructor to be available for " + clazz, e);
        }
        catch (final IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new ConfigMeException("Could not create instance of " + clazz, e2);
        }
    }
    
    @NotNull
    protected Stream<Field> findFieldsToProcess(@NotNull final Class<?> clazz) {
        if (Object.class.equals(clazz.getSuperclass())) {
            return Arrays.stream(clazz.getDeclaredFields());
        }
        final List<Class<?>> classes = new ArrayList<Class<?>>();
        for (Class<?> currentClass = clazz; currentClass != null && !currentClass.equals(Object.class); currentClass = currentClass.getSuperclass()) {
            classes.add(currentClass);
        }
        Collections.reverse(classes);
        return classes.stream().map((Function<? super Object, ?>)Class::getDeclaredFields).flatMap((Function<? super Object, ? extends Stream<? extends Field>>)Arrays::stream);
    }
}
