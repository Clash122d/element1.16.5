// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.guava.annotations.VisibleForTesting;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Deque;
import java.util.Map;
import java.util.function.Function;
import java.util.Arrays;
import com.sekwah.advancedportals.shadowed.guava.collect.Iterables;
import java.util.stream.StreamSupport;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.lang.annotation.Annotation;
import java.util.logging.Level;
import com.sekwah.advancedportals.shadowed.inject.internal.Errors;
import java.util.Formatter;
import java.util.function.Predicate;
import java.util.Objects;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import java.util.Iterator;
import java.util.function.Consumer;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.RestrictedBindingSource;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.Optional;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.internal.GuiceInternal;
import java.util.logging.Logger;

public final class BindingSourceRestriction
{
    private static final Logger logger;
    
    private BindingSourceRestriction() {
    }
    
    public static Optional<String> getMissingImplementationSuggestion(final GuiceInternal guiceInternal, final Key<?> key) {
        Preconditions.checkNotNull(guiceInternal);
        final RestrictedBindingSource restriction = getRestriction(key);
        if (restriction == null) {
            return Optional.empty();
        }
        return Optional.of(String.format("%nHint: This key is restricted and cannot be bound directly. Restriction explanation: %s", restriction.explanation()));
    }
    
    public static ImmutableList<Message> check(final GuiceInternal guiceInternal, final List<Element> elements) {
        Preconditions.checkNotNull(guiceInternal);
        final ImmutableList<Message> errorMessages = check(elements);
        elements.forEach(BindingSourceRestriction::clear);
        return errorMessages;
    }
    
    private static ImmutableList<Message> check(final List<Element> elements) {
        final ImmutableList.Builder<Message> errorMessagesBuilder = ImmutableList.builder();
        for (final Element element : elements) {
            errorMessagesBuilder.addAll(check(element));
        }
        return errorMessagesBuilder.build();
    }
    
    private static ImmutableList<Message> check(final Element element) {
        return element.acceptVisitor((ElementVisitor<ImmutableList<Message>>)new DefaultElementVisitor<ImmutableList<Message>>() {
            @Override
            protected ImmutableList<Message> visitOther(final Element element) {
                return ImmutableList.of();
            }
            
            @Override
            public <T> ImmutableList<Message> visit(final Binding<T> binding) {
                final Optional<Message> errorMessage = check(binding);
                if (errorMessage.isPresent()) {
                    return ImmutableList.of(errorMessage.get());
                }
                return ImmutableList.of();
            }
            
            @Override
            public ImmutableList<Message> visit(final PrivateElements privateElements) {
                return check(privateElements.getElements());
            }
        });
    }
    
    private static Optional<Message> check(final Binding<?> binding) {
        final Key<?> key = binding.getKey();
        final ElementSource elementSource = (ElementSource)binding.getSource();
        final RestrictedBindingSource restriction = getRestriction(key);
        if (restriction == null) {
            return Optional.empty();
        }
        final ImmutableSet<Class<? extends Annotation>> permits = getAllPermits(elementSource);
        final ImmutableSet<Class<? extends Annotation>> acceptablePermits = ImmutableSet.copyOf(restriction.permits());
        final Stream<Object> stream = permits.stream();
        final ImmutableSet<Class<? extends Annotation>> obj = acceptablePermits;
        Objects.requireNonNull(obj);
        final boolean bindingPermitted = stream.anyMatch(obj::contains);
        if (bindingPermitted || isExempt(elementSource, restriction.exemptModules())) {
            return Optional.empty();
        }
        final String violationMessage = getViolationMessage(key, restriction.explanation(), acceptablePermits, key.getAnnotationType() != null);
        if (restriction.restrictionLevel() == RestrictedBindingSource.RestrictionLevel.WARNING) {
            final Formatter sourceFormatter = new Formatter();
            Errors.formatSource(sourceFormatter, elementSource);
            final Logger logger = BindingSourceRestriction.logger;
            final Level warning = Level.WARNING;
            final String value = String.valueOf(sourceFormatter);
            logger.log(warning, new StringBuilder(1 + String.valueOf(violationMessage).length() + String.valueOf(value).length()).append(violationMessage).append("\n").append(value).toString());
            return Optional.empty();
        }
        return Optional.of(new Message(elementSource, violationMessage));
    }
    
