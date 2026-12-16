// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.binder.LinkedBindingBuilder;
import com.sekwah.advancedportals.shadowed.inject.internal.InternalFlags;
import com.sekwah.advancedportals.shadowed.inject.internal.ExposureBuilder;
import com.sekwah.advancedportals.shadowed.inject.binder.AnnotatedElementBuilder;
import com.sekwah.advancedportals.shadowed.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.binder.AnnotatedConstantBindingBuilder;
import com.sekwah.advancedportals.shadowed.inject.binder.AnnotatedBindingBuilder;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import com.sekwah.advancedportals.shadowed.guava.collect.Iterables;
import com.sekwah.advancedportals.shadowed.inject.internal.ProviderMethod;
import com.sekwah.advancedportals.shadowed.inject.PrivateModule;
import java.util.Collection;
import com.sekwah.advancedportals.shadowed.inject.internal.Errors;
import com.sekwah.advancedportals.shadowed.inject.internal.ProviderMethodsModule;
import com.sekwah.advancedportals.shadowed.inject.MembersInjector;
import com.sekwah.advancedportals.shadowed.inject.internal.MoreTypes;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.Scope;
import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.aopalliance.intercept.MethodInterceptor;
import java.lang.reflect.Method;
import com.sekwah.advancedportals.shadowed.inject.matcher.Matcher;
import com.sekwah.advancedportals.shadowed.inject.internal.BindingBuilder;
import com.sekwah.advancedportals.shadowed.inject.internal.AbstractBindingBuilder;
import com.sekwah.advancedportals.shadowed.inject.internal.ConstantBindingBuilderImpl;
import com.sekwah.advancedportals.shadowed.inject.AbstractModule;
import com.sekwah.advancedportals.shadowed.guava.collect.Lists;
import com.sekwah.advancedportals.shadowed.guava.collect.Sets;
import com.sekwah.advancedportals.shadowed.guava.collect.Maps;
import com.sekwah.advancedportals.shadowed.inject.internal.PrivateElementsImpl;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.internal.util.SourceProvider;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.inject.PrivateBinder;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.inject.internal.GuiceInternal;
import java.util.Iterator;
import java.util.Collections;
import com.sekwah.advancedportals.shadowed.inject.internal.util.StackTraceElements;
import java.util.Arrays;
import com.sekwah.advancedportals.shadowed.inject.Stage;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.Module;

public final class Elements
{
    private static final BindingTargetVisitor<Object, Object> GET_INSTANCE_VISITOR;
    
    public static List<Element> getElements(final Module... modules) {
        return getElements(Stage.DEVELOPMENT, Arrays.asList(modules));
    }
    
    public static List<Element> getElements(final Stage stage, final Module... modules) {
        return getElements(stage, Arrays.asList(modules));
    }
    
    public static List<Element> getElements(final Iterable<? extends Module> modules) {
        return getElements(Stage.DEVELOPMENT, modules);
    }
    
    public static List<Element> getElements(final Stage stage, final Iterable<? extends Module> modules) {
        final RecordingBinder binder = new RecordingBinder(stage);
        for (final Module module : modules) {
            binder.install(module);
        }
        binder.scanForAnnotatedMethods();
        for (final RecordingBinder child : binder.privateBindersForScanning) {
            child.scanForAnnotatedMethods();
        }
        binder.permitMapConstruction.finish();
        StackTraceElements.clearCache();
        return Collections.unmodifiableList((List<? extends Element>)binder.elements);
    }
    
    public static Binder withTrustedSource(final GuiceInternal guiceInternal, final Binder binder, final Object source) {
        Preconditions.checkNotNull(guiceInternal);
        if (binder instanceof RecordingBinder) {
            return ((RecordingBinder)binder).withTrustedSource(source);
        }
        return binder.withSource(source);
    }
    
    public static Module getModule(final Iterable<? extends Element> elements) {
        return new ElementsAsModule(elements);
    }
    
