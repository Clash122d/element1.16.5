// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.util;

import com.sekwah.advancedportals.shadowed.inject.spi.BindingScopingVisitor;
import com.sekwah.advancedportals.shadowed.inject.spi.DefaultBindingScopingVisitor;
import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.inject.internal.Errors;
import com.sekwah.advancedportals.shadowed.inject.PrivateBinder;
import com.sekwah.advancedportals.shadowed.inject.Scope;
import com.sekwah.advancedportals.shadowed.inject.spi.ScopeBinding;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.guava.collect.Maps;
import com.sekwah.advancedportals.shadowed.guava.collect.Sets;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import java.util.Collection;
import java.util.LinkedHashSet;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.spi.PrivateElements;
import com.sekwah.advancedportals.shadowed.guava.collect.Iterables;
import com.sekwah.advancedportals.shadowed.inject.spi.Elements;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.inject.spi.ElementVisitor;
import java.util.Iterator;
import com.sekwah.advancedportals.shadowed.inject.AbstractModule;
import com.sekwah.advancedportals.shadowed.inject.spi.ModuleAnnotatedMethodScannerBinding;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.spi.DefaultElementVisitor;
import com.sekwah.advancedportals.shadowed.guava.collect.Lists;
import com.sekwah.advancedportals.shadowed.inject.spi.Element;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import java.util.Arrays;
import com.sekwah.advancedportals.shadowed.inject.Module;

public final class Modules
{
    public static final Module EMPTY_MODULE;
    
    private Modules() {
    }
    
    public static OverriddenModuleBuilder override(final Module... modules) {
        return override(Arrays.asList(modules));
    }
    
    @Deprecated
    public static OverriddenModuleBuilder override() {
        return override(Arrays.asList(new Module[0]));
    }
    
    public static OverriddenModuleBuilder override(final Iterable<? extends Module> modules) {
        return new RealOverriddenModuleBuilder((Iterable)modules);
    }
    
    public static Module combine(final Module... modules) {
        return combine(ImmutableSet.copyOf(modules));
    }
    
    @Deprecated
    public static Module combine(final Module module) {
        return module;
    }
    
    @Deprecated
    public static Module combine() {
        return Modules.EMPTY_MODULE;
    }
    
    public static Module combine(final Iterable<? extends Module> modules) {
        return new CombinedModule(modules);
    }
    
    private static Module extractScanners(final Iterable<Element> elements) {
        final List<ModuleAnnotatedMethodScannerBinding> scanners = (List<ModuleAnnotatedMethodScannerBinding>)Lists.newArrayList();
        final ElementVisitor<Void> visitor = new DefaultElementVisitor<Void>() {
            @Override
            public Void visit(final ModuleAnnotatedMethodScannerBinding binding) {
                scanners.add(binding);
                return null;
            }
        };
        for (final Element element : elements) {
            element.acceptVisitor(visitor);
        }
        return new AbstractModule() {
            @Override
            protected void configure() {
                for (final ModuleAnnotatedMethodScannerBinding scanner : scanners) {
                    scanner.applyTo(this.binder());
                }
            }
        };
    }
    
    public static Module requireExplicitBindingsModule() {
        return new RequireExplicitBindingsModule();
    }
    
    public static Module requireAtInjectOnConstructorsModule() {
        return new RequireAtInjectOnConstructorsModule();
    }
    
    public static Module requireExactBindingAnnotationsModule() {
        return new RequireExactBindingAnnotationsModule();
    }
    
    public static Module disableCircularProxiesModule() {
        return new DisableCircularProxiesModule();
    }
    
    static {
        EMPTY_MODULE = new EmptyModule();
    }
    
    private static class EmptyModule implements Module
    {
        @Override
        public void configure(final Binder binder) {
        }
    }
    
    private static class CombinedModule implements Module
    {
        final Set<Module> modulesSet;
        
        CombinedModule(final Iterable<? extends Module> modules) {
            this.modulesSet = (Set<Module>)ImmutableSet.copyOf((Iterable<?>)modules);
        }
        
        @Override
        public void configure(Binder binder) {
            binder = binder.skipSources(this.getClass());
            for (final Module module : this.modulesSet) {
                binder.install(module);
            }
        }
    }
    
