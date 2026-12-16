// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.pool;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.RecordComponentVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.TypeReference;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.AnnotationVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.TypePath;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import java.lang.reflect.MalformedParameterizedTypeException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import java.lang.reflect.GenericSignatureFormatError;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription.Generic.LazyProjection;
import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.TypeVariableSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.PackageDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription.AbstractBase;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.signature.SignatureReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.signature.SignatureVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.UnknownNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription.AbstractBase.OfSimpleType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.lang.ref.SoftReference;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;

public interface TypePool
{
    Resolution describe(final String p0);
    
    void clear();
    
    public interface CacheProvider
    {
        @MaybeNull
        public static final Resolution UNRESOLVED = null;
        
        @MaybeNull
        Resolution find(final String p0);
        
        Resolution register(final String p0, final Resolution p1);
        
        void clear();
        
        public enum NoOp implements CacheProvider
        {
            INSTANCE;
            
            @MaybeNull
            public Resolution find(final String name) {
                return NoOp.UNRESOLVED;
            }
            
            public Resolution register(final String name, final Resolution resolution) {
                return resolution;
            }
            
            public void clear() {
            }
        }
        
        public static class Simple implements CacheProvider
        {
            private final ConcurrentMap<String, Resolution> storage;
            
            public Simple() {
                this(new ConcurrentHashMap<String, Resolution>());
            }
            
            public Simple(final ConcurrentMap<String, Resolution> storage) {
                this.storage = storage;
            }
            
            public static CacheProvider withObjectType() {
                final CacheProvider cacheProvider = new Simple();
                cacheProvider.register(Object.class.getName(), new Resolution.Simple(TypeDescription.ForLoadedType.of(Object.class)));
                return cacheProvider;
            }
            
            @MaybeNull
            public Resolution find(final String name) {
                return this.storage.get(name);
            }
            
            public Resolution register(final String name, final Resolution resolution) {
                final Resolution cached = this.storage.putIfAbsent(name, resolution);
                return (cached == null) ? resolution : cached;
            }
            
            public void clear() {
                this.storage.clear();
            }
            
            public ConcurrentMap<String, Resolution> getStorage() {
                return this.storage;
            }
            
            public static class UsingSoftReference implements CacheProvider
            {
                private final AtomicReference<SoftReference<Simple>> delegate;
                
                public UsingSoftReference() {
                    this.delegate = new AtomicReference<SoftReference<Simple>>(new SoftReference<Simple>(new Simple()));
                }
                
                @MaybeNull
                public Resolution find(final String name) {
                    final CacheProvider provider = (CacheProvider)this.delegate.get().get();
                    return (provider == null) ? UsingSoftReference.UNRESOLVED : provider.find(name);
                }
                
                public Resolution register(final String name, final Resolution resolution) {
                    SoftReference<Simple> reference = this.delegate.get();
                    Simple provider = reference.get();
                    if (provider == null) {
                        provider = new Simple();
                        while (!this.delegate.compareAndSet(reference, new SoftReference<Simple>(provider))) {
                            reference = this.delegate.get();
                            final Simple previous = reference.get();
                            if (previous != null) {
                                provider = previous;
                                break;
                            }
                        }
                    }
                    return provider.register(name, resolution);
                }
                
                public void clear() {
                    final CacheProvider provider = (CacheProvider)this.delegate.get().get();
                    if (provider != null) {
                        provider.clear();
                    }
                }
            }
        }
        
        public static class Discriminating implements CacheProvider
        {
            private final ElementMatcher<String> matcher;
            private final CacheProvider matched;
            private final CacheProvider unmatched;
            
            public Discriminating(final ElementMatcher<String> matcher, final CacheProvider matched, final CacheProvider unmatched) {
                this.matcher = matcher;
                this.matched = matched;
                this.unmatched = unmatched;
            }
            
            @MaybeNull
            public Resolution find(final String name) {
                return (this.matcher.matches(name) ? this.matched : this.unmatched).find(name);
            }
            
            public Resolution register(final String name, final Resolution resolution) {
                return (this.matcher.matches(name) ? this.matched : this.unmatched).register(name, resolution);
            }
            
            public void clear() {
                try {
                    this.unmatched.clear();
                }
                finally {
                    this.matched.clear();
                }
            }
        }
    }
    
    public enum Empty implements TypePool
    {
        INSTANCE;
        
        public Resolution describe(final String name) {
            return new Resolution.Illegal(name);
        }
        