    static <T> BindingTargetVisitor<T, T> getInstanceVisitor() {
        return (BindingTargetVisitor<T, T>)Elements.GET_INSTANCE_VISITOR;
    }
    
    static {
        GET_INSTANCE_VISITOR = new DefaultBindingTargetVisitor<Object, Object>() {
            @Override
            public Object visit(final InstanceBinding<?> binding) {
                return binding.getInstance();
            }
            
            @Override
            protected Object visitOther(final Binding<?> binding) {
                throw new IllegalArgumentException();
            }
        };
    }
    
    private static class ElementsAsModule implements Module
    {
        private final Iterable<? extends Element> elements;
        
        ElementsAsModule(final Iterable<? extends Element> elements) {
            this.elements = elements;
        }
        
        @Override
        public void configure(final Binder binder) {
            for (final Element element : this.elements) {
                element.applyTo(binder);
            }
        }
    }
    
    private static class ModuleInfo
    {
        private final ModuleSource moduleSource;
        private final boolean skipScanning;
        
        private ModuleInfo(final ModuleSource moduleSource, final boolean skipScanning) {
            this.moduleSource = moduleSource;
            this.skipScanning = skipScanning;
        }
    }
    
    private static class RecordingBinder implements Binder, PrivateBinder
    {
        private final Stage stage;
        private final Map<Module, ModuleInfo> modules;
        private final List<Element> elements;
        private final Object source;
        private final SourceProvider sourceProvider;
        private final Set<ModuleAnnotatedMethodScanner> scanners;
        private final RecordingBinder parent;
        private final PrivateElementsImpl privateElements;
        private final List<RecordingBinder> privateBindersForScanning;
        private final BindingSourceRestriction.PermitMapConstruction permitMapConstruction;
        private ModuleSource moduleSource;
        private ModuleAnnotatedMethodScanner scannerSource;
        private ModuleAnnotatedMethodScanner currentScanner;
        private boolean trustedSource;
        
        private RecordingBinder(final Stage stage) {
            this.moduleSource = null;
            this.scannerSource = null;
            this.currentScanner = null;
            this.trustedSource = false;
            this.stage = stage;
            this.modules = (Map<Module, ModuleInfo>)Maps.newLinkedHashMap();
            this.scanners = (Set<ModuleAnnotatedMethodScanner>)Sets.newLinkedHashSet();
            this.elements = (List<Element>)Lists.newArrayList();
            this.source = null;
            this.sourceProvider = SourceProvider.DEFAULT_INSTANCE.plusSkippedClasses(Elements.class, RecordingBinder.class, AbstractModule.class, ConstantBindingBuilderImpl.class, AbstractBindingBuilder.class, BindingBuilder.class);
            this.parent = null;
            this.privateElements = null;
            this.privateBindersForScanning = (List<RecordingBinder>)Lists.newArrayList();
            this.permitMapConstruction = new BindingSourceRestriction.PermitMapConstruction();
        }
        
        private RecordingBinder(final RecordingBinder prototype, final Object source, final SourceProvider sourceProvider, final boolean trustedSource) {
            this.moduleSource = null;
            this.scannerSource = null;
            this.currentScanner = null;
            this.trustedSource = false;
            Preconditions.checkArgument(source == null ^ sourceProvider == null);
            this.stage = prototype.stage;
            this.modules = prototype.modules;
            this.elements = prototype.elements;
            this.scanners = prototype.scanners;
            this.currentScanner = prototype.currentScanner;
            this.source = source;
            this.trustedSource = trustedSource;
            this.moduleSource = prototype.moduleSource;
            this.sourceProvider = sourceProvider;
            this.parent = prototype.parent;
            this.privateElements = prototype.privateElements;
            this.privateBindersForScanning = prototype.privateBindersForScanning;
            this.permitMapConstruction = prototype.permitMapConstruction;
            this.scannerSource = prototype.scannerSource;
        }
        