    private static final class RealOverriddenModuleBuilder implements OverriddenModuleBuilder
    {
        private final ImmutableSet<Module> baseModules;
        
        private RealOverriddenModuleBuilder(final Iterable<? extends Module> baseModules) {
            this.baseModules = ImmutableSet.copyOf(baseModules);
        }
        
        @Override
        public Module with(final Module... overrides) {
            return this.with(Arrays.asList(overrides));
        }
        
        @Override
        public Module with() {
            return this.with(Arrays.asList(new Module[0]));
        }
        
        @Override
        public Module with(final Iterable<? extends Module> overrides) {
            return new OverrideModule(overrides, this.baseModules);
        }
    }
    
    static class OverrideModule extends AbstractModule
    {
        private final ImmutableSet<Module> overrides;
        private final ImmutableSet<Module> baseModules;
        
        OverrideModule(final Iterable<? extends Module> overrides, final ImmutableSet<Module> baseModules) {
            this.overrides = ImmutableSet.copyOf(overrides);
            this.baseModules = baseModules;
        }
        
        public void configure() {
            Binder baseBinder = this.binder();
            List<Element> baseElements = Elements.getElements(this.currentStage(), this.baseModules);
            if (baseElements.size() == 1) {
                final Element element = Iterables.getOnlyElement(baseElements);
                if (element instanceof PrivateElements) {
                    final PrivateElements privateElements = (PrivateElements)element;
                    final PrivateBinder privateBinder = baseBinder.newPrivateBinder().withSource(privateElements.getSource());
                    for (final Key<?> exposed : privateElements.getExposedKeys()) {
                        privateBinder.withSource(privateElements.getExposedSource(exposed)).expose(exposed);
                    }
                    baseBinder = privateBinder;
                    baseElements = privateElements.getElements();
                }
            }
            final Binder binder = baseBinder.skipSources(this.getClass());
            final LinkedHashSet<Element> elements = new LinkedHashSet<Element>(baseElements);
            final Module scannersModule = extractScanners(elements);
            final List<Element> overrideElements = Elements.getElements(this.currentStage(), ImmutableList.builder().addAll(this.overrides).add(scannersModule).build());
            final Set<Key<?>> overriddenKeys = (Set<Key<?>>)Sets.newHashSet();
            final Map<Class<? extends Annotation>, ScopeBinding> overridesScopeAnnotations = (Map<Class<? extends Annotation>, ScopeBinding>)Maps.newHashMap();
            new ModuleWriter(this, binder) {
                @Override
                public <T> Void visit(final Binding<T> binding) {
                    overriddenKeys.add(binding.getKey());
                    return super.visit(binding);
                }
                
                @Override
                public Void visit(final ScopeBinding scopeBinding) {
                    overridesScopeAnnotations.put(scopeBinding.getAnnotationType(), scopeBinding);
                    return super.visit(scopeBinding);
                }
                
                @Override
                public Void visit(final PrivateElements privateElements) {
                    overriddenKeys.addAll(privateElements.getExposedKeys());
                    return super.visit(privateElements);
                }
            }.writeAll(overrideElements);
            final Map<Scope, List<Object>> scopeInstancesInUse = (Map<Scope, List<Object>>)Maps.newHashMap();
            final List<ScopeBinding> scopeBindings = (List<ScopeBinding>)Lists.newArrayList();
            new ModuleWriter(binder) {
                @Override
                public <T> Void visit(final Binding<T> binding) {
                    if (!overriddenKeys.remove(binding.getKey())) {
                        super.visit(binding);
                        final Scope scope = OverrideModule.this.getScopeInstanceOrNull(binding);
                        if (scope != null) {
                            scopeInstancesInUse.computeIfAbsent(scope, k -> Lists.newArrayList()).add(binding.getSource());
                        }
                    }
                    return null;
                }
                
                void rewrite(final Binder binder, final PrivateElements privateElements, final Set<Key<?>> keysToSkip) {
                    final PrivateBinder privateBinder = binder.withSource(privateElements.getSource()).newPrivateBinder();
                    final Set<Key<?>> skippedExposes = (Set<Key<?>>)Sets.newHashSet();
                    for (final Key<?> key : privateElements.getExposedKeys()) {
                        if (keysToSkip.remove(key)) {
                            skippedExposes.add(key);
                        }
                        else {
                            privateBinder.withSource(privateElements.getExposedSource(key)).expose(key);
                        }
                    }
                    for (final Element element : privateElements.getElements()) {
                        if (element instanceof Binding && skippedExposes.remove(((Binding)element).getKey())) {
                            continue;
                        }
                        if (element instanceof PrivateElements) {
                            this.rewrite(privateBinder, (PrivateElements)element, skippedExposes);
                        }
                        else {
                            element.applyTo(privateBinder);
                        }
                    }
                }
                
                @Override
                public Void visit(final PrivateElements privateElements) {
                    this.rewrite(this.binder, privateElements, overriddenKeys);
                    return null;
                }
                
                @Override
                public Void visit(final ScopeBinding scopeBinding) {
                    scopeBindings.add(scopeBinding);
                    return null;
                }
            }.writeAll(elements);
            new ModuleWriter(this, binder) {
                @Override
                public Void visit(final ScopeBinding scopeBinding) {
                    final ScopeBinding overideBinding = overridesScopeAnnotations.remove(scopeBinding.getAnnotationType());
                    if (overideBinding == null) {
                        super.visit(scopeBinding);
                    }
                    else {
                        final List<Object> usedSources = scopeInstancesInUse.get(scopeBinding.getScope());
                        if (usedSources != null) {
                            final StringBuilder sb2;
                            final StringBuilder sb = sb2 = new StringBuilder("The scope for @%s is bound directly and cannot be overridden.");
                            final String value = String.valueOf(Errors.convert(scopeBinding.getSource()));
                            sb2.append(new StringBuilder(27 + String.valueOf(value).length()).append("%n     original binding at ").append(value).toString());
                            for (final Object usedSource : usedSources) {
                                final StringBuilder sb3 = sb;
                                final String value2 = String.valueOf(Errors.convert(usedSource));
                                sb3.append(new StringBuilder(25 + String.valueOf(value2).length()).append("%n     bound directly at ").append(value2).toString());
                            }
                            this.binder.withSource(overideBinding.getSource()).addError(sb.toString(), scopeBinding.getAnnotationType().getSimpleName());
                        }
                    }
                    return null;
                }
            }.writeAll(scopeBindings);
        }
        
