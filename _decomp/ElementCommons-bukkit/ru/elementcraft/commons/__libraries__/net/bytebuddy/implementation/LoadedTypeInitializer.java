// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege.SetAccessibleAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaModule;
import java.lang.reflect.Modifier;
import java.security.AccessControlContext;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.io.Serializable;

public interface LoadedTypeInitializer
{
    void onLoad(final Class<?> p0);
    
    boolean isAlive();
    
    public enum NoOp implements LoadedTypeInitializer
    {
        INSTANCE;
        
        public void onLoad(final Class<?> type) {
        }
        
        public boolean isAlive() {
            return false;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForStaticField implements LoadedTypeInitializer, Serializable
    {
        private static final long serialVersionUID = 1L;
        private final String fieldName;
        private final Object value;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
        private final transient Object accessControlContext;
        private static final boolean ACCESS_CONTROLLER;
        
        public ForStaticField(final String fieldName, final Object value) {
            this.fieldName = fieldName;
            this.value = value;
            this.accessControlContext = getContext();
        }
        
        @MaybeNull
        @AccessControllerPlugin.Enhance
        private static Object getContext() {
            if (ForStaticField.ACCESS_CONTROLLER) {
                return AccessController.getContext();
            }
            return null;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action, @MaybeNull final Object context) {
            if (ForStaticField.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action, (AccessControlContext)context);
            }
            return action.run();
        }
        
        private Object readResolve() {
            return new ForStaticField(this.fieldName, this.value);
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Modules are assumed available when module system is supported")
        public void onLoad(final Class<?> type) {
            try {
                final Field field = type.getDeclaredField(this.fieldName);
                if (!Modifier.isPublic(field.getModifiers()) || !Modifier.isPublic(field.getDeclaringClass().getModifiers()) || (JavaModule.isSupported() && !JavaModule.ofType(type).isExported(TypeDescription.ForLoadedType.of(type).getPackage(), JavaModule.ofType(ForStaticField.class)))) {
                    doPrivileged(new SetAccessibleAction<Object>(field), this.accessControlContext);
                }
                field.set(null, this.value);
            }
            catch (final IllegalAccessException exception) {
                throw new IllegalArgumentException("Cannot access " + this.fieldName + " from " + type, exception);
            }
            catch (final NoSuchFieldException exception2) {
                throw new IllegalStateException("There is no field " + this.fieldName + " defined on " + type, exception2);
            }
        }
        
        public boolean isAlive() {
            return true;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.fieldName.equals(((ForStaticField)o).fieldName) && this.value.equals(((ForStaticField)o).value));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.fieldName.hashCode()) * 31 + this.value.hashCode();
        }
        
        static {
            try {
                Class.forName("java.security.AccessController", false, null);
                ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
            }
            catch (final ClassNotFoundException ex) {
                ACCESS_CONTROLLER = false;
            }
            catch (final SecurityException ex2) {
                ACCESS_CONTROLLER = true;
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    @SuppressFBWarnings(value = { "SE_BAD_FIELD" }, justification = "Serialization is considered opt-in for a rare use case")
    public static class Compound implements LoadedTypeInitializer, Serializable
    {
        private static final long serialVersionUID = 1L;
        private final List<LoadedTypeInitializer> loadedTypeInitializers;
        
        public Compound(final LoadedTypeInitializer... loadedTypeInitializer) {
            this(Arrays.asList(loadedTypeInitializer));
        }
        
        public Compound(final List<? extends LoadedTypeInitializer> loadedTypeInitializers) {
            this.loadedTypeInitializers = new ArrayList<LoadedTypeInitializer>();
            for (final LoadedTypeInitializer loadedTypeInitializer : loadedTypeInitializers) {
                if (loadedTypeInitializer instanceof Compound) {
                    this.loadedTypeInitializers.addAll(((Compound)loadedTypeInitializer).loadedTypeInitializers);
                }
                else {
                    if (loadedTypeInitializer instanceof NoOp) {
                        continue;
                    }
                    this.loadedTypeInitializers.add(loadedTypeInitializer);
                }
            }
        }
        
        public void onLoad(final Class<?> type) {
            for (final LoadedTypeInitializer loadedTypeInitializer : this.loadedTypeInitializers) {
                loadedTypeInitializer.onLoad(type);
            }
        }
        
        public boolean isAlive() {
            for (final LoadedTypeInitializer loadedTypeInitializer : this.loadedTypeInitializers) {
                if (loadedTypeInitializer.isAlive()) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.loadedTypeInitializers.equals(((Compound)o).loadedTypeInitializers));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.loadedTypeInitializers.hashCode();
        }
    }
}