        private RecordingBinder(final RecordingBinder parent, final PrivateElementsImpl privateElements) {
            this.moduleSource = null;
            this.scannerSource = null;
            this.currentScanner = null;
            this.trustedSource = false;
            this.stage = parent.stage;
            this.modules = (Map<Module, ModuleInfo>)Maps.newLinkedHashMap();
            this.scanners = (Set<ModuleAnnotatedMethodScanner>)Sets.newLinkedHashSet();
            this.currentScanner = parent.currentScanner;
            this.elements = privateElements.getElementsMutable();
            this.source = parent.source;
            this.moduleSource = parent.moduleSource;
            this.sourceProvider = parent.sourceProvider;
            this.parent = parent;
            this.privateElements = privateElements;
            this.privateBindersForScanning = parent.privateBindersForScanning;
            this.permitMapConstruction = parent.permitMapConstruction;
            this.scannerSource = parent.scannerSource;
        }
        
        @Override
        public void bindInterceptor(final Matcher<? super Class<?>> classMatcher, final Matcher<? super Method> methodMatcher, final MethodInterceptor... interceptors) {
            this.elements.add(new InterceptorBinding(this.getElementSource(), classMatcher, methodMatcher, interceptors));
        }
        
        @Override
        public void bindScope(final Class<? extends Annotation> annotationType, final Scope scope) {
            this.elements.add(new ScopeBinding(this.getElementSource(), annotationType, scope));
        }
        
        @Override
        public void requestInjection(final Object instance) {
            Preconditions.checkNotNull(instance, (Object)"instance");
            this.requestInjection((TypeLiteral<Object>)TypeLiteral.get(instance.getClass()), instance);
        }
        
        @Override
        public <T> void requestInjection(final TypeLiteral<T> type, final T instance) {
            Preconditions.checkNotNull(instance, (Object)"instance");
            this.elements.add(new InjectionRequest<Object>(this.getElementSource(), (TypeLiteral<Object>)MoreTypes.canonicalizeForKey(type), instance));
        }
        
        @Override
        public <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> typeLiteral) {
            final MembersInjectorLookup<T> element = new MembersInjectorLookup<T>(this.getElementSource(), MoreTypes.canonicalizeForKey(typeLiteral));
            this.elements.add(element);
            return element.getMembersInjector();
        }
        
        @Override
        public <T> MembersInjector<T> getMembersInjector(final Class<T> type) {
            return this.getMembersInjector((TypeLiteral<T>)TypeLiteral.get((Class<T>)type));
        }
        
        @Override
        public void bindListener(final Matcher<? super TypeLiteral<?>> typeMatcher, final TypeListener listener) {
            this.elements.add(new TypeListenerBinding(this.getElementSource(), listener, typeMatcher));
        }
        
        @Override
        public void bindListener(final Matcher<? super Binding<?>> bindingMatcher, final ProvisionListener... listeners) {
            this.elements.add(new ProvisionListenerBinding(this.getElementSource(), bindingMatcher, listeners));
        }
        
        @Override
        public void requestStaticInjection(final Class<?>... types) {
            for (final Class<?> type : types) {
                this.elements.add(new StaticInjectionRequest(this.getElementSource(), type));
            }
        }
        
        void scanForAnnotatedMethods() {
            final Iterable<ModuleAnnotatedMethodScanner> scanners = this.getAllScanners();
            for (final Map.Entry<Module, ModuleInfo> entry : Maps.newLinkedHashMap((Map<?, ?>)this.modules).entrySet()) {
                final Module module = entry.getKey();
                final ModuleInfo info = entry.getValue();
                if (info.skipScanning) {
                    continue;
                }
                for (final ModuleAnnotatedMethodScanner scanner : scanners) {
                    this.currentScanner = scanner;
                    this.moduleSource = entry.getValue().moduleSource;
                    this.permitMapConstruction.restoreCurrentModulePermits(this.moduleSource);
                    try {
                        this.install(ProviderMethodsModule.forModule(module, scanner));
                    }
                    catch (final RuntimeException e) {
                        final Collection<Message> messages = Errors.getMessagesFromThrowable(e);
                        if (!messages.isEmpty()) {
                            this.elements.addAll(messages);
                        }
                        else {
                            this.addError(e);
                        }
                    }
                }
            }
            this.moduleSource = null;
        }
        