    private static String getViolationMessage(final Key<?> key, final String explanation, final ImmutableSet<Class<? extends Annotation>> acceptablePermits, final boolean annotationRestricted) {
        return String.format("Unable to bind key: %s. One of the modules that created this binding has to be annotated with one of %s, because the key's %s is annotated with @RestrictedBindingSource. %s", key, acceptablePermits.stream().map(a -> {
            String.valueOf(a.getName());
            final String str;
            String concat = null;
            if (str.length() != 0) {
                final String original;
                concat = original.concat(str);
            }
            else {
                new(java.lang.String.class)();
                final String original;
                new String(original);
            }
            return concat;
        }).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), annotationRestricted ? "annotation" : "type", explanation);
    }
    
    private static ImmutableSet<Class<? extends Annotation>> getAllPermits(final ElementSource elementSource) {
        final ImmutableSet.Builder<Class<? extends Annotation>> permitsBuilder = ImmutableSet.builder();
        permitsBuilder.addAll(elementSource.moduleSource.getPermitMap().getPermits(elementSource));
        if (elementSource.scanner != null) {
            final Stream<Class<? extends Annotation>> permits = getPermits(elementSource.scanner.getClass());
            final ImmutableSet.Builder<Class<? extends Annotation>> obj = permitsBuilder;
            Objects.requireNonNull(obj);
            permits.forEach(obj::add);
        }
        if (elementSource.getOriginalElementSource() != null && elementSource.trustedOriginalElementSource) {
            permitsBuilder.addAll(getAllPermits(elementSource.getOriginalElementSource()));
        }
        return permitsBuilder.build();
    }
    
    private static boolean isExempt(final ElementSource elementSource, final String exemptModulesRegex) {
        if (exemptModulesRegex.isEmpty()) {
            return false;
        }
        final Pattern exemptModulePattern = Pattern.compile(exemptModulesRegex);
        return StreamSupport.stream(getAllModules(elementSource).spliterator(), false).anyMatch(moduleName -> exemptModulePattern.matcher(moduleName).matches());
    }
    
    private static Iterable<String> getAllModules(final ElementSource elementSource) {
        final List<String> modules = elementSource.getModuleClassNames();
        if (elementSource.getOriginalElementSource() == null || !elementSource.trustedOriginalElementSource) {
            return modules;
        }
        return Iterables.concat((Iterable<? extends String>)modules, (Iterable<? extends String>)getAllModules(elementSource.getOriginalElementSource()));
    }
    
    private static void clear(final Element element) {
        element.acceptVisitor((ElementVisitor<Object>)new DefaultElementVisitor<Void>() {
            @Override
            protected Void visitOther(final Element element) {
                final Object source = element.getSource();
                if (source instanceof ElementSource) {
                    clear((ElementSource)source);
                }
                return null;
            }
            
            @Override
            public Void visit(final PrivateElements privateElements) {
                privateElements.getElements().forEach(x$0 -> clear(x$0));
                return null;
            }
        });
    }
    
    private static void clear(ElementSource elementSource) {
        while (elementSource != null) {
            elementSource.moduleSource.getPermitMap().clear();
            elementSource = elementSource.getOriginalElementSource();
        }
    }
    
    private static RestrictedBindingSource getRestriction(final Key<?> key) {
        return (key.getAnnotationType() == null) ? key.getTypeLiteral().getRawType().getAnnotation(RestrictedBindingSource.class) : key.getAnnotationType().getAnnotation(RestrictedBindingSource.class);
    }
    
    private static Stream<Class<? extends Annotation>> getPermits(final Class<?> clazz) {
        Stream<Annotation> annotations = Arrays.stream(clazz.getAnnotations());
        if (clazz.getAnnotatedSuperclass() != null) {
            annotations = Stream.concat((Stream<? extends Annotation>)annotations, (Stream<? extends Annotation>)Arrays.stream(clazz.getAnnotatedSuperclass().getAnnotations()));
        }
        return annotations.map((Function<? super Annotation, ? extends Class<? extends Annotation>>)Annotation::annotationType).filter(a -> a.isAnnotationPresent(RestrictedBindingSource.Permit.class));
    }
    
    static {
        logger = Logger.getLogger(RestrictedBindingSource.class.getName());
    }
    
    static final class PermitMapConstruction
    {
        final Map<ModuleSource, ImmutableSet<Class<? extends Annotation>>> modulePermits;
        ImmutableSet<Class<? extends Annotation>> currentModulePermits;
        final Deque<ImmutableSet<Class<? extends Annotation>>> modulePermitsStack;
        final PermitMapImpl permitMap;
        
        PermitMapConstruction() {
            this.modulePermits = new HashMap<ModuleSource, ImmutableSet<Class<? extends Annotation>>>();
            this.currentModulePermits = ImmutableSet.of();
            this.modulePermitsStack = new ArrayDeque<ImmutableSet<Class<? extends Annotation>>>();
            this.permitMap = new PermitMapImpl();
        }
        
        PermitMap getPermitMap() {
            return this.permitMap;
        }
        
        void restoreCurrentModulePermits(final ModuleSource moduleSource) {
            this.currentModulePermits = this.modulePermits.get(moduleSource);
        }
        
        void pushModule(final Class<?> module, final ModuleSource moduleSource) {
            final List<Class<? extends Annotation>> newModulePermits = getPermits(module).filter(permit -> !this.currentModulePermits.contains(permit)).collect((Collector<? super Object, ?, List<Class<? extends Annotation>>>)Collectors.toList());
            this.modulePermitsStack.push(this.currentModulePermits);
            if (!newModulePermits.isEmpty()) {
                this.currentModulePermits = ImmutableSet.builder().addAll(this.currentModulePermits).addAll(newModulePermits).build();
            }
            this.modulePermits.put(moduleSource, this.currentModulePermits);
        }
        
        void popModule() {
            this.currentModulePermits = this.modulePermitsStack.pop();
        }
        
        void finish() {
            this.permitMap.modulePermits = this.modulePermits;
        }
        
        @VisibleForTesting
        static boolean isElementSourceCleared(final ElementSource elementSource) {
            final PermitMapImpl permitMap = (PermitMapImpl)elementSource.moduleSource.getPermitMap();
            return permitMap.modulePermits == null;
        }
        
        private static final class PermitMapImpl implements PermitMap
        {
            Map<ModuleSource, ImmutableSet<Class<? extends Annotation>>> modulePermits;
            
            @Override
            public ImmutableSet<Class<? extends Annotation>> getPermits(final ElementSource elementSource) {
                return this.modulePermits.get(elementSource.moduleSource);
            }
            
            @Override
            public void clear() {
                this.modulePermits = null;
            }
        }
    }
    
    interface PermitMap
    {
        ImmutableSet<Class<? extends Annotation>> getPermits(final ElementSource p0);
        
        void clear();
    }
}
