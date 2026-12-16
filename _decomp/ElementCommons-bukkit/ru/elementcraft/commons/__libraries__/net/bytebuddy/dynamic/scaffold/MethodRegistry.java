// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.VisibilityBridgeStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.Transformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.LatentMatcher;

public interface MethodRegistry
{
    MethodRegistry prepend(final LatentMatcher<? super MethodDescription> p0, final Handler p1, final MethodAttributeAppender.Factory p2, final Transformer<MethodDescription> p3);
    
    MethodRegistry append(final LatentMatcher<? super MethodDescription> p0, final Handler p1, final MethodAttributeAppender.Factory p2, final Transformer<MethodDescription> p3);
    
    Prepared prepare(final InstrumentedType p0, final MethodGraph.Compiler p1, final TypeValidation p2, final VisibilityBridgeStrategy p3, final LatentMatcher<? super MethodDescription> p4);
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Default implements MethodRegistry
    {
        private final List<Entry> entries;
        
        public Default() {
            this.entries = Collections.emptyList();
        }
        
        private Default(final List<Entry> entries) {
            this.entries = entries;
        }
        
        public MethodRegistry prepend(final LatentMatcher<? super MethodDescription> matcher, final Handler handler, final MethodAttributeAppender.Factory attributeAppenderFactory, final Transformer<MethodDescription> transformer) {
            return new Default(CompoundList.of(new Entry(matcher, handler, attributeAppenderFactory, transformer), this.entries));
        }
        
        public MethodRegistry append(final LatentMatcher<? super MethodDescription> matcher, final Handler handler, final MethodAttributeAppender.Factory attributeAppenderFactory, final Transformer<MethodDescription> transformer) {
            return new Default(CompoundList.of(this.entries, new Entry(matcher, handler, attributeAppenderFactory, transformer)));
        }
        
        public MethodRegistry.Prepared prepare(InstrumentedType instrumentedType, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final LatentMatcher<? super MethodDescription> ignoredMethods) {
            final LinkedHashMap<MethodDescription, Prepared.Entry> implementations = new LinkedHashMap<MethodDescription, Prepared.Entry>();
            final Set<Handler> handlers = new HashSet<Handler>();
            final Set<MethodDescription> declaredMethods = new HashSet<MethodDescription>(instrumentedType.getDeclaredMethods());
            for (final Entry entry : this.entries) {
                if (handlers.add(entry.getHandler())) {
                    final InstrumentedType typeDescription = entry.getHandler().prepare(instrumentedType);
                    if (instrumentedType == typeDescription) {
                        continue;
                    }
                    for (final MethodDescription methodDescription : typeDescription.getDeclaredMethods()) {
                        if (!declaredMethods.contains(methodDescription)) {
                            implementations.put(methodDescription, entry.asSupplementaryEntry(methodDescription));
                            declaredMethods.add(methodDescription);
                        }
                    }
                    instrumentedType = typeDescription;
                }
            }
            final MethodGraph.Linked methodGraph = methodGraphCompiler.compile((TypeDefinition)instrumentedType);
            final ElementMatcher<? super MethodDescription> relevanceMatcher = ElementMatchers.failSafe(ElementMatchers.not(ElementMatchers.anyOf(implementations.keySet())).and((ElementMatcher<? super Object>)ElementMatchers.returns(ElementMatchers.isVisibleTo(instrumentedType))).and((ElementMatcher<? super Object>)ElementMatchers.hasParameters(ElementMatchers.whereNone((ElementMatcher<? super Object>)ElementMatchers.hasType(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(instrumentedType))))))).and((ElementMatcher<? super Object>)ignoredMethods.resolve(instrumentedType));
            final List<MethodDescription> methods = new ArrayList<MethodDescription>();
            for (final MethodGraph.Node node : methodGraph.listNodes()) {
                final MethodDescription methodDescription2 = node.getRepresentative();
                boolean visibilityBridge = instrumentedType.isPublic() && !instrumentedType.isInterface();
                if (relevanceMatcher.matches(methodDescription2)) {
                    for (final Entry entry2 : this.entries) {
                        if (entry2.resolve(instrumentedType).matches(methodDescription2)) {
                            implementations.put(methodDescription2, entry2.asPreparedEntry(instrumentedType, methodDescription2, node.getMethodTypes(), node.getVisibility()));
                            visibilityBridge = false;
                            break;
                        }
                    }
                }
                if (visibilityBridge && !node.getSort().isMadeVisible() && methodDescription2.isPublic() && !methodDescription2.isAbstract() && !methodDescription2.isFinal() && methodDescription2.getDeclaringType().isPackagePrivate() && visibilityBridgeStrategy.generateVisibilityBridge(methodDescription2)) {
                    implementations.put(methodDescription2, Prepared.Entry.forVisibilityBridge(methodDescription2, node.getVisibility()));
                }
                methods.add(methodDescription2);
            }
            for (final MethodDescription methodDescription : CompoundList.of(instrumentedType.getDeclaredMethods().filter(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isVirtual()).and((ElementMatcher<? super Object>)relevanceMatcher)), new MethodDescription.Latent.TypeInitializer(instrumentedType))) {
                for (final Entry entry3 : this.entries) {
                    if (entry3.resolve(instrumentedType).matches(methodDescription)) {
                        implementations.put(methodDescription, entry3.asPreparedEntry(instrumentedType, methodDescription, methodDescription.getVisibility()));
                        break;
                    }
                }
                methods.add(methodDescription);
            }
            return new Prepared(implementations, instrumentedType.getLoadedTypeInitializer(), instrumentedType.getTypeInitializer(), typeValidation.isEnabled() ? instrumentedType.validated() : instrumentedType, methodGraph, new MethodList.Explicit<Object>(methods));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.entries.equals(((Default)o).entries));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.entries.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Entry implements LatentMatcher<MethodDescription>
        {
            private final LatentMatcher<? super MethodDescription> matcher;
            private final Handler handler;
            private final MethodAttributeAppender.Factory attributeAppenderFactory;
            private final Transformer<MethodDescription> transformer;
            
            protected Entry(final LatentMatcher<? super MethodDescription> matcher, final Handler handler, final MethodAttributeAppender.Factory attributeAppenderFactory, final Transformer<MethodDescription> transformer) {
                this.matcher = matcher;
                this.handler = handler;
                this.attributeAppenderFactory = attributeAppenderFactory;
                this.transformer = transformer;
            }
            
            protected Prepared.Entry asPreparedEntry(final TypeDescription instrumentedType, final MethodDescription methodDescription, final Visibility visibility) {
                return this.asPreparedEntry(instrumentedType, methodDescription, Collections.emptySet(), visibility);
            }
            
            protected Prepared.Entry asPreparedEntry(final TypeDescription instrumentedType, final MethodDescription methodDescription, final Set<MethodDescription.TypeToken> methodTypes, final Visibility visibility) {
                return new Prepared.Entry(this.handler, this.attributeAppenderFactory, this.transformer.transform(instrumentedType, methodDescription), methodTypes, visibility, false);
            }
            
            protected Prepared.Entry asSupplementaryEntry(final MethodDescription methodDescription) {
                return new Prepared.Entry(this.handler, MethodAttributeAppender.Explicit.of(methodDescription), methodDescription, Collections.emptySet(), methodDescription.getVisibility(), false);
            }
            
            protected Handler getHandler() {
                return this.handler;
            }
            
            public ElementMatcher<? super MethodDescription> resolve(final TypeDescription typeDescription) {
                return this.matcher.resolve(typeDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Entry)o).matcher) && this.handler.equals(((Entry)o).handler) && this.attributeAppenderFactory.equals(((Entry)o).attributeAppenderFactory) && this.transformer.equals(((Entry)o).transformer));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.handler.hashCode()) * 31 + this.attributeAppenderFactory.hashCode()) * 31 + this.transformer.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Prepared implements MethodRegistry.Prepared
        {
            private final LinkedHashMap<MethodDescription, Entry> implementations;
            private final LoadedTypeInitializer loadedTypeInitializer;
            private final TypeInitializer typeInitializer;
            private final TypeDescription instrumentedType;
            private final MethodGraph.Linked methodGraph;
            private final MethodList<?> methods;
            
            protected Prepared(final LinkedHashMap<MethodDescription, Entry> implementations, final LoadedTypeInitializer loadedTypeInitializer, final TypeInitializer typeInitializer, final TypeDescription instrumentedType, final MethodGraph.Linked methodGraph, final MethodList<?> methods) {
                this.implementations = implementations;
                this.loadedTypeInitializer = loadedTypeInitializer;
                this.typeInitializer = typeInitializer;
                this.instrumentedType = instrumentedType;
                this.methodGraph = methodGraph;
                this.methods = methods;
            }
            
            public TypeDescription getInstrumentedType() {
                return this.instrumentedType;
            }
            
            public LoadedTypeInitializer getLoadedTypeInitializer() {
                return this.loadedTypeInitializer;
            }
            
            public TypeInitializer getTypeInitializer() {
                return this.typeInitializer;
            }
            
            public MethodList<?> getMethods() {
                return this.methods;
            }
            
            public MethodList<?> getInstrumentedMethods() {
                return new MethodList.Explicit(new ArrayList<MethodDescription>(this.implementations.keySet())).filter(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isTypeInitializer()));
            }
            
            public MethodRegistry.Compiled compile(final Implementation.Target.Factory implementationTargetFactory, final ClassFileVersion classFileVersion) {
                final Map<Handler, Handler.Compiled> compilationCache = new HashMap<Handler, Handler.Compiled>();
                final Map<MethodAttributeAppender.Factory, MethodAttributeAppender> attributeAppenderCache = new HashMap<MethodAttributeAppender.Factory, MethodAttributeAppender>();
                final LinkedHashMap<MethodDescription, Default.Compiled.Entry> entries = new LinkedHashMap<MethodDescription, Default.Compiled.Entry>();
                final Implementation.Target implementationTarget = implementationTargetFactory.make(this.instrumentedType, this.methodGraph, classFileVersion);
                for (final Map.Entry<MethodDescription, Entry> entry : this.implementations.entrySet()) {
                    Handler.Compiled cachedHandler = compilationCache.get(entry.getValue().getHandler());
                    if (cachedHandler == null) {
                        cachedHandler = entry.getValue().getHandler().compile(implementationTarget);
                        compilationCache.put(entry.getValue().getHandler(), cachedHandler);
                    }
                    MethodAttributeAppender cachedAttributeAppender = attributeAppenderCache.get(entry.getValue().getAppenderFactory());
                    if (cachedAttributeAppender == null) {
                        cachedAttributeAppender = entry.getValue().getAppenderFactory().make(this.instrumentedType);
                        attributeAppenderCache.put(entry.getValue().getAppenderFactory(), cachedAttributeAppender);
                    }
                    entries.put(entry.getKey(), new Default.Compiled.Entry(cachedHandler, cachedAttributeAppender, entry.getValue().getMethodDescription(), entry.getValue().resolveBridgeTypes(), entry.getValue().getVisibility(), entry.getValue().isBridgeMethod()));
                }
                return new Default.Compiled(this.instrumentedType, this.loadedTypeInitializer, this.typeInitializer, this.methods, entries, classFileVersion.isAtLeast(ClassFileVersion.JAVA_V5));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.implementations.equals(((Prepared)o).implementations) && this.loadedTypeInitializer.equals(((Prepared)o).loadedTypeInitializer) && this.typeInitializer.equals(((Prepared)o).typeInitializer) && this.instrumentedType.equals(((Prepared)o).instrumentedType) && this.methodGraph.equals(((Prepared)o).methodGraph) && this.methods.equals(((Prepared)o).methods));
            }
            
            @Override
            public int hashCode() {
                return (((((this.getClass().hashCode() * 31 + this.implementations.hashCode()) * 31 + this.loadedTypeInitializer.hashCode()) * 31 + this.typeInitializer.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + this.methodGraph.hashCode()) * 31 + this.methods.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Entry
            {
                private final Handler handler;
                private final MethodAttributeAppender.Factory attributeAppenderFactory;
                private final MethodDescription methodDescription;
                private final Set<MethodDescription.TypeToken> typeTokens;
                private final Visibility visibility;
                private final boolean bridgeMethod;
                
                protected Entry(final Handler handler, final MethodAttributeAppender.Factory attributeAppenderFactory, final MethodDescription methodDescription, final Set<MethodDescription.TypeToken> typeTokens, final Visibility visibility, final boolean bridgeMethod) {
                    this.handler = handler;
                    this.attributeAppenderFactory = attributeAppenderFactory;
                    this.methodDescription = methodDescription;
                    this.typeTokens = typeTokens;
                    this.visibility = visibility;
                    this.bridgeMethod = bridgeMethod;
                }
                
                protected static Entry forVisibilityBridge(final MethodDescription bridgeTarget, final Visibility visibility) {
                    return new Entry(Handler.ForVisibilityBridge.INSTANCE, MethodAttributeAppender.Explicit.of(bridgeTarget), bridgeTarget, Collections.emptySet(), visibility, true);
                }
                
                protected Handler getHandler() {
                    return this.handler;
                }
                
                protected MethodAttributeAppender.Factory getAppenderFactory() {
                    return this.attributeAppenderFactory;
                }
                
                protected MethodDescription getMethodDescription() {
                    return this.methodDescription;
                }
                
                protected Set<MethodDescription.TypeToken> resolveBridgeTypes() {
                    final HashSet<MethodDescription.TypeToken> typeTokens = new HashSet<MethodDescription.TypeToken>(this.typeTokens);
                    typeTokens.remove(this.methodDescription.asTypeToken());
                    return typeTokens;
                }
                
                protected Visibility getVisibility() {
                    return this.visibility;
                }
                
                protected boolean isBridgeMethod() {
                    return this.bridgeMethod;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.bridgeMethod == ((Entry)o).bridgeMethod && this.visibility.equals(((Entry)o).visibility) && this.handler.equals(((Entry)o).handler) && this.attributeAppenderFactory.equals(((Entry)o).attributeAppenderFactory) && this.methodDescription.equals(((Entry)o).methodDescription) && this.typeTokens.equals(((Entry)o).typeTokens));
                }
                
                @Override
                public int hashCode() {
                    return (((((this.getClass().hashCode() * 31 + this.handler.hashCode()) * 31 + this.attributeAppenderFactory.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.typeTokens.hashCode()) * 31 + this.visibility.hashCode()) * 31 + (this.bridgeMethod ? 1 : 0);
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Compiled implements MethodRegistry.Compiled
        {
            private final TypeDescription instrumentedType;
            private final LoadedTypeInitializer loadedTypeInitializer;
            private final TypeInitializer typeInitializer;
            private final MethodList<?> methods;
            private final LinkedHashMap<MethodDescription, Entry> implementations;
            private final boolean supportsBridges;
            
            protected Compiled(final TypeDescription instrumentedType, final LoadedTypeInitializer loadedTypeInitializer, final TypeInitializer typeInitializer, final MethodList<?> methods, final LinkedHashMap<MethodDescription, Entry> implementations, final boolean supportsBridges) {
                this.instrumentedType = instrumentedType;
                this.loadedTypeInitializer = loadedTypeInitializer;
                this.typeInitializer = typeInitializer;
                this.methods = methods;
                this.implementations = implementations;
                this.supportsBridges = supportsBridges;
            }
            
            public TypeDescription getInstrumentedType() {
                return this.instrumentedType;
            }
            
            public LoadedTypeInitializer getLoadedTypeInitializer() {
                return this.loadedTypeInitializer;
            }
            
            public TypeInitializer getTypeInitializer() {
                return this.typeInitializer;
            }
            
            public MethodList<?> getMethods() {
                return this.methods;
            }
            
            public MethodList<?> getInstrumentedMethods() {
                return new MethodList.Explicit(new ArrayList<MethodDescription>(this.implementations.keySet())).filter(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isTypeInitializer()));
            }
            
            public TypeWriter.MethodPool.Record target(final MethodDescription methodDescription) {
                final Entry entry = this.implementations.get(methodDescription);
                return (entry == null) ? new TypeWriter.MethodPool.Record.ForNonImplementedMethod(methodDescription) : entry.bind(this.instrumentedType, this.supportsBridges);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.supportsBridges == ((Compiled)o).supportsBridges && this.instrumentedType.equals(((Compiled)o).instrumentedType) && this.loadedTypeInitializer.equals(((Compiled)o).loadedTypeInitializer) && this.typeInitializer.equals(((Compiled)o).typeInitializer) && this.methods.equals(((Compiled)o).methods) && this.implementations.equals(((Compiled)o).implementations));
            }
            
            @Override
            public int hashCode() {
                return (((((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.loadedTypeInitializer.hashCode()) * 31 + this.typeInitializer.hashCode()) * 31 + this.methods.hashCode()) * 31 + this.implementations.hashCode()) * 31 + (this.supportsBridges ? 1 : 0);
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Entry
            {
                private final Handler.Compiled handler;
                private final MethodAttributeAppender attributeAppender;
                private final MethodDescription methodDescription;
                private final Set<MethodDescription.TypeToken> bridgeTypes;
                private final Visibility visibility;
                private final boolean bridgeMethod;
                
                protected Entry(final Handler.Compiled handler, final MethodAttributeAppender attributeAppender, final MethodDescription methodDescription, final Set<MethodDescription.TypeToken> bridgeTypes, final Visibility visibility, final boolean bridgeMethod) {
                    this.handler = handler;
                    this.attributeAppender = attributeAppender;
                    this.methodDescription = methodDescription;
                    this.bridgeTypes = bridgeTypes;
                    this.visibility = visibility;
                    this.bridgeMethod = bridgeMethod;
                }
                
                protected TypeWriter.MethodPool.Record bind(final TypeDescription instrumentedType, final boolean supportsBridges) {
                    if (this.bridgeMethod && !supportsBridges) {
                        return new TypeWriter.MethodPool.Record.ForNonImplementedMethod(this.methodDescription);
                    }
                    final TypeWriter.MethodPool.Record record = this.handler.assemble(this.methodDescription, this.attributeAppender, this.visibility);
                    return supportsBridges ? TypeWriter.MethodPool.Record.AccessBridgeWrapper.of(record, instrumentedType, this.methodDescription, this.bridgeTypes, this.attributeAppender) : record;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.bridgeMethod == ((Entry)o).bridgeMethod && this.visibility.equals(((Entry)o).visibility) && this.handler.equals(((Entry)o).handler) && this.attributeAppender.equals(((Entry)o).attributeAppender) && this.methodDescription.equals(((Entry)o).methodDescription) && this.bridgeTypes.equals(((Entry)o).bridgeTypes));
                }
                
                @Override
                public int hashCode() {
                    return (((((this.getClass().hashCode() * 31 + this.handler.hashCode()) * 31 + this.attributeAppender.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.bridgeTypes.hashCode()) * 31 + this.visibility.hashCode()) * 31 + (this.bridgeMethod ? 1 : 0);
                }
            }
        }
    }
    
    public interface Compiled extends TypeWriter.MethodPool
    {
        TypeDescription getInstrumentedType();
        
        MethodList<?> getMethods();
        
        MethodList<?> getInstrumentedMethods();
        
        LoadedTypeInitializer getLoadedTypeInitializer();
        
        TypeInitializer getTypeInitializer();
    }
    
    public interface Handler extends InstrumentedType.Prepareable
    {
        Compiled compile(final Implementation.Target p0);
        
        public enum ForAbstractMethod implements Handler, Compiled
        {
            INSTANCE;
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            public Compiled compile(final Implementation.Target implementationTarget) {
                return this;
            }
            
            public TypeWriter.MethodPool.Record assemble(final MethodDescription methodDescription, final MethodAttributeAppender attributeAppender, final Visibility visibility) {
                return new TypeWriter.MethodPool.Record.ForDefinedMethod.WithoutBody(methodDescription, attributeAppender, visibility);
            }
        }
        
        public enum ForVisibilityBridge implements Handler
        {
            INSTANCE;
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                throw new IllegalStateException("A visibility bridge handler must not apply any preparations");
            }
            
            public Compiled compile(final Implementation.Target implementationTarget) {
                return new Compiled(implementationTarget.getInstrumentedType());
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Compiled implements Handler.Compiled
            {
                private final TypeDescription instrumentedType;
                
                protected Compiled(final TypeDescription instrumentedType) {
                    this.instrumentedType = instrumentedType;
                }
                
                public TypeWriter.MethodPool.Record assemble(final MethodDescription methodDescription, final MethodAttributeAppender attributeAppender, final Visibility visibility) {
                    return TypeWriter.MethodPool.Record.ForDefinedMethod.OfVisibilityBridge.of(this.instrumentedType, methodDescription, attributeAppender);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Compiled)o).instrumentedType));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForImplementation implements Handler
        {
            private final Implementation implementation;
            
            public ForImplementation(final Implementation implementation) {
                this.implementation = implementation;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return this.implementation.prepare(instrumentedType);
            }
            
            public Compiled compile(final Implementation.Target implementationTarget) {
                return new Compiled(this.implementation.appender(implementationTarget));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.implementation.equals(((ForImplementation)o).implementation));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.implementation.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Compiled implements Handler.Compiled
            {
                private final ByteCodeAppender byteCodeAppender;
                
                protected Compiled(final ByteCodeAppender byteCodeAppender) {
                    this.byteCodeAppender = byteCodeAppender;
                }
                
                public TypeWriter.MethodPool.Record assemble(final MethodDescription methodDescription, final MethodAttributeAppender attributeAppender, final Visibility visibility) {
                    return new TypeWriter.MethodPool.Record.ForDefinedMethod.WithBody(methodDescription, this.byteCodeAppender, attributeAppender, visibility);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.byteCodeAppender.equals(((Compiled)o).byteCodeAppender));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.byteCodeAppender.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForAnnotationValue implements Handler, Compiled
        {
            private final AnnotationValue<?, ?> annotationValue;
            
            public ForAnnotationValue(final AnnotationValue<?, ?> annotationValue) {
                this.annotationValue = annotationValue;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            public Compiled compile(final Implementation.Target implementationTarget) {
                return this;
            }
            
            public TypeWriter.MethodPool.Record assemble(final MethodDescription methodDescription, final MethodAttributeAppender attributeAppender, final Visibility visibility) {
                return new TypeWriter.MethodPool.Record.ForDefinedMethod.WithAnnotationDefaultValue(methodDescription, this.annotationValue, attributeAppender);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.annotationValue.equals(((ForAnnotationValue)o).annotationValue));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.annotationValue.hashCode();
            }
        }
        
        public interface Compiled
        {
            TypeWriter.MethodPool.Record assemble(final MethodDescription p0, final MethodAttributeAppender p1, final Visibility p2);
        }
    }
    
    public interface Prepared
    {
        TypeDescription getInstrumentedType();
        
        MethodList<?> getMethods();
        
        MethodList<?> getInstrumentedMethods();
        
        LoadedTypeInitializer getLoadedTypeInitializer();
        
        TypeInitializer getTypeInitializer();
        
        Compiled compile(final Implementation.Target.Factory p0, final ClassFileVersion p1);
    }
}