        @Override
        public void install(final Module module) {
            if (this.modules.containsKey(module)) {
                return;
            }
            boolean customScanner = false;
            Class<?> newModuleClass = null;
            RecordingBinder binder = this;
            if (module instanceof ProviderMethodsModule) {
                final ProviderMethodsModule providerMethodsModule = (ProviderMethodsModule)module;
                if (!providerMethodsModule.isScanningBuiltInProvidesMethods()) {
                    this.scannerSource = providerMethodsModule.getScanner();
                    customScanner = true;
                }
                final Class<?> delegateClass = providerMethodsModule.getDelegateModuleClass();
                if (this.moduleSource == null || !this.moduleSource.getModuleClassName().equals(delegateClass.getName())) {
                    newModuleClass = delegateClass;
                }
            }
            else {
                if (this.moduleScanning()) {
                    this.forbidNestedScannerMethods(module);
                }
                newModuleClass = module.getClass();
            }
            if (newModuleClass != null) {
                this.moduleSource = this.getModuleSource(newModuleClass);
                this.permitMapConstruction.pushModule(newModuleClass, this.moduleSource);
            }
            boolean skipScanning = false;
            if (module instanceof PrivateModule) {
                binder = (RecordingBinder)binder.newPrivateBinder();
                binder.modules.put(module, new ModuleInfo(this.moduleSource, false));
                skipScanning = true;
            }
            this.modules.put(module, new ModuleInfo(this.moduleSource, skipScanning));
            try {
                module.configure(binder);
            }
            catch (final RuntimeException e) {
                final Collection<Message> messages = Errors.getMessagesFromThrowable(e);
                if (!messages.isEmpty()) {
                    this.elements.addAll(messages);
                }
                else {
                    this.addError(e);
                }
            }
            binder.install(ProviderMethodsModule.forModule(module));
            if (newModuleClass != null) {
                this.moduleSource = this.moduleSource.getParent();
                this.permitMapConstruction.popModule();
            }
            if (customScanner) {
                this.scannerSource = null;
            }
        }
        
        private void forbidNestedScannerMethods(final Module module) {
            for (final ModuleAnnotatedMethodScanner scanner : this.getAllScanners()) {
                final ProviderMethodsModule providerMethodsModule = (ProviderMethodsModule)ProviderMethodsModule.forModule(module, scanner);
                for (final ProviderMethod<?> method : providerMethodsModule.getProviderMethods(this)) {
                    this.addError("Scanner %s is installing a module with %s method. Installing modules with custom provides methods from a ModuleAnnotatedMethodScanner is not supported.", this.currentScanner, method.getAnnotation().annotationType().getCanonicalName());
                }
            }
        }
        
        private Iterable<ModuleAnnotatedMethodScanner> getAllScanners() {
            if (this.privateElements == null) {
                return this.scanners;
            }
            return Iterables.concat((Iterable<? extends ModuleAnnotatedMethodScanner>)this.scanners, (Iterable<? extends ModuleAnnotatedMethodScanner>)this.parent.getAllScanners());
        }
        
        @Override
        public Stage currentStage() {
            return this.stage;
        }
        
        @Override
        public void addError(final String message, final Object... arguments) {
            this.elements.add(new Message(this.getElementSource(), Errors.format(message, arguments)));
        }
        
        @Override
        public void addError(final Throwable t) {
            final String original = "An exception was caught and reported. Message: ";
            final String value = String.valueOf(t.getMessage());
            final String message = (value.length() != 0) ? original.concat(value) : new String(original);
            this.elements.add(new Message((List<Object>)ImmutableList.of(this.getElementSource()), message, t));
        }
        
        @Override
        public void addError(final Message message) {
            this.elements.add(message);
        }
        
        @Override
        public <T> AnnotatedBindingBuilder<T> bind(final Key<T> key) {
            final BindingBuilder<T> builder = new BindingBuilder<T>(this, this.elements, this.getElementSource(), MoreTypes.canonicalizeKey(key));
            return builder;
        }
        