        public void clear() {
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public abstract static class AbstractBase implements TypePool
    {
        protected static final Map<String, TypeDescription> PRIMITIVE_TYPES;
        protected static final Map<String, String> PRIMITIVE_DESCRIPTORS;
        private static final String ARRAY_SYMBOL = "[";
        protected final CacheProvider cacheProvider;
        
        protected AbstractBase(final CacheProvider cacheProvider) {
            this.cacheProvider = cacheProvider;
        }
        
        public Resolution describe(String name) {
            if (name.contains("/")) {
                throw new IllegalArgumentException(name + " contains the illegal character '/'");
            }
            int arity = 0;
            while (name.startsWith("[")) {
                ++arity;
                name = name.substring(1);
            }
            if (arity > 0) {
                final String primitiveName = AbstractBase.PRIMITIVE_DESCRIPTORS.get(name);
                name = ((primitiveName == null) ? name.substring(1, name.length() - 1) : primitiveName);
            }
            final TypeDescription typeDescription = AbstractBase.PRIMITIVE_TYPES.get(name);
            Resolution resolution = (typeDescription == null) ? this.cacheProvider.find(name) : new Resolution.Simple(typeDescription);
            if (resolution == null) {
                resolution = this.doCache(name, this.doDescribe(name));
            }
            return ArrayTypeResolution.of(resolution, arity);
        }
        
        protected Resolution doCache(final String name, final Resolution resolution) {
            return this.cacheProvider.register(name, resolution);
        }
        
        public void clear() {
            this.cacheProvider.clear();
        }
        
        protected abstract Resolution doDescribe(final String p0);
        
        static {
            final Map<String, TypeDescription> primitiveTypes = new HashMap<String, TypeDescription>();
            final Map<String, String> primitiveDescriptors = new HashMap<String, String>();
            for (final Class<?> type : new Class[] { Boolean.TYPE, Byte.TYPE, Short.TYPE, Character.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Void.TYPE }) {
                primitiveTypes.put(type.getName(), TypeDescription.ForLoadedType.of(type));
                primitiveDescriptors.put(Type.getDescriptor(type), type.getName());
            }
            PRIMITIVE_TYPES = Collections.unmodifiableMap((Map<? extends String, ? extends TypeDescription>)primitiveTypes);
            PRIMITIVE_DESCRIPTORS = Collections.unmodifiableMap((Map<? extends String, ? extends String>)primitiveDescriptors);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.cacheProvider.equals(((AbstractBase)o).cacheProvider));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.cacheProvider.hashCode();
        }
        
        protected interface ComponentTypeReference
        {
            @MaybeNull
            public static final String NO_ARRAY = null;
            
            @MaybeNull
            String resolve();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public abstract static class Hierarchical extends AbstractBase
        {
            private final TypePool parent;
            
            protected Hierarchical(final CacheProvider cacheProvider, final TypePool parent) {
                super(cacheProvider);
                this.parent = parent;
            }
            
            @Override
            public Resolution describe(final String name) {
                final Resolution resolution = this.parent.describe(name);
                return resolution.isResolved() ? resolution : super.describe(name);
            }
            
            @Override
            public void clear() {
                try {
                    this.parent.clear();
                }
                finally {
                    super.clear();
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.parent.equals(((Hierarchical)o).parent)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.parent.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class ArrayTypeResolution implements Resolution
        {
            private final Resolution resolution;
            private final int arity;
            
            protected ArrayTypeResolution(final Resolution resolution, final int arity) {
                this.resolution = resolution;
                this.arity = arity;
            }
            
            protected static Resolution of(final Resolution resolution, final int arity) {
                return (arity == 0) ? resolution : new ArrayTypeResolution(resolution, arity);
            }
            
            public boolean isResolved() {
                return this.resolution.isResolved();
            }
            
            public TypeDescription resolve() {
                return TypeDescription.ArrayProjection.of(this.resolution.resolve(), this.arity);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.arity == ((ArrayTypeResolution)o).arity && this.resolution.equals(((ArrayTypeResolution)o).resolution));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.resolution.hashCode()) * 31 + this.arity;
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Default extends Hierarchical
    {
        @AlwaysNull
        private static final MethodVisitor IGNORE_METHOD;
        protected final ClassFileLocator classFileLocator;
        protected final ReaderMode readerMode;
        protected final AsmClassReader.Factory classReaderFactory;
        
        public Default(final CacheProvider cacheProvider, final ClassFileLocator classFileLocator, final ReaderMode readerMode) {
            this(cacheProvider, classFileLocator, readerMode, Empty.INSTANCE);
        }
        
        public Default(final CacheProvider cacheProvider, final ClassFileLocator classFileLocator, final ReaderMode readerMode, final TypePool parentPool) {
            this(cacheProvider, classFileLocator, readerMode, AsmClassReader.Factory.Default.INSTANCE, parentPool);
        }
        
        public Default(final CacheProvider cacheProvider, final ClassFileLocator classFileLocator, final ReaderMode readerMode, final AsmClassReader.Factory classReaderFactory) {
            this(cacheProvider, classFileLocator, readerMode, classReaderFactory, Empty.INSTANCE);
        }
        
        public Default(final CacheProvider cacheProvider, final ClassFileLocator classFileLocator, final ReaderMode readerMode, final AsmClassReader.Factory classReaderFactory, final TypePool parentPool) {
            super(cacheProvider, parentPool);
            this.classFileLocator = classFileLocator;
            this.readerMode = readerMode;
            this.classReaderFactory = classReaderFactory;
        }
        
        public static TypePool ofSystemLoader() {
            return of(ClassFileLocator.ForClassLoader.ofSystemLoader());
        }
        
        public static TypePool ofPlatformLoader() {
            return of(ClassFileLocator.ForClassLoader.ofPlatformLoader());
        }
        
        public static TypePool ofBootLoader() {
            return of(ClassFileLocator.ForClassLoader.ofBootLoader());
        }
        
        public static TypePool of(@MaybeNull final ClassLoader classLoader) {
            return of(ClassFileLocator.ForClassLoader.of(classLoader));
        }
        
        public static TypePool of(final ClassFileLocator classFileLocator) {
            return new Default(new CacheProvider.Simple(), classFileLocator, ReaderMode.FAST);
        }
        
        @Override
        protected Resolution doDescribe(final String name) {
            try {
                final ClassFileLocator.Resolution resolution = this.classFileLocator.locate(name);
                return resolution.isResolved() ? new Resolution.Simple(this.parse(resolution.resolve())) : new Resolution.Illegal(name);
            }
            catch (final IOException exception) {
                throw new IllegalStateException("Error while reading class file", exception);
            }
        }
        
        private TypeDescription parse(final byte[] binaryRepresentation) {
            final AsmClassReader classReader = this.classReaderFactory.make(binaryRepresentation);
            final TypeExtractor typeExtractor = new TypeExtractor();
            classReader.accept(typeExtractor, this.readerMode.getFlags());
            return typeExtractor.toTypeDescription();
        }
        
        static {
            IGNORE_METHOD = null;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.readerMode.equals(((Default)o).readerMode) && this.classFileLocator.equals(((Default)o).classFileLocator) && this.classReaderFactory.equals(((Default)o).classReaderFactory)));
        }
        
        @Override
        public int hashCode() {
            return ((super.hashCode() * 31 + this.classFileLocator.hashCode()) * 31 + this.readerMode.hashCode()) * 31 + this.classReaderFactory.hashCode();
        }
        
        public enum ReaderMode
        {
            EXTENDED(4), 
            FAST(1);
            
            private final int flags;
            
            private ReaderMode(final int flags) {
                this.flags = flags;
            }
            
            protected int getFlags() {
                return this.flags;
            }
            
            public boolean isExtended() {
                return this == ReaderMode.EXTENDED;
            }
        }
        
        public static class WithLazyResolution extends Default
        {
            public WithLazyResolution(final CacheProvider cacheProvider, final ClassFileLocator classFileLocator, final ReaderMode readerMode) {
                super(cacheProvider, classFileLocator, readerMode);
            }
            
            public WithLazyResolution(final CacheProvider cacheProvider, final ClassFileLocator classFileLocator, final ReaderMode readerMode, final TypePool parentPool) {
                super(cacheProvider, classFileLocator, readerMode, parentPool);
            }
            
            public WithLazyResolution(final CacheProvider cacheProvider, final ClassFileLocator classFileLocator, final ReaderMode readerMode, final AsmClassReader.Factory classReaderFactory) {
                super(cacheProvider, classFileLocator, readerMode, classReaderFactory);
            }
            
            public WithLazyResolution(final CacheProvider cacheProvider, final ClassFileLocator classFileLocator, final ReaderMode readerMode, final AsmClassReader.Factory classReaderFactory, final TypePool parentPool) {
                super(cacheProvider, classFileLocator, readerMode, classReaderFactory, parentPool);
            }
            
            public static TypePool ofSystemLoader() {
                return of(ClassFileLocator.ForClassLoader.ofSystemLoader());
            }
            
            public static TypePool ofPlatformLoader() {
                return of(ClassFileLocator.ForClassLoader.ofPlatformLoader());
            }
            
            public static TypePool ofBootLoader() {
                return of(ClassFileLocator.ForClassLoader.ofBootLoader());
            }
            
            public static TypePool of(@MaybeNull final ClassLoader classLoader) {
                return of(ClassFileLocator.ForClassLoader.of(classLoader));
            }
            
            public static TypePool of(final ClassFileLocator classFileLocator) {
                return new WithLazyResolution(new CacheProvider.Simple(), classFileLocator, ReaderMode.FAST);
            }
            
            @Override
            protected Resolution doDescribe(final String name) {
                return new LazyResolution(name);
            }
            
            @Override
            protected Resolution doCache(final String name, final Resolution resolution) {
                return resolution;
            }
            
            protected Resolution doResolve(final String name) {
                Resolution resolution = this.cacheProvider.find(name);
                if (resolution == null) {
                    resolution = this.cacheProvider.register(name, Default.this.doDescribe(name));
                }
                return resolution;
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class LazyResolution implements Resolution
            {
                private final String name;
                final /* synthetic */ WithLazyResolution this$0;
                
                protected LazyResolution(final String name) {
                    this.name = name;
                }
                
                public boolean isResolved() {
                    return WithLazyResolution.this.doResolve(this.name).isResolved();
                }
                
                public TypeDescription resolve() {
                    return new LazyTypeDescription(this.name);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((LazyResolution)o).name) && WithLazyResolution.this.equals(((LazyResolution)o).this$0));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + WithLazyResolution.this.hashCode();
                }
            }
            
            protected class LazyTypeDescription extends WithDelegation
            {
                private final String name;
                private transient /* synthetic */ TypeDescription delegate;
                
                protected LazyTypeDescription(final String name) {
                    this.name = name;
                }
                
                public String getName() {
                    return this.name;
                }
                
                @CachedReturnPlugin.Enhance("delegate")
                @Override
                protected TypeDescription delegate() {
                    TypeDescription delegate = (this.delegate != null) ? null : WithLazyResolution.this.doResolve(this.name).resolve();
                    if (delegate == null) {
                        delegate = this.delegate;
                    }
                    else {
                        this.delegate = delegate;
                    }
                    return delegate;
                }
            }
        }
        
        protected static class ParameterBag
        {
            private final Type[] parameterType;
            private final Map<Integer, String> parameterRegistry;
            
            protected ParameterBag(final Type[] parameterType) {
                this.parameterType = parameterType;
                this.parameterRegistry = new HashMap<Integer, String>();
            }
            
            protected void register(final int offset, final String name) {
                this.parameterRegistry.put(offset, name);
            }
            
            protected List<LazyTypeDescription.MethodToken.ParameterToken> resolve(final boolean isStatic) {
                final List<LazyTypeDescription.MethodToken.ParameterToken> parameterTokens = new ArrayList<LazyTypeDescription.MethodToken.ParameterToken>(this.parameterType.length);
                int offset = isStatic ? StackSize.ZERO.getSize() : StackSize.SINGLE.getSize();
                for (final Type aParameterType : this.parameterType) {
                    final String name = this.parameterRegistry.get(offset);
                    parameterTokens.add((name == null) ? new LazyTypeDescription.MethodToken.ParameterToken() : new LazyTypeDescription.MethodToken.ParameterToken(name));
                    offset += aParameterType.getSize();
                }
                return parameterTokens;
            }
        }
        
        protected static class GenericTypeExtractor extends RejectingSignatureVisitor implements GenericTypeRegistrant
        {
            private final GenericTypeRegistrant genericTypeRegistrant;
            @UnknownNull
            private IncompleteToken incompleteToken;
            
            protected GenericTypeExtractor(final GenericTypeRegistrant genericTypeRegistrant) {
                this.genericTypeRegistrant = genericTypeRegistrant;
            }
            
            @Override
            public void visitBaseType(final char descriptor) {
                this.genericTypeRegistrant.register(LazyTypeDescription.GenericTypeToken.ForPrimitiveType.of(descriptor));
            }
            
            @Override
            public void visitTypeVariable(final String name) {
                this.genericTypeRegistrant.register(new LazyTypeDescription.GenericTypeToken.ForTypeVariable(name));
            }
            
            @Override
            public SignatureVisitor visitArrayType() {
                return new GenericTypeExtractor(this);
            }
            
            public void register(final LazyTypeDescription.GenericTypeToken componentTypeToken) {
                this.genericTypeRegistrant.register(new LazyTypeDescription.GenericTypeToken.ForGenericArray(componentTypeToken));
            }
            
            @Override
            public void visitClassType(final String name) {
                this.incompleteToken = new IncompleteToken.ForTopLevelType(name);
            }
            
            @Override
            public void visitInnerClassType(final String name) {
                this.incompleteToken = new IncompleteToken.ForInnerClass(name, this.incompleteToken);
            }
            
            @Override
            public void visitTypeArgument() {
                this.incompleteToken.appendPlaceholder();
            }
            
            @Override
            public SignatureVisitor visitTypeArgument(final char wildcard) {
                switch (wildcard) {
                    case '-': {
                        return this.incompleteToken.appendLowerBound();
                    }
                    case '+': {
                        return this.incompleteToken.appendUpperBound();
                    }
                    case '=': {
                        return this.incompleteToken.appendDirectBound();
                    }
                    default: {
                        throw new IllegalArgumentException("Unknown wildcard: " + wildcard);
                    }
                }
            }
            
            @Override
            public void visitEnd() {
                this.genericTypeRegistrant.register(this.incompleteToken.toToken());
            }
            
            protected abstract static class ForSignature<T extends LazyTypeDescription.GenericTypeToken.Resolution> extends RejectingSignatureVisitor implements GenericTypeRegistrant
            {
                protected final List<LazyTypeDescription.GenericTypeToken.OfFormalTypeVariable> typeVariableTokens;
                @MaybeNull
                protected String currentTypeParameter;
                @UnknownNull
                protected List<LazyTypeDescription.GenericTypeToken> currentBounds;
                
                public ForSignature() {
                    this.typeVariableTokens = new ArrayList<LazyTypeDescription.GenericTypeToken.OfFormalTypeVariable>();
                }
                
                protected static <S extends LazyTypeDescription.GenericTypeToken.Resolution> S extract(final String genericSignature, final ForSignature<S> visitor) {
                    final SignatureReader signatureReader = new SignatureReader(genericSignature);
                    signatureReader.accept(visitor);
                    return visitor.resolve();
                }
                
                @Override
                public void visitFormalTypeParameter(final String name) {
                    this.collectTypeParameter();
                    this.currentTypeParameter = name;
                    this.currentBounds = new ArrayList<LazyTypeDescription.GenericTypeToken>();
                }
                
                @Override
                public SignatureVisitor visitClassBound() {
                    return new GenericTypeExtractor(this);
                }
                
                @Override
                public SignatureVisitor visitInterfaceBound() {
                    return new GenericTypeExtractor(this);
                }
                
                public void register(final LazyTypeDescription.GenericTypeToken token) {
                    if (this.currentBounds == null) {
                        throw new IllegalStateException("Did not expect " + token + " before finding formal parameter");
                    }
                    this.currentBounds.add(token);
                }
                
                protected void collectTypeParameter() {
                    if (this.currentTypeParameter != null) {
                        this.typeVariableTokens.add(new LazyTypeDescription.GenericTypeToken.ForTypeVariable.Formal(this.currentTypeParameter, this.currentBounds));
                    }
                }
                
                public abstract T resolve();
                
                protected static class OfType extends ForSignature<LazyTypeDescription.GenericTypeToken.Resolution.ForType>
                {
                    private final List<LazyTypeDescription.GenericTypeToken> interfaceTypeTokens;
                    @UnknownNull
                    private LazyTypeDescription.GenericTypeToken superClassToken;
                    
                    protected OfType() {
                        this.interfaceTypeTokens = new ArrayList<LazyTypeDescription.GenericTypeToken>();
                    }
                    
                    public static LazyTypeDescription.GenericTypeToken.Resolution.ForType extract(@MaybeNull final String genericSignature) {
                        try {
                            return (genericSignature == null) ? LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE : ForSignature.extract(genericSignature, (ForSignature<LazyTypeDescription.GenericTypeToken.Resolution.ForType>)new OfType());
                        }
                        catch (final RuntimeException ignored) {
                            return LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                        }
                    }
                    
                    @Override
                    public SignatureVisitor visitSuperclass() {
                        this.collectTypeParameter();
                        return new GenericTypeExtractor(new SuperClassRegistrant());
                    }
                    
                    @Override
                    public SignatureVisitor visitInterface() {
                        return new GenericTypeExtractor(new InterfaceTypeRegistrant());
                    }
                    
                    @Override
                    public LazyTypeDescription.GenericTypeToken.Resolution.ForType resolve() {
                        return new LazyTypeDescription.GenericTypeToken.Resolution.ForType.Tokenized(this.superClassToken, this.interfaceTypeTokens, this.typeVariableTokens);
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class SuperClassRegistrant implements GenericTypeRegistrant
                    {
                        final /* synthetic */ OfType this$0;
                        
                        public void register(final LazyTypeDescription.GenericTypeToken token) {
                            OfType.this.superClassToken = token;
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && OfType.this.equals(((SuperClassRegistrant)o).this$0));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + OfType.this.hashCode();
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class InterfaceTypeRegistrant implements GenericTypeRegistrant
                    {
                        final /* synthetic */ OfType this$0;
                        
                        public void register(final LazyTypeDescription.GenericTypeToken token) {
                            OfType.this.interfaceTypeTokens.add(token);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && OfType.this.equals(((InterfaceTypeRegistrant)o).this$0));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + OfType.this.hashCode();
                        }
                    }
                }
                
                protected static class OfField implements GenericTypeRegistrant
                {
                    @UnknownNull
                    private LazyTypeDescription.GenericTypeToken fieldTypeToken;
                    
                    public static LazyTypeDescription.GenericTypeToken.Resolution.ForField extract(@MaybeNull final String genericSignature) {
                        if (genericSignature == null) {
                            return LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE;
                        }
                        final SignatureReader signatureReader = new SignatureReader(genericSignature);
                        final OfField visitor = new OfField();
                        try {
                            signatureReader.acceptType(new GenericTypeExtractor(visitor));
                            return visitor.resolve();
                        }
                        catch (final RuntimeException ignored) {
                            return LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                        }
                    }
                    
                    public void register(final LazyTypeDescription.GenericTypeToken token) {
                        this.fieldTypeToken = token;
                    }
                    
                    protected LazyTypeDescription.GenericTypeToken.Resolution.ForField resolve() {
                        return new LazyTypeDescription.GenericTypeToken.Resolution.ForField.Tokenized(this.fieldTypeToken);
                    }
                }
                
                protected static class OfMethod extends ForSignature<LazyTypeDescription.GenericTypeToken.Resolution.ForMethod>
                {
                    private final List<LazyTypeDescription.GenericTypeToken> parameterTypeTokens;
                    private final List<LazyTypeDescription.GenericTypeToken> exceptionTypeTokens;
                    @UnknownNull
                    private LazyTypeDescription.GenericTypeToken returnTypeToken;
                    
                    public OfMethod() {
                        this.parameterTypeTokens = new ArrayList<LazyTypeDescription.GenericTypeToken>();
                        this.exceptionTypeTokens = new ArrayList<LazyTypeDescription.GenericTypeToken>();
                    }
                    
                    public static LazyTypeDescription.GenericTypeToken.Resolution.ForMethod extract(@MaybeNull final String genericSignature) {
                        try {
                            return (genericSignature == null) ? LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE : ForSignature.extract(genericSignature, (ForSignature<LazyTypeDescription.GenericTypeToken.Resolution.ForMethod>)new OfMethod());
                        }
                        catch (final RuntimeException ignored) {
                            return LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                        }
                    }
                    
                    @Override
                    public SignatureVisitor visitParameterType() {
                        return new GenericTypeExtractor(new ParameterTypeRegistrant());
                    }
                    
                    @Override
                    public SignatureVisitor visitReturnType() {
                        this.collectTypeParameter();
                        return new GenericTypeExtractor(new ReturnTypeTypeRegistrant());
                    }
                    
                    @Override
                    public SignatureVisitor visitExceptionType() {
                        return new GenericTypeExtractor(new ExceptionTypeRegistrant());
                    }
                    
                    @Override
                    public LazyTypeDescription.GenericTypeToken.Resolution.ForMethod resolve() {
                        return new LazyTypeDescription.GenericTypeToken.Resolution.ForMethod.Tokenized(this.returnTypeToken, this.parameterTypeTokens, this.exceptionTypeTokens, this.typeVariableTokens);
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class ParameterTypeRegistrant implements GenericTypeRegistrant
                    {
                        final /* synthetic */ OfMethod this$0;
                        
                        public void register(final LazyTypeDescription.GenericTypeToken token) {
                            OfMethod.this.parameterTypeTokens.add(token);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && OfMethod.this.equals(((ParameterTypeRegistrant)o).this$0));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + OfMethod.this.hashCode();
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class ReturnTypeTypeRegistrant implements GenericTypeRegistrant
                    {
                        final /* synthetic */ OfMethod this$0;
                        
                        public void register(final LazyTypeDescription.GenericTypeToken token) {
                            OfMethod.this.returnTypeToken = token;
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && OfMethod.this.equals(((ReturnTypeTypeRegistrant)o).this$0));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + OfMethod.this.hashCode();
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class ExceptionTypeRegistrant implements GenericTypeRegistrant
                    {
                        final /* synthetic */ OfMethod this$0;
                        
                        public void register(final LazyTypeDescription.GenericTypeToken token) {
                            OfMethod.this.exceptionTypeTokens.add(token);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && OfMethod.this.equals(((ExceptionTypeRegistrant)o).this$0));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + OfMethod.this.hashCode();
                        }
                    }
                }
                
                protected static class OfRecordComponent implements GenericTypeRegistrant
                {
                    @UnknownNull
                    private LazyTypeDescription.GenericTypeToken recordComponentType;
                    
                    public static LazyTypeDescription.GenericTypeToken.Resolution.ForRecordComponent extract(@MaybeNull final String genericSignature) {
                        if (genericSignature == null) {
                            return LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE;
                        }
                        final SignatureReader signatureReader = new SignatureReader(genericSignature);
                        final OfRecordComponent visitor = new OfRecordComponent();
                        try {
                            signatureReader.acceptType(new GenericTypeExtractor(visitor));
                            return visitor.resolve();
                        }
                        catch (final RuntimeException ignored) {
                            return LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                        }
                    }
                    
                    public void register(final LazyTypeDescription.GenericTypeToken token) {
                        this.recordComponentType = token;
                    }
                    
                    protected LazyTypeDescription.GenericTypeToken.Resolution.ForRecordComponent resolve() {
                        return new LazyTypeDescription.GenericTypeToken.Resolution.ForRecordComponent.Tokenized(this.recordComponentType);
                    }
                }
            }
            
            protected interface IncompleteToken
            {
                SignatureVisitor appendLowerBound();
                
                SignatureVisitor appendUpperBound();
                
                SignatureVisitor appendDirectBound();
                
                void appendPlaceholder();
                
                boolean isParameterized();
                
                String getName();
                
                LazyTypeDescription.GenericTypeToken toToken();
                
                public abstract static class AbstractBase implements IncompleteToken
                {
                    protected final List<LazyTypeDescription.GenericTypeToken> parameters;
                    
                    public AbstractBase() {
                        this.parameters = new ArrayList<LazyTypeDescription.GenericTypeToken>();
                    }
                    
                    public SignatureVisitor appendDirectBound() {
                        return new GenericTypeExtractor(new ForDirectBound());
                    }
                    
                    public SignatureVisitor appendUpperBound() {
                        return new GenericTypeExtractor(new ForUpperBound());
                    }
                    
                    public SignatureVisitor appendLowerBound() {
                        return new GenericTypeExtractor(new ForLowerBound());
                    }
                    
                    public void appendPlaceholder() {
                        this.parameters.add(LazyTypeDescription.GenericTypeToken.ForUnboundWildcard.INSTANCE);
                    }
                    
                    protected class ForDirectBound implements GenericTypeRegistrant
                    {
                        public void register(final LazyTypeDescription.GenericTypeToken token) {
                            IncompleteToken.AbstractBase.this.parameters.add(token);
                        }
                    }
                    
                    protected class ForUpperBound implements GenericTypeRegistrant
                    {
                        public void register(final LazyTypeDescription.GenericTypeToken token) {
                            IncompleteToken.AbstractBase.this.parameters.add(new LazyTypeDescription.GenericTypeToken.ForUpperBoundWildcard(token));
                        }
                    }
                    
                    protected class ForLowerBound implements GenericTypeRegistrant
                    {
                        public void register(final LazyTypeDescription.GenericTypeToken token) {
                            IncompleteToken.AbstractBase.this.parameters.add(new LazyTypeDescription.GenericTypeToken.ForLowerBoundWildcard(token));
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForTopLevelType extends AbstractBase
                {
                    private final String internalName;
                    
                    public ForTopLevelType(final String internalName) {
                        this.internalName = internalName;
                    }
                    
                    public LazyTypeDescription.GenericTypeToken toToken() {
                        return this.isParameterized() ? new LazyTypeDescription.GenericTypeToken.ForParameterizedType(this.getName(), this.parameters) : new LazyTypeDescription.GenericTypeToken.ForRawType(this.getName());
                    }
                    
                    public boolean isParameterized() {
                        return !this.parameters.isEmpty();
                    }
                    
                    public String getName() {
                        return this.internalName.replace('/', '.');
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.internalName.equals(((ForTopLevelType)o).internalName));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.internalName.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForInnerClass extends AbstractBase
                {
                    private static final char INNER_CLASS_SEPARATOR = '$';
                    private final String internalName;
                    private final IncompleteToken outerTypeToken;
                    
                    public ForInnerClass(final String internalName, final IncompleteToken outerTypeToken) {
                        this.internalName = internalName;
                        this.outerTypeToken = outerTypeToken;
                    }
                    
                    public LazyTypeDescription.GenericTypeToken toToken() {
                        return (this.isParameterized() || this.outerTypeToken.isParameterized()) ? new LazyTypeDescription.GenericTypeToken.ForParameterizedType.Nested(this.getName(), this.parameters, this.outerTypeToken.toToken()) : new LazyTypeDescription.GenericTypeToken.ForRawType(this.getName());
                    }
                    
                    public boolean isParameterized() {
                        return !this.parameters.isEmpty() || !this.outerTypeToken.isParameterized();
                    }
                    
                    public String getName() {
                        return this.outerTypeToken.getName() + '$' + this.internalName.replace('/', '.');
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.internalName.equals(((ForInnerClass)o).internalName) && this.outerTypeToken.equals(((ForInnerClass)o).outerTypeToken));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.internalName.hashCode()) * 31 + this.outerTypeToken.hashCode();
                    }
                }
            }
        }
        
        protected static class LazyTypeDescription extends OfSimpleType
        {
            @AlwaysNull
            private static final String NO_TYPE;
            private final TypePool typePool;
            private final int actualModifiers;
            private final int modifiers;
            private final String name;
            @MaybeNull
            private final String superClassDescriptor;
            @MaybeNull
            private final String genericSignature;
            private final GenericTypeToken.Resolution.ForType signatureResolution;
            private final List<String> interfaceTypeDescriptors;
            private final TypeContainment typeContainment;
            @MaybeNull
            private final String declaringTypeName;
            private final List<String> declaredTypes;
            private final boolean anonymousType;
            @MaybeNull
            private final String nestHost;
            private final List<String> nestMembers;
            private final Map<String, List<AnnotationToken>> superClassAnnotationTokens;
            private final Map<Integer, Map<String, List<AnnotationToken>>> interfaceAnnotationTokens;
            private final Map<Integer, Map<String, List<AnnotationToken>>> typeVariableAnnotationTokens;
            private final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> typeVariableBoundsAnnotationTokens;
            private final List<AnnotationToken> annotationTokens;
            private final List<FieldToken> fieldTokens;
            private final List<MethodToken> methodTokens;
            private final List<RecordComponentToken> recordComponentTokens;
            private final List<String> permittedSubclasses;
            private final ClassFileVersion classFileVersion;
            
            protected LazyTypeDescription(final TypePool typePool, final int actualModifiers, final int modifiers, final String name, @MaybeNull final String superClassInternalName, @MaybeNull final String[] interfaceInternalName, @MaybeNull final String genericSignature, final TypeContainment typeContainment, @MaybeNull final String declaringTypeInternalName, final List<String> declaredTypes, final boolean anonymousType, @MaybeNull final String nestHostInternalName, final List<String> nestMemberInternalNames, final Map<String, List<AnnotationToken>> superClassAnnotationTokens, final Map<Integer, Map<String, List<AnnotationToken>>> interfaceAnnotationTokens, final Map<Integer, Map<String, List<AnnotationToken>>> typeVariableAnnotationTokens, final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> typeVariableBoundsAnnotationTokens, final List<AnnotationToken> annotationTokens, final List<FieldToken> fieldTokens, final List<MethodToken> methodTokens, final List<RecordComponentToken> recordComponentTokens, final List<String> permittedSubclasses, final ClassFileVersion classFileVersion) {
                this.typePool = typePool;
                this.actualModifiers = (actualModifiers & 0xFFFFFFDF);
                this.modifiers = (modifiers & 0xFFFDFFDF);
                this.name = Type.getObjectType(name).getClassName();
                this.superClassDescriptor = ((superClassInternalName == null) ? LazyTypeDescription.NO_TYPE : Type.getObjectType(superClassInternalName).getDescriptor());
                this.genericSignature = genericSignature;
                this.signatureResolution = (LazyTypeDescription.RAW_TYPES ? GenericTypeToken.Resolution.Raw.INSTANCE : GenericTypeExtractor.ForSignature.OfType.extract(genericSignature));
                if (interfaceInternalName == null) {
                    this.interfaceTypeDescriptors = Collections.emptyList();
                }
                else {
                    this.interfaceTypeDescriptors = new ArrayList<String>(interfaceInternalName.length);
                    for (final String internalName : interfaceInternalName) {
                        this.interfaceTypeDescriptors.add(Type.getObjectType(internalName).getDescriptor());
                    }
                }
                this.typeContainment = typeContainment;
                this.declaringTypeName = ((declaringTypeInternalName == null) ? LazyTypeDescription.NO_TYPE : declaringTypeInternalName.replace('/', '.'));
                this.declaredTypes = declaredTypes;
                this.anonymousType = anonymousType;
                this.nestHost = ((nestHostInternalName == null) ? LazyTypeDescription.NO_TYPE : Type.getObjectType(nestHostInternalName).getClassName());
                this.nestMembers = new ArrayList<String>(nestMemberInternalNames.size());
                for (final String nestMemberInternalName : nestMemberInternalNames) {
                    this.nestMembers.add(Type.getObjectType(nestMemberInternalName).getClassName());
                }
                this.superClassAnnotationTokens = superClassAnnotationTokens;
                this.interfaceAnnotationTokens = interfaceAnnotationTokens;
                this.typeVariableAnnotationTokens = typeVariableAnnotationTokens;
                this.typeVariableBoundsAnnotationTokens = typeVariableBoundsAnnotationTokens;
                this.annotationTokens = annotationTokens;
                this.fieldTokens = fieldTokens;
                this.methodTokens = methodTokens;
                this.recordComponentTokens = recordComponentTokens;
                this.permittedSubclasses = new ArrayList<String>(permittedSubclasses.size());
                for (final String internalName2 : permittedSubclasses) {
                    this.permittedSubclasses.add(Type.getObjectType(internalName2).getDescriptor());
                }
                this.classFileVersion = classFileVersion;
            }
            
            @MaybeNull
            public TypeDescription.Generic getSuperClass() {
                return (this.superClassDescriptor == null || this.isInterface()) ? TypeDescription.Generic.UNDEFINED : this.signatureResolution.resolveSuperClass(this.superClassDescriptor, this.typePool, this.superClassAnnotationTokens, this);
            }
            
            public TypeList.Generic getInterfaces() {
                return this.signatureResolution.resolveInterfaceTypes(this.interfaceTypeDescriptors, this.typePool, this.interfaceAnnotationTokens, this);
            }
            
            @MaybeNull
            public MethodDescription.InDefinedShape getEnclosingMethod() {
                return this.typeContainment.getEnclosingMethod(this.typePool);
            }
            
            @MaybeNull
            public TypeDescription getEnclosingType() {
                return this.typeContainment.getEnclosingType(this.typePool);
            }
            
            public TypeList getDeclaredTypes() {
                return new LazyTypeList(this.typePool, this.declaredTypes);
            }
            
            public boolean isAnonymousType() {
                return this.anonymousType;
            }
            
            public boolean isLocalType() {
                return !this.anonymousType && this.typeContainment.isLocalType();
            }
            
            public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
                return new FieldTokenList();
            }
            
            public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
                return new MethodTokenList();
            }
            
            @MaybeNull
            public PackageDescription getPackage() {
                final String name = this.getName();
                final int index = name.lastIndexOf(46);
                return new LazyPackageDescription(this.typePool, (index == -1) ? "" : name.substring(0, index));
            }
            
            public String getName() {
                return this.name;
            }
            
            @MaybeNull
            public TypeDescription getDeclaringType() {
                return (this.declaringTypeName == null) ? TypeDescription.UNDEFINED : this.typePool.describe(this.declaringTypeName).resolve();
            }
            
            public int getModifiers() {
                return this.modifiers;
            }
            
            @Override
            public int getActualModifiers(final boolean superFlag) {
                return superFlag ? (this.actualModifiers | 0x20) : this.actualModifiers;
            }
            
            public TypeDescription getNestHost() {
                return (this.nestHost == null) ? this : this.typePool.describe(this.nestHost).resolve();
            }
            
            public TypeList getNestMembers() {
                return (this.nestHost == null) ? new LazyNestMemberList(this, this.typePool, this.nestMembers) : this.typePool.describe(this.nestHost).resolve().getNestMembers();
            }
            
            public AnnotationList getDeclaredAnnotations() {
                return LazyAnnotationDescription.asList(this.typePool, this.annotationTokens);
            }
            
            public TypeList.Generic getTypeVariables() {
                return this.signatureResolution.resolveTypeVariables(this.typePool, this, this.typeVariableAnnotationTokens, this.typeVariableBoundsAnnotationTokens);
            }
            
            @MaybeNull
            @Override
            public String getGenericSignature() {
                return this.genericSignature;
            }
            
            public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
                return new RecordComponentTokenList();
            }
            
            public boolean isRecord() {
                return (this.actualModifiers & 0x10000) != 0x0 && JavaType.RECORD.getTypeStub().getDescriptor().equals(this.superClassDescriptor);
            }
            
            @Override
            public boolean isSealed() {
                return !this.permittedSubclasses.isEmpty();
            }
            
            public TypeList getPermittedSubtypes() {
                return new LazyTypeList(this.typePool, this.permittedSubclasses);
            }
            
            @Override
            public ClassFileVersion getClassFileVersion() {
                return this.classFileVersion;
            }
            
            static {
                NO_TYPE = null;
            }
            
            protected class FieldTokenList extends FieldList.AbstractBase<FieldDescription.InDefinedShape>
            {
                @Override
                public FieldDescription.InDefinedShape get(final int index) {
                    return LazyTypeDescription.this.fieldTokens.get(index).toFieldDescription(LazyTypeDescription.this);
                }
                
                @Override
                public int size() {
                    return LazyTypeDescription.this.fieldTokens.size();
                }
            }
            
            protected class MethodTokenList extends MethodList.AbstractBase<MethodDescription.InDefinedShape>
            {
                @Override
                public MethodDescription.InDefinedShape get(final int index) {
                    return LazyTypeDescription.this.methodTokens.get(index).toMethodDescription(LazyTypeDescription.this);
                }
                
                @Override
                public int size() {
                    return LazyTypeDescription.this.methodTokens.size();
                }
            }
            
            protected class RecordComponentTokenList extends RecordComponentList.AbstractBase<RecordComponentDescription.InDefinedShape>
            {
                @Override
                public RecordComponentDescription.InDefinedShape get(final int index) {
                    return LazyTypeDescription.this.recordComponentTokens.get(index).toRecordComponentDescription(LazyTypeDescription.this);
                }
                
                @Override
                public int size() {
                    return LazyTypeDescription.this.recordComponentTokens.size();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class AnnotationToken
            {
                private final String descriptor;
                private final Map<String, AnnotationValue<?, ?>> values;
                
                protected AnnotationToken(final String descriptor, final Map<String, AnnotationValue<?, ?>> values) {
                    this.descriptor = descriptor;
                    this.values = values;
                }
                
                protected String getBinaryName() {
                    return this.descriptor.substring(1, this.descriptor.length() - 1).replace('/', '.');
                }
                
                private Resolution toAnnotationDescription(final TypePool typePool) {
                    final TypePool.Resolution resolution = typePool.describe(this.getBinaryName());
                    return resolution.isResolved() ? new Resolution.Simple(new LazyAnnotationDescription(typePool, resolution.resolve(), (Map)this.values)) : new Resolution.Illegal(this.getBinaryName());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.descriptor.equals(((AnnotationToken)o).descriptor) && this.values.equals(((AnnotationToken)o).values));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.descriptor.hashCode()) * 31 + this.values.hashCode();
                }
                
                protected interface Resolution
                {
                    boolean isResolved();
                    
                    AnnotationDescription resolve();
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Simple implements Resolution
                    {
                        private final AnnotationDescription annotationDescription;
                        
                        protected Simple(final AnnotationDescription annotationDescription) {
                            this.annotationDescription = annotationDescription;
                        }
                        
                        public boolean isResolved() {
                            return true;
                        }
                        
                        public AnnotationDescription resolve() {
                            return this.annotationDescription;
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.annotationDescription.equals(((Simple)o).annotationDescription));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.annotationDescription.hashCode();
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Illegal implements Resolution
                    {
                        private final String annotationType;
                        
                        public Illegal(final String annotationType) {
                            this.annotationType = annotationType;
                        }
                        
                        public boolean isResolved() {
                            return false;
                        }
                        
                        public AnnotationDescription resolve() {
                            throw new IllegalStateException("Annotation type is not available: " + this.annotationType);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.annotationType.equals(((Illegal)o).annotationType));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.annotationType.hashCode();
                        }
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class FieldToken
            {
                private final String name;
                private final int modifiers;
                private final String descriptor;
                @UnknownNull
                private final String genericSignature;
                private final GenericTypeToken.Resolution.ForField signatureResolution;
                private final Map<String, List<AnnotationToken>> typeAnnotationTokens;
                private final List<AnnotationToken> annotationTokens;
                
                protected FieldToken(final String name, final int modifiers, final String descriptor, @MaybeNull final String genericSignature, final Map<String, List<AnnotationToken>> typeAnnotationTokens, final List<AnnotationToken> annotationTokens) {
                    this.modifiers = (modifiers & 0xFFFDFFFF);
                    this.name = name;
                    this.descriptor = descriptor;
                    this.genericSignature = genericSignature;
                    this.signatureResolution = (TypeDescription.AbstractBase.RAW_TYPES ? GenericTypeToken.Resolution.Raw.INSTANCE : GenericTypeExtractor.ForSignature.OfField.extract(genericSignature));
                    this.typeAnnotationTokens = typeAnnotationTokens;
                    this.annotationTokens = annotationTokens;
                }
                
                private LazyFieldDescription toFieldDescription(final LazyTypeDescription lazyTypeDescription) {
                    return new LazyFieldDescription(this.name, this.modifiers, this.descriptor, this.genericSignature, this.signatureResolution, (Map)this.typeAnnotationTokens, (List)this.annotationTokens);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.modifiers == ((FieldToken)o).modifiers && this.name.equals(((FieldToken)o).name) && this.descriptor.equals(((FieldToken)o).descriptor) && this.genericSignature.equals(((FieldToken)o).genericSignature) && this.signatureResolution.equals(((FieldToken)o).signatureResolution) && this.typeAnnotationTokens.equals(((FieldToken)o).typeAnnotationTokens) && this.annotationTokens.equals(((FieldToken)o).annotationTokens));
                }
                
                @Override
                public int hashCode() {
                    return ((((((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.modifiers) * 31 + this.descriptor.hashCode()) * 31 + this.genericSignature.hashCode()) * 31 + this.signatureResolution.hashCode()) * 31 + this.typeAnnotationTokens.hashCode()) * 31 + this.annotationTokens.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class MethodToken
            {
                private final String name;
                private final int modifiers;
                private final String descriptor;
                @UnknownNull
                private final String genericSignature;
                private final GenericTypeToken.Resolution.ForMethod signatureResolution;
                @MaybeNull
                private final String[] exceptionName;
                private final Map<Integer, Map<String, List<AnnotationToken>>> typeVariableAnnotationTokens;
                private final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> typeVariableBoundAnnotationTokens;
                private final Map<String, List<AnnotationToken>> returnTypeAnnotationTokens;
                private final Map<Integer, Map<String, List<AnnotationToken>>> parameterTypeAnnotationTokens;
                private final Map<Integer, Map<String, List<AnnotationToken>>> exceptionTypeAnnotationTokens;
                private final Map<String, List<AnnotationToken>> receiverTypeAnnotationTokens;
                private final List<AnnotationToken> annotationTokens;
                private final Map<Integer, List<AnnotationToken>> parameterAnnotationTokens;
                private final List<ParameterToken> parameterTokens;
                @UnknownNull
                private final AnnotationValue<?, ?> defaultValue;
                
                protected MethodToken(final String name, final int modifiers, final String descriptor, @MaybeNull final String genericSignature, @MaybeNull final String[] exceptionName, final Map<Integer, Map<String, List<AnnotationToken>>> typeVariableAnnotationTokens, final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> typeVariableBoundAnnotationTokens, final Map<String, List<AnnotationToken>> returnTypeAnnotationTokens, final Map<Integer, Map<String, List<AnnotationToken>>> parameterTypeAnnotationTokens, final Map<Integer, Map<String, List<AnnotationToken>>> exceptionTypeAnnotationTokens, final Map<String, List<AnnotationToken>> receiverTypeAnnotationTokens, final List<AnnotationToken> annotationTokens, final Map<Integer, List<AnnotationToken>> parameterAnnotationTokens, final List<ParameterToken> parameterTokens, @MaybeNull final AnnotationValue<?, ?> defaultValue) {
                    this.modifiers = (modifiers & 0xFFFDFFFF);
                    this.name = name;
                    this.descriptor = descriptor;
                    this.genericSignature = genericSignature;
                    this.signatureResolution = (TypeDescription.AbstractBase.RAW_TYPES ? GenericTypeToken.Resolution.Raw.INSTANCE : GenericTypeExtractor.ForSignature.OfMethod.extract(genericSignature));
                    this.exceptionName = exceptionName;
                    this.typeVariableAnnotationTokens = typeVariableAnnotationTokens;
                    this.typeVariableBoundAnnotationTokens = typeVariableBoundAnnotationTokens;
                    this.returnTypeAnnotationTokens = returnTypeAnnotationTokens;
                    this.parameterTypeAnnotationTokens = parameterTypeAnnotationTokens;
                    this.exceptionTypeAnnotationTokens = exceptionTypeAnnotationTokens;
                    this.receiverTypeAnnotationTokens = receiverTypeAnnotationTokens;
                    this.annotationTokens = annotationTokens;
                    this.parameterAnnotationTokens = parameterAnnotationTokens;
                    this.parameterTokens = parameterTokens;
                    this.defaultValue = defaultValue;
                }
                
                private MethodDescription.InDefinedShape toMethodDescription(final LazyTypeDescription lazyTypeDescription) {
                    return new LazyMethodDescription(this.name, this.modifiers, this.descriptor, this.genericSignature, this.signatureResolution, this.exceptionName, (Map)this.typeVariableAnnotationTokens, (Map)this.typeVariableBoundAnnotationTokens, (Map)this.returnTypeAnnotationTokens, (Map)this.parameterTypeAnnotationTokens, (Map)this.exceptionTypeAnnotationTokens, (Map)this.receiverTypeAnnotationTokens, (List)this.annotationTokens, (Map)this.parameterAnnotationTokens, (List)this.parameterTokens, (AnnotationValue)this.defaultValue);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.modifiers == ((MethodToken)o).modifiers && this.name.equals(((MethodToken)o).name) && this.descriptor.equals(((MethodToken)o).descriptor) && this.genericSignature.equals(((MethodToken)o).genericSignature) && this.signatureResolution.equals(((MethodToken)o).signatureResolution) && Arrays.equals(this.exceptionName, ((MethodToken)o).exceptionName) && this.typeVariableAnnotationTokens.equals(((MethodToken)o).typeVariableAnnotationTokens) && this.typeVariableBoundAnnotationTokens.equals(((MethodToken)o).typeVariableBoundAnnotationTokens) && this.returnTypeAnnotationTokens.equals(((MethodToken)o).returnTypeAnnotationTokens) && this.parameterTypeAnnotationTokens.equals(((MethodToken)o).parameterTypeAnnotationTokens) && this.exceptionTypeAnnotationTokens.equals(((MethodToken)o).exceptionTypeAnnotationTokens) && this.receiverTypeAnnotationTokens.equals(((MethodToken)o).receiverTypeAnnotationTokens) && this.annotationTokens.equals(((MethodToken)o).annotationTokens) && this.parameterAnnotationTokens.equals(((MethodToken)o).parameterAnnotationTokens) && this.parameterTokens.equals(((MethodToken)o).parameterTokens) && this.defaultValue.equals(((MethodToken)o).defaultValue));
                }
                
                @Override
                public int hashCode() {
                    return (((((((((((((((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.modifiers) * 31 + this.descriptor.hashCode()) * 31 + this.genericSignature.hashCode()) * 31 + this.signatureResolution.hashCode()) * 31 + Arrays.hashCode(this.exceptionName)) * 31 + this.typeVariableAnnotationTokens.hashCode()) * 31 + this.typeVariableBoundAnnotationTokens.hashCode()) * 31 + this.returnTypeAnnotationTokens.hashCode()) * 31 + this.parameterTypeAnnotationTokens.hashCode()) * 31 + this.exceptionTypeAnnotationTokens.hashCode()) * 31 + this.receiverTypeAnnotationTokens.hashCode()) * 31 + this.annotationTokens.hashCode()) * 31 + this.parameterAnnotationTokens.hashCode()) * 31 + this.parameterTokens.hashCode()) * 31 + this.defaultValue.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class ParameterToken
                {
                    @AlwaysNull
                    protected static final String NO_NAME;
                    @AlwaysNull
                    protected static final Integer NO_MODIFIERS;
                    @MaybeNull
                    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                    private final String name;
                    @MaybeNull
                    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                    private final Integer modifiers;
                    
                    protected ParameterToken() {
                        this(ParameterToken.NO_NAME);
                    }
                    
                    protected ParameterToken(@MaybeNull final String name) {
                        this(name, ParameterToken.NO_MODIFIERS);
                    }
                    
                    protected ParameterToken(@MaybeNull final String name, @MaybeNull final Integer modifiers) {
                        this.name = name;
                        this.modifiers = modifiers;
                    }
                    
                    @MaybeNull
                    protected String getName() {
                        return this.name;
                    }
                    
                    @MaybeNull
                    protected Integer getModifiers() {
                        return this.modifiers;
                    }
                    
                    static {
                        NO_NAME = null;
                        NO_MODIFIERS = null;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        if (this == o) {
                            return true;
                        }
                        if (o == null) {
                            return false;
                        }
                        if (this.getClass() != o.getClass()) {
                            return false;
                        }
                        final Integer modifiers = this.modifiers;
                        final Integer modifiers2 = ((ParameterToken)o).modifiers;
                        final Integer n2;
                        final Integer n = n2 = modifiers;
                        Label_0065: {
                            if (modifiers2 != null) {
                                if (n2 != null) {
                                    if (!n.equals(modifiers2)) {
                                        return false;
                                    }
                                    break Label_0065;
                                }
                            }
                            else if (n2 == null) {
                                break Label_0065;
                            }
                            return false;
                        }
                        final String name = this.name;
                        final String name2 = ((ParameterToken)o).name;
                        final String s2;
                        final String s = s2 = name;
                        if (name2 != null) {
                            if (s2 != null) {
                                if (!s.equals(name2)) {
                                    return false;
                                }
                                return true;
                            }
                        }
                        else if (s2 == null) {
                            return true;
                        }
                        return false;
                    }
                    
                    @Override
                    public int hashCode() {
                        final int n = this.getClass().hashCode() * 31;
                        final String name = this.name;
                        if (name != null) {
                            final int n2 = n + name.hashCode();
                        }
                        final int n3 = n * 31;
                        final Integer modifiers = this.modifiers;
                        if (modifiers != null) {
                            final int n4 = n3 + modifiers.hashCode();
                        }
                        return n3;
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class RecordComponentToken
            {
                private final String name;
                private final String descriptor;
                @UnknownNull
                private final String genericSignature;
                private final GenericTypeToken.Resolution.ForRecordComponent signatureResolution;
                private final Map<String, List<AnnotationToken>> typeAnnotationTokens;
                private final List<AnnotationToken> annotationTokens;
                
                protected RecordComponentToken(final String name, final String descriptor, @MaybeNull final String genericSignature, final Map<String, List<AnnotationToken>> typeAnnotationTokens, final List<AnnotationToken> annotationTokens) {
                    this.name = name;
                    this.descriptor = descriptor;
                    this.genericSignature = genericSignature;
                    this.signatureResolution = (TypeDescription.AbstractBase.RAW_TYPES ? GenericTypeToken.Resolution.Raw.INSTANCE : GenericTypeExtractor.ForSignature.OfRecordComponent.extract(genericSignature));
                    this.typeAnnotationTokens = typeAnnotationTokens;
                    this.annotationTokens = annotationTokens;
                }
                
                private RecordComponentDescription.InDefinedShape toRecordComponentDescription(final LazyTypeDescription lazyTypeDescription) {
                    return new LazyRecordComponentDescription(this.name, this.descriptor, this.genericSignature, this.signatureResolution, (Map)this.typeAnnotationTokens, (List)this.annotationTokens);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((RecordComponentToken)o).name) && this.descriptor.equals(((RecordComponentToken)o).descriptor) && this.genericSignature.equals(((RecordComponentToken)o).genericSignature) && this.signatureResolution.equals(((RecordComponentToken)o).signatureResolution) && this.typeAnnotationTokens.equals(((RecordComponentToken)o).typeAnnotationTokens) && this.annotationTokens.equals(((RecordComponentToken)o).annotationTokens));
                }
                
                @Override
                public int hashCode() {
                    return (((((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.descriptor.hashCode()) * 31 + this.genericSignature.hashCode()) * 31 + this.signatureResolution.hashCode()) * 31 + this.typeAnnotationTokens.hashCode()) * 31 + this.annotationTokens.hashCode();
                }
            }
            
            private static class LazyAnnotationDescription extends AnnotationDescription.AbstractBase
            {
                protected final TypePool typePool;
                private final TypeDescription annotationType;
                protected final Map<String, AnnotationValue<?, ?>> values;
                
                private LazyAnnotationDescription(final TypePool typePool, final TypeDescription annotationType, final Map<String, AnnotationValue<?, ?>> values) {
                    this.typePool = typePool;
                    this.annotationType = annotationType;
                    this.values = values;
                }
                
                protected static AnnotationList asListOfNullable(final TypePool typePool, @MaybeNull final List<? extends AnnotationToken> tokens) {
                    return (tokens == null) ? new AnnotationList.Empty() : asList(typePool, tokens);
                }
                
                protected static AnnotationList asList(final TypePool typePool, final List<? extends AnnotationToken> tokens) {
                    final List<AnnotationDescription> annotationDescriptions = new ArrayList<AnnotationDescription>(tokens.size());
                    for (final AnnotationToken token : tokens) {
                        final AnnotationToken.Resolution resolution = token.toAnnotationDescription(typePool);
                        if (resolution.isResolved() && resolution.resolve().getAnnotationType().isAnnotation()) {
                            annotationDescriptions.add(resolution.resolve());
                        }
                    }
                    return new UnresolvedAnnotationList((List)annotationDescriptions, (List)tokens);
                }
                
                public AnnotationValue<?, ?> getValue(final MethodDescription.InDefinedShape property) {
                    if (!property.getDeclaringType().asErasure().equals(this.annotationType)) {
                        throw new IllegalArgumentException(property + " is not declared by " + this.getAnnotationType());
                    }
                    AnnotationValue<?, ?> annotationValue = this.values.get(property.getName());
                    if (annotationValue != null) {
                        return annotationValue.filter(property);
                    }
                    annotationValue = ((MethodDescription.InDefinedShape)this.getAnnotationType().getDeclaredMethods().filter(ElementMatchers.is(property)).getOnly()).getDefaultValue();
                    return (annotationValue == null) ? new AnnotationValue.ForMissingValue<Object, Object>(this.annotationType, property.getName()) : annotationValue;
                }
                
                public TypeDescription getAnnotationType() {
                    return this.annotationType;
                }
                
                public <T extends Annotation> Loadable<T> prepare(final Class<T> annotationType) {
                    if (!this.annotationType.represents(annotationType)) {
                        throw new IllegalArgumentException(annotationType + " does not represent " + this.annotationType);
                    }
                    return new Loadable<T>(this.typePool, (Class)annotationType, (Map)this.values);
                }
                
                private static class Loadable<S extends Annotation> extends LazyAnnotationDescription implements AnnotationDescription.Loadable<S>
                {
                    private final Class<S> annotationType;
                    
                    private Loadable(final TypePool typePool, final Class<S> annotationType, final Map<String, AnnotationValue<?, ?>> values) {
                        super(typePool, TypeDescription.ForLoadedType.of(annotationType), (Map)values);
                        this.annotationType = annotationType;
                    }
                    
                    public S load() {
                        return AnnotationDescription.AnnotationInvocationHandler.of(this.annotationType.getClassLoader(), this.annotationType, this.values);
                    }
                }
                
                private static class UnresolvedAnnotationList extends AnnotationList.Explicit
                {
                    private final List<? extends AnnotationToken> tokens;
                    
                    private UnresolvedAnnotationList(final List<? extends AnnotationDescription> annotationDescriptions, final List<? extends AnnotationToken> tokens) {
                        super(annotationDescriptions);
                        this.tokens = tokens;
                    }
                    
                    @Override
                    public List<String> asTypeNames() {
                        final List<String> typeNames = new ArrayList<String>(this.tokens.size());
                        for (final AnnotationToken token : this.tokens) {
                            typeNames.add(token.getBinaryName());
                        }
                        return typeNames;
                    }
                }
            }
            
            private abstract static class LazyAnnotationValue<U, V> extends AnnotationValue.AbstractBase<U, V>
            {
                private transient /* synthetic */ int hashCode;
                
                protected abstract AnnotationValue<U, V> doResolve();
                
                public AnnotationValue.State getState() {
                    return this.doResolve().getState();
                }
                
                public AnnotationValue<U, V> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
                    return this.doResolve().filter(property, typeDefinition);
                }
                
                public U resolve() {
                    return this.doResolve().resolve();
                }
                
                public AnnotationValue.Loaded<V> load(@MaybeNull final ClassLoader classLoader) {
                    return this.doResolve().load(classLoader);
                }
                
                @CachedReturnPlugin.Enhance("hashCode")
                @Override
                public int hashCode() {
                    int hashCode = (this.hashCode != 0) ? 0 : this.doResolve().hashCode();
                    if (hashCode == 0) {
                        hashCode = this.hashCode;
                    }
                    else {
                        this.hashCode = hashCode;
                    }
                    return hashCode;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object other) {
                    return this.doResolve().equals(other);
                }
                
                @Override
                public String toString() {
                    return this.doResolve().toString();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                private static class ForMismatchedType<W, X> extends AnnotationValue.AbstractBase<W, X>
                {
                    private final String value;
                    private final AnnotationValue.Sort sort;
                    
                    private ForMismatchedType(final String value, final AnnotationValue.Sort sort) {
                        this.value = value;
                        this.sort = sort;
                    }
                    
                    public AnnotationValue.State getState() {
                        return AnnotationValue.State.UNRESOLVED;
                    }
                    
                    public AnnotationValue.Sort getSort() {
                        return AnnotationValue.Sort.NONE;
                    }
                    
                    public AnnotationValue<W, X> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
                        return new AnnotationValue.ForMismatchedType<W, X>(property, property.getReturnType().isArray() ? AnnotationValue.RenderingDispatcher.CURRENT.toArrayErrorString(this.sort) : this.value);
                    }
                    
                    public W resolve() {
                        throw new IllegalStateException("Expected filtering of this unresolved property");
                    }
                    
                    public AnnotationValue.Loaded<X> load(@MaybeNull final ClassLoader classLoader) {
                        throw new IllegalStateException("Expected filtering of this unresolved property");
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.sort.equals(((ForMismatchedType)o).sort) && this.value.equals(((ForMismatchedType)o).value));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.value.hashCode()) * 31 + this.sort.hashCode();
                    }
                }
                
                private static class ForTypeValue extends LazyAnnotationValue<TypeDescription, Class<?>>
                {
                    private final TypePool typePool;
                    private final String typeName;
                    private transient /* synthetic */ AnnotationValue resolved;
                    
                    private ForTypeValue(final TypePool typePool, final String typeName) {
                        this.typePool = typePool;
                        this.typeName = typeName;
                    }
                    
                    public AnnotationValue.Sort getSort() {
                        return AnnotationValue.Sort.TYPE;
                    }
                    
                    @CachedReturnPlugin.Enhance("resolved")
                    @Override
                    protected AnnotationValue<TypeDescription, Class<?>> doResolve() {
                        Object o;
                        if (this.resolved != null) {
                            o = null;
                        }
                        else {
                            final Resolution resolution = this.typePool.describe(this.typeName);
                            o = (resolution.isResolved() ? new AnnotationValue.ForTypeDescription(resolution.resolve()) : new AnnotationValue.ForMissingType(this.typeName));
                        }
                        Object resolved = o;
                        if (resolved == null) {
                            resolved = this.resolved;
                        }
                        else {
                            this.resolved = (AnnotationValue)resolved;
                        }
                        return (AnnotationValue<TypeDescription, Class<?>>)resolved;
                    }
                }
                
                private static class ForAnnotationValue extends LazyAnnotationValue<AnnotationDescription, Annotation>
                {
                    private final TypePool typePool;
                    private final AnnotationToken annotationToken;
                    private transient /* synthetic */ AnnotationValue resolved;
                    
                    private ForAnnotationValue(final TypePool typePool, final AnnotationToken annotationToken) {
                        this.typePool = typePool;
                        this.annotationToken = annotationToken;
                    }
                    
                    public AnnotationValue.Sort getSort() {
                        return AnnotationValue.Sort.ANNOTATION;
                    }
                    
                    @CachedReturnPlugin.Enhance("resolved")
                    @Override
                    protected AnnotationValue<AnnotationDescription, Annotation> doResolve() {
                        Object o;
                        if (this.resolved != null) {
                            o = null;
                        }
                        else {
                            final AnnotationToken.Resolution resolution = this.annotationToken.toAnnotationDescription(this.typePool);
                            o = (resolution.isResolved() ? (resolution.resolve().getAnnotationType().isAnnotation() ? new AnnotationValue.ForAnnotationDescription(resolution.resolve()) : new ForMismatchedType(resolution.resolve().getAnnotationType().getName(), AnnotationValue.Sort.ANNOTATION)) : new AnnotationValue.ForMissingType(this.annotationToken.getBinaryName()));
                        }
                        Object resolved = o;
                        if (resolved == null) {
                            resolved = this.resolved;
                        }
                        else {
                            this.resolved = (AnnotationValue)resolved;
                        }
                        return (AnnotationValue<AnnotationDescription, Annotation>)resolved;
                    }
                }
                
                private static class ForEnumerationValue extends LazyAnnotationValue<EnumerationDescription, Enum<?>>
                {
                    private final TypePool typePool;
                    private final String typeName;
                    private final String value;
                    private transient /* synthetic */ AnnotationValue resolved;
                    
                    private ForEnumerationValue(final TypePool typePool, final String typeName, final String value) {
                        this.typePool = typePool;
                        this.typeName = typeName;
                        this.value = value;
                    }
                    
                    public AnnotationValue.Sort getSort() {
                        return AnnotationValue.Sort.ENUMERATION;
                    }
                    
                    @CachedReturnPlugin.Enhance("resolved")
                    @Override
                    protected AnnotationValue<EnumerationDescription, Enum<?>> doResolve() {
                        Object o;
                        if (this.resolved != null) {
                            o = null;
                        }
                        else {
                            final Resolution resolution = this.typePool.describe(this.typeName);
                            o = (resolution.isResolved() ? (resolution.resolve().isEnum() ? (resolution.resolve().getDeclaredFields().filter(ElementMatchers.named(this.value)).isEmpty() ? new AnnotationValue.ForEnumerationDescription.WithUnknownConstant(resolution.resolve(), this.value) : new AnnotationValue.ForEnumerationDescription(new EnumerationDescription.Latent(resolution.resolve(), this.value))) : new ForMismatchedType(this.typeName + "." + this.value, AnnotationValue.Sort.ENUMERATION)) : new AnnotationValue.ForMissingType(this.typeName));
                        }
                        Object resolved = o;
                        if (resolved == null) {
                            resolved = this.resolved;
                        }
                        else {
                            this.resolved = (AnnotationValue)resolved;
                        }
                        return (AnnotationValue<EnumerationDescription, Enum<?>>)resolved;
                    }
                }
                
                private static class ForArray extends LazyAnnotationValue<Object, Object>
                {
                    private final TypePool typePool;
                    private final ComponentTypeReference componentTypeReference;
                    private final List<AnnotationValue<?, ?>> values;
                    private transient /* synthetic */ AnnotationValue resolved;
                    
                    private ForArray(final TypePool typePool, final ComponentTypeReference componentTypeReference, final List<AnnotationValue<?, ?>> values) {
                        this.typePool = typePool;
                        this.componentTypeReference = componentTypeReference;
                        this.values = values;
                    }
                    
                    public AnnotationValue.Sort getSort() {
                        return AnnotationValue.Sort.ARRAY;
                    }
                    
                    @CachedReturnPlugin.Enhance("resolved")
                    @Override
                    protected AnnotationValue<Object, Object> doResolve() {
                        AnnotationValue annotationValue = null;
                        Label_0642: {
                            if (this.resolved != null) {
                                annotationValue = null;
                            }
                            else {
                                final String typeName = this.componentTypeReference.resolve();
                                if (typeName != null) {
                                    final Resolution resolution = this.typePool.describe(typeName);
                                    if (!resolution.isResolved()) {
                                        annotationValue = new AnnotationValue.ForMissingType(typeName);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().isEnum()) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(EnumerationDescription.class, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().isAnnotation()) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(AnnotationDescription.class, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().represents(Class.class)) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(TypeDescription.class, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().represents(String.class)) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(String.class, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().represents(Boolean.TYPE)) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(Boolean.TYPE, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().represents(Byte.TYPE)) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(Byte.TYPE, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().represents(Short.TYPE)) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(Short.TYPE, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().represents(Character.TYPE)) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(Character.TYPE, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().represents(Integer.TYPE)) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(Integer.TYPE, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().represents(Long.TYPE)) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(Long.TYPE, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().represents(Float.TYPE)) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(Float.TYPE, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                    if (resolution.resolve().represents(Double.TYPE)) {
                                        annotationValue = new AnnotationValue.ForDescriptionArray(Double.TYPE, resolution.resolve(), this.values);
                                        break Label_0642;
                                    }
                                }
                                AnnotationValue.Sort sort = AnnotationValue.Sort.NONE;
                                for (ListIterator<AnnotationValue<?, ?>> iterator = this.values.listIterator(this.values.size()); iterator.hasPrevious() && !sort.isDefined(); sort = iterator.previous().getSort()) {}
                                annotationValue = new ForMismatchedType(AnnotationValue.RenderingDispatcher.CURRENT.toArrayErrorString(sort), sort);
                            }
                        }
                        AnnotationValue resolved = annotationValue;
                        if (resolved == null) {
                            resolved = this.resolved;
                        }
                        else {
                            this.resolved = resolved;
                        }
                        return resolved;
                    }
                }
            }
            
            private static class LazyPackageDescription extends PackageDescription.AbstractBase
            {
                private final TypePool typePool;
                private final String name;
                
                private LazyPackageDescription(final TypePool typePool, final String name) {
                    this.typePool = typePool;
                    this.name = name;
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    final Resolution resolution = this.typePool.describe(this.name + "." + "package-info");
                    return resolution.isResolved() ? resolution.resolve().getDeclaredAnnotations() : new AnnotationList.Empty();
                }
                
                public String getName() {
                    return this.name;
                }
            }
            
            protected static class LazyTypeList extends TypeList.AbstractBase
            {
                private final TypePool typePool;
                private final List<String> descriptors;
                
                protected LazyTypeList(final TypePool typePool, final List<String> descriptors) {
                    this.typePool = typePool;
                    this.descriptors = descriptors;
                }
                
                @Override
                public TypeDescription get(final int index) {
                    return TokenizedGenericType.toErasure(this.typePool, this.descriptors.get(index));
                }
                
                @Override
                public int size() {
                    return this.descriptors.size();
                }
                
                @MaybeNull
                @Override
                public String[] toInternalNames() {
                    final String[] internalName = new String[this.descriptors.size()];
                    int index = 0;
                    for (final String descriptor : this.descriptors) {
                        internalName[index++] = Type.getType(descriptor).getInternalName();
                    }
                    return (internalName.length == 0) ? LazyTypeList.NO_INTERFACES : internalName;
                }
                
                @Override
                public int getStackSize() {
                    int stackSize = 0;
                    for (final String descriptor : this.descriptors) {
                        stackSize += Type.getType(descriptor).getSize();
                    }
                    return stackSize;
                }
            }
            
            protected static class LazyNestMemberList extends TypeList.AbstractBase
            {
                private final TypeDescription typeDescription;
                private final TypePool typePool;
                private final List<String> nestMembers;
                
                protected LazyNestMemberList(final TypeDescription typeDescription, final TypePool typePool, final List<String> nestMembers) {
                    this.typeDescription = typeDescription;
                    this.typePool = typePool;
                    this.nestMembers = nestMembers;
                }
                
                @Override
                public TypeDescription get(final int index) {
                    return (index == 0) ? this.typeDescription : this.typePool.describe(this.nestMembers.get(index - 1)).resolve();
                }
                
                @Override
                public int size() {
                    return this.nestMembers.size() + 1;
                }
                
                @Override
                public String[] toInternalNames() {
                    final String[] internalName = new String[this.nestMembers.size() + 1];
                    internalName[0] = this.typeDescription.getInternalName();
                    int index = 1;
                    for (final String name : this.nestMembers) {
                        internalName[index++] = name.replace('.', '/');
                    }
                    return internalName;
                }
                
                @Override
                public int getStackSize() {
                    return this.nestMembers.size() + 1;
                }
            }
            
            protected static class TokenizedGenericType extends WithEagerNavigation
            {
                private final TypePool typePool;
                private final GenericTypeToken genericTypeToken;
                private final String rawTypeDescriptor;
                private final Map<String, List<AnnotationToken>> annotationTokens;
                private final TypeVariableSource typeVariableSource;
                private transient /* synthetic */ TypeDescription.Generic resolved;
                private transient /* synthetic */ TypeDescription erasure;
                
                protected TokenizedGenericType(final TypePool typePool, final GenericTypeToken genericTypeToken, final String rawTypeDescriptor, final Map<String, List<AnnotationToken>> annotationTokens, final TypeVariableSource typeVariableSource) {
                    this.typePool = typePool;
                    this.genericTypeToken = genericTypeToken;
                    this.rawTypeDescriptor = rawTypeDescriptor;
                    this.annotationTokens = annotationTokens;
                    this.typeVariableSource = typeVariableSource;
                }
                
                protected static TypeDescription.Generic of(final TypePool typePool, final GenericTypeToken genericTypeToken, final String rawTypeDescriptor, @MaybeNull final Map<String, List<AnnotationToken>> annotationTokens, final TypeVariableSource typeVariableSource) {
                    return new TokenizedGenericType(typePool, genericTypeToken, rawTypeDescriptor, (annotationTokens == null) ? Collections.emptyMap() : annotationTokens, typeVariableSource);
                }
                
                protected static TypeDescription toErasure(final TypePool typePool, final String descriptor) {
                    final Type type = Type.getType(descriptor);
                    return typePool.describe((type.getSort() == 9) ? type.getInternalName().replace('/', '.') : type.getClassName()).resolve();
                }
                
                @CachedReturnPlugin.Enhance("resolved")
                @Override
                protected TypeDescription.Generic resolve() {
                    TypeDescription.Generic resolved = (this.resolved != null) ? null : this.genericTypeToken.toGenericType(this.typePool, this.typeVariableSource, "", this.annotationTokens);
                    if (resolved == null) {
                        resolved = this.resolved;
                    }
                    else {
                        this.resolved = resolved;
                    }
                    return resolved;
                }
                
                @CachedReturnPlugin.Enhance("erasure")
                public TypeDescription asErasure() {
                    TypeDescription erasure = (this.erasure != null) ? null : toErasure(this.typePool, this.rawTypeDescriptor);
                    if (erasure == null) {
                        erasure = this.erasure;
                    }
                    else {
                        this.erasure = erasure;
                    }
                    return erasure;
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return this.resolve().getDeclaredAnnotations();
                }
                
                protected static class TokenList extends TypeList.Generic.AbstractBase
                {
                    private final TypePool typePool;
                    private final List<GenericTypeToken> genericTypeTokens;
                    private final List<String> rawTypeDescriptors;
                    private final TypeVariableSource typeVariableSource;
                    private final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens;
                    
                    private TokenList(final TypePool typePool, final List<GenericTypeToken> genericTypeTokens, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final List<String> rawTypeDescriptors, final TypeVariableSource typeVariableSource) {
                        this.typePool = typePool;
                        this.genericTypeTokens = genericTypeTokens;
                        this.annotationTokens = annotationTokens;
                        this.rawTypeDescriptors = rawTypeDescriptors;
                        this.typeVariableSource = typeVariableSource;
                    }
                    
                    @Override
                    public TypeDescription.Generic get(final int index) {
                        return (this.rawTypeDescriptors.size() == this.genericTypeTokens.size()) ? TokenizedGenericType.of(this.typePool, this.genericTypeTokens.get(index), this.rawTypeDescriptors.get(index), this.annotationTokens.get(index), this.typeVariableSource) : TokenizedGenericType.toErasure(this.typePool, this.rawTypeDescriptors.get(index)).asGenericType();
                    }
                    
                    @Override
                    public int size() {
                        return this.rawTypeDescriptors.size();
                    }
                    
                    @Override
                    public TypeList asErasures() {
                        return new LazyTypeList(this.typePool, this.rawTypeDescriptors);
                    }
                }
                
                protected static class TypeVariableList extends TypeList.Generic.AbstractBase
                {
                    private final TypePool typePool;
                    private final List<GenericTypeToken.OfFormalTypeVariable> typeVariables;
                    private final TypeVariableSource typeVariableSource;
                    private final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens;
                    private final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> boundAnnotationTokens;
                    
                    protected TypeVariableList(final TypePool typePool, final List<GenericTypeToken.OfFormalTypeVariable> typeVariables, final TypeVariableSource typeVariableSource, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> boundAnnotationTokens) {
                        this.typePool = typePool;
                        this.typeVariables = typeVariables;
                        this.typeVariableSource = typeVariableSource;
                        this.annotationTokens = annotationTokens;
                        this.boundAnnotationTokens = boundAnnotationTokens;
                    }
                    
                    @Override
                    public TypeDescription.Generic get(final int index) {
                        return this.typeVariables.get(index).toGenericType(this.typePool, this.typeVariableSource, this.annotationTokens.get(index), this.boundAnnotationTokens.get(index));
                    }
                    
                    @Override
                    public int size() {
                        return this.typeVariables.size();
                    }
                }
                
                protected static class Malformed extends WithEagerNavigation
                {
                    private final TypePool typePool;
                    private final String rawTypeDescriptor;
                    
                    protected Malformed(final TypePool typePool, final String rawTypeDescriptor) {
                        this.typePool = typePool;
                        this.rawTypeDescriptor = rawTypeDescriptor;
                    }
                    
                    @Override
                    protected TypeDescription.Generic resolve() {
                        throw new GenericSignatureFormatError();
                    }
                    
                    public TypeDescription asErasure() {
                        return TokenizedGenericType.toErasure(this.typePool, this.rawTypeDescriptor);
                    }
                    
                    public AnnotationList getDeclaredAnnotations() {
                        throw new GenericSignatureFormatError();
                    }
                    
                    protected static class TokenList extends TypeList.Generic.AbstractBase
                    {
                        private final TypePool typePool;
                        private final List<String> rawTypeDescriptors;
                        
                        protected TokenList(final TypePool typePool, final List<String> rawTypeDescriptors) {
                            this.typePool = typePool;
                            this.rawTypeDescriptors = rawTypeDescriptors;
                        }
                        
                        @Override
                        public TypeDescription.Generic get(final int index) {
                            return new Malformed(this.typePool, this.rawTypeDescriptors.get(index));
                        }
                        
                        @Override
                        public int size() {
                            return this.rawTypeDescriptors.size();
                        }
                        
                        @Override
                        public TypeList asErasures() {
                            return new LazyTypeList(this.typePool, this.rawTypeDescriptors);
                        }
                    }
                }
            }
            
            private class LazyFieldDescription extends FieldDescription.InDefinedShape.AbstractBase
            {
                private final String name;
                private final int modifiers;
                private final String descriptor;
                @MaybeNull
                private final String genericSignature;
                private final GenericTypeToken.Resolution.ForField signatureResolution;
                private final Map<String, List<AnnotationToken>> typeAnnotationTokens;
                private final List<AnnotationToken> annotationTokens;
                
                private LazyFieldDescription(final String name, final int modifiers, @MaybeNull final String descriptor, final String genericSignature, final GenericTypeToken.Resolution.ForField signatureResolution, final Map<String, List<AnnotationToken>> typeAnnotationTokens, final List<AnnotationToken> annotationTokens) {
                    this.modifiers = modifiers;
                    this.name = name;
                    this.descriptor = descriptor;
                    this.genericSignature = genericSignature;
                    this.signatureResolution = signatureResolution;
                    this.typeAnnotationTokens = typeAnnotationTokens;
                    this.annotationTokens = annotationTokens;
                }
                
                public TypeDescription.Generic getType() {
                    return this.signatureResolution.resolveFieldType(this.descriptor, LazyTypeDescription.this.typePool, this.typeAnnotationTokens, this);
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return LazyAnnotationDescription.asListOfNullable(LazyTypeDescription.this.typePool, this.annotationTokens);
                }
                
                public String getName() {
                    return this.name;
                }
                
                @Nonnull
                public TypeDescription getDeclaringType() {
                    return LazyTypeDescription.this;
                }
                
                public int getModifiers() {
                    return this.modifiers;
                }
                
                @MaybeNull
                @Override
                public String getGenericSignature() {
                    return this.genericSignature;
                }
            }
            
            private class LazyMethodDescription extends MethodDescription.InDefinedShape.AbstractBase
            {
                private final String internalName;
                private final int modifiers;
                private final String returnTypeDescriptor;
                @MaybeNull
                private final String genericSignature;
                private final GenericTypeToken.Resolution.ForMethod signatureResolution;
                private final List<String> parameterTypeDescriptors;
                private final List<String> exceptionTypeDescriptors;
                private final Map<Integer, Map<String, List<AnnotationToken>>> typeVariableAnnotationTokens;
                private final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> typeVariableBoundAnnotationTokens;
                private final Map<String, List<AnnotationToken>> returnTypeAnnotationTokens;
                private final Map<Integer, Map<String, List<AnnotationToken>>> parameterTypeAnnotationTokens;
                private final Map<Integer, Map<String, List<AnnotationToken>>> exceptionTypeAnnotationTokens;
                private final Map<String, List<AnnotationToken>> receiverTypeAnnotationTokens;
                private final List<AnnotationToken> annotationTokens;
                private final Map<Integer, List<AnnotationToken>> parameterAnnotationTokens;
                private final String[] parameterNames;
                private final Integer[] parameterModifiers;
                @MaybeNull
                private final AnnotationValue<?, ?> defaultValue;
                final /* synthetic */ LazyTypeDescription this$0;
                
                private LazyMethodDescription(final String internalName, final int modifiers, @MaybeNull final String descriptor, final String genericSignature, @MaybeNull final GenericTypeToken.Resolution.ForMethod signatureResolution, final String[] exceptionTypeInternalName, final Map<Integer, Map<String, List<AnnotationToken>>> typeVariableAnnotationTokens, final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> typeVariableBoundAnnotationTokens, final Map<String, List<AnnotationToken>> returnTypeAnnotationTokens, final Map<Integer, Map<String, List<AnnotationToken>>> parameterTypeAnnotationTokens, final Map<Integer, Map<String, List<AnnotationToken>>> exceptionTypeAnnotationTokens, final Map<String, List<AnnotationToken>> receiverTypeAnnotationTokens, final List<AnnotationToken> annotationTokens, final Map<Integer, List<AnnotationToken>> parameterAnnotationTokens, @MaybeNull final List<MethodToken.ParameterToken> parameterTokens, final AnnotationValue<?, ?> defaultValue) {
                    this.modifiers = modifiers;
                    this.internalName = internalName;
                    final Type methodType = Type.getMethodType(descriptor);
                    final Type returnType = methodType.getReturnType();
                    final Type[] parameterType = methodType.getArgumentTypes();
                    this.returnTypeDescriptor = returnType.getDescriptor();
                    this.parameterTypeDescriptors = new ArrayList<String>(parameterType.length);
                    for (final Type type : parameterType) {
                        this.parameterTypeDescriptors.add(type.getDescriptor());
                    }
                    this.genericSignature = genericSignature;
                    this.signatureResolution = signatureResolution;
                    if (exceptionTypeInternalName == null) {
                        this.exceptionTypeDescriptors = Collections.emptyList();
                    }
                    else {
                        this.exceptionTypeDescriptors = new ArrayList<String>(exceptionTypeInternalName.length);
                        for (final String anExceptionTypeInternalName : exceptionTypeInternalName) {
                            this.exceptionTypeDescriptors.add(Type.getObjectType(anExceptionTypeInternalName).getDescriptor());
                        }
                    }
                    this.typeVariableAnnotationTokens = typeVariableAnnotationTokens;
                    this.typeVariableBoundAnnotationTokens = typeVariableBoundAnnotationTokens;
                    this.returnTypeAnnotationTokens = returnTypeAnnotationTokens;
                    this.parameterTypeAnnotationTokens = parameterTypeAnnotationTokens;
                    this.exceptionTypeAnnotationTokens = exceptionTypeAnnotationTokens;
                    this.receiverTypeAnnotationTokens = receiverTypeAnnotationTokens;
                    this.annotationTokens = annotationTokens;
                    this.parameterAnnotationTokens = parameterAnnotationTokens;
                    this.parameterNames = new String[parameterType.length];
                    this.parameterModifiers = new Integer[parameterType.length];
                    if (parameterTokens.size() == parameterType.length) {
                        int index = 0;
                        for (final MethodToken.ParameterToken parameterToken : parameterTokens) {
                            this.parameterNames[index] = parameterToken.getName();
                            this.parameterModifiers[index] = parameterToken.getModifiers();
                            ++index;
                        }
                    }
                    this.defaultValue = defaultValue;
                }
                
                public TypeDescription.Generic getReturnType() {
                    return this.signatureResolution.resolveReturnType(this.returnTypeDescriptor, LazyTypeDescription.this.typePool, this.returnTypeAnnotationTokens, this);
                }
                
                public TypeList.Generic getExceptionTypes() {
                    return this.signatureResolution.resolveExceptionTypes(this.exceptionTypeDescriptors, LazyTypeDescription.this.typePool, this.exceptionTypeAnnotationTokens, this);
                }
                
                public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                    return new LazyParameterList();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return LazyAnnotationDescription.asList(LazyTypeDescription.this.typePool, this.annotationTokens);
                }
                
                public String getInternalName() {
                    return this.internalName;
                }
                
                @Nonnull
                public TypeDescription getDeclaringType() {
                    return LazyTypeDescription.this;
                }
                
                public int getModifiers() {
                    return this.modifiers;
                }
                
                public TypeList.Generic getTypeVariables() {
                    return this.signatureResolution.resolveTypeVariables(LazyTypeDescription.this.typePool, this, this.typeVariableAnnotationTokens, this.typeVariableBoundAnnotationTokens);
                }
                
                @MaybeNull
                public AnnotationValue<?, ?> getDefaultValue() {
                    return this.defaultValue;
                }
                
                @MaybeNull
                @Override
                public TypeDescription.Generic getReceiverType() {
                    if (this.isStatic()) {
                        return TypeDescription.Generic.UNDEFINED;
                    }
                    if (!this.isConstructor()) {
                        return LazyTypeDescription.this.isGenerified() ? new LazyParameterizedReceiverType() : new LazyNonGenericReceiverType();
                    }
                    final TypeDescription declaringType = this.getDeclaringType();
                    final TypeDescription enclosingDeclaringType = declaringType.getEnclosingType();
                    if (enclosingDeclaringType == null) {
                        return declaringType.isGenerified() ? new LazyParameterizedReceiverType(declaringType) : new LazyNonGenericReceiverType(declaringType);
                    }
                    return (!declaringType.isStatic() && declaringType.isGenerified()) ? new LazyParameterizedReceiverType(enclosingDeclaringType) : new LazyNonGenericReceiverType(enclosingDeclaringType);
                }
                
                @MaybeNull
                @Override
                public String getGenericSignature() {
                    return this.genericSignature;
                }
                
                private class LazyParameterList extends ParameterList.AbstractBase<ParameterDescription.InDefinedShape>
                {
                    @Override
                    public ParameterDescription.InDefinedShape get(final int index) {
                        return new LazyParameterDescription(index);
                    }
                    
                    @Override
                    public boolean hasExplicitMetaData() {
                        for (int i = 0; i < this.size(); ++i) {
                            if (LazyMethodDescription.this.parameterNames[i] == null || LazyMethodDescription.this.parameterModifiers[i] == null) {
                                return false;
                            }
                        }
                        return true;
                    }
                    
                    @Override
                    public int size() {
                        return LazyMethodDescription.this.parameterTypeDescriptors.size();
                    }
                    
                    @Override
                    public TypeList.Generic asTypeList() {
                        return LazyMethodDescription.this.signatureResolution.resolveParameterTypes(LazyMethodDescription.this.parameterTypeDescriptors, LazyTypeDescription.this.typePool, LazyMethodDescription.this.parameterTypeAnnotationTokens, LazyMethodDescription.this);
                    }
                }
                
                private class LazyParameterDescription extends ParameterDescription.InDefinedShape.AbstractBase
                {
                    private final int index;
                    
                    protected LazyParameterDescription(final int index) {
                        this.index = index;
                    }
                    
                    public MethodDescription.InDefinedShape getDeclaringMethod() {
                        return LazyMethodDescription.this;
                    }
                    
                    public int getIndex() {
                        return this.index;
                    }
                    
                    public boolean isNamed() {
                        return LazyMethodDescription.this.parameterNames[this.index] != null;
                    }
                    
                    public boolean hasModifiers() {
                        return LazyMethodDescription.this.parameterModifiers[this.index] != null;
                    }
                    
                    @Override
                    public String getName() {
                        return this.isNamed() ? LazyMethodDescription.this.parameterNames[this.index] : super.getName();
                    }
                    
                    @Override
                    public int getModifiers() {
                        return this.hasModifiers() ? LazyMethodDescription.this.parameterModifiers[this.index] : super.getModifiers();
                    }
                    
                    public TypeDescription.Generic getType() {
                        return LazyMethodDescription.this.signatureResolution.resolveParameterTypes(LazyMethodDescription.this.parameterTypeDescriptors, LazyTypeDescription.this.typePool, LazyMethodDescription.this.parameterTypeAnnotationTokens, LazyMethodDescription.this).get(this.index);
                    }
                    
                    public AnnotationList getDeclaredAnnotations() {
                        return LazyAnnotationDescription.asListOfNullable(LazyTypeDescription.this.typePool, LazyMethodDescription.this.parameterAnnotationTokens.get(this.index));
                    }
                }
                
                private class LazyParameterizedReceiverType extends TypeDescription.Generic.OfParameterizedType
                {
                    private final TypeDescription typeDescription;
                    
                    protected LazyParameterizedReceiverType(final LazyMethodDescription lazyMethodDescription) {
                        this(lazyMethodDescription, lazyMethodDescription.this$0);
                    }
                    
                    protected LazyParameterizedReceiverType(final TypeDescription typeDescription) {
                        this.typeDescription = typeDescription;
                    }
                    
                    public TypeList.Generic getTypeArguments() {
                        return this.typeDescription.getTypeVariables().new TypeArgumentList();
                    }
                    
                    @MaybeNull
                    public TypeDescription.Generic getOwnerType() {
                        final TypeDescription declaringType = this.typeDescription.getDeclaringType();
                        if (declaringType == null) {
                            return TypeDescription.Generic.UNDEFINED;
                        }
                        return (!this.typeDescription.isStatic() && declaringType.isGenerified()) ? new LazyParameterizedReceiverType(declaringType) : new LazyNonGenericReceiverType(declaringType);
                    }
                    
                    public AnnotationList getDeclaredAnnotations() {
                        return LazyAnnotationDescription.asListOfNullable(LazyTypeDescription.this.typePool, LazyMethodDescription.this.receiverTypeAnnotationTokens.get(this.getTypePath()));
                    }
                    
                    private String getTypePath() {
                        StringBuilder typePath = new StringBuilder();
                        for (int index = 0; index < this.typeDescription.getInnerClassCount(); ++index) {
                            typePath = typePath.append('.');
                        }
                        return typePath.toString();
                    }
                    
                    public TypeDescription asErasure() {
                        return this.typeDescription;
                    }
                    
                    protected class TypeArgumentList extends TypeList.Generic.AbstractBase
                    {
                        private final List<? extends TypeDescription.Generic> typeVariables;
                        
                        protected TypeArgumentList(final List<? extends TypeDescription.Generic> typeVariables) {
                            this.typeVariables = typeVariables;
                        }
                        
                        @Override
                        public TypeDescription.Generic get(final int index) {
                            return new AnnotatedTypeVariable((TypeDescription.Generic)this.typeVariables.get(index), index);
                        }
                        
                        @Override
                        public int size() {
                            return this.typeVariables.size();
                        }
                        
                        protected class AnnotatedTypeVariable extends TypeDescription.Generic.OfTypeVariable
                        {
                            private final TypeDescription.Generic typeVariable;
                            private final int index;
                            
                            protected AnnotatedTypeVariable(final TypeDescription.Generic typeVariable, final int index) {
                                this.typeVariable = typeVariable;
                                this.index = index;
                            }
                            
                            public TypeList.Generic getUpperBounds() {
                                return this.typeVariable.getUpperBounds();
                            }
                            
                            public TypeVariableSource getTypeVariableSource() {
                                return this.typeVariable.getTypeVariableSource();
                            }
                            
                            public String getSymbol() {
                                return this.typeVariable.getSymbol();
                            }
                            
                            public AnnotationList getDeclaredAnnotations() {
                                return LazyAnnotationDescription.asListOfNullable(LazyTypeDescription.this.typePool, LazyMethodDescription.this.receiverTypeAnnotationTokens.get(LazyParameterizedReceiverType.this.getTypePath() + this.index + ';'));
                            }
                        }
                    }
                }
                
                protected class LazyNonGenericReceiverType extends TypeDescription.Generic.OfNonGenericType
                {
                    private final TypeDescription typeDescription;
                    
                    protected LazyNonGenericReceiverType(final LazyMethodDescription this$1) {
                        this(this$1, this$1.this$0);
                    }
                    
                    protected LazyNonGenericReceiverType(final TypeDescription typeDescription) {
                        this.typeDescription = typeDescription;
                    }
                    
                    @MaybeNull
                    public TypeDescription.Generic getOwnerType() {
                        final TypeDescription declaringType = this.typeDescription.getDeclaringType();
                        return (declaringType == null) ? TypeDescription.Generic.UNDEFINED : new LazyNonGenericReceiverType(declaringType);
                    }
                    
                    @MaybeNull
                    public TypeDescription.Generic getComponentType() {
                        return TypeDescription.Generic.UNDEFINED;
                    }
                    
                    public AnnotationList getDeclaredAnnotations() {
                        StringBuilder typePath = new StringBuilder();
                        for (int index = 0; index < this.typeDescription.getInnerClassCount(); ++index) {
                            typePath = typePath.append('.');
                        }
                        return LazyAnnotationDescription.asListOfNullable(LazyTypeDescription.this.typePool, LazyMethodDescription.this.receiverTypeAnnotationTokens.get(typePath.toString()));
                    }
                    
                    public TypeDescription asErasure() {
                        return this.typeDescription;
                    }
                }
            }
            
            private class LazyRecordComponentDescription extends RecordComponentDescription.InDefinedShape.AbstractBase
            {
                private final String name;
                private final String descriptor;
                @MaybeNull
                private final String genericSignature;
                private final GenericTypeToken.Resolution.ForRecordComponent signatureResolution;
                private final Map<String, List<AnnotationToken>> typeAnnotationTokens;
                private final List<AnnotationToken> annotationTokens;
                
                private LazyRecordComponentDescription(final String name, @MaybeNull final String descriptor, final String genericSignature, final GenericTypeToken.Resolution.ForRecordComponent signatureResolution, final Map<String, List<AnnotationToken>> typeAnnotationTokens, final List<AnnotationToken> annotationTokens) {
                    this.name = name;
                    this.descriptor = descriptor;
                    this.genericSignature = genericSignature;
                    this.signatureResolution = signatureResolution;
                    this.typeAnnotationTokens = typeAnnotationTokens;
                    this.annotationTokens = annotationTokens;
                }
                
                public TypeDescription.Generic getType() {
                    return this.signatureResolution.resolveRecordType(this.descriptor, LazyTypeDescription.this.typePool, this.typeAnnotationTokens, this);
                }
                
                @Nonnull
                public TypeDescription getDeclaringType() {
                    return LazyTypeDescription.this;
                }
                
                public String getActualName() {
                    return this.name;
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return LazyAnnotationDescription.asList(LazyTypeDescription.this.typePool, this.annotationTokens);
                }
                
                @MaybeNull
                @Override
                public String getGenericSignature() {
                    return this.genericSignature;
                }
            }
            
            protected interface GenericTypeToken
            {
                public static final String EMPTY_TYPE_PATH = "";
                public static final char COMPONENT_TYPE_PATH = '[';
                public static final char WILDCARD_TYPE_PATH = '*';
                public static final char INNER_CLASS_PATH = '.';
                public static final char INDEXED_TYPE_DELIMITER = ';';
                
                TypeDescription.Generic toGenericType(final TypePool p0, final TypeVariableSource p1, final String p2, final Map<String, List<AnnotationToken>> p3);
                
                boolean isPrimaryBound(final TypePool p0);
                
                String getTypePathPrefix();
                
                public enum ForPrimitiveType implements GenericTypeToken
                {
                    BOOLEAN((Class<?>)Boolean.TYPE), 
                    BYTE((Class<?>)Byte.TYPE), 
                    SHORT((Class<?>)Short.TYPE), 
                    CHAR((Class<?>)Character.TYPE), 
                    INTEGER((Class<?>)Integer.TYPE), 
                    LONG((Class<?>)Long.TYPE), 
                    FLOAT((Class<?>)Float.TYPE), 
                    DOUBLE((Class<?>)Double.TYPE), 
                    VOID((Class<?>)Void.TYPE);
                    
                    private final TypeDescription typeDescription;
                    
                    private ForPrimitiveType(final Class<?> type) {
                        this.typeDescription = TypeDescription.ForLoadedType.of(type);
                    }
                    
                    public static GenericTypeToken of(final char descriptor) {
                        switch (descriptor) {
                            case 'V': {
                                return ForPrimitiveType.VOID;
                            }
                            case 'Z': {
                                return ForPrimitiveType.BOOLEAN;
                            }
                            case 'B': {
                                return ForPrimitiveType.BYTE;
                            }
                            case 'S': {
                                return ForPrimitiveType.SHORT;
                            }
                            case 'C': {
                                return ForPrimitiveType.CHAR;
                            }
                            case 'I': {
                                return ForPrimitiveType.INTEGER;
                            }
                            case 'J': {
                                return ForPrimitiveType.LONG;
                            }
                            case 'F': {
                                return ForPrimitiveType.FLOAT;
                            }
                            case 'D': {
                                return ForPrimitiveType.DOUBLE;
                            }
                            default: {
                                throw new IllegalArgumentException("Not a valid primitive type descriptor: " + descriptor);
                            }
                        }
                    }
                    
                    public TypeDescription.Generic toGenericType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens) {
                        return new LazyPrimitiveType(typePool, typePath, annotationTokens, this.typeDescription);
                    }
                    
                    public boolean isPrimaryBound(final TypePool typePool) {
                        throw new IllegalStateException("A primitive type cannot be a type variable bound: " + this);
                    }
                    
                    public String getTypePathPrefix() {
                        throw new IllegalStateException("A primitive type cannot be the owner of a nested type: " + this);
                    }
                    
                    protected static class LazyPrimitiveType extends TypeDescription.Generic.OfNonGenericType
                    {
                        private final TypePool typePool;
                        private final String typePath;
                        private final Map<String, List<AnnotationToken>> annotationTokens;
                        private final TypeDescription typeDescription;
                        
                        protected LazyPrimitiveType(final TypePool typePool, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens, final TypeDescription typeDescription) {
                            this.typePool = typePool;
                            this.typePath = typePath;
                            this.annotationTokens = annotationTokens;
                            this.typeDescription = typeDescription;
                        }
                        
                        public TypeDescription asErasure() {
                            return this.typeDescription;
                        }
                        
                        @MaybeNull
                        public TypeDescription.Generic getOwnerType() {
                            return TypeDescription.Generic.UNDEFINED;
                        }
                        
                        @MaybeNull
                        public TypeDescription.Generic getComponentType() {
                            return TypeDescription.Generic.UNDEFINED;
                        }
                        
                        public AnnotationList getDeclaredAnnotations() {
                            return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens.get(this.typePath));
                        }
                    }
                }
                
                public enum ForUnboundWildcard implements GenericTypeToken
                {
                    INSTANCE;
                    
                    public TypeDescription.Generic toGenericType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, @MaybeNull final Map<String, List<AnnotationToken>> annotationTokens) {
                        return new LazyUnboundWildcard(typePool, typePath, (annotationTokens == null) ? Collections.emptyMap() : annotationTokens);
                    }
                    
                    public boolean isPrimaryBound(final TypePool typePool) {
                        throw new IllegalStateException("A wildcard type cannot be a type variable bound: " + this);
                    }
                    
                    public String getTypePathPrefix() {
                        throw new IllegalStateException("An unbound wildcard cannot be the owner of a nested type: " + this);
                    }
                    
                    protected static class LazyUnboundWildcard extends TypeDescription.Generic.OfWildcardType
                    {
                        private final TypePool typePool;
                        private final String typePath;
                        private final Map<String, List<AnnotationToken>> annotationTokens;
                        
                        protected LazyUnboundWildcard(final TypePool typePool, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens) {
                            this.typePool = typePool;
                            this.typePath = typePath;
                            this.annotationTokens = annotationTokens;
                        }
                        
                        public TypeList.Generic getUpperBounds() {
                            return new TypeList.Generic.Explicit(new TypeDefinition[] { TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class) });
                        }
                        
                        public TypeList.Generic getLowerBounds() {
                            return new TypeList.Generic.Empty();
                        }
                        
                        public AnnotationList getDeclaredAnnotations() {
                            return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens.get(this.typePath));
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForRawType implements GenericTypeToken
                {
                    private final String name;
                    
                    protected ForRawType(final String name) {
                        this.name = name;
                    }
                    
                    public TypeDescription.Generic toGenericType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens) {
                        return new Resolution.Raw.RawAnnotatedType(typePool, typePath, annotationTokens, typePool.describe(this.name).resolve());
                    }
                    
                    public boolean isPrimaryBound(final TypePool typePool) {
                        return !typePool.describe(this.name).resolve().isInterface();
                    }
                    
                    public String getTypePathPrefix() {
                        throw new IllegalStateException("A non-generic type cannot be the owner of a nested type: " + this);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ForRawType)o).name));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.name.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForTypeVariable implements GenericTypeToken
                {
                    private final String symbol;
                    
                    protected ForTypeVariable(final String symbol) {
                        this.symbol = symbol;
                    }
                    
                    public TypeDescription.Generic toGenericType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens) {
                        final TypeDescription.Generic typeVariable = typeVariableSource.findVariable(this.symbol);
                        return (typeVariable == null) ? new UnresolvedTypeVariable(typeVariableSource, typePool, this.symbol, annotationTokens.get(typePath)) : new AnnotatedTypeVariable(typePool, annotationTokens.get(typePath), typeVariable);
                    }
                    
                    public boolean isPrimaryBound(final TypePool typePool) {
                        return true;
                    }
                    
                    public String getTypePathPrefix() {
                        throw new IllegalStateException("A type variable cannot be the owner of a nested type: " + this);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.symbol.equals(((ForTypeVariable)o).symbol));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.symbol.hashCode();
                    }
                    
                    protected static class AnnotatedTypeVariable extends TypeDescription.Generic.OfTypeVariable
                    {
                        private final TypePool typePool;
                        private final List<AnnotationToken> annotationTokens;
                        private final TypeDescription.Generic typeVariable;
                        
                        protected AnnotatedTypeVariable(final TypePool typePool, final List<AnnotationToken> annotationTokens, final TypeDescription.Generic typeVariable) {
                            this.typePool = typePool;
                            this.annotationTokens = annotationTokens;
                            this.typeVariable = typeVariable;
                        }
                        
                        public TypeList.Generic getUpperBounds() {
                            return this.typeVariable.getUpperBounds();
                        }
                        
                        public TypeVariableSource getTypeVariableSource() {
                            return this.typeVariable.getTypeVariableSource();
                        }
                        
                        public String getSymbol() {
                            return this.typeVariable.getSymbol();
                        }
                        
                        public AnnotationList getDeclaredAnnotations() {
                            return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens);
                        }
                    }
                    
                    protected static class UnresolvedTypeVariable extends TypeDescription.Generic.OfTypeVariable
                    {
                        private final TypeVariableSource typeVariableSource;
                        private final TypePool typePool;
                        private final String symbol;
                        private final List<AnnotationToken> annotationTokens;
                        
                        protected UnresolvedTypeVariable(final TypeVariableSource typeVariableSource, final TypePool typePool, final String symbol, final List<AnnotationToken> annotationTokens) {
                            this.typeVariableSource = typeVariableSource;
                            this.typePool = typePool;
                            this.symbol = symbol;
                            this.annotationTokens = annotationTokens;
                        }
                        
                        public TypeList.Generic getUpperBounds() {
                            throw new TypeNotPresentException(this.symbol, null);
                        }
                        
                        public TypeVariableSource getTypeVariableSource() {
                            return this.typeVariableSource;
                        }
                        
                        public String getSymbol() {
                            return this.symbol;
                        }
                        
                        public AnnotationList getDeclaredAnnotations() {
                            return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens);
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    protected static class Formal implements OfFormalTypeVariable
                    {
                        private final String symbol;
                        private final List<GenericTypeToken> boundTypeTokens;
                        
                        protected Formal(final String symbol, final List<GenericTypeToken> boundTypeTokens) {
                            this.symbol = symbol;
                            this.boundTypeTokens = boundTypeTokens;
                        }
                        
                        public TypeDescription.Generic toGenericType(final TypePool typePool, final TypeVariableSource typeVariableSource, @MaybeNull final Map<String, List<AnnotationToken>> annotationTokens, @MaybeNull final Map<Integer, Map<String, List<AnnotationToken>>> boundaryAnnotationTokens) {
                            return new LazyTypeVariable(typePool, typeVariableSource, (annotationTokens == null) ? Collections.emptyMap() : annotationTokens, (boundaryAnnotationTokens == null) ? Collections.emptyMap() : boundaryAnnotationTokens, this.symbol, this.boundTypeTokens);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.symbol.equals(((Formal)o).symbol) && this.boundTypeTokens.equals(((Formal)o).boundTypeTokens));
                        }
                        
                        @Override
                        public int hashCode() {
                            return (this.getClass().hashCode() * 31 + this.symbol.hashCode()) * 31 + this.boundTypeTokens.hashCode();
                        }
                        
                        protected static class LazyTypeVariable extends TypeDescription.Generic.OfTypeVariable
                        {
                            private final TypePool typePool;
                            private final TypeVariableSource typeVariableSource;
                            private final Map<String, List<AnnotationToken>> annotationTokens;
                            private final Map<Integer, Map<String, List<AnnotationToken>>> boundaryAnnotationTokens;
                            private final String symbol;
                            private final List<GenericTypeToken> boundTypeTokens;
                            
                            protected LazyTypeVariable(final TypePool typePool, final TypeVariableSource typeVariableSource, final Map<String, List<AnnotationToken>> annotationTokens, final Map<Integer, Map<String, List<AnnotationToken>>> boundaryAnnotationTokens, final String symbol, final List<GenericTypeToken> boundTypeTokens) {
                                this.typePool = typePool;
                                this.typeVariableSource = typeVariableSource;
                                this.annotationTokens = annotationTokens;
                                this.boundaryAnnotationTokens = boundaryAnnotationTokens;
                                this.symbol = symbol;
                                this.boundTypeTokens = boundTypeTokens;
                            }
                            
                            public TypeList.Generic getUpperBounds() {
                                return new LazyBoundTokenList(this.typePool, this.typeVariableSource, this.boundaryAnnotationTokens, this.boundTypeTokens);
                            }
                            
                            public TypeVariableSource getTypeVariableSource() {
                                return this.typeVariableSource;
                            }
                            
                            public String getSymbol() {
                                return this.symbol;
                            }
                            
                            public AnnotationList getDeclaredAnnotations() {
                                return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens.get(""));
                            }
                            
                            protected static class LazyBoundTokenList extends TypeList.Generic.AbstractBase
                            {
                                private final TypePool typePool;
                                private final TypeVariableSource typeVariableSource;
                                private final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens;
                                private final List<GenericTypeToken> boundTypeTokens;
                                
                                protected LazyBoundTokenList(final TypePool typePool, final TypeVariableSource typeVariableSource, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final List<GenericTypeToken> boundTypeTokens) {
                                    this.typePool = typePool;
                                    this.typeVariableSource = typeVariableSource;
                                    this.annotationTokens = annotationTokens;
                                    this.boundTypeTokens = boundTypeTokens;
                                }
                                
                                @Override
                                public TypeDescription.Generic get(final int index) {
                                    final Map<String, List<AnnotationToken>> annotationTokens = (this.annotationTokens.containsKey(index) || this.annotationTokens.containsKey(index + 1)) ? this.annotationTokens.get(index + (this.boundTypeTokens.get(0).isPrimaryBound(this.typePool) ? 0 : 1)) : Collections.emptyMap();
                                    return this.boundTypeTokens.get(index).toGenericType(this.typePool, this.typeVariableSource, "", (annotationTokens == null) ? Collections.emptyMap() : annotationTokens);
                                }
                                
                                @Override
                                public int size() {
                                    return this.boundTypeTokens.size();
                                }
                            }
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForGenericArray implements GenericTypeToken
                {
                    private final GenericTypeToken componentTypeToken;
                    
                    protected ForGenericArray(final GenericTypeToken componentTypeToken) {
                        this.componentTypeToken = componentTypeToken;
                    }
                    
                    public TypeDescription.Generic toGenericType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens) {
                        return new LazyGenericArray(typePool, typeVariableSource, typePath, annotationTokens, this.componentTypeToken);
                    }
                    
                    public boolean isPrimaryBound(final TypePool typePool) {
                        throw new IllegalStateException("A generic array type cannot be a type variable bound: " + this);
                    }
                    
                    public String getTypePathPrefix() {
                        throw new IllegalStateException("A generic array type cannot be the owner of a nested type: " + this);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.componentTypeToken.equals(((ForGenericArray)o).componentTypeToken));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.componentTypeToken.hashCode();
                    }
                    
                    protected static class LazyGenericArray extends TypeDescription.Generic.OfGenericArray
                    {
                        private final TypePool typePool;
                        private final TypeVariableSource typeVariableSource;
                        private final String typePath;
                        private final Map<String, List<AnnotationToken>> annotationTokens;
                        private final GenericTypeToken componentTypeToken;
                        
                        protected LazyGenericArray(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens, final GenericTypeToken componentTypeToken) {
                            this.typePool = typePool;
                            this.typeVariableSource = typeVariableSource;
                            this.typePath = typePath;
                            this.annotationTokens = annotationTokens;
                            this.componentTypeToken = componentTypeToken;
                        }
                        
                        public TypeDescription.Generic getComponentType() {
                            return this.componentTypeToken.toGenericType(this.typePool, this.typeVariableSource, this.typePath + '[', this.annotationTokens);
                        }
                        
                        public AnnotationList getDeclaredAnnotations() {
                            return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens.get(this.typePath));
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForLowerBoundWildcard implements GenericTypeToken
                {
                    private final GenericTypeToken boundTypeToken;
                    
                    protected ForLowerBoundWildcard(final GenericTypeToken boundTypeToken) {
                        this.boundTypeToken = boundTypeToken;
                    }
                    
                    public TypeDescription.Generic toGenericType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens) {
                        return new LazyLowerBoundWildcard(typePool, typeVariableSource, typePath, annotationTokens, this.boundTypeToken);
                    }
                    
                    public boolean isPrimaryBound(final TypePool typePool) {
                        throw new IllegalStateException("A wildcard type cannot be a type variable bound: " + this);
                    }
                    
                    public String getTypePathPrefix() {
                        throw new IllegalStateException("A lower bound wildcard cannot be the owner of a nested type: " + this);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.boundTypeToken.equals(((ForLowerBoundWildcard)o).boundTypeToken));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.boundTypeToken.hashCode();
                    }
                    
                    protected static class LazyLowerBoundWildcard extends TypeDescription.Generic.OfWildcardType
                    {
                        private final TypePool typePool;
                        private final TypeVariableSource typeVariableSource;
                        private final String typePath;
                        private final Map<String, List<AnnotationToken>> annotationTokens;
                        private final GenericTypeToken boundTypeToken;
                        
                        protected LazyLowerBoundWildcard(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens, final GenericTypeToken boundTypeToken) {
                            this.typePool = typePool;
                            this.typeVariableSource = typeVariableSource;
                            this.typePath = typePath;
                            this.annotationTokens = annotationTokens;
                            this.boundTypeToken = boundTypeToken;
                        }
                        
                        public TypeList.Generic getUpperBounds() {
                            return new TypeList.Generic.Explicit(new TypeDefinition[] { TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class) });
                        }
                        
                        public TypeList.Generic getLowerBounds() {
                            return new LazyTokenList.ForWildcardBound(this.typePool, this.typeVariableSource, this.typePath, this.annotationTokens, this.boundTypeToken);
                        }
                        
                        public AnnotationList getDeclaredAnnotations() {
                            return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens.get(this.typePath));
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForUpperBoundWildcard implements GenericTypeToken
                {
                    private final GenericTypeToken boundTypeToken;
                    
                    protected ForUpperBoundWildcard(final GenericTypeToken boundTypeToken) {
                        this.boundTypeToken = boundTypeToken;
                    }
                    
                    public TypeDescription.Generic toGenericType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens) {
                        return new LazyUpperBoundWildcard(typePool, typeVariableSource, typePath, annotationTokens, this.boundTypeToken);
                    }
                    
                    public boolean isPrimaryBound(final TypePool typePool) {
                        throw new IllegalStateException("A wildcard type cannot be a type variable bound: " + this);
                    }
                    
                    public String getTypePathPrefix() {
                        throw new IllegalStateException("An upper bound wildcard cannot be the owner of a nested type: " + this);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.boundTypeToken.equals(((ForUpperBoundWildcard)o).boundTypeToken));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.boundTypeToken.hashCode();
                    }
                    
                    protected static class LazyUpperBoundWildcard extends TypeDescription.Generic.OfWildcardType
                    {
                        private final TypePool typePool;
                        private final TypeVariableSource typeVariableSource;
                        private final String typePath;
                        private final Map<String, List<AnnotationToken>> annotationTokens;
                        private final GenericTypeToken boundTypeToken;
                        
                        protected LazyUpperBoundWildcard(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens, final GenericTypeToken boundTypeToken) {
                            this.typePool = typePool;
                            this.typeVariableSource = typeVariableSource;
                            this.typePath = typePath;
                            this.annotationTokens = annotationTokens;
                            this.boundTypeToken = boundTypeToken;
                        }
                        
                        public TypeList.Generic getUpperBounds() {
                            return new LazyTokenList.ForWildcardBound(this.typePool, this.typeVariableSource, this.typePath, this.annotationTokens, this.boundTypeToken);
                        }
                        
                        public TypeList.Generic getLowerBounds() {
                            return new TypeList.Generic.Empty();
                        }
                        
                        public AnnotationList getDeclaredAnnotations() {
                            return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens.get(this.typePath));
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForParameterizedType implements GenericTypeToken
                {
                    private final String name;
                    private final List<GenericTypeToken> parameterTypeTokens;
                    
                    protected ForParameterizedType(final String name, final List<GenericTypeToken> parameterTypeTokens) {
                        this.name = name;
                        this.parameterTypeTokens = parameterTypeTokens;
                    }
                    
                    public TypeDescription.Generic toGenericType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens) {
                        return new LazyParameterizedType(typePool, typeVariableSource, typePath, annotationTokens, this.name, this.parameterTypeTokens);
                    }
                    
                    public boolean isPrimaryBound(final TypePool typePool) {
                        return !typePool.describe(this.name).resolve().isInterface();
                    }
                    
                    public String getTypePathPrefix() {
                        return String.valueOf('.');
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ForParameterizedType)o).name) && this.parameterTypeTokens.equals(((ForParameterizedType)o).parameterTypeTokens));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.parameterTypeTokens.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Nested implements GenericTypeToken
                    {
                        private final String name;
                        private final List<GenericTypeToken> parameterTypeTokens;
                        private final GenericTypeToken ownerTypeToken;
                        
                        protected Nested(final String name, final List<GenericTypeToken> parameterTypeTokens, final GenericTypeToken ownerTypeToken) {
                            this.name = name;
                            this.parameterTypeTokens = parameterTypeTokens;
                            this.ownerTypeToken = ownerTypeToken;
                        }
                        
                        public TypeDescription.Generic toGenericType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens) {
                            return new LazyParameterizedType(typePool, typeVariableSource, typePath, annotationTokens, this.name, this.parameterTypeTokens, this.ownerTypeToken);
                        }
                        
                        public String getTypePathPrefix() {
                            return this.ownerTypeToken.getTypePathPrefix() + '.';
                        }
                        
                        public boolean isPrimaryBound(final TypePool typePool) {
                            return !typePool.describe(this.name).resolve().isInterface();
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((Nested)o).name) && this.parameterTypeTokens.equals(((Nested)o).parameterTypeTokens) && this.ownerTypeToken.equals(((Nested)o).ownerTypeToken));
                        }
                        