        private Scope getScopeInstanceOrNull(final Binding<?> binding) {
            return binding.acceptScopingVisitor((BindingScopingVisitor<Scope>)new DefaultBindingScopingVisitor<Scope>(this) {
                @Override
                public Scope visitScope(final Scope scope) {
                    return scope;
                }
            });
        }
    }
    
    private static class ModuleWriter extends DefaultElementVisitor<Void>
    {
        protected final Binder binder;
        
        ModuleWriter(final Binder binder) {
            this.binder = binder.skipSources(this.getClass());
        }
        
        @Override
        protected Void visitOther(final Element element) {
            element.applyTo(this.binder);
            return null;
        }
        
        void writeAll(final Iterable<? extends Element> elements) {
            for (final Element element : elements) {
                element.acceptVisitor((ElementVisitor<Object>)this);
            }
        }
    }
    
    private static final class RequireExplicitBindingsModule implements Module
    {
        @Override
        public void configure(final Binder binder) {
            binder.requireExplicitBindings();
        }
    }
    
    private static final class RequireAtInjectOnConstructorsModule implements Module
    {
        @Override
        public void configure(final Binder binder) {
            binder.requireAtInjectOnConstructors();
        }
    }
    
    private static final class RequireExactBindingAnnotationsModule implements Module
    {
        @Override
        public void configure(final Binder binder) {
            binder.requireExactBindingAnnotations();
        }
    }
    
    private static final class DisableCircularProxiesModule implements Module
    {
        @Override
        public void configure(final Binder binder) {
            binder.disableCircularProxies();
        }
    }
    
    public interface OverriddenModuleBuilder
    {
        Module with(final Module... p0);
        
        @Deprecated
        Module with();
        
        Module with(final Iterable<? extends Module> p0);
    }
}