        @Override
        public <T> AnnotatedBindingBuilder<T> bind(final TypeLiteral<T> typeLiteral) {
            return this.bind((Key<T>)Key.get((TypeLiteral<T>)typeLiteral));
        }
        
        @Override
        public <T> AnnotatedBindingBuilder<T> bind(final Class<T> type) {
            return this.bind((Key<T>)Key.get((Class<T>)type));
        }
        
        @Override
        public AnnotatedConstantBindingBuilder bindConstant() {
            return new ConstantBindingBuilderImpl<Object>(this, this.elements, this.getElementSource());
        }
        
        @Override
        public <T> Provider<T> getProvider(final Key<T> key) {
            return this.getProvider((Dependency<T>)Dependency.get((Key<T>)key));
        }
        
        @Override
        public <T> Provider<T> getProvider(final Dependency<T> dependency) {
            final ProviderLookup<T> element = new ProviderLookup<T>(this.getElementSource(), dependency);
            this.elements.add(element);
            return element.getProvider();
        }
        
        @Override
        public <T> Provider<T> getProvider(final Class<T> type) {
            return this.getProvider((Key<T>)Key.get((Class<T>)type));
        }
        
        @Override
        public void convertToTypes(final Matcher<? super TypeLiteral<?>> typeMatcher, final TypeConverter converter) {
            this.elements.add(new TypeConverterBinding(this.getElementSource(), typeMatcher, converter));
        }
        
        @Override
        public RecordingBinder withSource(final Object source) {
            return (source == this.source) ? this : new RecordingBinder(this, source, null, false);
        }
        
        public RecordingBinder withTrustedSource(final Object source) {
            return (source == this.source) ? this : new RecordingBinder(this, source, null, true);
        }
        
        @Override
        public RecordingBinder skipSources(final Class<?>... classesToSkip) {
            if (this.source != null) {
                return this;
            }
            final SourceProvider newSourceProvider = this.sourceProvider.plusSkippedClasses(classesToSkip);
            return new RecordingBinder(this, null, newSourceProvider, false);
        }
        
        @Override
        public PrivateBinder newPrivateBinder() {
            final PrivateElementsImpl privateElements = new PrivateElementsImpl(this.getElementSource());
            final RecordingBinder binder = new RecordingBinder(this, privateElements);
            this.elements.add(privateElements);
            if (!this.moduleScanning()) {
                this.privateBindersForScanning.add(binder);
            }
            return binder;
        }
        
        @Override
        public void disableCircularProxies() {
            this.elements.add(new DisableCircularProxiesOption(this.getElementSource()));
        }
        
        @Override
        public void requireExplicitBindings() {
            this.elements.add(new RequireExplicitBindingsOption(this.getElementSource()));
        }
        
        @Override
        public void requireAtInjectOnConstructors() {
            this.elements.add(new RequireAtInjectOnConstructorsOption(this.getElementSource()));
        }
        
        @Override
        public void requireExactBindingAnnotations() {
            this.elements.add(new RequireExactBindingAnnotationsOption(this.getElementSource()));
        }
        
        @Override
        public void scanModulesForAnnotatedMethods(final ModuleAnnotatedMethodScanner scanner) {
            if (this.moduleScanning()) {
                this.addError("Attempting to register ModuleAnnotatedMethodScanner %s from scanner %s. Scanners are not allowed to register other scanners.", this.currentScanner, scanner);
                return;
            }
            this.scanners.add(scanner);
            this.elements.add(new ModuleAnnotatedMethodScannerBinding(this.getElementSource(), scanner));
        }
        
        @Override
        public void expose(final Key<?> key) {
            this.exposeInternal(key);
        }
        
        @Override
        public AnnotatedElementBuilder expose(final Class<?> type) {
            return this.exposeInternal((Key<Object>)Key.get(type));
        }
        