                        @Override
                        public int hashCode() {
                            return ((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.parameterTypeTokens.hashCode()) * 31 + this.ownerTypeToken.hashCode();
                        }
                        
                        protected static class LazyParameterizedType extends TypeDescription.Generic.OfParameterizedType
                        {
                            private final TypePool typePool;
                            private final TypeVariableSource typeVariableSource;
                            private final String typePath;
                            private final Map<String, List<AnnotationToken>> annotationTokens;
                            private final String name;
                            private final List<GenericTypeToken> parameterTypeTokens;
                            private final GenericTypeToken ownerTypeToken;
                            
                            protected LazyParameterizedType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens, final String name, final List<GenericTypeToken> parameterTypeTokens, final GenericTypeToken ownerTypeToken) {
                                this.typePool = typePool;
                                this.typeVariableSource = typeVariableSource;
                                this.typePath = typePath;
                                this.annotationTokens = annotationTokens;
                                this.name = name;
                                this.parameterTypeTokens = parameterTypeTokens;
                                this.ownerTypeToken = ownerTypeToken;
                            }
                            
                            public TypeDescription asErasure() {
                                return this.typePool.describe(this.name).resolve();
                            }
                            
                            public TypeList.Generic getTypeArguments() {
                                return new LazyTokenList(this.typePool, this.typeVariableSource, this.typePath + this.ownerTypeToken.getTypePathPrefix(), this.annotationTokens, this.parameterTypeTokens);
                            }
                            
                            @MaybeNull
                            public TypeDescription.Generic getOwnerType() {
                                return this.ownerTypeToken.toGenericType(this.typePool, this.typeVariableSource, this.typePath, this.annotationTokens);
                            }
                            
                            public AnnotationList getDeclaredAnnotations() {
                                return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens.get(this.typePath + this.ownerTypeToken.getTypePathPrefix()));
                            }
                        }
                    }
                    
                    protected static class LazyParameterizedType extends TypeDescription.Generic.OfParameterizedType
                    {
                        private final TypePool typePool;
                        private final TypeVariableSource typeVariableSource;
                        private final String typePath;
                        private final Map<String, List<AnnotationToken>> annotationTokens;
                        private final String name;
                        private final List<GenericTypeToken> parameterTypeTokens;
                        
                        protected LazyParameterizedType(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens, final String name, final List<GenericTypeToken> parameterTypeTokens) {
                            this.typePool = typePool;
                            this.typeVariableSource = typeVariableSource;
                            this.typePath = typePath;
                            this.annotationTokens = annotationTokens;
                            this.name = name;
                            this.parameterTypeTokens = parameterTypeTokens;
                        }
                        
                        public TypeDescription asErasure() {
                            return this.typePool.describe(this.name).resolve();
                        }
                        
                        public TypeList.Generic getTypeArguments() {
                            final TypeDescription typeDescription = this.typePool.describe(this.name).resolve();
                            if (typeDescription.getTypeVariables().size() != this.parameterTypeTokens.size()) {
                                throw new MalformedParameterizedTypeException();
                            }
                            return new LazyTokenList(this.typePool, this.typeVariableSource, this.typePath, this.annotationTokens, this.parameterTypeTokens);
                        }
                        
                        @MaybeNull
                        public TypeDescription.Generic getOwnerType() {
                            final TypeDescription typeDescription = this.typePool.describe(this.name).resolve();
                            if (typeDescription.getTypeVariables().size() != this.parameterTypeTokens.size()) {
                                throw new MalformedParameterizedTypeException();
                            }
                            final TypeDescription ownerType = typeDescription.getEnclosingType();
                            return (ownerType == null) ? TypeDescription.Generic.UNDEFINED : ownerType.asGenericType();
                        }
                        
                        public AnnotationList getDeclaredAnnotations() {
                            return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens.get(this.typePath));
                        }
                    }
                }
                
                public static class LazyTokenList extends TypeList.Generic.AbstractBase
                {
                    private final TypePool typePool;
                    private final TypeVariableSource typeVariableSource;
                    private final String typePath;
                    private final Map<String, List<AnnotationToken>> annotationTokens;
                    private final List<GenericTypeToken> genericTypeTokens;
                    
                    protected LazyTokenList(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens, final List<GenericTypeToken> genericTypeTokens) {
                        this.typePool = typePool;
                        this.typeVariableSource = typeVariableSource;
                        this.typePath = typePath;
                        this.annotationTokens = annotationTokens;
                        this.genericTypeTokens = genericTypeTokens;
                    }
                    
                    @Override
                    public TypeDescription.Generic get(final int index) {
                        return this.genericTypeTokens.get(index).toGenericType(this.typePool, this.typeVariableSource, this.typePath + index + ';', this.annotationTokens);
                    }
                    
                    @Override
                    public int size() {
                        return this.genericTypeTokens.size();
                    }
                    
                    protected static class ForWildcardBound extends TypeList.Generic.AbstractBase
                    {
                        private final TypePool typePool;
                        private final TypeVariableSource typeVariableSource;
                        private final String typePath;
                        private final Map<String, List<AnnotationToken>> annotationTokens;
                        private final GenericTypeToken genericTypeToken;
                        
                        protected ForWildcardBound(final TypePool typePool, final TypeVariableSource typeVariableSource, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens, final GenericTypeToken genericTypeToken) {
                            this.typePool = typePool;
                            this.typeVariableSource = typeVariableSource;
                            this.typePath = typePath;
                            this.annotationTokens = annotationTokens;
                            this.genericTypeToken = genericTypeToken;
                        }
                        
                        @Override
                        public TypeDescription.Generic get(final int index) {
                            if (index == 0) {
                                return this.genericTypeToken.toGenericType(this.typePool, this.typeVariableSource, this.typePath + '*', this.annotationTokens);
                            }
                            throw new IndexOutOfBoundsException("index = " + index);
                        }
                        
                        @Override
                        public int size() {
                            return 1;
                        }
                    }
                }
                
                public interface OfFormalTypeVariable
                {
                    TypeDescription.Generic toGenericType(final TypePool p0, final TypeVariableSource p1, final Map<String, List<AnnotationToken>> p2, final Map<Integer, Map<String, List<AnnotationToken>>> p3);
                }
                
                public interface Resolution
                {
                    TypeList.Generic resolveTypeVariables(final TypePool p0, final TypeVariableSource p1, final Map<Integer, Map<String, List<AnnotationToken>>> p2, final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> p3);
                    
                    public enum Raw implements ForType, ForField, ForMethod, ForRecordComponent
                    {
                        INSTANCE;
                        
                        public TypeDescription.Generic resolveSuperClass(final String superClassDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final TypeDescription definingType) {
                            return RawAnnotatedType.of(typePool, annotationTokens, superClassDescriptor);
                        }
                        
                        public TypeList.Generic resolveInterfaceTypes(final List<String> interfaceTypeDescriptors, final TypePool typePool, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final TypeDescription definingType) {
                            return RawAnnotatedType.LazyRawAnnotatedTypeList.of(typePool, annotationTokens, interfaceTypeDescriptors);
                        }
                        
                        public TypeList.Generic resolveTypeVariables(final TypePool typePool, final TypeVariableSource typeVariableSource, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> boundAnnotationTokens) {
                            return new TypeList.Generic.Empty();
                        }
                        
                        public TypeDescription.Generic resolveFieldType(final String fieldTypeDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final FieldDescription.InDefinedShape definingField) {
                            return RawAnnotatedType.of(typePool, annotationTokens, fieldTypeDescriptor);
                        }
                        
                        public TypeDescription.Generic resolveReturnType(final String returnTypeDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final MethodDescription.InDefinedShape definingMethod) {
                            return RawAnnotatedType.of(typePool, annotationTokens, returnTypeDescriptor);
                        }
                        
                        public TypeList.Generic resolveParameterTypes(final List<String> parameterTypeDescriptors, final TypePool typePool, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final MethodDescription.InDefinedShape definingMethod) {
                            return RawAnnotatedType.LazyRawAnnotatedTypeList.of(typePool, annotationTokens, parameterTypeDescriptors);
                        }
                        
                        public TypeList.Generic resolveExceptionTypes(final List<String> exceptionTypeDescriptors, final TypePool typePool, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final MethodDescription.InDefinedShape definingMethod) {
                            return RawAnnotatedType.LazyRawAnnotatedTypeList.of(typePool, annotationTokens, exceptionTypeDescriptors);
                        }
                        
                        public TypeDescription.Generic resolveRecordType(final String recordTypeDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final RecordComponentDescription.InDefinedShape definingRecordComponent) {
                            return RawAnnotatedType.of(typePool, annotationTokens, recordTypeDescriptor);
                        }
                        
                        protected static class RawAnnotatedType extends TypeDescription.Generic.OfNonGenericType
                        {
                            private final TypePool typePool;
                            private final String typePath;
                            private final Map<String, List<AnnotationToken>> annotationTokens;
                            private final TypeDescription typeDescription;
                            
                            protected RawAnnotatedType(final TypePool typePool, final String typePath, final Map<String, List<AnnotationToken>> annotationTokens, final TypeDescription typeDescription) {
                                this.typePool = typePool;
                                this.typePath = typePath;
                                this.annotationTokens = annotationTokens;
                                this.typeDescription = typeDescription;
                            }
                            
                            protected static TypeDescription.Generic of(final TypePool typePool, @MaybeNull final Map<String, List<AnnotationToken>> annotationTokens, final String descriptor) {
                                return new RawAnnotatedType(typePool, "", (annotationTokens == null) ? Collections.emptyMap() : annotationTokens, TokenizedGenericType.toErasure(typePool, descriptor));
                            }
                            
                            public TypeDescription asErasure() {
                                return this.typeDescription;
                            }
                            
                            @MaybeNull
                            public TypeDescription.Generic getOwnerType() {
                                final TypeDescription declaringType = this.typeDescription.getDeclaringType();
                                return (declaringType == null) ? TypeDescription.Generic.UNDEFINED : new RawAnnotatedType(this.typePool, this.typePath, this.annotationTokens, declaringType);
                            }
                            
                            @MaybeNull
                            public TypeDescription.Generic getComponentType() {
                                final TypeDescription componentType = this.typeDescription.getComponentType();
                                return (componentType == null) ? TypeDescription.Generic.UNDEFINED : new RawAnnotatedType(this.typePool, this.typePath + '[', this.annotationTokens, componentType);
                            }
                            
                            public AnnotationList getDeclaredAnnotations() {
                                StringBuilder typePath = new StringBuilder(this.typePath);
                                for (int index = 0; index < this.typeDescription.getInnerClassCount(); ++index) {
                                    typePath = typePath.append('.');
                                }
                                return LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens.get(typePath.toString()));
                            }
                            
                            protected static class LazyRawAnnotatedTypeList extends TypeList.Generic.AbstractBase
                            {
                                private final TypePool typePool;
                                private final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens;
                                private final List<String> descriptors;
                                
                                protected LazyRawAnnotatedTypeList(final TypePool typePool, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final List<String> descriptors) {
                                    this.typePool = typePool;
                                    this.annotationTokens = annotationTokens;
                                    this.descriptors = descriptors;
                                }
                                
                                protected static TypeList.Generic of(final TypePool typePool, @MaybeNull final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final List<String> descriptors) {
                                    return new LazyRawAnnotatedTypeList(typePool, (annotationTokens == null) ? Collections.emptyMap() : annotationTokens, descriptors);
                                }
                                
                                @Override
                                public TypeDescription.Generic get(final int index) {
                                    return RawAnnotatedType.of(this.typePool, this.annotationTokens.get(index), this.descriptors.get(index));
                                }
                                
                                @Override
                                public int size() {
                                    return this.descriptors.size();
                                }
                                
                                @Override
                                public TypeList asErasures() {
                                    return new LazyTypeList(this.typePool, this.descriptors);
                                }
                                
                                @Override
                                public TypeList.Generic asRawTypes() {
                                    return this;
                                }
                                
                                @Override
                                public int getStackSize() {
                                    int stackSize = 0;
                                    for (final String descriptor : this.descriptors) {
                                        stackSize += Type.getType(descriptor).getSize();
                                    }
                                    return stackSize;
                                }
                            }
                        }
                    }
                    
                    public enum Malformed implements ForType, ForField, ForMethod, ForRecordComponent
                    {
                        INSTANCE;
                        
                        public TypeDescription.Generic resolveSuperClass(final String superClassDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final TypeDescription definingType) {
                            return new TokenizedGenericType.Malformed(typePool, superClassDescriptor);
                        }
                        
                        public TypeList.Generic resolveInterfaceTypes(final List<String> interfaceTypeDescriptors, final TypePool typePool, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final TypeDescription definingType) {
                            return new TokenizedGenericType.Malformed.TokenList(typePool, interfaceTypeDescriptors);
                        }
                        
                        public TypeList.Generic resolveTypeVariables(final TypePool typePool, final TypeVariableSource typeVariableSource, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> boundAnnotationTokens) {
                            throw new GenericSignatureFormatError();
                        }
                        
                        public TypeDescription.Generic resolveFieldType(final String fieldTypeDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final FieldDescription.InDefinedShape definingField) {
                            return new TokenizedGenericType.Malformed(typePool, fieldTypeDescriptor);
                        }
                        
                        public TypeDescription.Generic resolveReturnType(final String returnTypeDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final MethodDescription.InDefinedShape definingMethod) {
                            return new TokenizedGenericType.Malformed(typePool, returnTypeDescriptor);
                        }
                        
                        public TypeList.Generic resolveParameterTypes(final List<String> parameterTypeDescriptors, final TypePool typePool, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final MethodDescription.InDefinedShape definingMethod) {
                            return new TokenizedGenericType.Malformed.TokenList(typePool, parameterTypeDescriptors);
                        }
                        
                        public TypeList.Generic resolveExceptionTypes(final List<String> exceptionTypeDescriptors, final TypePool typePool, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final MethodDescription.InDefinedShape definingMethod) {
                            return new TokenizedGenericType.Malformed.TokenList(typePool, exceptionTypeDescriptors);
                        }
                        
                        public TypeDescription.Generic resolveRecordType(final String recordTypeDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final RecordComponentDescription.InDefinedShape definingRecordComponent) {
                            return new TokenizedGenericType.Malformed(typePool, recordTypeDescriptor);
                        }
                    }
                    
                    public interface ForRecordComponent
                    {
                        TypeDescription.Generic resolveRecordType(final String p0, final TypePool p1, final Map<String, List<AnnotationToken>> p2, final RecordComponentDescription.InDefinedShape p3);
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class Tokenized implements ForRecordComponent
                        {
                            private final GenericTypeToken recordComponentTypeToken;
                            
                            protected Tokenized(final GenericTypeToken recordComponentTypeToken) {
                                this.recordComponentTypeToken = recordComponentTypeToken;
                            }
                            
                            public TypeDescription.Generic resolveRecordType(final String recordTypeDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final RecordComponentDescription.InDefinedShape definingRecordComponent) {
                                return TokenizedGenericType.of(typePool, this.recordComponentTypeToken, recordTypeDescriptor, annotationTokens, definingRecordComponent.getDeclaringType());
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.recordComponentTypeToken.equals(((Tokenized)o).recordComponentTypeToken));
                            }
                            
                            @Override
                            public int hashCode() {
                                return this.getClass().hashCode() * 31 + this.recordComponentTypeToken.hashCode();
                            }
                        }
                    }
                    
                    public interface ForMethod extends Resolution
                    {
                        TypeDescription.Generic resolveReturnType(final String p0, final TypePool p1, final Map<String, List<AnnotationToken>> p2, final MethodDescription.InDefinedShape p3);
                        
                        TypeList.Generic resolveParameterTypes(final List<String> p0, final TypePool p1, final Map<Integer, Map<String, List<AnnotationToken>>> p2, final MethodDescription.InDefinedShape p3);
                        
                        TypeList.Generic resolveExceptionTypes(final List<String> p0, final TypePool p1, final Map<Integer, Map<String, List<AnnotationToken>>> p2, final MethodDescription.InDefinedShape p3);
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class Tokenized implements ForMethod
                        {
                            private final GenericTypeToken returnTypeToken;
                            private final List<GenericTypeToken> parameterTypeTokens;
                            private final List<GenericTypeToken> exceptionTypeTokens;
                            private final List<OfFormalTypeVariable> typeVariableTokens;
                            
                            protected Tokenized(final GenericTypeToken returnTypeToken, final List<GenericTypeToken> parameterTypeTokens, final List<GenericTypeToken> exceptionTypeTokens, final List<OfFormalTypeVariable> typeVariableTokens) {
                                this.returnTypeToken = returnTypeToken;
                                this.parameterTypeTokens = parameterTypeTokens;
                                this.exceptionTypeTokens = exceptionTypeTokens;
                                this.typeVariableTokens = typeVariableTokens;
                            }
                            
                            public TypeDescription.Generic resolveReturnType(final String returnTypeDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final MethodDescription.InDefinedShape definingMethod) {
                                return TokenizedGenericType.of(typePool, this.returnTypeToken, returnTypeDescriptor, annotationTokens, definingMethod);
                            }
                            
                            public TypeList.Generic resolveParameterTypes(final List<String> parameterTypeDescriptors, final TypePool typePool, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final MethodDescription.InDefinedShape definingMethod) {
                                return new TokenizedGenericType.TokenList(typePool, (List)this.parameterTypeTokens, (Map)annotationTokens, (List)parameterTypeDescriptors, (TypeVariableSource)definingMethod);
                            }
                            
                            public TypeList.Generic resolveExceptionTypes(final List<String> exceptionTypeDescriptors, final TypePool typePool, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final MethodDescription.InDefinedShape definingMethod) {
                                return this.exceptionTypeTokens.isEmpty() ? Raw.INSTANCE.resolveExceptionTypes(exceptionTypeDescriptors, typePool, annotationTokens, definingMethod) : new TokenizedGenericType.TokenList(typePool, (List)this.exceptionTypeTokens, (Map)annotationTokens, (List)exceptionTypeDescriptors, (TypeVariableSource)definingMethod);
                            }
                            
                            public TypeList.Generic resolveTypeVariables(final TypePool typePool, final TypeVariableSource typeVariableSource, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> boundAnnotationTokens) {
                                return new TokenizedGenericType.TypeVariableList(typePool, this.typeVariableTokens, typeVariableSource, annotationTokens, boundAnnotationTokens);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.returnTypeToken.equals(((Tokenized)o).returnTypeToken) && this.parameterTypeTokens.equals(((Tokenized)o).parameterTypeTokens) && this.exceptionTypeTokens.equals(((Tokenized)o).exceptionTypeTokens) && this.typeVariableTokens.equals(((Tokenized)o).typeVariableTokens));
                            }
                            
                            @Override
                            public int hashCode() {
                                return (((this.getClass().hashCode() * 31 + this.returnTypeToken.hashCode()) * 31 + this.parameterTypeTokens.hashCode()) * 31 + this.exceptionTypeTokens.hashCode()) * 31 + this.typeVariableTokens.hashCode();
                            }
                        }
                    }
                    
                    public interface ForType extends Resolution
                    {
                        TypeDescription.Generic resolveSuperClass(final String p0, final TypePool p1, final Map<String, List<AnnotationToken>> p2, final TypeDescription p3);
                        
                        TypeList.Generic resolveInterfaceTypes(final List<String> p0, final TypePool p1, final Map<Integer, Map<String, List<AnnotationToken>>> p2, final TypeDescription p3);
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class Tokenized implements ForType
                        {
                            private final GenericTypeToken superClassToken;
                            private final List<GenericTypeToken> interfaceTypeTokens;
                            private final List<OfFormalTypeVariable> typeVariableTokens;
                            
                            protected Tokenized(final GenericTypeToken superClassToken, final List<GenericTypeToken> interfaceTypeTokens, final List<OfFormalTypeVariable> typeVariableTokens) {
                                this.superClassToken = superClassToken;
                                this.interfaceTypeTokens = interfaceTypeTokens;
                                this.typeVariableTokens = typeVariableTokens;
                            }
                            
                            public TypeDescription.Generic resolveSuperClass(final String superClassDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final TypeDescription definingType) {
                                return TokenizedGenericType.of(typePool, this.superClassToken, superClassDescriptor, annotationTokens, definingType);
                            }
                            
                            public TypeList.Generic resolveInterfaceTypes(final List<String> interfaceTypeDescriptors, final TypePool typePool, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final TypeDescription definingType) {
                                return new TokenizedGenericType.TokenList(typePool, (List)this.interfaceTypeTokens, (Map)annotationTokens, (List)interfaceTypeDescriptors, (TypeVariableSource)definingType);
                            }
                            
                            public TypeList.Generic resolveTypeVariables(final TypePool typePool, final TypeVariableSource typeVariableSource, final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens, final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> boundAnnotationTokens) {
                                return new TokenizedGenericType.TypeVariableList(typePool, this.typeVariableTokens, typeVariableSource, annotationTokens, boundAnnotationTokens);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.superClassToken.equals(((Tokenized)o).superClassToken) && this.interfaceTypeTokens.equals(((Tokenized)o).interfaceTypeTokens) && this.typeVariableTokens.equals(((Tokenized)o).typeVariableTokens));
                            }
                            
                            @Override
                            public int hashCode() {
                                return ((this.getClass().hashCode() * 31 + this.superClassToken.hashCode()) * 31 + this.interfaceTypeTokens.hashCode()) * 31 + this.typeVariableTokens.hashCode();
                            }
                        }
                    }
                    
                    public interface ForField
                    {
                        TypeDescription.Generic resolveFieldType(final String p0, final TypePool p1, final Map<String, List<AnnotationToken>> p2, final FieldDescription.InDefinedShape p3);
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class Tokenized implements ForField
                        {
                            private final GenericTypeToken fieldTypeToken;
                            
                            protected Tokenized(final GenericTypeToken fieldTypeToken) {
                                this.fieldTypeToken = fieldTypeToken;
                            }
                            
                            public TypeDescription.Generic resolveFieldType(final String fieldTypeDescriptor, final TypePool typePool, final Map<String, List<AnnotationToken>> annotationTokens, final FieldDescription.InDefinedShape definingField) {
                                return TokenizedGenericType.of(typePool, this.fieldTypeToken, fieldTypeDescriptor, annotationTokens, definingField.getDeclaringType());
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldTypeToken.equals(((Tokenized)o).fieldTypeToken));
                            }
                            
                            @Override
                            public int hashCode() {
                                return this.getClass().hashCode() * 31 + this.fieldTypeToken.hashCode();
                            }
                        }
                    }
                }
            }
            
            protected interface TypeContainment
            {
                @MaybeNull
                MethodDescription.InDefinedShape getEnclosingMethod(final TypePool p0);
                
                @MaybeNull
                TypeDescription getEnclosingType(final TypePool p0);
                
                boolean isSelfContained();
                
                boolean isLocalType();
                
                public enum SelfContained implements TypeContainment
                {
                    INSTANCE;
                    
                    @MaybeNull
                    public MethodDescription.InDefinedShape getEnclosingMethod(final TypePool typePool) {
                        return MethodDescription.UNDEFINED;
                    }
                    
                    @MaybeNull
                    public TypeDescription getEnclosingType(final TypePool typePool) {
                        return TypeDescription.UNDEFINED;
                    }
                    
                    public boolean isSelfContained() {
                        return true;
                    }
                    
                    public boolean isLocalType() {
                        return false;
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class WithinType implements TypeContainment
                {
                    private final String name;
                    private final boolean localType;
                    
                    protected WithinType(final String internalName, final boolean localType) {
                        this.name = internalName.replace('/', '.');
                        this.localType = localType;
                    }
                    
                    @MaybeNull
                    public MethodDescription.InDefinedShape getEnclosingMethod(final TypePool typePool) {
                        return MethodDescription.UNDEFINED;
                    }
                    
                    public TypeDescription getEnclosingType(final TypePool typePool) {
                        return typePool.describe(this.name).resolve();
                    }
                    
                    public boolean isSelfContained() {
                        return false;
                    }
                    
                    public boolean isLocalType() {
                        return this.localType;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.localType == ((WithinType)o).localType && this.name.equals(((WithinType)o).name));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + (this.localType ? 1 : 0);
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class WithinMethod implements TypeContainment
                {
                    private final String name;
                    private final String methodName;
                    private final String methodDescriptor;
                    
                    protected WithinMethod(final String internalName, final String methodName, final String methodDescriptor) {
                        this.name = internalName.replace('/', '.');
                        this.methodName = methodName;
                        this.methodDescriptor = methodDescriptor;
                    }
                    
                    public MethodDescription.InDefinedShape getEnclosingMethod(final TypePool typePool) {
                        final TypeDescription enclosingType = this.getEnclosingType(typePool);
                        if (enclosingType == null) {
                            throw new IllegalStateException("Could not resolve enclosing type " + this.name);
                        }
                        final MethodList<MethodDescription.InDefinedShape> enclosingMethod = enclosingType.getDeclaredMethods().filter(ElementMatchers.hasMethodName(this.methodName).and((ElementMatcher<? super Object>)ElementMatchers.hasDescriptor(this.methodDescriptor)));
                        if (enclosingMethod.isEmpty()) {
                            throw new IllegalStateException(this.methodName + this.methodDescriptor + " not declared by " + enclosingType);
                        }
                        return enclosingMethod.getOnly();
                    }
                    
                    public TypeDescription getEnclosingType(final TypePool typePool) {
                        return typePool.describe(this.name).resolve();
                    }
                    
                    public boolean isSelfContained() {
                        return false;
                    }
                    
                    public boolean isLocalType() {
                        return true;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((WithinMethod)o).name) && this.methodName.equals(((WithinMethod)o).methodName) && this.methodDescriptor.equals(((WithinMethod)o).methodDescriptor));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.methodName.hashCode()) * 31 + this.methodDescriptor.hashCode();
                    }
                }
            }
        }
        
        protected class TypeExtractor extends ClassVisitor
        {
            private static final int SUPER_CLASS_INDEX = -1;
            private static final int REAL_MODIFIER_MASK = 65535;
            private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> superTypeAnnotationTokens;
            private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> typeVariableAnnotationTokens;
            private final Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> typeVariableBoundsAnnotationTokens;
            private final List<LazyTypeDescription.AnnotationToken> annotationTokens;
            private final List<LazyTypeDescription.FieldToken> fieldTokens;
            private final List<LazyTypeDescription.MethodToken> methodTokens;
            private final List<LazyTypeDescription.RecordComponentToken> recordComponentTokens;
            private int actualModifiers;
            private int modifiers;
            @MaybeNull
            private String internalName;
            @MaybeNull
            private String superClassName;
            @MaybeNull
            private String genericSignature;
            @MaybeNull
            private String[] interfaceName;
            private boolean anonymousType;
            @MaybeNull
            private String nestHost;
            private final List<String> nestMembers;
            private LazyTypeDescription.TypeContainment typeContainment;
            @MaybeNull
            private String declaringTypeName;
            private final List<String> declaredTypes;
            private final List<String> permittedSubclasses;
            @MaybeNull
            private ClassFileVersion classFileVersion;
            
            protected TypeExtractor() {
                super(OpenedClassReader.ASM_API);
                this.superTypeAnnotationTokens = new HashMap<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>();
                this.typeVariableAnnotationTokens = new HashMap<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>();
                this.typeVariableBoundsAnnotationTokens = new HashMap<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>>();
                this.annotationTokens = new ArrayList<LazyTypeDescription.AnnotationToken>();
                this.fieldTokens = new ArrayList<LazyTypeDescription.FieldToken>();
                this.methodTokens = new ArrayList<LazyTypeDescription.MethodToken>();
                this.recordComponentTokens = new ArrayList<LazyTypeDescription.RecordComponentToken>();
                this.anonymousType = false;
                this.typeContainment = LazyTypeDescription.TypeContainment.SelfContained.INSTANCE;
                this.nestMembers = new ArrayList<String>();
                this.declaredTypes = new ArrayList<String>();
                this.permittedSubclasses = new ArrayList<String>();
            }
            
            @SuppressFBWarnings(value = { "EI_EXPOSE_REP2" }, justification = "The array is not modified by class contract.")
            @Override
            public void visit(final int classFileVersion, final int modifiers, final String internalName, @MaybeNull final String genericSignature, @MaybeNull final String superClassName, @MaybeNull final String[] interfaceName) {
                this.modifiers = (modifiers & 0xFFFF);
                this.actualModifiers = modifiers;
                this.internalName = internalName;
                this.genericSignature = genericSignature;
                this.superClassName = superClassName;
                this.interfaceName = interfaceName;
                this.classFileVersion = ClassFileVersion.ofMinorMajor(classFileVersion);
            }
            
            @Override
            public void visitOuterClass(@MaybeNull final String typeName, @MaybeNull final String methodName, final String methodDescriptor) {
                if (methodName != null && !methodName.equals("<clinit>")) {
                    this.typeContainment = new LazyTypeDescription.TypeContainment.WithinMethod(typeName, methodName, methodDescriptor);
                }
                else if (typeName != null) {
                    this.typeContainment = new LazyTypeDescription.TypeContainment.WithinType(typeName, true);
                }
            }
            
            @Override
            public void visitInnerClass(final String internalName, @MaybeNull final String outerName, @MaybeNull final String innerName, final int modifiers) {
                if (internalName.equals(this.internalName)) {
                    if (outerName != null) {
                        this.declaringTypeName = outerName;
                        if (this.typeContainment.isSelfContained()) {
                            this.typeContainment = new LazyTypeDescription.TypeContainment.WithinType(outerName, false);
                        }
                    }
                    if (innerName == null && !this.typeContainment.isSelfContained()) {
                        this.anonymousType = true;
                    }
                    this.modifiers = (modifiers & 0xFFFF);
                }
                else if (outerName != null && innerName != null && outerName.equals(this.internalName)) {
                    this.declaredTypes.add("L" + internalName + ";");
                }
            }
            
            @Override
            public AnnotationVisitor visitTypeAnnotation(final int rawTypeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                final TypeReference typeReference = new TypeReference(rawTypeReference);
                AnnotationRegistrant annotationRegistrant = null;
                switch (typeReference.getSort()) {
                    case 16: {
                        annotationRegistrant = new AnnotationRegistrant.ForTypeVariable.WithIndex(descriptor, typePath, typeReference.getSuperTypeIndex(), this.superTypeAnnotationTokens);
                        break;
                    }
                    case 0: {
                        annotationRegistrant = new AnnotationRegistrant.ForTypeVariable.WithIndex(descriptor, typePath, typeReference.getTypeParameterIndex(), this.typeVariableAnnotationTokens);
                        break;
                    }
                    case 17: {
                        annotationRegistrant = new AnnotationRegistrant.ForTypeVariable.WithIndex.DoubleIndexed(descriptor, typePath, typeReference.getTypeParameterBoundIndex(), typeReference.getTypeParameterIndex(), this.typeVariableBoundsAnnotationTokens);
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("Unexpected type reference: " + typeReference.getSort());
                    }
                }
                return new AnnotationExtractor(annotationRegistrant, new ComponentTypeLocator.ForAnnotationProperty(Default.this, descriptor));
            }
            
            @Override
            public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                return new AnnotationExtractor(descriptor, this.annotationTokens, new ComponentTypeLocator.ForAnnotationProperty(Default.this, descriptor));
            }
            
            @Override
            public FieldVisitor visitField(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String genericSignature, @MaybeNull final Object value) {
                return new FieldExtractor(modifiers & 0xFFFF, internalName, descriptor, genericSignature);
            }
            
            @MaybeNull
            @Override
            public MethodVisitor visitMethod(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String genericSignature, @MaybeNull final String[] exceptionName) {
                return internalName.equals("<clinit>") ? Default.IGNORE_METHOD : new MethodExtractor(modifiers & 0xFFFF, internalName, descriptor, genericSignature, exceptionName);
            }
            
            @Override
            public void visitNestHost(final String nestHost) {
                this.nestHost = nestHost;
            }
            
            @Override
            public void visitNestMember(final String nestMember) {
                this.nestMembers.add(nestMember);
            }
            
            @Override
            public RecordComponentVisitor visitRecordComponent(final String name, final String descriptor, @MaybeNull final String signature) {
                return new RecordComponentExtractor(name, descriptor, signature);
            }
            
            @Override
            public void visitPermittedSubclass(final String permittedSubclass) {
                this.permittedSubclasses.add(permittedSubclass);
            }
            
            protected TypeDescription toTypeDescription() {
                if (this.internalName == null || this.classFileVersion == null) {
                    throw new IllegalStateException("Internal name or class file version were not set");
                }
                final Map<String, List<LazyTypeDescription.AnnotationToken>> superClassAnnotationTokens = this.superTypeAnnotationTokens.remove(-1);
                return new LazyTypeDescription(Default.this, this.actualModifiers, this.modifiers, this.internalName, this.superClassName, this.interfaceName, this.genericSignature, this.typeContainment, this.declaringTypeName, this.declaredTypes, this.anonymousType, this.nestHost, this.nestMembers, (superClassAnnotationTokens == null) ? Collections.emptyMap() : superClassAnnotationTokens, this.superTypeAnnotationTokens, this.typeVariableAnnotationTokens, this.typeVariableBoundsAnnotationTokens, this.annotationTokens, this.fieldTokens, this.methodTokens, this.recordComponentTokens, this.permittedSubclasses, this.classFileVersion);
            }
            
            protected class AnnotationExtractor extends AnnotationVisitor
            {
                private final AnnotationRegistrant annotationRegistrant;
                private final ComponentTypeLocator componentTypeLocator;
                
                protected AnnotationExtractor(final TypeExtractor this$1, final String descriptor, final List<LazyTypeDescription.AnnotationToken> annotationTokens, final ComponentTypeLocator componentTypeLocator) {
                    this(this$1, new AnnotationRegistrant.ForByteCodeElement(descriptor, annotationTokens), componentTypeLocator);
                }
                
                protected AnnotationExtractor(final TypeExtractor this$1, final String descriptor, final int index, final Map<Integer, List<LazyTypeDescription.AnnotationToken>> annotationTokens, final ComponentTypeLocator componentTypeLocator) {
                    this(this$1, new AnnotationRegistrant.ForByteCodeElement.WithIndex(descriptor, index, annotationTokens), componentTypeLocator);
                }
                
                protected AnnotationExtractor(final AnnotationRegistrant annotationRegistrant, final ComponentTypeLocator componentTypeLocator) {
                    super(OpenedClassReader.ASM_API);
                    this.annotationRegistrant = annotationRegistrant;
                    this.componentTypeLocator = componentTypeLocator;
                }
                
                @Override
                public void visit(final String name, final Object value) {
                    if (value instanceof Type) {
                        final Type type = (Type)value;
                        this.annotationRegistrant.register(name, new LazyTypeDescription.LazyAnnotationValue.ForTypeValue((TypePool)Default.this, (type.getSort() == 9) ? type.getInternalName().replace('/', '.') : type.getClassName()));
                    }
                    else {
                        this.annotationRegistrant.register(name, AnnotationValue.ForConstant.of(value));
                    }
                }
                
                @Override
                public void visitEnum(final String name, final String descriptor, final String value) {
                    this.annotationRegistrant.register(name, new LazyTypeDescription.LazyAnnotationValue.ForEnumerationValue((TypePool)Default.this, descriptor.substring(1, descriptor.length() - 1).replace('/', '.'), value));
                }
                
                @Override
                public AnnotationVisitor visitAnnotation(final String name, final String descriptor) {
                    return new AnnotationExtractor(new AnnotationLookup(descriptor, name), new ComponentTypeLocator.ForAnnotationProperty(Default.this, descriptor));
                }
                
                @Override
                public AnnotationVisitor visitArray(final String name) {
                    return new AnnotationExtractor(new ArrayLookup(name, this.componentTypeLocator.bind(name)), ComponentTypeLocator.Illegal.INSTANCE);
                }
                
                @Override
                public void visitEnd() {
                    this.annotationRegistrant.onComplete();
                }
                
                protected class ArrayLookup implements AnnotationRegistrant
                {
                    private final String name;
                    private final ComponentTypeReference componentTypeReference;
                    private final List<AnnotationValue<?, ?>> values;
                    
                    private ArrayLookup(final String name, final ComponentTypeReference componentTypeReference) {
                        this.name = name;
                        this.componentTypeReference = componentTypeReference;
                        this.values = new ArrayList<AnnotationValue<?, ?>>();
                    }
                    
                    public void register(final String ignored, final AnnotationValue<?, ?> annotationValue) {
                        this.values.add(annotationValue);
                    }
                    
                    public void onComplete() {
                        AnnotationExtractor.this.annotationRegistrant.register(this.name, new LazyTypeDescription.LazyAnnotationValue.ForArray((TypePool)Default.this, this.componentTypeReference, (List)this.values));
                    }
                }
                
                protected class AnnotationLookup implements AnnotationRegistrant
                {
                    private final String descriptor;
                    private final String name;
                    private final Map<String, AnnotationValue<?, ?>> values;
                    
                    protected AnnotationLookup(final String descriptor, final String name) {
                        this.descriptor = descriptor;
                        this.name = name;
                        this.values = new HashMap<String, AnnotationValue<?, ?>>();
                    }
                    
                    public void register(final String name, final AnnotationValue<?, ?> annotationValue) {
                        this.values.put(name, annotationValue);
                    }
                    
                    public void onComplete() {
                        AnnotationExtractor.this.annotationRegistrant.register(this.name, new LazyTypeDescription.LazyAnnotationValue.ForAnnotationValue((TypePool)Default.this, new LazyTypeDescription.AnnotationToken(this.descriptor, this.values)));
                    }
                }
            }
            
            protected class FieldExtractor extends FieldVisitor
            {
                private final int modifiers;
                private final String internalName;
                private final String descriptor;
                @MaybeNull
                private final String genericSignature;
                private final Map<String, List<LazyTypeDescription.AnnotationToken>> typeAnnotationTokens;
                private final List<LazyTypeDescription.AnnotationToken> annotationTokens;
                
                protected FieldExtractor(final int modifiers, final String internalName, @MaybeNull final String descriptor, final String genericSignature) {
                    super(OpenedClassReader.ASM_API);
                    this.modifiers = modifiers;
                    this.internalName = internalName;
                    this.descriptor = descriptor;
                    this.genericSignature = genericSignature;
                    this.typeAnnotationTokens = new HashMap<String, List<LazyTypeDescription.AnnotationToken>>();
                    this.annotationTokens = new ArrayList<LazyTypeDescription.AnnotationToken>();
                }
                
                @MaybeNull
                @Override
                public AnnotationVisitor visitTypeAnnotation(final int rawTypeReference, @MaybeNull final TypePath typePath, final String descriptor, final boolean visible) {
                    final TypeReference typeReference = new TypeReference(rawTypeReference);
                    switch (typeReference.getSort()) {
                        case 19: {
                            final AnnotationRegistrant annotationRegistrant = new AnnotationRegistrant.ForTypeVariable(descriptor, typePath, this.typeAnnotationTokens);
                            return new AnnotationExtractor(annotationRegistrant, new ComponentTypeLocator.ForAnnotationProperty(Default.this, descriptor));
                        }
                        default: {
                            throw new IllegalStateException("Unexpected type reference on field: " + typeReference.getSort());
                        }
                    }
                }
                
                @Override
                public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                    return new AnnotationExtractor(descriptor, this.annotationTokens, new ComponentTypeLocator.ForAnnotationProperty(Default.this, descriptor));
                }
                
                @Override
                public void visitEnd() {
                    TypeExtractor.this.fieldTokens.add(new LazyTypeDescription.FieldToken(this.internalName, this.modifiers, this.descriptor, this.genericSignature, this.typeAnnotationTokens, this.annotationTokens));
                }
            }
            
            protected class MethodExtractor extends MethodVisitor implements AnnotationRegistrant
            {
                private final int modifiers;
                private final String internalName;
                private final String descriptor;
                @MaybeNull
                private final String genericSignature;
                @MaybeNull
                private final String[] exceptionName;
                private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> typeVariableAnnotationTokens;
                private final Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> typeVariableBoundAnnotationTokens;
                private final Map<String, List<LazyTypeDescription.AnnotationToken>> returnTypeAnnotationTokens;
                private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> parameterTypeAnnotationTokens;
                private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> exceptionTypeAnnotationTokens;
                private final Map<String, List<LazyTypeDescription.AnnotationToken>> receiverTypeAnnotationTokens;
                private final List<LazyTypeDescription.AnnotationToken> annotationTokens;
                private final Map<Integer, List<LazyTypeDescription.AnnotationToken>> parameterAnnotationTokens;
                private final List<LazyTypeDescription.MethodToken.ParameterToken> parameterTokens;
                private final ParameterBag legacyParameterBag;
                @MaybeNull
                private Label firstLabel;
                private int visibleParameterShift;
                private int invisibleParameterShift;
                @MaybeNull
                private AnnotationValue<?, ?> defaultValue;
                
                protected MethodExtractor(final int modifiers, final String internalName, @MaybeNull final String descriptor, @MaybeNull final String genericSignature, final String[] exceptionName) {
                    super(OpenedClassReader.ASM_API);
                    this.modifiers = modifiers;
                    this.internalName = internalName;
                    this.descriptor = descriptor;
                    this.genericSignature = genericSignature;
                    this.exceptionName = exceptionName;
                    this.typeVariableAnnotationTokens = new HashMap<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>();
                    this.typeVariableBoundAnnotationTokens = new HashMap<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>>();
                    this.returnTypeAnnotationTokens = new HashMap<String, List<LazyTypeDescription.AnnotationToken>>();
                    this.parameterTypeAnnotationTokens = new HashMap<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>();
                    this.exceptionTypeAnnotationTokens = new HashMap<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>();
                    this.receiverTypeAnnotationTokens = new HashMap<String, List<LazyTypeDescription.AnnotationToken>>();
                    this.annotationTokens = new ArrayList<LazyTypeDescription.AnnotationToken>();
                    this.parameterAnnotationTokens = new HashMap<Integer, List<LazyTypeDescription.AnnotationToken>>();
                    this.parameterTokens = new ArrayList<LazyTypeDescription.MethodToken.ParameterToken>();
                    this.legacyParameterBag = new ParameterBag(Type.getMethodType(descriptor).getArgumentTypes());
                }
                
                @MaybeNull
                @Override
                public AnnotationVisitor visitTypeAnnotation(final int rawTypeReference, final TypePath typePath, final String descriptor, final boolean visible) {
                    final TypeReference typeReference = new TypeReference(rawTypeReference);
                    AnnotationRegistrant annotationRegistrant = null;
                    switch (typeReference.getSort()) {
                        case 1: {
                            annotationRegistrant = new ForTypeVariable.WithIndex(descriptor, typePath, typeReference.getTypeParameterIndex(), this.typeVariableAnnotationTokens);
                            break;
                        }
                        case 18: {
                            annotationRegistrant = new ForTypeVariable.WithIndex.DoubleIndexed(descriptor, typePath, typeReference.getTypeParameterBoundIndex(), typeReference.getTypeParameterIndex(), this.typeVariableBoundAnnotationTokens);
                            break;
                        }
                        case 20: {
                            annotationRegistrant = new ForTypeVariable(descriptor, typePath, this.returnTypeAnnotationTokens);
                            break;
                        }
                        case 22: {
                            annotationRegistrant = new ForTypeVariable.WithIndex(descriptor, typePath, typeReference.getFormalParameterIndex(), this.parameterTypeAnnotationTokens);
                            break;
                        }
                        case 23: {
                            annotationRegistrant = new ForTypeVariable.WithIndex(descriptor, typePath, typeReference.getExceptionIndex(), this.exceptionTypeAnnotationTokens);
                            break;
                        }
                        case 21: {
                            annotationRegistrant = new ForTypeVariable(descriptor, typePath, this.receiverTypeAnnotationTokens);
                            break;
                        }
                        case 16:
                        case 19: {
                            return null;
                        }
                        default: {
                            throw new IllegalStateException("Unexpected type reference on method: " + typeReference.getSort());
                        }
                    }
                    return new AnnotationExtractor(annotationRegistrant, new ComponentTypeLocator.ForAnnotationProperty(Default.this, descriptor));
                }
                
                @Override
                public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                    return new AnnotationExtractor(descriptor, this.annotationTokens, new ComponentTypeLocator.ForAnnotationProperty(Default.this, descriptor));
                }
                
                @Override
                public void visitAnnotableParameterCount(final int count, final boolean visible) {
                    if (visible) {
                        this.visibleParameterShift = Type.getMethodType(this.descriptor).getArgumentTypes().length - count;
                    }
                    else {
                        this.invisibleParameterShift = Type.getMethodType(this.descriptor).getArgumentTypes().length - count;
                    }
                }
                
                @Override
                public AnnotationVisitor visitParameterAnnotation(final int index, final String descriptor, final boolean visible) {
                    return new AnnotationExtractor(descriptor, index + (visible ? this.visibleParameterShift : this.invisibleParameterShift), this.parameterAnnotationTokens, new ComponentTypeLocator.ForAnnotationProperty(Default.this, descriptor));
                }
                
                @Override
                public void visitLabel(final Label label) {
                    if (Default.this.readerMode.isExtended() && this.firstLabel == null) {
                        this.firstLabel = label;
                    }
                }
                
                @Override
                public void visitLocalVariable(final String name, final String descriptor, final String signature, final Label start, final Label end, final int offset) {
                    if (Default.this.readerMode.isExtended() && start == this.firstLabel) {
                        this.legacyParameterBag.register(offset, name);
                    }
                }
                
                @Override
                public void visitParameter(final String name, final int modifiers) {
                    this.parameterTokens.add(new LazyTypeDescription.MethodToken.ParameterToken(name, modifiers));
                }
                
                @Override
                public AnnotationVisitor visitAnnotationDefault() {
                    return new AnnotationExtractor(this, new ComponentTypeLocator.ForArrayType(this.descriptor));
                }
                
                public void register(final String ignored, final AnnotationValue<?, ?> annotationValue) {
                    this.defaultValue = annotationValue;
                }
                
                public void onComplete() {
                }
                
                @Override
                public void visitEnd() {
                    TypeExtractor.this.methodTokens.add(new LazyTypeDescription.MethodToken(this.internalName, this.modifiers, this.descriptor, this.genericSignature, this.exceptionName, this.typeVariableAnnotationTokens, this.typeVariableBoundAnnotationTokens, this.returnTypeAnnotationTokens, this.parameterTypeAnnotationTokens, this.exceptionTypeAnnotationTokens, this.receiverTypeAnnotationTokens, this.annotationTokens, this.parameterAnnotationTokens, this.parameterTokens.isEmpty() ? this.legacyParameterBag.resolve((this.modifiers & 0x8) != 0x0) : this.parameterTokens, this.defaultValue));
                }
            }
            
            protected class RecordComponentExtractor extends RecordComponentVisitor
            {
                private final String name;
                private final String descriptor;
                @MaybeNull
                private final String genericSignature;
                private final Map<String, List<LazyTypeDescription.AnnotationToken>> typeAnnotationTokens;
                private final List<LazyTypeDescription.AnnotationToken> annotationTokens;
                
                protected RecordComponentExtractor(final String name, @MaybeNull final String descriptor, final String genericSignature) {
                    super(OpenedClassReader.ASM_API);
                    this.name = name;
                    this.descriptor = descriptor;
                    this.genericSignature = genericSignature;
                    this.typeAnnotationTokens = new HashMap<String, List<LazyTypeDescription.AnnotationToken>>();
                    this.annotationTokens = new ArrayList<LazyTypeDescription.AnnotationToken>();
                }
                
                @Override
                public AnnotationVisitor visitTypeAnnotation(final int rawTypeReference, final TypePath typePath, final String descriptor, final boolean visible) {
                    final TypeReference typeReference = new TypeReference(rawTypeReference);
                    switch (typeReference.getSort()) {
                        case 19: {
                            final AnnotationRegistrant annotationRegistrant = new AnnotationRegistrant.ForTypeVariable(descriptor, typePath, this.typeAnnotationTokens);
                            return new AnnotationExtractor(annotationRegistrant, new ComponentTypeLocator.ForAnnotationProperty(Default.this, descriptor));
                        }
                        default: {
                            throw new IllegalStateException("Unexpected type reference on record component: " + typeReference.getSort());
                        }
                    }
                }
                
                @Override
                public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
                    return new AnnotationExtractor(descriptor, this.annotationTokens, new ComponentTypeLocator.ForAnnotationProperty(Default.this, descriptor));
                }
                
                @Override
                public void visitEnd() {
                    TypeExtractor.this.recordComponentTokens.add(new LazyTypeDescription.RecordComponentToken(this.name, this.descriptor, this.genericSignature, this.typeAnnotationTokens, this.annotationTokens));
                }
            }
        }
        
        protected interface GenericTypeRegistrant
        {
            void register(final LazyTypeDescription.GenericTypeToken p0);
            
            public static class RejectingSignatureVisitor extends SignatureVisitor
            {
                private static final String MESSAGE = "Unexpected token in generic signature";
                
                public RejectingSignatureVisitor() {
                    super(OpenedClassReader.ASM_API);
                }
                
                @Override
                public void visitFormalTypeParameter(final String name) {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public SignatureVisitor visitClassBound() {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public SignatureVisitor visitInterfaceBound() {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public SignatureVisitor visitSuperclass() {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public SignatureVisitor visitInterface() {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public SignatureVisitor visitParameterType() {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public SignatureVisitor visitReturnType() {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public SignatureVisitor visitExceptionType() {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public void visitBaseType(final char descriptor) {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public void visitTypeVariable(final String name) {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public SignatureVisitor visitArrayType() {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public void visitClassType(final String name) {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public void visitInnerClassType(final String name) {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public void visitTypeArgument() {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public SignatureVisitor visitTypeArgument(final char wildcard) {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
                
                @Override
                public void visitEnd() {
                    throw new IllegalStateException("Unexpected token in generic signature");
                }
            }
        }
        
        protected interface AnnotationRegistrant
        {
            void register(final String p0, final AnnotationValue<?, ?> p1);
            
            void onComplete();
            
            public abstract static class AbstractBase implements AnnotationRegistrant
            {
                private final String descriptor;
                private final Map<String, AnnotationValue<?, ?>> values;
                
                protected AbstractBase(final String descriptor) {
                    this.descriptor = descriptor;
                    this.values = new HashMap<String, AnnotationValue<?, ?>>();
                }
                
                public void register(final String name, final AnnotationValue<?, ?> annotationValue) {
                    this.values.put(name, annotationValue);
                }
                
                public void onComplete() {
                    this.getTokens().add(new LazyTypeDescription.AnnotationToken(this.descriptor, this.values));
                }
                
                protected abstract List<LazyTypeDescription.AnnotationToken> getTokens();
                
                protected abstract static class ForTypeVariable extends AbstractBase
                {
                    private final String typePath;
                    
                    protected ForTypeVariable(final String descriptor, @MaybeNull final TypePath typePath) {
                        super(descriptor);
                        this.typePath = ((typePath == null) ? "" : typePath.toString());
                    }
                    
                    @Override
                    protected List<LazyTypeDescription.AnnotationToken> getTokens() {
                        final Map<String, List<LazyTypeDescription.AnnotationToken>> pathMap = this.getPathMap();
                        List<LazyTypeDescription.AnnotationToken> tokens = pathMap.get(this.typePath);
                        if (tokens == null) {
                            tokens = new ArrayList<LazyTypeDescription.AnnotationToken>();
                            pathMap.put(this.typePath, tokens);
                        }
                        return tokens;
                    }
                    
                    protected abstract Map<String, List<LazyTypeDescription.AnnotationToken>> getPathMap();
                    
                    protected abstract static class WithIndex extends ForTypeVariable
                    {
                        private final int index;
                        
                        protected WithIndex(final String descriptor, @MaybeNull final TypePath typePath, final int index) {
                            super(descriptor, typePath);
                            this.index = index;
                        }
                        
                        @Override
                        protected Map<String, List<LazyTypeDescription.AnnotationToken>> getPathMap() {
                            final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> indexedPathMap = this.getIndexedPathMap();
                            Map<String, List<LazyTypeDescription.AnnotationToken>> pathMap = indexedPathMap.get(this.index);
                            if (pathMap == null) {
                                pathMap = new HashMap<String, List<LazyTypeDescription.AnnotationToken>>();
                                indexedPathMap.put(this.index, pathMap);
                            }
                            return pathMap;
                        }
                        
                        protected abstract Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> getIndexedPathMap();
                        
                        protected abstract static class DoubleIndexed extends WithIndex
                        {
                            private final int preIndex;
                            
                            protected DoubleIndexed(final String descriptor, @MaybeNull final TypePath typePath, final int index, final int preIndex) {
                                super(descriptor, typePath, index);
                                this.preIndex = preIndex;
                            }
                            
                            @Override
                            protected Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> getIndexedPathMap() {
                                final Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> doubleIndexPathMap = this.getDoubleIndexedPathMap();
                                Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> indexedPathMap = doubleIndexPathMap.get(this.preIndex);
                                if (indexedPathMap == null) {
                                    indexedPathMap = new HashMap<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>();
                                    doubleIndexPathMap.put(this.preIndex, indexedPathMap);
                                }
                                return indexedPathMap;
                            }
                            
                            protected abstract Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> getDoubleIndexedPathMap();
                        }
                    }
                }
            }
            
            public static class ForByteCodeElement extends AbstractBase
            {
                private final List<LazyTypeDescription.AnnotationToken> annotationTokens;
                
                protected ForByteCodeElement(final String descriptor, final List<LazyTypeDescription.AnnotationToken> annotationTokens) {
                    super(descriptor);
                    this.annotationTokens = annotationTokens;
                }
                
                @Override
                protected List<LazyTypeDescription.AnnotationToken> getTokens() {
                    return this.annotationTokens;
                }
                
                public static class WithIndex extends AbstractBase
                {
                    private final int index;
                    private final Map<Integer, List<LazyTypeDescription.AnnotationToken>> annotationTokens;
                    
                    protected WithIndex(final String descriptor, final int index, final Map<Integer, List<LazyTypeDescription.AnnotationToken>> annotationTokens) {
                        super(descriptor);
                        this.index = index;
                        this.annotationTokens = annotationTokens;
                    }
                    
                    @Override
                    protected List<LazyTypeDescription.AnnotationToken> getTokens() {
                        List<LazyTypeDescription.AnnotationToken> annotationTokens = this.annotationTokens.get(this.index);
                        if (annotationTokens == null) {
                            annotationTokens = new ArrayList<LazyTypeDescription.AnnotationToken>();
                            this.annotationTokens.put(this.index, annotationTokens);
                        }
                        return annotationTokens;
                    }
                }
            }
            
            public static class ForTypeVariable extends AbstractBase.ForTypeVariable
            {
                private final Map<String, List<LazyTypeDescription.AnnotationToken>> pathMap;
                
                protected ForTypeVariable(final String descriptor, @MaybeNull final TypePath typePath, final Map<String, List<LazyTypeDescription.AnnotationToken>> pathMap) {
                    super(descriptor, typePath);
                    this.pathMap = pathMap;
                }
                
                @Override
                protected Map<String, List<LazyTypeDescription.AnnotationToken>> getPathMap() {
                    return this.pathMap;
                }
                
                public static class WithIndex extends AbstractBase.ForTypeVariable.WithIndex
                {
                    private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> indexedPathMap;
                    
                    protected WithIndex(final String descriptor, @MaybeNull final TypePath typePath, final int index, final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> indexedPathMap) {
                        super(descriptor, typePath, index);
                        this.indexedPathMap = indexedPathMap;
                    }
                    
                    @Override
                    protected Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> getIndexedPathMap() {
                        return this.indexedPathMap;
                    }
                    
                    public static class DoubleIndexed extends AbstractBase.ForTypeVariable.WithIndex.DoubleIndexed
                    {
                        private final Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> doubleIndexedPathMap;
                        
                        protected DoubleIndexed(final String descriptor, @MaybeNull final TypePath typePath, final int index, final int preIndex, final Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> doubleIndexedPathMap) {
                            super(descriptor, typePath, index, preIndex);
                            this.doubleIndexedPathMap = doubleIndexedPathMap;
                        }
                        
                        @Override
                        protected Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> getDoubleIndexedPathMap() {
                            return this.doubleIndexedPathMap;
                        }
                    }
                }
            }
        }
        
        protected interface ComponentTypeLocator
        {
            ComponentTypeReference bind(final String p0);
            
            public enum Illegal implements ComponentTypeLocator
            {
                INSTANCE;
                
                public ComponentTypeReference bind(final String name) {
                    throw new IllegalStateException("Unexpected lookup of component type for " + name);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForAnnotationProperty implements ComponentTypeLocator
            {
                private final TypePool typePool;
                private final String annotationName;
                
                public ForAnnotationProperty(final TypePool typePool, final String annotationDescriptor) {
                    this.typePool = typePool;
                    this.annotationName = annotationDescriptor.substring(1, annotationDescriptor.length() - 1).replace('/', '.');
                }
                
                public ComponentTypeReference bind(final String name) {
                    return new Bound(name);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.annotationName.equals(((ForAnnotationProperty)o).annotationName) && this.typePool.equals(((ForAnnotationProperty)o).typePool));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.typePool.hashCode()) * 31 + this.annotationName.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class Bound implements ComponentTypeReference
                {
                    private final String name;
                    final /* synthetic */ ForAnnotationProperty this$0;
                    
                    protected Bound(final String name) {
                        this.name = name;
                    }
                    
                    @MaybeNull
                    public String resolve() {
                        final TypeDescription componentType = ((MethodDescription.InDefinedShape)ForAnnotationProperty.this.typePool.describe(ForAnnotationProperty.this.annotationName).resolve().getDeclaredMethods().filter(ElementMatchers.named(this.name)).getOnly()).getReturnType().asErasure().getComponentType();
                        return (componentType == null) ? Bound.NO_ARRAY : componentType.getName();
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((Bound)o).name) && ForAnnotationProperty.this.equals(((Bound)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + ForAnnotationProperty.this.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForArrayType implements ComponentTypeLocator, ComponentTypeReference
            {
                private final String componentType;
                
                public ForArrayType(final String methodDescriptor) {
                    final String arrayType = Type.getMethodType(methodDescriptor).getReturnType().getClassName();
                    this.componentType = arrayType.substring(0, arrayType.length() - 2);
                }
                
                public ComponentTypeReference bind(final String name) {
                    return this;
                }
                
                public String resolve() {
                    return this.componentType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.componentType.equals(((ForArrayType)o).componentType));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.componentType.hashCode();
                }
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class LazyFacade extends AbstractBase
    {
        private final TypePool typePool;
        
        public LazyFacade(final TypePool typePool) {
            super(CacheProvider.NoOp.INSTANCE);
            this.typePool = typePool;
        }
        
        @Override
        protected Resolution doDescribe(final String name) {
            return new LazyResolution(this.typePool, name);
        }
        
        @Override
        public void clear() {
            this.typePool.clear();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typePool.equals(((LazyFacade)o).typePool)));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.typePool.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class LazyResolution implements Resolution
        {
            private final TypePool typePool;
            private final String name;
            
            protected LazyResolution(final TypePool typePool, final String name) {
                this.typePool = typePool;
                this.name = name;
            }
            
            public boolean isResolved() {
                return this.typePool.describe(this.name).isResolved();
            }
            
            public TypeDescription resolve() {
                return new LazyTypeDescription(this.typePool, this.name);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((LazyResolution)o).name) && this.typePool.equals(((LazyResolution)o).typePool));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.typePool.hashCode()) * 31 + this.name.hashCode();
            }
        }
        
        protected static class LazyTypeDescription extends WithDelegation
        {
            private final TypePool typePool;
            private final String name;
            private transient /* synthetic */ TypeDescription delegate;
            
            protected LazyTypeDescription(final TypePool typePool, final String name) {
                this.typePool = typePool;
                this.name = name;
            }
            
            public String getName() {
                return this.name;
            }
            
            @CachedReturnPlugin.Enhance("delegate")
            @Override
            protected TypeDescription delegate() {
                TypeDescription delegate = (this.delegate != null) ? null : this.typePool.describe(this.name).resolve();
                if (delegate == null) {
                    delegate = this.delegate;
                }
                else {
                    this.delegate = delegate;
                }
                return delegate;
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ClassLoading extends Hierarchical
    {
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final ClassLoader classLoader;
        
        public ClassLoading(final CacheProvider cacheProvider, final TypePool parent, @MaybeNull final ClassLoader classLoader) {
            super(cacheProvider, parent);
            this.classLoader = classLoader;
        }
        
        public static TypePool of(@MaybeNull final ClassLoader classLoader) {
            return of(classLoader, Empty.INSTANCE);
        }
        
        public static TypePool of(@MaybeNull final ClassLoader classLoader, final TypePool parent) {
            return new ClassLoading(new CacheProvider.Simple(), parent, classLoader);
        }
        
        public static TypePool ofSystemLoader() {
            return of(ClassLoader.getSystemClassLoader());
        }
        
        public static TypePool ofPlatformLoader() {
            return of(ClassLoader.getSystemClassLoader().getParent());
        }
        
        public static TypePool ofBootLoader() {
            return of(ClassLoadingStrategy.BOOTSTRAP_LOADER);
        }
        
        @Override
        protected Resolution doDescribe(final String name) {
            try {
                return new Resolution.Simple(TypeDescription.ForLoadedType.of(Class.forName(name, false, this.classLoader)));
            }
            catch (final ClassNotFoundException ignored) {
                return new Resolution.Illegal(name);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            if (!super.equals(o)) {
                return false;
            }
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (this.getClass() != o.getClass()) {
                return false;
            }
            final ClassLoader classLoader = this.classLoader;
            final ClassLoader classLoader2 = ((ClassLoading)o).classLoader;
            final ClassLoader classLoader4;
            final ClassLoader classLoader3 = classLoader4 = classLoader;
            if (classLoader2 != null) {
                if (classLoader4 != null) {
                    if (!classLoader3.equals(classLoader2)) {
                        return false;
                    }
                    return true;
                }
            }
            else if (classLoader4 == null) {
                return true;
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            final int n = super.hashCode() * 31;
            final ClassLoader classLoader = this.classLoader;
            if (classLoader != null) {
                final int n2 = n + classLoader.hashCode();
            }
            return n;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Explicit extends Hierarchical
    {
        private final Map<String, TypeDescription> types;
        
        public Explicit(final Map<String, TypeDescription> types) {
            this(Empty.INSTANCE, types);
        }
        
        public Explicit(final TypePool parent, final Map<String, TypeDescription> types) {
            super(CacheProvider.NoOp.INSTANCE, parent);
            this.types = types;
        }
        
        public static TypePool wrap(final TypeDescription instrumentedType, final List<? extends DynamicType> auxiliaryTypes, final TypePool typePool) {
            final Map<String, TypeDescription> typeDescriptions = new HashMap<String, TypeDescription>();
            typeDescriptions.put(instrumentedType.getName(), instrumentedType);
            for (final DynamicType auxiliaryType : auxiliaryTypes) {
                for (final TypeDescription typeDescription : auxiliaryType.getAllTypes().keySet()) {
                    typeDescriptions.put(typeDescription.getName(), typeDescription);
                }
            }
            return new Explicit(typePool, typeDescriptions);
        }
        
        @Override
        protected Resolution doDescribe(final String name) {
            final TypeDescription typeDescription = this.types.get(name);
            return (typeDescription == null) ? new Resolution.Illegal(name) : new Resolution.Simple(typeDescription);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.types.equals(((Explicit)o).types)));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.types.hashCode();
        }
    }
    
    public interface Resolution
    {
        boolean isResolved();
        
        TypeDescription resolve();
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Simple implements Resolution
        {
            private final TypeDescription typeDescription;
            
            public Simple(final TypeDescription typeDescription) {
                this.typeDescription = typeDescription;
            }
            
            public boolean isResolved() {
                return true;
            }
            
            public TypeDescription resolve() {
                return this.typeDescription;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Simple)o).typeDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Illegal implements Resolution
        {
            private final String name;
            
            public Illegal(final String name) {
                this.name = name;
            }
            
            public boolean isResolved() {
                return false;
            }
            
            public TypeDescription resolve() {
                throw new NoSuchTypeException(this.name);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((Illegal)o).name));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.name.hashCode();
            }
        }
        
        public static class NoSuchTypeException extends IllegalStateException
        {
            private static final long serialVersionUID = 1L;
            private final String name;
            
            public NoSuchTypeException(final String name) {
                super("Cannot resolve type description for " + name);
                this.name = name;
            }
            
            public String getName() {
                return this.name;
            }
        }
    }
}