        @Override
        public AnnotatedElementBuilder expose(final TypeLiteral<?> type) {
            return this.exposeInternal((Key<Object>)Key.get(type));
        }
        
        private <T> AnnotatedElementBuilder exposeInternal(final Key<T> key) {
            if (this.privateElements == null) {
                this.addError("Cannot expose %s on a standard binder. Exposed bindings are only applicable to private binders.", key);
                return new AnnotatedElementBuilder(this) {
                    @Override
                    public void annotatedWith(final Class<? extends Annotation> annotationType) {
                    }
                    
                    @Override
                    public void annotatedWith(final Annotation annotation) {
                    }
                };
            }
            final ExposureBuilder<T> builder = new ExposureBuilder<T>(this, this.getElementSource(), MoreTypes.canonicalizeKey(key));
            this.privateElements.addExposureBuilder(builder);
            return builder;
        }
        
        private ModuleSource getModuleSource(final Class<?> module) {
            StackTraceElement[] partialCallStack;
            if (InternalFlags.getIncludeStackTraceOption() == InternalFlags.IncludeStackTraceOption.COMPLETE) {
                partialCallStack = this.getPartialCallStack(new Throwable().getStackTrace());
            }
            else {
                partialCallStack = new StackTraceElement[0];
            }
            if (this.moduleSource == null) {
                return new ModuleSource(module, partialCallStack, this.permitMapConstruction.getPermitMap());
            }
            return this.moduleSource.createChild(module, partialCallStack);
        }
        
        private ElementSource getElementSource() {
            StackTraceElement[] callStack = null;
            StackTraceElement[] partialCallStack = new StackTraceElement[0];
            ElementSource originalSource = null;
            Object declaringSource = this.source;
            if (declaringSource instanceof ElementSource) {
                originalSource = (ElementSource)declaringSource;
                declaringSource = originalSource.getDeclaringSource();
            }
            final InternalFlags.IncludeStackTraceOption stackTraceOption = InternalFlags.getIncludeStackTraceOption();
            if (stackTraceOption == InternalFlags.IncludeStackTraceOption.COMPLETE || (stackTraceOption == InternalFlags.IncludeStackTraceOption.ONLY_FOR_DECLARING_SOURCE && declaringSource == null)) {
                callStack = new Throwable().getStackTrace();
            }
            if (stackTraceOption == InternalFlags.IncludeStackTraceOption.COMPLETE) {
                partialCallStack = this.getPartialCallStack(callStack);
            }
            if (declaringSource == null) {
                if (stackTraceOption == InternalFlags.IncludeStackTraceOption.COMPLETE || stackTraceOption == InternalFlags.IncludeStackTraceOption.ONLY_FOR_DECLARING_SOURCE) {
                    final StackTraceElement callingSource = this.sourceProvider.get(callStack);
                    if (callingSource.getClassName().equals("com.sekwah.advancedportals.shadowed.inject.internal.InjectorShell$Builder") && callingSource.getMethodName().equals("build")) {
                        declaringSource = SourceProvider.UNKNOWN_SOURCE;
                    }
                    else {
                        declaringSource = callingSource;
                    }
                }
                else {
                    declaringSource = this.sourceProvider.getFromClassNames(this.moduleSource.getModuleClassNames());
                }
            }
            return new ElementSource(originalSource, this.trustedSource, declaringSource, this.moduleSource, partialCallStack, this.scannerSource);
        }
        
        private StackTraceElement[] getPartialCallStack(final StackTraceElement[] callStack) {
            int toSkip = 0;
            if (this.moduleSource != null) {
                toSkip = this.moduleSource.getStackTraceSize();
            }
            final int chunkSize = callStack.length - toSkip - 1;
            final StackTraceElement[] partialCallStack = new StackTraceElement[chunkSize];
            System.arraycopy(callStack, 1, partialCallStack, 0, chunkSize);
            return partialCallStack;
        }
        
        private boolean moduleScanning() {
            return this.currentScanner != null;
        }
        
        @Override
        public String toString() {
            return "Binder";
        }
    }
}
