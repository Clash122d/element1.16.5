// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic;

import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.RecordComponentAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.MethodManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.FieldAttributeAppender;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationRetention;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.RecordComponentRegistry;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodRegistry;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldRegistry;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeWriter;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.ToStringMethod;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.EqualsMethod;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.HashCodeMethod;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.FieldAccessor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Ownership;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.FieldManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor.ContextClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.LatentMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeVariableToken;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.InjectionClassLoader;
import java.util.Arrays;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.zip.ZipEntry;
import java.util.jar.JarOutputStream;
import java.io.InputStream;
import java.util.jar.JarInputStream;
import java.io.FileInputStream;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.FileSystem;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.jar.Manifest;
import java.io.IOException;
import java.io.File;
import java.util.Map;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface DynamicType extends ClassFileLocator
{
    TypeDescription getTypeDescription();
    
    byte[] getBytes();
    
    LoadedTypeInitializer getLoadedTypeInitializer();
    
    List<? extends DynamicType> getAuxiliaries();
    
    Set<TypeDescription> getAuxiliaryTypeDescriptions();
    
    Set<TypeDescription> getAllTypeDescriptions();
    
    Map<TypeDescription, byte[]> getAuxiliaryTypes();
    
    Map<TypeDescription, byte[]> getAllTypes();
    
    Map<TypeDescription, LoadedTypeInitializer> getLoadedTypeInitializers();
    
    boolean hasAliveLoadedTypeInitializers();
    
    Map<TypeDescription, File> saveIn(final File p0) throws IOException;
    
    File inject(final File p0, final File p1) throws IOException;
    
    File inject(final File p0) throws IOException;
    
    File toJar(final File p0) throws IOException;
    
    File toJar(final File p0, final Manifest p1) throws IOException;
    
    void close();
    
    @HashCodeAndEqualsPlugin.Enhance
    public abstract static class AbstractBase implements DynamicType
    {
        private static final String CLASS_FILE_EXTENSION = ".class";
        private static final String MANIFEST_VERSION = "1.0";
        private static final String TEMP_SUFFIX = "tmp";
        
        public Resolution locate(final String name) throws IOException {
            if (this.getTypeDescription().getName().equals(name)) {
                return new Resolution.Explicit(this.getBytes());
            }
            for (final DynamicType auxiliaryType : this.getAuxiliaries()) {
                final Resolution resolution = auxiliaryType.locate(name);
                if (resolution.isResolved()) {
                    return resolution;
                }
            }
            return new Resolution.Illegal(name);
        }
        
        public void close() {
        }
        
        public Set<TypeDescription> getAuxiliaryTypeDescriptions() {
            final Set<TypeDescription> types = new LinkedHashSet<TypeDescription>();
            for (final DynamicType auxiliaryType : this.getAuxiliaries()) {
                types.addAll(auxiliaryType.getAllTypeDescriptions());
            }
            return types;
        }
        
        public Set<TypeDescription> getAllTypeDescriptions() {
            final Set<TypeDescription> types = new LinkedHashSet<TypeDescription>();
            types.add(this.getTypeDescription());
            for (final DynamicType auxiliaryType : this.getAuxiliaries()) {
                types.addAll(auxiliaryType.getAllTypeDescriptions());
            }
            return types;
        }
        
        public Map<TypeDescription, byte[]> getAllTypes() {
            final Map<TypeDescription, byte[]> allTypes = new LinkedHashMap<TypeDescription, byte[]>();
            allTypes.put(this.getTypeDescription(), this.getBytes());
            for (final DynamicType auxiliaryType : this.getAuxiliaries()) {
                allTypes.putAll(auxiliaryType.getAllTypes());
            }
            return allTypes;
        }
        
        public Map<TypeDescription, LoadedTypeInitializer> getLoadedTypeInitializers() {
            final Map<TypeDescription, LoadedTypeInitializer> classLoadingCallbacks = new HashMap<TypeDescription, LoadedTypeInitializer>();
            for (final DynamicType auxiliaryType : this.getAuxiliaries()) {
                classLoadingCallbacks.putAll(auxiliaryType.getLoadedTypeInitializers());
            }
            classLoadingCallbacks.put(this.getTypeDescription(), this.getLoadedTypeInitializer());
            return classLoadingCallbacks;
        }
        
        public boolean hasAliveLoadedTypeInitializers() {
            if (this.getLoadedTypeInitializer().isAlive()) {
                return true;
            }
            for (final DynamicType auxiliaryType : this.getAuxiliaries()) {
                if (auxiliaryType.hasAliveLoadedTypeInitializers()) {
                    return true;
                }
            }
            return false;
        }
        
        public Map<TypeDescription, byte[]> getAuxiliaryTypes() {
            final Map<TypeDescription, byte[]> auxiliaryTypes = new HashMap<TypeDescription, byte[]>();
            for (final DynamicType auxiliaryType : this.getAuxiliaries()) {
                auxiliaryTypes.put(auxiliaryType.getTypeDescription(), auxiliaryType.getBytes());
                auxiliaryTypes.putAll(auxiliaryType.getAuxiliaryTypes());
            }
            return auxiliaryTypes;
        }
        
        public Map<TypeDescription, File> saveIn(final File folder) throws IOException {
            final Map<TypeDescription, File> files = new HashMap<TypeDescription, File>();
            final File target = new File(folder, this.getTypeDescription().getName().replace('.', File.separatorChar) + ".class");
            if (target.getParentFile() != null && !target.getParentFile().isDirectory() && !target.getParentFile().mkdirs()) {
                throw new IllegalArgumentException("Could not create directory: " + target.getParentFile());
            }
            final OutputStream outputStream = new FileOutputStream(target);
            try {
                outputStream.write(this.getBytes());
            }
            finally {
                outputStream.close();
            }
            files.put(this.getTypeDescription(), target);
            for (final DynamicType auxiliaryType : this.getAuxiliaries()) {
                files.putAll(auxiliaryType.saveIn(folder));
            }
            return files;
        }
        
        public File inject(final File sourceJar, final File targetJar) throws IOException {
            return sourceJar.equals(targetJar) ? this.inject(sourceJar) : this.doInject(sourceJar, targetJar);
        }
        
        public File inject(final File jar) throws IOException {
            FileSystem.getInstance().move(this.doInject(jar, File.createTempFile(jar.getName(), "tmp")), jar);
            return jar;
        }
        
        private File doInject(final File sourceJar, final File targetJar) throws IOException {
            final JarInputStream inputStream = new JarInputStream(new FileInputStream(sourceJar));
            try {
                if (!targetJar.isFile() && !targetJar.createNewFile()) {
                    throw new IllegalArgumentException("Could not create file: " + targetJar);
                }
                final Manifest manifest = inputStream.getManifest();
                JarOutputStream jarOutputStream;
                if (manifest == null) {
                    final FileOutputStream out;
                    jarOutputStream = new JarOutputStream(out);
                    out = new FileOutputStream(targetJar);
                }
                else {
                    final FileOutputStream out2;
                    jarOutputStream = new JarOutputStream(out2, manifest);
                    out2 = new FileOutputStream(targetJar);
                }
                final JarOutputStream outputStream = jarOutputStream;
                try {
                    final Map<TypeDescription, byte[]> rawAuxiliaryTypes = this.getAuxiliaryTypes();
                    final Map<String, byte[]> files = new HashMap<String, byte[]>();
                    for (final Map.Entry<TypeDescription, byte[]> entry : rawAuxiliaryTypes.entrySet()) {
                        files.put(entry.getKey().getInternalName() + ".class", entry.getValue());
                    }
                    files.put(this.getTypeDescription().getInternalName() + ".class", this.getBytes());
                    JarEntry jarEntry;
                    while ((jarEntry = inputStream.getNextJarEntry()) != null) {
                        final byte[] replacement = files.remove(jarEntry.getName());
                        if (replacement == null) {
                            outputStream.putNextEntry(jarEntry);
                            final byte[] buffer = new byte[1024];
                            int index;
                            while ((index = inputStream.read(buffer)) != -1) {
                                outputStream.write(buffer, 0, index);
                            }
                        }
                        else {
                            outputStream.putNextEntry(new JarEntry(jarEntry.getName()));
                            outputStream.write(replacement);
                        }
                        inputStream.closeEntry();
                        outputStream.closeEntry();
                    }
                    for (final Map.Entry<String, byte[]> entry2 : files.entrySet()) {
                        outputStream.putNextEntry(new JarEntry(entry2.getKey()));
                        outputStream.write(entry2.getValue());
                        outputStream.closeEntry();
                    }
                }
                finally {
                    outputStream.close();
                }
            }
            finally {
                inputStream.close();
            }
            return targetJar;
        }
        
        public File toJar(final File file) throws IOException {
            final Manifest manifest = new Manifest();
            manifest.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0");
            return this.toJar(file, manifest);
        }
        
        public File toJar(final File file, final Manifest manifest) throws IOException {
            if (!file.isFile() && !file.createNewFile()) {
                throw new IllegalArgumentException("Could not create file: " + file);
            }
            final JarOutputStream outputStream = new JarOutputStream(new FileOutputStream(file), manifest);
            try {
                for (final Map.Entry<TypeDescription, byte[]> entry : this.getAuxiliaryTypes().entrySet()) {
                    outputStream.putNextEntry(new JarEntry(entry.getKey().getInternalName() + ".class"));
                    outputStream.write(entry.getValue());
                    outputStream.closeEntry();
                }
                outputStream.putNextEntry(new JarEntry(this.getTypeDescription().getInternalName() + ".class"));
                outputStream.write(this.getBytes());
                outputStream.closeEntry();
            }
            finally {
                outputStream.close();
            }
            return file;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass());
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Default extends AbstractBase
    {
        protected final TypeDescription typeDescription;
        protected final byte[] binaryRepresentation;
        protected final LoadedTypeInitializer loadedTypeInitializer;
        protected final List<? extends DynamicType> auxiliaryTypes;
        
        @SuppressFBWarnings(value = { "EI_EXPOSE_REP2" }, justification = "The array is not modified by class contract.")
        public Default(final TypeDescription typeDescription, final byte[] binaryRepresentation, final LoadedTypeInitializer loadedTypeInitializer, final List<? extends DynamicType> auxiliaryTypes) {
            this.typeDescription = typeDescription;
            this.binaryRepresentation = binaryRepresentation;
            this.loadedTypeInitializer = loadedTypeInitializer;
            this.auxiliaryTypes = auxiliaryTypes;
        }
        
        public TypeDescription getTypeDescription() {
            return this.typeDescription;
        }
        
        @SuppressFBWarnings(value = { "EI_EXPOSE_REP" }, justification = "The array is not modified by class contract.")
        public byte[] getBytes() {
            return this.binaryRepresentation;
        }
        
        public LoadedTypeInitializer getLoadedTypeInitializer() {
            return this.loadedTypeInitializer;
        }
        
        public List<? extends DynamicType> getAuxiliaries() {
            return this.auxiliaryTypes;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Default)o).typeDescription) && Arrays.equals(this.binaryRepresentation, ((Default)o).binaryRepresentation) && this.loadedTypeInitializer.equals(((Default)o).loadedTypeInitializer) && this.auxiliaryTypes.equals(((Default)o).auxiliaryTypes)));
        }
        
        @Override
        public int hashCode() {
            return (((super.hashCode() * 31 + this.typeDescription.hashCode()) * 31 + Arrays.hashCode(this.binaryRepresentation)) * 31 + this.loadedTypeInitializer.hashCode()) * 31 + this.auxiliaryTypes.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Unloaded<T> extends Default implements DynamicType.Unloaded<T>
        {
            private final TypeResolutionStrategy.Resolved typeResolutionStrategy;
            
            public Unloaded(final TypeDescription typeDescription, final byte[] binaryRepresentation, final LoadedTypeInitializer loadedTypeInitializer, final List<? extends DynamicType> auxiliaryTypes, final TypeResolutionStrategy.Resolved typeResolutionStrategy) {
                super(typeDescription, binaryRepresentation, loadedTypeInitializer, auxiliaryTypes);
                this.typeResolutionStrategy = typeResolutionStrategy;
            }
            
            public DynamicType.Loaded<T> load(@MaybeNull final ClassLoader classLoader) {
                if (classLoader instanceof InjectionClassLoader && !((InjectionClassLoader)classLoader).isSealed()) {
                    return this.load((InjectionClassLoader)classLoader, InjectionClassLoader.Strategy.INSTANCE);
                }
                return this.load(classLoader, ClassLoadingStrategy.Default.WRAPPER);
            }
            
            public <S extends ClassLoader> DynamicType.Loaded<T> load(@MaybeNull final S classLoader, final ClassLoadingStrategy<? super S> classLoadingStrategy) {
                return new Default.Loaded<T>(this.typeDescription, this.binaryRepresentation, this.loadedTypeInitializer, this.auxiliaryTypes, this.typeResolutionStrategy.initialize(this, classLoader, classLoadingStrategy));
            }
            
            public DynamicType.Unloaded<T> include(final DynamicType... dynamicType) {
                return this.include(Arrays.asList((DynamicType[])dynamicType));
            }
            
            public DynamicType.Unloaded<T> include(final List<? extends DynamicType> dynamicType) {
                return new Unloaded(this.typeDescription, this.binaryRepresentation, this.loadedTypeInitializer, CompoundList.of(this.auxiliaryTypes, dynamicType), this.typeResolutionStrategy);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeResolutionStrategy.equals(((Unloaded)o).typeResolutionStrategy)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.typeResolutionStrategy.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Loaded<T> extends Default implements DynamicType.Loaded<T>
        {
            private final Map<TypeDescription, Class<?>> loadedTypes;
            
            protected Loaded(final TypeDescription typeDescription, final byte[] typeByte, final LoadedTypeInitializer loadedTypeInitializer, final List<? extends DynamicType> auxiliaryTypes, final Map<TypeDescription, Class<?>> loadedTypes) {
                super(typeDescription, typeByte, loadedTypeInitializer, auxiliaryTypes);
                this.loadedTypes = loadedTypes;
            }
            
            public Class<? extends T> getLoaded() {
                return this.loadedTypes.get(this.typeDescription);
            }
            
            public Map<TypeDescription, Class<?>> getLoadedAuxiliaryTypes() {
                final Map<TypeDescription, Class<?>> loadedAuxiliaryTypes = new HashMap<TypeDescription, Class<?>>(this.loadedTypes);
                loadedAuxiliaryTypes.remove(this.typeDescription);
                return loadedAuxiliaryTypes;
            }
            
            public Map<TypeDescription, Class<?>> getAllLoaded() {
                return new HashMap<TypeDescription, Class<?>>(this.loadedTypes);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.loadedTypes.equals(((Loaded)o).loadedTypes)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.loadedTypes.hashCode();
            }
        }
    }
    
    public interface Builder<T>
    {
        Builder<T> visit(final AsmVisitorWrapper p0);
        
        Builder<T> name(final String p0);
        
        Builder<T> suffix(final String p0);
        
        Builder<T> modifiers(final ModifierContributor.ForType... p0);
        
        Builder<T> modifiers(final Collection<? extends ModifierContributor.ForType> p0);
        
        Builder<T> modifiers(final int p0);
        
        Builder<T> merge(final ModifierContributor.ForType... p0);
        
        Builder<T> merge(final Collection<? extends ModifierContributor.ForType> p0);
        
        Builder<T> topLevelType();
        
        InnerTypeDefinition.ForType<T> innerTypeOf(final Class<?> p0);
        
        InnerTypeDefinition.ForType<T> innerTypeOf(final TypeDescription p0);
        
        InnerTypeDefinition<T> innerTypeOf(final Method p0);
        
        InnerTypeDefinition<T> innerTypeOf(final Constructor<?> p0);
        
        InnerTypeDefinition<T> innerTypeOf(final MethodDescription.InDefinedShape p0);
        
        Builder<T> declaredTypes(final Class<?>... p0);
        
        Builder<T> declaredTypes(final TypeDescription... p0);
        
        Builder<T> declaredTypes(final List<? extends Class<?>> p0);
        
        Builder<T> declaredTypes(final Collection<? extends TypeDescription> p0);
        
        Builder<T> noNestMate();
        
        Builder<T> nestHost(final Class<?> p0);
        
        Builder<T> nestHost(final TypeDescription p0);
        
        Builder<T> nestMembers(final Class<?>... p0);
        
        Builder<T> nestMembers(final TypeDescription... p0);
        
        Builder<T> nestMembers(final List<? extends Class<?>> p0);
        
        Builder<T> nestMembers(final Collection<? extends TypeDescription> p0);
        
        Builder<T> permittedSubclass(final Class<?>... p0);
        
        Builder<T> permittedSubclass(final TypeDescription... p0);
        
        Builder<T> permittedSubclass(final List<? extends Class<?>> p0);
        
        Builder<T> permittedSubclass(final Collection<? extends TypeDescription> p0);
        
        Builder<T> unsealed();
        
        Builder<T> attribute(final TypeAttributeAppender p0);
        
        Builder<T> annotateType(final Annotation... p0);
        
        Builder<T> annotateType(final List<? extends Annotation> p0);
        
        Builder<T> annotateType(final AnnotationDescription... p0);
        
        Builder<T> annotateType(final Collection<? extends AnnotationDescription> p0);
        
        ImplementationDefinition.Optional<T> implement(final Type... p0);
        
        ImplementationDefinition.Optional<T> implement(final List<? extends Type> p0);
        
        ImplementationDefinition.Optional<T> implement(final TypeDefinition... p0);
        
        ImplementationDefinition.Optional<T> implement(final Collection<? extends TypeDefinition> p0);
        
        Builder<T> initializer(final ByteCodeAppender p0);
        
        Builder<T> initializer(final LoadedTypeInitializer p0);
        
        Builder<T> require(final TypeDescription p0, final byte[] p1);
        
        Builder<T> require(final TypeDescription p0, final byte[] p1, final LoadedTypeInitializer p2);
        
        Builder<T> require(final DynamicType... p0);
        
        Builder<T> require(final Collection<DynamicType> p0);
        
        TypeVariableDefinition<T> typeVariable(final String p0);
        
        TypeVariableDefinition<T> typeVariable(final String p0, final Type... p1);
        
        TypeVariableDefinition<T> typeVariable(final String p0, final List<? extends Type> p1);
        
        TypeVariableDefinition<T> typeVariable(final String p0, final TypeDefinition... p1);
        
        TypeVariableDefinition<T> typeVariable(final String p0, final Collection<? extends TypeDefinition> p1);
        
        Builder<T> transform(final ElementMatcher<? super TypeDescription.Generic> p0, final Transformer<TypeVariableToken> p1);
        
        FieldDefinition.Optional.Valuable<T> defineField(final String p0, final Type p1, final ModifierContributor.ForField... p2);
        
        FieldDefinition.Optional.Valuable<T> defineField(final String p0, final Type p1, final Collection<? extends ModifierContributor.ForField> p2);
        
        FieldDefinition.Optional.Valuable<T> defineField(final String p0, final Type p1, final int p2);
        
        FieldDefinition.Optional.Valuable<T> defineField(final String p0, final TypeDefinition p1, final ModifierContributor.ForField... p2);
        
        FieldDefinition.Optional.Valuable<T> defineField(final String p0, final TypeDefinition p1, final Collection<? extends ModifierContributor.ForField> p2);
        
        FieldDefinition.Optional.Valuable<T> defineField(final String p0, final TypeDefinition p1, final int p2);
        
        FieldDefinition.Optional.Valuable<T> define(final Field p0);
        
        FieldDefinition.Optional.Valuable<T> define(final FieldDescription p0);
        
        FieldDefinition.Optional<T> serialVersionUid(final long p0);
        
        FieldDefinition.Valuable<T> field(final ElementMatcher<? super FieldDescription> p0);
        
        FieldDefinition.Valuable<T> field(final LatentMatcher<? super FieldDescription> p0);
        
        Builder<T> ignoreAlso(final ElementMatcher<? super MethodDescription> p0);
        
        Builder<T> ignoreAlso(final LatentMatcher<? super MethodDescription> p0);
        
        MethodDefinition.ParameterDefinition.Initial<T> defineMethod(final String p0, final Type p1, final ModifierContributor.ForMethod... p2);
        
        MethodDefinition.ParameterDefinition.Initial<T> defineMethod(final String p0, final Type p1, final Collection<? extends ModifierContributor.ForMethod> p2);
        
        MethodDefinition.ParameterDefinition.Initial<T> defineMethod(final String p0, final Type p1, final int p2);
        
        MethodDefinition.ParameterDefinition.Initial<T> defineMethod(final String p0, final TypeDefinition p1, final ModifierContributor.ForMethod... p2);
        
        MethodDefinition.ParameterDefinition.Initial<T> defineMethod(final String p0, final TypeDefinition p1, final Collection<? extends ModifierContributor.ForMethod> p2);
        
        MethodDefinition.ParameterDefinition.Initial<T> defineMethod(final String p0, final TypeDefinition p1, final int p2);
        
        MethodDefinition.ParameterDefinition.Initial<T> defineConstructor(final ModifierContributor.ForMethod... p0);
        
        MethodDefinition.ParameterDefinition.Initial<T> defineConstructor(final Collection<? extends ModifierContributor.ForMethod> p0);
        
        MethodDefinition.ParameterDefinition.Initial<T> defineConstructor(final int p0);
        
        ImplementationDefinition<T> define(final Method p0);
        
        ImplementationDefinition<T> define(final Constructor<?> p0);
        
        ImplementationDefinition<T> define(final MethodDescription p0);
        
        FieldDefinition.Optional<T> defineProperty(final String p0, final Type p1);
        
        FieldDefinition.Optional<T> defineProperty(final String p0, final Type p1, final boolean p2);
        
        FieldDefinition.Optional<T> defineProperty(final String p0, final TypeDefinition p1);
        
        FieldDefinition.Optional<T> defineProperty(final String p0, final TypeDefinition p1, final boolean p2);
        
        ImplementationDefinition<T> method(final ElementMatcher<? super MethodDescription> p0);
        
        ImplementationDefinition<T> constructor(final ElementMatcher<? super MethodDescription> p0);
        
        ImplementationDefinition<T> invokable(final ElementMatcher<? super MethodDescription> p0);
        
        ImplementationDefinition<T> invokable(final LatentMatcher<? super MethodDescription> p0);
        
        Builder<T> withHashCodeEquals();
        
        Builder<T> withToString();
        
        RecordComponentDefinition.Optional<T> defineRecordComponent(final String p0, final Type p1);
        
        RecordComponentDefinition.Optional<T> defineRecordComponent(final String p0, final TypeDefinition p1);
        
        RecordComponentDefinition.Optional<T> define(final RecordComponentDescription p0);
        
        RecordComponentDefinition<T> recordComponent(final ElementMatcher<? super RecordComponentDescription> p0);
        
        RecordComponentDefinition<T> recordComponent(final LatentMatcher<? super RecordComponentDescription> p0);
        
        ContextClassVisitor wrap(final ClassVisitor p0);
        
        ContextClassVisitor wrap(final ClassVisitor p0, final int p1, final int p2);
        
        ContextClassVisitor wrap(final ClassVisitor p0, final TypePool p1);
        
        ContextClassVisitor wrap(final ClassVisitor p0, final TypePool p1, final int p2, final int p3);
        
        Unloaded<T> make();
        
        Unloaded<T> make(final TypeResolutionStrategy p0);
        
        Unloaded<T> make(final TypePool p0);
        
        Unloaded<T> make(final TypeResolutionStrategy p0, final TypePool p1);
        
        TypeDescription toTypeDescription();
        
        public abstract static class AbstractBase<S> implements Builder<S>
        {
            public InnerTypeDefinition.ForType<S> innerTypeOf(final Class<?> type) {
                return this.innerTypeOf(TypeDescription.ForLoadedType.of(type));
            }
            
            public InnerTypeDefinition<S> innerTypeOf(final Method method) {
                return this.innerTypeOf(new MethodDescription.ForLoadedMethod(method));
            }
            
            public InnerTypeDefinition<S> innerTypeOf(final Constructor<?> constructor) {
                return this.innerTypeOf(new MethodDescription.ForLoadedConstructor(constructor));
            }
            
            public Builder<S> declaredTypes(final Class<?>... type) {
                return this.declaredTypes(Arrays.asList((Class<?>[])type));
            }
            
            public Builder<S> declaredTypes(final TypeDescription... type) {
                return this.declaredTypes(Arrays.asList(type));
            }
            
            public Builder<S> declaredTypes(final List<? extends Class<?>> type) {
                return this.declaredTypes((Collection<? extends TypeDescription>)new TypeList.ForLoadedTypes(type));
            }
            
            public Builder<S> noNestMate() {
                return this.nestHost(TargetType.DESCRIPTION);
            }
            
            public Builder<S> nestHost(final Class<?> type) {
                return this.nestHost(TypeDescription.ForLoadedType.of(type));
            }
            
            public Builder<S> nestMembers(final Class<?>... type) {
                return this.nestMembers(Arrays.asList((Class<?>[])type));
            }
            
            public Builder<S> nestMembers(final TypeDescription... type) {
                return this.nestMembers(Arrays.asList(type));
            }
            
            public Builder<S> nestMembers(final List<? extends Class<?>> types) {
                return this.nestMembers((Collection<? extends TypeDescription>)new TypeList.ForLoadedTypes(types));
            }
            
            public Builder<S> permittedSubclass(final Class<?>... type) {
                return this.permittedSubclass(Arrays.asList((Class<?>[])type));
            }
            
            public Builder<S> permittedSubclass(final TypeDescription... type) {
                return this.permittedSubclass(Arrays.asList(type));
            }
            
            public Builder<S> permittedSubclass(final List<? extends Class<?>> types) {
                return this.permittedSubclass((Collection<? extends TypeDescription>)new TypeList.ForLoadedTypes(types));
            }
            
            public Builder<S> annotateType(final Annotation... annotation) {
                return this.annotateType(Arrays.asList((Annotation[])annotation));
            }
            
            public Builder<S> annotateType(final List<? extends Annotation> annotations) {
                return this.annotateType((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
            }
            
            public Builder<S> annotateType(final AnnotationDescription... annotation) {
                return this.annotateType(Arrays.asList(annotation));
            }
            
            public Builder<S> modifiers(final ModifierContributor.ForType... modifierContributor) {
                return this.modifiers(Arrays.asList(modifierContributor));
            }
            
            public Builder<S> modifiers(final Collection<? extends ModifierContributor.ForType> modifierContributors) {
                return this.modifiers(ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)modifierContributors).resolve());
            }
            
            public Builder<S> merge(final ModifierContributor.ForType... modifierContributor) {
                return this.merge(Arrays.asList(modifierContributor));
            }
            
            public ImplementationDefinition.Optional<S> implement(final Type... interfaceType) {
                return this.implement(Arrays.asList((Type[])interfaceType));
            }
            
            public ImplementationDefinition.Optional<S> implement(final List<? extends Type> interfaceTypes) {
                return this.implement((Collection<? extends TypeDefinition>)new TypeList.Generic.ForLoadedTypes(interfaceTypes));
            }
            
            public ImplementationDefinition.Optional<S> implement(final TypeDefinition... interfaceType) {
                return this.implement(Arrays.asList(interfaceType));
            }
            
            public TypeVariableDefinition<S> typeVariable(final String symbol) {
                return this.typeVariable(symbol, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class));
            }
            
            public TypeVariableDefinition<S> typeVariable(final String symbol, final Type... bound) {
                return this.typeVariable(symbol, Arrays.asList((Type[])bound));
            }
            
            public TypeVariableDefinition<S> typeVariable(final String symbol, final List<? extends Type> bounds) {
                return this.typeVariable(symbol, (Collection<? extends TypeDefinition>)new TypeList.Generic.ForLoadedTypes(bounds));
            }
            
            public TypeVariableDefinition<S> typeVariable(final String symbol, final TypeDefinition... bound) {
                return this.typeVariable(symbol, Arrays.asList(bound));
            }
            
            public RecordComponentDefinition.Optional<S> defineRecordComponent(final String name, final Type type) {
                return this.defineRecordComponent(name, TypeDefinition.Sort.describe(type));
            }
            
            public RecordComponentDefinition.Optional<S> define(final RecordComponentDescription recordComponentDescription) {
                return this.defineRecordComponent(recordComponentDescription.getActualName(), recordComponentDescription.getType());
            }
            
            public RecordComponentDefinition<S> recordComponent(final ElementMatcher<? super RecordComponentDescription> matcher) {
                return this.recordComponent(new LatentMatcher.Resolved<Object>(matcher));
            }
            
            public FieldDefinition.Optional.Valuable<S> defineField(final String name, final Type type, final ModifierContributor.ForField... modifierContributor) {
                return this.defineField(name, type, Arrays.asList(modifierContributor));
            }
            
            public FieldDefinition.Optional.Valuable<S> defineField(final String name, final Type type, final Collection<? extends ModifierContributor.ForField> modifierContributors) {
                return this.defineField(name, type, ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)modifierContributors).resolve());
            }
            
            public FieldDefinition.Optional.Valuable<S> defineField(final String name, final Type type, final int modifiers) {
                return this.defineField(name, TypeDefinition.Sort.describe(type), modifiers);
            }
            
            public FieldDefinition.Optional.Valuable<S> defineField(final String name, final TypeDefinition type, final ModifierContributor.ForField... modifierContributor) {
                return this.defineField(name, type, Arrays.asList(modifierContributor));
            }
            
            public FieldDefinition.Optional.Valuable<S> defineField(final String name, final TypeDefinition type, final Collection<? extends ModifierContributor.ForField> modifierContributors) {
                return this.defineField(name, type, ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)modifierContributors).resolve());
            }
            
            public FieldDefinition.Optional.Valuable<S> define(final Field field) {
                return this.define(new FieldDescription.ForLoadedField(field));
            }
            
            public FieldDefinition.Optional.Valuable<S> define(final FieldDescription field) {
                return this.defineField(field.getName(), field.getType(), field.getModifiers());
            }
            
            public FieldDefinition.Optional<S> serialVersionUid(final long serialVersionUid) {
                return this.defineField("serialVersionUID", Long.TYPE, Visibility.PRIVATE, FieldManifestation.FINAL, Ownership.STATIC).value(serialVersionUid);
            }
            
            public FieldDefinition.Valuable<S> field(final ElementMatcher<? super FieldDescription> matcher) {
                return this.field(new LatentMatcher.Resolved<Object>(matcher));
            }
            
            public Builder<S> ignoreAlso(final ElementMatcher<? super MethodDescription> ignoredMethods) {
                return this.ignoreAlso(new LatentMatcher.Resolved<Object>(ignoredMethods));
            }
            
            public MethodDefinition.ParameterDefinition.Initial<S> defineMethod(final String name, final Type returnType, final ModifierContributor.ForMethod... modifierContributor) {
                return this.defineMethod(name, returnType, Arrays.asList(modifierContributor));
            }
            
            public MethodDefinition.ParameterDefinition.Initial<S> defineMethod(final String name, final Type returnType, final Collection<? extends ModifierContributor.ForMethod> modifierContributors) {
                return this.defineMethod(name, returnType, ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)modifierContributors).resolve());
            }
            
            public MethodDefinition.ParameterDefinition.Initial<S> defineMethod(final String name, final Type returnType, final int modifiers) {
                return this.defineMethod(name, TypeDefinition.Sort.describe(returnType), modifiers);
            }
            
            public MethodDefinition.ParameterDefinition.Initial<S> defineMethod(final String name, final TypeDefinition returnType, final ModifierContributor.ForMethod... modifierContributor) {
                return this.defineMethod(name, returnType, Arrays.asList(modifierContributor));
            }
            
            public MethodDefinition.ParameterDefinition.Initial<S> defineMethod(final String name, final TypeDefinition returnType, final Collection<? extends ModifierContributor.ForMethod> modifierContributors) {
                return this.defineMethod(name, returnType, ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)modifierContributors).resolve());
            }
            
            public MethodDefinition.ParameterDefinition.Initial<S> defineConstructor(final ModifierContributor.ForMethod... modifierContributor) {
                return this.defineConstructor(Arrays.asList(modifierContributor));
            }
            
            public MethodDefinition.ParameterDefinition.Initial<S> defineConstructor(final Collection<? extends ModifierContributor.ForMethod> modifierContributors) {
                return this.defineConstructor(ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)modifierContributors).resolve());
            }
            
            public ImplementationDefinition<S> define(final Method method) {
                return this.define(new MethodDescription.ForLoadedMethod(method));
            }
            
            public ImplementationDefinition<S> define(final Constructor<?> constructor) {
                return this.define(new MethodDescription.ForLoadedConstructor(constructor));
            }
            
            public ImplementationDefinition<S> define(final MethodDescription methodDescription) {
                final MethodDefinition.ParameterDefinition.Initial<S> initialParameterDefinition = methodDescription.isConstructor() ? this.defineConstructor(methodDescription.getModifiers()) : this.defineMethod(methodDescription.getInternalName(), methodDescription.getReturnType(), methodDescription.getModifiers());
                final ParameterList<?> parameterList = methodDescription.getParameters();
                ExceptionDefinition<S> exceptionDefinition;
                if (parameterList.hasExplicitMetaData()) {
                    MethodDefinition.ParameterDefinition<S> parameterDefinition = initialParameterDefinition;
                    for (final ParameterDescription parameter : parameterList) {
                        parameterDefinition = parameterDefinition.withParameter(parameter.getType(), parameter.getName(), parameter.getModifiers());
                    }
                    exceptionDefinition = parameterDefinition;
                }
                else {
                    exceptionDefinition = initialParameterDefinition.withParameters(parameterList.asTypeList());
                }
                MethodDefinition.TypeVariableDefinition<S> typeVariableDefinition = exceptionDefinition.throwing(methodDescription.getExceptionTypes());
                for (final TypeDescription.Generic typeVariable : methodDescription.getTypeVariables()) {
                    typeVariableDefinition = typeVariableDefinition.typeVariable(typeVariable.getSymbol(), typeVariable.getUpperBounds());
                }
                return typeVariableDefinition;
            }
            
            public FieldDefinition.Optional<S> defineProperty(final String name, final Type type) {
                return this.defineProperty(name, TypeDefinition.Sort.describe(type));
            }
            
            public FieldDefinition.Optional<S> defineProperty(final String name, final Type type, final boolean readOnly) {
                return this.defineProperty(name, TypeDefinition.Sort.describe(type), readOnly);
            }
            
            public FieldDefinition.Optional<S> defineProperty(final String name, final TypeDefinition type) {
                return this.defineProperty(name, type, false);
            }
            
            public FieldDefinition.Optional<S> defineProperty(final String name, final TypeDefinition type, final boolean readOnly) {
                if (name.length() == 0) {
                    throw new IllegalArgumentException("A bean property cannot have an empty name");
                }
                if (type.represents(Void.TYPE)) {
                    throw new IllegalArgumentException("A bean property cannot have a void type");
                }
                Builder<S> builder = this;
                FieldManifestation fieldManifestation;
                if (!readOnly) {
                    builder = (Builder<S>)builder.defineMethod("set" + Character.toUpperCase(name.charAt(0)) + name.substring(1), Void.TYPE, Visibility.PUBLIC).withParameters(type).intercept(FieldAccessor.ofField(name));
                    fieldManifestation = FieldManifestation.PLAIN;
                }
                else {
                    fieldManifestation = FieldManifestation.FINAL;
                }
                return (FieldDefinition.Optional<S>)builder.defineMethod((type.represents(Boolean.TYPE) ? "is" : "get") + Character.toUpperCase(name.charAt(0)) + name.substring(1), type, Visibility.PUBLIC).intercept(FieldAccessor.ofField(name)).defineField(name, type, Visibility.PRIVATE, fieldManifestation);
            }
            
            public ImplementationDefinition<S> method(final ElementMatcher<? super MethodDescription> matcher) {
                return this.invokable(ElementMatchers.isMethod().and((ElementMatcher<? super Object>)matcher));
            }
            
            public ImplementationDefinition<S> constructor(final ElementMatcher<? super MethodDescription> matcher) {
                return this.invokable(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)matcher));
            }
            
            public ImplementationDefinition<S> invokable(final ElementMatcher<? super MethodDescription> matcher) {
                return this.invokable(new LatentMatcher.Resolved<Object>(matcher));
            }
            
            public Builder<S> withHashCodeEquals() {
                return (Builder<S>)this.method(ElementMatchers.isHashCode()).intercept(HashCodeMethod.usingDefaultOffset().withIgnoredFields(ElementMatchers.isSynthetic())).method(ElementMatchers.isEquals()).intercept(EqualsMethod.isolated().withIgnoredFields(ElementMatchers.isSynthetic()));
            }
            
            public Builder<S> withToString() {
                return this.method(ElementMatchers.isToString()).intercept(ToStringMethod.prefixedBySimpleClassName());
            }
            
            public Builder<S> require(final TypeDescription type, final byte[] binaryRepresentation) {
                return this.require(type, binaryRepresentation, LoadedTypeInitializer.NoOp.INSTANCE);
            }
            
            public Builder<S> require(final TypeDescription type, final byte[] binaryRepresentation, final LoadedTypeInitializer typeInitializer) {
                return this.require(new Default(type, binaryRepresentation, typeInitializer, Collections.emptyList()));
            }
            
            public Builder<S> require(final DynamicType... auxiliaryType) {
                return this.require(Arrays.asList(auxiliaryType));
            }
            
            public ContextClassVisitor wrap(final ClassVisitor classVisitor) {
                return this.wrap(classVisitor, 0, 0);
            }
            
            public ContextClassVisitor wrap(final ClassVisitor classVisitor, final TypePool typePool) {
                return this.wrap(classVisitor, typePool, 0, 0);
            }
            
            public Unloaded<S> make(final TypePool typePool) {
                return this.make(TypeResolutionStrategy.Passive.INSTANCE, typePool);
            }
            
            public Unloaded<S> make() {
                return this.make(TypeResolutionStrategy.Passive.INSTANCE);
            }
            
            public abstract static class Delegator<U> extends AbstractBase<U>
            {
                public Builder<U> visit(final AsmVisitorWrapper asmVisitorWrapper) {
                    return this.materialize().visit(asmVisitorWrapper);
                }
                
                public Builder<U> initializer(final LoadedTypeInitializer loadedTypeInitializer) {
                    return this.materialize().initializer(loadedTypeInitializer);
                }
                
                public Builder<U> annotateType(final Collection<? extends AnnotationDescription> annotations) {
                    return this.materialize().annotateType(annotations);
                }
                
                public Builder<U> attribute(final TypeAttributeAppender typeAttributeAppender) {
                    return this.materialize().attribute(typeAttributeAppender);
                }
                
                public Builder<U> modifiers(final int modifiers) {
                    return this.materialize().modifiers(modifiers);
                }
                
                public Builder<U> merge(final Collection<? extends ModifierContributor.ForType> modifierContributors) {
                    return this.materialize().merge(modifierContributors);
                }
                
                public Builder<U> suffix(final String suffix) {
                    return this.materialize().suffix(suffix);
                }
                
                public Builder<U> name(final String name) {
                    return this.materialize().name(name);
                }
                
                public Builder<U> topLevelType() {
                    return this.materialize().topLevelType();
                }
                
                public InnerTypeDefinition.ForType<U> innerTypeOf(final TypeDescription type) {
                    return this.materialize().innerTypeOf(type);
                }
                
                public InnerTypeDefinition<U> innerTypeOf(final MethodDescription.InDefinedShape methodDescription) {
                    return this.materialize().innerTypeOf(methodDescription);
                }
                
                public Builder<U> declaredTypes(final Collection<? extends TypeDescription> types) {
                    return this.materialize().declaredTypes(types);
                }
                
                public Builder<U> nestHost(final TypeDescription type) {
                    return this.materialize().nestHost(type);
                }
                
                public Builder<U> nestMembers(final Collection<? extends TypeDescription> types) {
                    return this.materialize().nestMembers(types);
                }
                
                public Builder<U> permittedSubclass(final Collection<? extends TypeDescription> types) {
                    return this.materialize().permittedSubclass(types);
                }
                
                public Builder<U> unsealed() {
                    return this.materialize().unsealed();
                }
                
                public ImplementationDefinition.Optional<U> implement(final Collection<? extends TypeDefinition> interfaceTypes) {
                    return this.materialize().implement(interfaceTypes);
                }
                
                public Builder<U> initializer(final ByteCodeAppender byteCodeAppender) {
                    return this.materialize().initializer(byteCodeAppender);
                }
                
                @Override
                public Builder<U> ignoreAlso(final ElementMatcher<? super MethodDescription> ignoredMethods) {
                    return this.materialize().ignoreAlso(ignoredMethods);
                }
                
                public Builder<U> ignoreAlso(final LatentMatcher<? super MethodDescription> ignoredMethods) {
                    return this.materialize().ignoreAlso(ignoredMethods);
                }
                
                public TypeVariableDefinition<U> typeVariable(final String symbol, final Collection<? extends TypeDefinition> bounds) {
                    return this.materialize().typeVariable(symbol, bounds);
                }
                
                public Builder<U> transform(final ElementMatcher<? super TypeDescription.Generic> matcher, final Transformer<TypeVariableToken> transformer) {
                    return this.materialize().transform(matcher, transformer);
                }
                
                public FieldDefinition.Optional.Valuable<U> defineField(final String name, final TypeDefinition type, final int modifiers) {
                    return this.materialize().defineField(name, type, modifiers);
                }
                
                public FieldDefinition.Valuable<U> field(final LatentMatcher<? super FieldDescription> matcher) {
                    return this.materialize().field(matcher);
                }
                
                public MethodDefinition.ParameterDefinition.Initial<U> defineMethod(final String name, final TypeDefinition returnType, final int modifiers) {
                    return this.materialize().defineMethod(name, returnType, modifiers);
                }
                
                public MethodDefinition.ParameterDefinition.Initial<U> defineConstructor(final int modifiers) {
                    return this.materialize().defineConstructor(modifiers);
                }
                
                public ImplementationDefinition<U> invokable(final LatentMatcher<? super MethodDescription> matcher) {
                    return this.materialize().invokable(matcher);
                }
                
                public Builder<U> require(final Collection<DynamicType> auxiliaryTypes) {
                    return this.materialize().require(auxiliaryTypes);
                }
                
                public RecordComponentDefinition.Optional<U> defineRecordComponent(final String name, final TypeDefinition type) {
                    return this.materialize().defineRecordComponent(name, type);
                }
                
                @Override
                public RecordComponentDefinition.Optional<U> define(final RecordComponentDescription recordComponentDescription) {
                    return this.materialize().define(recordComponentDescription);
                }
                
                @Override
                public RecordComponentDefinition<U> recordComponent(final ElementMatcher<? super RecordComponentDescription> matcher) {
                    return this.materialize().recordComponent(matcher);
                }
                
                public RecordComponentDefinition<U> recordComponent(final LatentMatcher<? super RecordComponentDescription> matcher) {
                    return this.materialize().recordComponent(matcher);
                }
                
                public ContextClassVisitor wrap(final ClassVisitor classVisitor, final int writerFlags, final int readerFlags) {
                    return this.materialize().wrap(classVisitor, writerFlags, readerFlags);
                }
                
                public ContextClassVisitor wrap(final ClassVisitor classVisitor, final TypePool typePool, final int writerFlags, final int readerFlags) {
                    return this.materialize().wrap(classVisitor, typePool, writerFlags, readerFlags);
                }
                
                @Override
                public Unloaded<U> make() {
                    return this.materialize().make();
                }
                
                public Unloaded<U> make(final TypeResolutionStrategy typeResolutionStrategy) {
                    return this.materialize().make(typeResolutionStrategy);
                }
                
                @Override
                public Unloaded<U> make(final TypePool typePool) {
                    return this.materialize().make(typePool);
                }
                
                public Unloaded<U> make(final TypeResolutionStrategy typeResolutionStrategy, final TypePool typePool) {
                    return this.materialize().make(typeResolutionStrategy, typePool);
                }
                
                public TypeDescription toTypeDescription() {
                    return this.materialize().toTypeDescription();
                }
                
                protected abstract Builder<U> materialize();
            }
            
            public abstract static class UsingTypeWriter<U> extends AbstractBase<U>
            {
                public ContextClassVisitor wrap(final ClassVisitor classVisitor, final int writerFlags, final int readerFlags) {
                    return this.toTypeWriter().wrap(classVisitor, writerFlags, readerFlags);
                }
                
                public ContextClassVisitor wrap(final ClassVisitor classVisitor, final TypePool typePool, final int writerFlags, final int readerFlags) {
                    return this.toTypeWriter(typePool).wrap(classVisitor, writerFlags, readerFlags);
                }
                
                public Unloaded<U> make(final TypeResolutionStrategy typeResolutionStrategy) {
                    return this.toTypeWriter().make(typeResolutionStrategy.resolve());
                }
                
                public Unloaded<U> make(final TypeResolutionStrategy typeResolutionStrategy, final TypePool typePool) {
                    return this.toTypeWriter(typePool).make(typeResolutionStrategy.resolve());
                }
                
                protected abstract TypeWriter<U> toTypeWriter();
                
                protected abstract TypeWriter<U> toTypeWriter(final TypePool p0);
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class Adapter<U> extends UsingTypeWriter<U>
            {
                protected final InstrumentedType.WithFlexibleName instrumentedType;
                protected final FieldRegistry fieldRegistry;
                protected final MethodRegistry methodRegistry;
                protected final RecordComponentRegistry recordComponentRegistry;
                protected final TypeAttributeAppender typeAttributeAppender;
                protected final AsmVisitorWrapper asmVisitorWrapper;
                protected final ClassFileVersion classFileVersion;
                protected final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy;
                protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
                protected final AnnotationRetention annotationRetention;
                protected final Implementation.Context.Factory implementationContextFactory;
                protected final MethodGraph.Compiler methodGraphCompiler;
                protected final TypeValidation typeValidation;
                protected final VisibilityBridgeStrategy visibilityBridgeStrategy;
                protected final AsmClassReader.Factory classReaderFactory;
                protected final AsmClassWriter.Factory classWriterFactory;
                protected final LatentMatcher<? super MethodDescription> ignoredMethods;
                protected final List<? extends DynamicType> auxiliaryTypes;
                
                protected Adapter(final InstrumentedType.WithFlexibleName instrumentedType, final FieldRegistry fieldRegistry, final MethodRegistry methodRegistry, final RecordComponentRegistry recordComponentRegistry, final TypeAttributeAppender typeAttributeAppender, final AsmVisitorWrapper asmVisitorWrapper, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final AnnotationValueFilter.Factory annotationValueFilterFactory, final AnnotationRetention annotationRetention, final Implementation.Context.Factory implementationContextFactory, final MethodGraph.Compiler methodGraphCompiler, final TypeValidation typeValidation, final VisibilityBridgeStrategy visibilityBridgeStrategy, final AsmClassReader.Factory classReaderFactory, final AsmClassWriter.Factory classWriterFactory, final LatentMatcher<? super MethodDescription> ignoredMethods, final List<? extends DynamicType> auxiliaryTypes) {
                    this.instrumentedType = instrumentedType;
                    this.fieldRegistry = fieldRegistry;
                    this.methodRegistry = methodRegistry;
                    this.recordComponentRegistry = recordComponentRegistry;
                    this.typeAttributeAppender = typeAttributeAppender;
                    this.asmVisitorWrapper = asmVisitorWrapper;
                    this.classFileVersion = classFileVersion;
                    this.auxiliaryTypeNamingStrategy = auxiliaryTypeNamingStrategy;
                    this.annotationValueFilterFactory = annotationValueFilterFactory;
                    this.annotationRetention = annotationRetention;
                    this.implementationContextFactory = implementationContextFactory;
                    this.methodGraphCompiler = methodGraphCompiler;
                    this.typeValidation = typeValidation;
                    this.visibilityBridgeStrategy = visibilityBridgeStrategy;
                    this.classReaderFactory = classReaderFactory;
                    this.classWriterFactory = classWriterFactory;
                    this.ignoredMethods = ignoredMethods;
                    this.auxiliaryTypes = auxiliaryTypes;
                }
                
                public FieldDefinition.Optional.Valuable<U> defineField(final String name, final TypeDefinition type, final int modifiers) {
                    return new FieldDefinitionAdapter(new FieldDescription.Token(name, modifiers, type.asGenericType()));
                }
                
                public FieldDefinition.Valuable<U> field(final LatentMatcher<? super FieldDescription> matcher) {
                    return new FieldMatchAdapter(matcher);
                }
                
                public MethodDefinition.ParameterDefinition.Initial<U> defineMethod(final String name, final TypeDefinition returnType, final int modifiers) {
                    return new MethodDefinitionAdapter(new MethodDescription.Token(name, modifiers, returnType.asGenericType()));
                }
                
                public MethodDefinition.ParameterDefinition.Initial<U> defineConstructor(final int modifiers) {
                    return new MethodDefinitionAdapter(new MethodDescription.Token(modifiers));
                }
                
                public ImplementationDefinition<U> invokable(final LatentMatcher<? super MethodDescription> matcher) {
                    return new MethodMatchAdapter(matcher);
                }
                
                public ImplementationDefinition.Optional<U> implement(final Collection<? extends TypeDefinition> interfaceTypes) {
                    return new OptionalMethodMatchAdapter(new TypeList.Generic.Explicit(new ArrayList<TypeDefinition>(interfaceTypes)));
                }
                
                public Builder<U> ignoreAlso(final LatentMatcher<? super MethodDescription> ignoredMethods) {
                    return this.materialize(this.instrumentedType, this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, new LatentMatcher.Disjunction<Object>((LatentMatcher<? super MethodDescription>[])new LatentMatcher[] { this.ignoredMethods, ignoredMethods }), this.auxiliaryTypes);
                }
                
                public RecordComponentDefinition.Optional<U> defineRecordComponent(final String name, final TypeDefinition type) {
                    return new RecordComponentDefinitionAdapter(new RecordComponentDescription.Token(name, type.asGenericType()));
                }
                
                public RecordComponentDefinition<U> recordComponent(final LatentMatcher<? super RecordComponentDescription> matcher) {
                    return new RecordComponentMatchAdapter(matcher);
                }
                
                public Builder<U> initializer(final ByteCodeAppender byteCodeAppender) {
                    return this.materialize(this.instrumentedType.withInitializer(byteCodeAppender), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> initializer(final LoadedTypeInitializer loadedTypeInitializer) {
                    return this.materialize(this.instrumentedType.withInitializer(loadedTypeInitializer), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> name(final String name) {
                    return this.materialize(this.instrumentedType.withName(name), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> suffix(final String suffix) {
                    return this.name(this.instrumentedType.getName() + "$" + suffix);
                }
                
                public Builder<U> modifiers(final int modifiers) {
                    return this.materialize(this.instrumentedType.withModifiers(modifiers), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> merge(final Collection<? extends ModifierContributor.ForType> modifierContributors) {
                    return this.materialize(this.instrumentedType.withModifiers(ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)modifierContributors).resolve(this.instrumentedType.getModifiers())), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> topLevelType() {
                    return this.materialize(this.instrumentedType.withDeclaringType(TypeDescription.UNDEFINED).withEnclosingType(TypeDescription.UNDEFINED).withLocalClass(false), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public InnerTypeDefinition.ForType<U> innerTypeOf(final TypeDescription type) {
                    return new InnerTypeDefinitionForTypeAdapter(type);
                }
                
                public InnerTypeDefinition<U> innerTypeOf(final MethodDescription.InDefinedShape methodDescription) {
                    return (InnerTypeDefinition<U>)(methodDescription.isTypeInitializer() ? new InnerTypeDefinitionForTypeAdapter(methodDescription.getDeclaringType()) : new InnerTypeDefinitionForMethodAdapter(methodDescription));
                }
                
                public Builder<U> declaredTypes(final Collection<? extends TypeDescription> types) {
                    return this.materialize(this.instrumentedType.withDeclaredTypes((TypeList)new TypeList.Explicit(new ArrayList<TypeDescription>(types))), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> nestHost(final TypeDescription type) {
                    return this.materialize(this.instrumentedType.withNestHost(type), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> nestMembers(final Collection<? extends TypeDescription> types) {
                    return this.materialize(this.instrumentedType.withNestMembers((TypeList)new TypeList.Explicit(new ArrayList<TypeDescription>(types))), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> permittedSubclass(final Collection<? extends TypeDescription> types) {
                    return this.materialize(this.instrumentedType.withPermittedSubclasses((TypeList)new TypeList.Explicit(new ArrayList<TypeDescription>(types))), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> unsealed() {
                    return this.materialize(this.instrumentedType.withPermittedSubclasses(TypeList.UNDEFINED), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public TypeVariableDefinition<U> typeVariable(final String symbol, final Collection<? extends TypeDefinition> bounds) {
                    return new TypeVariableDefinitionAdapter(new TypeVariableToken(symbol, (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new ArrayList<TypeDefinition>(bounds))));
                }
                
                public Builder<U> transform(final ElementMatcher<? super TypeDescription.Generic> matcher, final Transformer<TypeVariableToken> transformer) {
                    return this.materialize(this.instrumentedType.withTypeVariables(matcher, transformer), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> attribute(final TypeAttributeAppender typeAttributeAppender) {
                    return this.materialize(this.instrumentedType, this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, new TypeAttributeAppender.Compound(new TypeAttributeAppender[] { this.typeAttributeAppender, typeAttributeAppender }), this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> annotateType(final Collection<? extends AnnotationDescription> annotations) {
                    return this.materialize(this.instrumentedType.withAnnotations((List<? extends AnnotationDescription>)new ArrayList<AnnotationDescription>(annotations)), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> visit(final AsmVisitorWrapper asmVisitorWrapper) {
                    return this.materialize(this.instrumentedType, this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, new AsmVisitorWrapper.Compound(new AsmVisitorWrapper[] { this.asmVisitorWrapper, asmVisitorWrapper }), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, this.auxiliaryTypes);
                }
                
                public Builder<U> require(final Collection<DynamicType> auxiliaryTypes) {
                    return this.materialize(this.instrumentedType, this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classReaderFactory, this.classWriterFactory, this.ignoredMethods, CompoundList.of(this.auxiliaryTypes, (List<? extends DynamicType>)new ArrayList<DynamicType>(auxiliaryTypes)));
                }
                
                public TypeDescription toTypeDescription() {
                    return this.instrumentedType;
                }
                
                protected abstract Builder<U> materialize(final InstrumentedType.WithFlexibleName p0, final FieldRegistry p1, final MethodRegistry p2, final RecordComponentRegistry p3, final TypeAttributeAppender p4, final AsmVisitorWrapper p5, final ClassFileVersion p6, final AuxiliaryType.NamingStrategy p7, final AnnotationValueFilter.Factory p8, final AnnotationRetention p9, final Implementation.Context.Factory p10, final MethodGraph.Compiler p11, final TypeValidation p12, final VisibilityBridgeStrategy p13, final AsmClassReader.Factory p14, final AsmClassWriter.Factory p15, final LatentMatcher<? super MethodDescription> p16, final List<? extends DynamicType> p17);
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.annotationRetention.equals(((Adapter)o).annotationRetention) && this.typeValidation.equals(((Adapter)o).typeValidation) && this.instrumentedType.equals(((Adapter)o).instrumentedType) && this.fieldRegistry.equals(((Adapter)o).fieldRegistry) && this.methodRegistry.equals(((Adapter)o).methodRegistry) && this.recordComponentRegistry.equals(((Adapter)o).recordComponentRegistry) && this.typeAttributeAppender.equals(((Adapter)o).typeAttributeAppender) && this.asmVisitorWrapper.equals(((Adapter)o).asmVisitorWrapper) && this.classFileVersion.equals(((Adapter)o).classFileVersion) && this.auxiliaryTypeNamingStrategy.equals(((Adapter)o).auxiliaryTypeNamingStrategy) && this.annotationValueFilterFactory.equals(((Adapter)o).annotationValueFilterFactory) && this.implementationContextFactory.equals(((Adapter)o).implementationContextFactory) && this.methodGraphCompiler.equals(((Adapter)o).methodGraphCompiler) && this.visibilityBridgeStrategy.equals(((Adapter)o).visibilityBridgeStrategy) && this.classReaderFactory.equals(((Adapter)o).classReaderFactory) && this.classWriterFactory.equals(((Adapter)o).classWriterFactory) && this.ignoredMethods.equals(((Adapter)o).ignoredMethods) && this.auxiliaryTypes.equals(((Adapter)o).auxiliaryTypes));
                }
                
                @Override
                public int hashCode() {
                    return (((((((((((((((((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.fieldRegistry.hashCode()) * 31 + this.methodRegistry.hashCode()) * 31 + this.recordComponentRegistry.hashCode()) * 31 + this.typeAttributeAppender.hashCode()) * 31 + this.asmVisitorWrapper.hashCode()) * 31 + this.classFileVersion.hashCode()) * 31 + this.auxiliaryTypeNamingStrategy.hashCode()) * 31 + this.annotationValueFilterFactory.hashCode()) * 31 + this.annotationRetention.hashCode()) * 31 + this.implementationContextFactory.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.typeValidation.hashCode()) * 31 + this.visibilityBridgeStrategy.hashCode()) * 31 + this.classReaderFactory.hashCode()) * 31 + this.classWriterFactory.hashCode()) * 31 + this.ignoredMethods.hashCode()) * 31 + this.auxiliaryTypes.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class InnerTypeDefinitionForTypeAdapter extends Delegator<U> implements ForType<U>
                {
                    private final TypeDescription typeDescription;
                    final /* synthetic */ Adapter this$0;
                    
                    protected InnerTypeDefinitionForTypeAdapter(final TypeDescription typeDescription) {
                        this.typeDescription = typeDescription;
                    }
                    
                    public Builder<U> asAnonymousType() {
                        return Adapter.this.materialize(Adapter.this.instrumentedType.withDeclaringType(TypeDescription.UNDEFINED).withEnclosingType(this.typeDescription).withAnonymousClass(true), Adapter.this.fieldRegistry, Adapter.this.methodRegistry, Adapter.this.recordComponentRegistry, Adapter.this.typeAttributeAppender, Adapter.this.asmVisitorWrapper, Adapter.this.classFileVersion, Adapter.this.auxiliaryTypeNamingStrategy, Adapter.this.annotationValueFilterFactory, Adapter.this.annotationRetention, Adapter.this.implementationContextFactory, Adapter.this.methodGraphCompiler, Adapter.this.typeValidation, Adapter.this.visibilityBridgeStrategy, Adapter.this.classReaderFactory, Adapter.this.classWriterFactory, Adapter.this.ignoredMethods, Adapter.this.auxiliaryTypes);
                    }
                    
                    public Builder<U> asMemberType() {
                        return Adapter.this.materialize(Adapter.this.instrumentedType.withDeclaringType(this.typeDescription).withEnclosingType(this.typeDescription).withAnonymousClass(false).withLocalClass(false), Adapter.this.fieldRegistry, Adapter.this.methodRegistry, Adapter.this.recordComponentRegistry, Adapter.this.typeAttributeAppender, Adapter.this.asmVisitorWrapper, Adapter.this.classFileVersion, Adapter.this.auxiliaryTypeNamingStrategy, Adapter.this.annotationValueFilterFactory, Adapter.this.annotationRetention, Adapter.this.implementationContextFactory, Adapter.this.methodGraphCompiler, Adapter.this.typeValidation, Adapter.this.visibilityBridgeStrategy, Adapter.this.classReaderFactory, Adapter.this.classWriterFactory, Adapter.this.ignoredMethods, Adapter.this.auxiliaryTypes);
                    }
                    
                    @Override
                    protected Builder<U> materialize() {
                        return Adapter.this.materialize(Adapter.this.instrumentedType.withDeclaringType(TypeDescription.UNDEFINED).withEnclosingType(this.typeDescription).withLocalClass(true), Adapter.this.fieldRegistry, Adapter.this.methodRegistry, Adapter.this.recordComponentRegistry, Adapter.this.typeAttributeAppender, Adapter.this.asmVisitorWrapper, Adapter.this.classFileVersion, Adapter.this.auxiliaryTypeNamingStrategy, Adapter.this.annotationValueFilterFactory, Adapter.this.annotationRetention, Adapter.this.implementationContextFactory, Adapter.this.methodGraphCompiler, Adapter.this.typeValidation, Adapter.this.visibilityBridgeStrategy, Adapter.this.classReaderFactory, Adapter.this.classWriterFactory, Adapter.this.ignoredMethods, Adapter.this.auxiliaryTypes);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((InnerTypeDefinitionForTypeAdapter)o).typeDescription) && Adapter.this.equals(((InnerTypeDefinitionForTypeAdapter)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + Adapter.this.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class InnerTypeDefinitionForMethodAdapter extends Delegator<U> implements InnerTypeDefinition<U>
                {
                    private final MethodDescription.InDefinedShape methodDescription;
                    final /* synthetic */ Adapter this$0;
                    
                    protected InnerTypeDefinitionForMethodAdapter(final MethodDescription.InDefinedShape methodDescription) {
                        this.methodDescription = methodDescription;
                    }
                    
                    public Builder<U> asAnonymousType() {
                        return Adapter.this.materialize(Adapter.this.instrumentedType.withDeclaringType(TypeDescription.UNDEFINED).withEnclosingMethod(this.methodDescription).withAnonymousClass(true), Adapter.this.fieldRegistry, Adapter.this.methodRegistry, Adapter.this.recordComponentRegistry, Adapter.this.typeAttributeAppender, Adapter.this.asmVisitorWrapper, Adapter.this.classFileVersion, Adapter.this.auxiliaryTypeNamingStrategy, Adapter.this.annotationValueFilterFactory, Adapter.this.annotationRetention, Adapter.this.implementationContextFactory, Adapter.this.methodGraphCompiler, Adapter.this.typeValidation, Adapter.this.visibilityBridgeStrategy, Adapter.this.classReaderFactory, Adapter.this.classWriterFactory, Adapter.this.ignoredMethods, Adapter.this.auxiliaryTypes);
                    }
                    
                    @Override
                    protected Builder<U> materialize() {
                        return Adapter.this.materialize(Adapter.this.instrumentedType.withDeclaringType(TypeDescription.UNDEFINED).withEnclosingMethod(this.methodDescription).withLocalClass(true), Adapter.this.fieldRegistry, Adapter.this.methodRegistry, Adapter.this.recordComponentRegistry, Adapter.this.typeAttributeAppender, Adapter.this.asmVisitorWrapper, Adapter.this.classFileVersion, Adapter.this.auxiliaryTypeNamingStrategy, Adapter.this.annotationValueFilterFactory, Adapter.this.annotationRetention, Adapter.this.implementationContextFactory, Adapter.this.methodGraphCompiler, Adapter.this.typeValidation, Adapter.this.visibilityBridgeStrategy, Adapter.this.classReaderFactory, Adapter.this.classWriterFactory, Adapter.this.ignoredMethods, Adapter.this.auxiliaryTypes);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((InnerTypeDefinitionForMethodAdapter)o).methodDescription) && Adapter.this.equals(((InnerTypeDefinitionForMethodAdapter)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + Adapter.this.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class TypeVariableDefinitionAdapter extends TypeVariableDefinition.AbstractBase<U>
                {
                    private final TypeVariableToken token;
                    final /* synthetic */ Adapter this$0;
                    
                    protected TypeVariableDefinitionAdapter(final TypeVariableToken token) {
                        this.token = token;
                    }
                    
                    public TypeVariableDefinition<U> annotateTypeVariable(final Collection<? extends AnnotationDescription> annotations) {
                        return new TypeVariableDefinitionAdapter(new TypeVariableToken(this.token.getSymbol(), this.token.getBounds(), CompoundList.of((List<? extends AnnotationDescription>)this.token.getAnnotations(), (List<? extends AnnotationDescription>)new ArrayList<AnnotationDescription>(annotations))));
                    }
                    
                    @Override
                    protected Builder<U> materialize() {
                        return Adapter.this.materialize(Adapter.this.instrumentedType.withTypeVariable(this.token), Adapter.this.fieldRegistry, Adapter.this.methodRegistry, Adapter.this.recordComponentRegistry, Adapter.this.typeAttributeAppender, Adapter.this.asmVisitorWrapper, Adapter.this.classFileVersion, Adapter.this.auxiliaryTypeNamingStrategy, Adapter.this.annotationValueFilterFactory, Adapter.this.annotationRetention, Adapter.this.implementationContextFactory, Adapter.this.methodGraphCompiler, Adapter.this.typeValidation, Adapter.this.visibilityBridgeStrategy, Adapter.this.classReaderFactory, Adapter.this.classWriterFactory, Adapter.this.ignoredMethods, Adapter.this.auxiliaryTypes);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.token.equals(((TypeVariableDefinitionAdapter)o).token) && Adapter.this.equals(((TypeVariableDefinitionAdapter)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.token.hashCode()) * 31 + Adapter.this.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class FieldDefinitionAdapter extends Valuable.AbstractBase.Adapter<U>
                {
                    private final FieldDescription.Token token;
                    final /* synthetic */ Builder.AbstractBase.Adapter this$0;
                    
                    protected FieldDefinitionAdapter(final Builder.AbstractBase.Adapter this$0, final FieldDescription.Token token) {
                        this(FieldAttributeAppender.ForInstrumentedField.INSTANCE, Transformer.NoOp.make(), FieldDescription.NO_DEFAULT_VALUE, token);
                    }
                    
                    protected FieldDefinitionAdapter(final FieldAttributeAppender.Factory fieldAttributeAppenderFactory, @MaybeNull final Transformer<FieldDescription> transformer, final Object defaultValue, final FieldDescription.Token token) {
                        super(fieldAttributeAppenderFactory, transformer, defaultValue);
                        this.token = token;
                    }
                    
                    public Optional<U> annotateField(final Collection<? extends AnnotationDescription> annotations) {
                        return new FieldDefinitionAdapter(this.fieldAttributeAppenderFactory, this.transformer, this.defaultValue, new FieldDescription.Token(this.token.getName(), this.token.getModifiers(), this.token.getType(), CompoundList.of((List<? extends AnnotationDescription>)this.token.getAnnotations(), (List<? extends AnnotationDescription>)new ArrayList<AnnotationDescription>(annotations))));
                    }
                    
                    @Override
                    protected Builder<U> materialize() {
                        return Builder.AbstractBase.Adapter.this.materialize(Builder.AbstractBase.Adapter.this.instrumentedType.withField(this.token), Builder.AbstractBase.Adapter.this.fieldRegistry.prepend(new LatentMatcher.ForFieldToken(this.token), this.fieldAttributeAppenderFactory, this.defaultValue, this.transformer), Builder.AbstractBase.Adapter.this.methodRegistry, Builder.AbstractBase.Adapter.this.recordComponentRegistry, Builder.AbstractBase.Adapter.this.typeAttributeAppender, Builder.AbstractBase.Adapter.this.asmVisitorWrapper, Builder.AbstractBase.Adapter.this.classFileVersion, Builder.AbstractBase.Adapter.this.auxiliaryTypeNamingStrategy, Builder.AbstractBase.Adapter.this.annotationValueFilterFactory, Builder.AbstractBase.Adapter.this.annotationRetention, Builder.AbstractBase.Adapter.this.implementationContextFactory, Builder.AbstractBase.Adapter.this.methodGraphCompiler, Builder.AbstractBase.Adapter.this.typeValidation, Builder.AbstractBase.Adapter.this.visibilityBridgeStrategy, Builder.AbstractBase.Adapter.this.classReaderFactory, Builder.AbstractBase.Adapter.this.classWriterFactory, Builder.AbstractBase.Adapter.this.ignoredMethods, Builder.AbstractBase.Adapter.this.auxiliaryTypes);
                    }
                    
                    @Override
                    protected Optional<U> materialize(final FieldAttributeAppender.Factory fieldAttributeAppenderFactory, final Transformer<FieldDescription> transformer, @MaybeNull final Object defaultValue) {
                        return new FieldDefinitionAdapter(fieldAttributeAppenderFactory, transformer, defaultValue, this.token);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.token.equals(((FieldDefinitionAdapter)o).token) && Builder.AbstractBase.Adapter.this.equals(((FieldDefinitionAdapter)o).this$0)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (super.hashCode() * 31 + this.token.hashCode()) * 31 + Builder.AbstractBase.Adapter.this.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class FieldMatchAdapter extends Valuable.AbstractBase.Adapter<U>
                {
                    private final LatentMatcher<? super FieldDescription> matcher;
                    final /* synthetic */ Builder.AbstractBase.Adapter this$0;
                    
                    protected FieldMatchAdapter(final Builder.AbstractBase.Adapter this$0, final LatentMatcher<? super FieldDescription> matcher) {
                        this(FieldAttributeAppender.NoOp.INSTANCE, Transformer.NoOp.make(), FieldDescription.NO_DEFAULT_VALUE, matcher);
                    }
                    
                    protected FieldMatchAdapter(final FieldAttributeAppender.Factory fieldAttributeAppenderFactory, @MaybeNull final Transformer<FieldDescription> transformer, final Object defaultValue, final LatentMatcher<? super FieldDescription> matcher) {
                        super(fieldAttributeAppenderFactory, transformer, defaultValue);
                        this.matcher = matcher;
                    }
                    
                    public Optional<U> annotateField(final Collection<? extends AnnotationDescription> annotations) {
                        return this.attribute(new FieldAttributeAppender.Explicit(new ArrayList<AnnotationDescription>(annotations)));
                    }
                    
                    @Override
                    protected Builder<U> materialize() {
                        return Builder.AbstractBase.Adapter.this.materialize(Builder.AbstractBase.Adapter.this.instrumentedType, Builder.AbstractBase.Adapter.this.fieldRegistry.prepend(this.matcher, this.fieldAttributeAppenderFactory, this.defaultValue, this.transformer), Builder.AbstractBase.Adapter.this.methodRegistry, Builder.AbstractBase.Adapter.this.recordComponentRegistry, Builder.AbstractBase.Adapter.this.typeAttributeAppender, Builder.AbstractBase.Adapter.this.asmVisitorWrapper, Builder.AbstractBase.Adapter.this.classFileVersion, Builder.AbstractBase.Adapter.this.auxiliaryTypeNamingStrategy, Builder.AbstractBase.Adapter.this.annotationValueFilterFactory, Builder.AbstractBase.Adapter.this.annotationRetention, Builder.AbstractBase.Adapter.this.implementationContextFactory, Builder.AbstractBase.Adapter.this.methodGraphCompiler, Builder.AbstractBase.Adapter.this.typeValidation, Builder.AbstractBase.Adapter.this.visibilityBridgeStrategy, Builder.AbstractBase.Adapter.this.classReaderFactory, Builder.AbstractBase.Adapter.this.classWriterFactory, Builder.AbstractBase.Adapter.this.ignoredMethods, Builder.AbstractBase.Adapter.this.auxiliaryTypes);
                    }
                    
                    @Override
                    protected Optional<U> materialize(final FieldAttributeAppender.Factory fieldAttributeAppenderFactory, final Transformer<FieldDescription> transformer, @MaybeNull final Object defaultValue) {
                        return new FieldMatchAdapter(fieldAttributeAppenderFactory, transformer, defaultValue, this.matcher);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((FieldMatchAdapter)o).matcher) && Builder.AbstractBase.Adapter.this.equals(((FieldMatchAdapter)o).this$0)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (super.hashCode() * 31 + this.matcher.hashCode()) * 31 + Builder.AbstractBase.Adapter.this.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class MethodDefinitionAdapter extends Initial.AbstractBase<U>
                {
                    private final MethodDescription.Token token;
                    final /* synthetic */ Adapter this$0;
                    
                    protected MethodDefinitionAdapter(final MethodDescription.Token token) {
                        this.token = token;
                    }
                    
                    public ParameterDefinition.Annotatable<U> withParameter(final TypeDefinition type, final String name, final int modifiers) {
                        return new ParameterAnnotationAdapter(new ParameterDescription.Token(type.asGenericType(), name, modifiers));
                    }
                    
                    public ParameterDefinition.Simple.Annotatable<U> withParameter(final TypeDefinition type) {
                        return new SimpleParameterAnnotationAdapter(new ParameterDescription.Token(type.asGenericType()));
                    }
                    
                    public ExceptionDefinition<U> throwing(final Collection<? extends TypeDefinition> types) {
                        return new MethodDefinitionAdapter(new MethodDescription.Token(this.token.getName(), this.token.getModifiers(), (List<? extends TypeVariableToken>)this.token.getTypeVariableTokens(), this.token.getReturnType(), (List<? extends ParameterDescription.Token>)this.token.getParameterTokens(), CompoundList.of((List<? extends TypeDescription.Generic>)this.token.getExceptionTypes(), (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new ArrayList<TypeDefinition>(types))), this.token.getAnnotations(), this.token.getDefaultValue(), this.token.getReceiverType()));
                    }
                    
                    public MethodDefinition.TypeVariableDefinition.Annotatable<U> typeVariable(final String symbol, final Collection<? extends TypeDefinition> bounds) {
                        return new TypeVariableAnnotationAdapter(new TypeVariableToken(symbol, (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new ArrayList<TypeDefinition>(bounds))));
                    }
                    
                    public ReceiverTypeDefinition<U> intercept(final Implementation implementation) {
                        return this.materialize(new MethodRegistry.Handler.ForImplementation(implementation));
                    }
                    
                    public ReceiverTypeDefinition<U> withoutCode() {
                        return new MethodDefinitionAdapter(new MethodDescription.Token(this.token.getName(), ((this.token.getModifiers() & 0x100) == 0x0) ? ModifierContributor.Resolver.of(MethodManifestation.ABSTRACT).resolve(this.token.getModifiers()) : this.token.getModifiers(), (List<? extends TypeVariableToken>)this.token.getTypeVariableTokens(), this.token.getReturnType(), (List<? extends ParameterDescription.Token>)this.token.getParameterTokens(), this.token.getExceptionTypes(), this.token.getAnnotations(), this.token.getDefaultValue(), this.token.getReceiverType())).materialize(MethodRegistry.Handler.ForAbstractMethod.INSTANCE);
                    }
                    
                    public ReceiverTypeDefinition<U> defaultValue(final AnnotationValue<?, ?> annotationValue) {
                        return new MethodDefinitionAdapter(new MethodDescription.Token(this.token.getName(), ModifierContributor.Resolver.of(MethodManifestation.ABSTRACT).resolve(this.token.getModifiers()), (List<? extends TypeVariableToken>)this.token.getTypeVariableTokens(), this.token.getReturnType(), (List<? extends ParameterDescription.Token>)this.token.getParameterTokens(), this.token.getExceptionTypes(), this.token.getAnnotations(), annotationValue, this.token.getReceiverType())).materialize(new MethodRegistry.Handler.ForAnnotationValue(annotationValue));
                    }
                    
                    private ReceiverTypeDefinition<U> materialize(final MethodRegistry.Handler handler) {
                        return new AnnotationAdapter(handler);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.token.equals(((MethodDefinitionAdapter)o).token) && Adapter.this.equals(((MethodDefinitionAdapter)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.token.hashCode()) * 31 + Adapter.this.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class TypeVariableAnnotationAdapter extends MethodDefinition.TypeVariableDefinition.Annotatable.AbstractBase.Adapter<U>
                    {
                        private final TypeVariableToken token;
                        final /* synthetic */ MethodDefinitionAdapter this$1;
                        
                        protected TypeVariableAnnotationAdapter(final TypeVariableToken token) {
                            this.token = token;
                        }
                        
                        @Override
                        protected ParameterDefinition<U> materialize() {
                            return new MethodDefinitionAdapter(new MethodDescription.Token(MethodDefinitionAdapter.this.token.getName(), MethodDefinitionAdapter.this.token.getModifiers(), CompoundList.of((List<? extends TypeVariableToken>)MethodDefinitionAdapter.this.token.getTypeVariableTokens(), this.token), MethodDefinitionAdapter.this.token.getReturnType(), (List<? extends ParameterDescription.Token>)MethodDefinitionAdapter.this.token.getParameterTokens(), MethodDefinitionAdapter.this.token.getExceptionTypes(), MethodDefinitionAdapter.this.token.getAnnotations(), MethodDefinitionAdapter.this.token.getDefaultValue(), MethodDefinitionAdapter.this.token.getReceiverType()));
                        }
                        
                        public MethodDefinition.TypeVariableDefinition.Annotatable<U> annotateTypeVariable(final Collection<? extends AnnotationDescription> annotations) {
                            return new TypeVariableAnnotationAdapter(new TypeVariableToken(this.token.getSymbol(), this.token.getBounds(), CompoundList.of((List<? extends AnnotationDescription>)this.token.getAnnotations(), (List<? extends AnnotationDescription>)new ArrayList<AnnotationDescription>(annotations))));
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.token.equals(((TypeVariableAnnotationAdapter)o).token) && MethodDefinitionAdapter.this.equals(((TypeVariableAnnotationAdapter)o).this$1));
                        }
                        
                        @Override
                        public int hashCode() {
                            return (this.getClass().hashCode() * 31 + this.token.hashCode()) * 31 + MethodDefinitionAdapter.this.hashCode();
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class ParameterAnnotationAdapter extends ParameterDefinition.Annotatable.AbstractBase.Adapter<U>
                    {
                        private final ParameterDescription.Token token;
                        final /* synthetic */ MethodDefinitionAdapter this$1;
                        
                        protected ParameterAnnotationAdapter(final ParameterDescription.Token token) {
                            this.token = token;
                        }
                        
                        public ParameterDefinition.Annotatable<U> annotateParameter(final Collection<? extends AnnotationDescription> annotations) {
                            return new ParameterAnnotationAdapter(new ParameterDescription.Token(this.token.getType(), CompoundList.of((List<? extends AnnotationDescription>)this.token.getAnnotations(), (List<? extends AnnotationDescription>)new ArrayList<AnnotationDescription>(annotations)), this.token.getName(), this.token.getModifiers()));
                        }
                        
                        @Override
                        protected ParameterDefinition<U> materialize() {
                            return new MethodDefinitionAdapter(new MethodDescription.Token(MethodDefinitionAdapter.this.token.getName(), MethodDefinitionAdapter.this.token.getModifiers(), (List<? extends TypeVariableToken>)MethodDefinitionAdapter.this.token.getTypeVariableTokens(), MethodDefinitionAdapter.this.token.getReturnType(), CompoundList.of((List<? extends ParameterDescription.Token>)MethodDefinitionAdapter.this.token.getParameterTokens(), this.token), MethodDefinitionAdapter.this.token.getExceptionTypes(), MethodDefinitionAdapter.this.token.getAnnotations(), MethodDefinitionAdapter.this.token.getDefaultValue(), MethodDefinitionAdapter.this.token.getReceiverType()));
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.token.equals(((ParameterAnnotationAdapter)o).token) && MethodDefinitionAdapter.this.equals(((ParameterAnnotationAdapter)o).this$1));
                        }
                        
                        @Override
                        public int hashCode() {
                            return (this.getClass().hashCode() * 31 + this.token.hashCode()) * 31 + MethodDefinitionAdapter.this.hashCode();
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class SimpleParameterAnnotationAdapter extends ParameterDefinition.Simple.Annotatable.AbstractBase.Adapter<U>
                    {
                        private final ParameterDescription.Token token;
                        final /* synthetic */ MethodDefinitionAdapter this$1;
                        
                        protected SimpleParameterAnnotationAdapter(final ParameterDescription.Token token) {
                            this.token = token;
                        }
                        
                        public ParameterDefinition.Simple.Annotatable<U> annotateParameter(final Collection<? extends AnnotationDescription> annotations) {
                            return new SimpleParameterAnnotationAdapter(new ParameterDescription.Token(this.token.getType(), CompoundList.of((List<? extends AnnotationDescription>)this.token.getAnnotations(), (List<? extends AnnotationDescription>)new ArrayList<AnnotationDescription>(annotations)), this.token.getName(), this.token.getModifiers()));
                        }
                        
                        @Override
                        protected ParameterDefinition.Simple<U> materialize() {
                            return new MethodDefinitionAdapter(new MethodDescription.Token(MethodDefinitionAdapter.this.token.getName(), MethodDefinitionAdapter.this.token.getModifiers(), (List<? extends TypeVariableToken>)MethodDefinitionAdapter.this.token.getTypeVariableTokens(), MethodDefinitionAdapter.this.token.getReturnType(), CompoundList.of((List<? extends ParameterDescription.Token>)MethodDefinitionAdapter.this.token.getParameterTokens(), this.token), MethodDefinitionAdapter.this.token.getExceptionTypes(), MethodDefinitionAdapter.this.token.getAnnotations(), MethodDefinitionAdapter.this.token.getDefaultValue(), MethodDefinitionAdapter.this.token.getReceiverType()));
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.token.equals(((SimpleParameterAnnotationAdapter)o).token) && MethodDefinitionAdapter.this.equals(((SimpleParameterAnnotationAdapter)o).this$1));
                        }
                        
                        @Override
                        public int hashCode() {
                            return (this.getClass().hashCode() * 31 + this.token.hashCode()) * 31 + MethodDefinitionAdapter.this.hashCode();
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class AnnotationAdapter extends MethodDefinition.AbstractBase.Adapter<U>
                    {
                        final /* synthetic */ MethodDefinitionAdapter this$1;
                        
                        protected AnnotationAdapter(final MethodDefinitionAdapter this$1, final MethodRegistry.Handler handler) {
                            this(handler, MethodAttributeAppender.ForInstrumentedMethod.INCLUDING_RECEIVER, Transformer.NoOp.make());
                        }
                        
                        protected AnnotationAdapter(final MethodRegistry.Handler handler, final MethodAttributeAppender.Factory methodAttributeAppenderFactory, final Transformer<MethodDescription> transformer) {
                            super(handler, methodAttributeAppenderFactory, transformer);
                        }
                        
                        public MethodDefinition<U> receiverType(final TypeDescription.Generic receiverType) {
                            return new AnnotationAdapter(this.handler, this.methodAttributeAppenderFactory, this.transformer);
                        }
                        
                        public MethodDefinition<U> annotateMethod(final Collection<? extends AnnotationDescription> annotations) {
                            return new AnnotationAdapter(this.handler, this.methodAttributeAppenderFactory, this.transformer);
                        }
                        
                        public MethodDefinition<U> annotateParameter(final int index, final Collection<? extends AnnotationDescription> annotations) {
                            final List<ParameterDescription.Token> parameterTokens = new ArrayList<ParameterDescription.Token>((Collection<? extends ParameterDescription.Token>)MethodDefinitionAdapter.this.token.getParameterTokens());
                            parameterTokens.set(index, new ParameterDescription.Token(MethodDefinitionAdapter.this.token.getParameterTokens().get(index).getType(), CompoundList.of((List<? extends AnnotationDescription>)MethodDefinitionAdapter.this.token.getParameterTokens().get(index).getAnnotations(), (List<? extends AnnotationDescription>)new ArrayList<AnnotationDescription>(annotations)), MethodDefinitionAdapter.this.token.getParameterTokens().get(index).getName(), MethodDefinitionAdapter.this.token.getParameterTokens().get(index).getModifiers()));
                            return new AnnotationAdapter(this.handler, this.methodAttributeAppenderFactory, this.transformer);
                        }
                        
                        @Override
                        protected MethodDefinition<U> materialize(final MethodRegistry.Handler handler, final MethodAttributeAppender.Factory methodAttributeAppenderFactory, final Transformer<MethodDescription> transformer) {
                            return new AnnotationAdapter(handler, methodAttributeAppenderFactory, transformer);
                        }
                        
                        @Override
                        protected Builder<U> materialize() {
                            return Builder.AbstractBase.Adapter.this.materialize(Builder.AbstractBase.Adapter.this.instrumentedType.withMethod(MethodDefinitionAdapter.this.token), Builder.AbstractBase.Adapter.this.fieldRegistry, Builder.AbstractBase.Adapter.this.methodRegistry.prepend(new LatentMatcher.ForMethodToken(MethodDefinitionAdapter.this.token), this.handler, this.methodAttributeAppenderFactory, this.transformer), Builder.AbstractBase.Adapter.this.recordComponentRegistry, Builder.AbstractBase.Adapter.this.typeAttributeAppender, Builder.AbstractBase.Adapter.this.asmVisitorWrapper, Builder.AbstractBase.Adapter.this.classFileVersion, Builder.AbstractBase.Adapter.this.auxiliaryTypeNamingStrategy, Builder.AbstractBase.Adapter.this.annotationValueFilterFactory, Builder.AbstractBase.Adapter.this.annotationRetention, Builder.AbstractBase.Adapter.this.implementationContextFactory, Builder.AbstractBase.Adapter.this.methodGraphCompiler, Builder.AbstractBase.Adapter.this.typeValidation, Builder.AbstractBase.Adapter.this.visibilityBridgeStrategy, Builder.AbstractBase.Adapter.this.classReaderFactory, Builder.AbstractBase.Adapter.this.classWriterFactory, Builder.AbstractBase.Adapter.this.ignoredMethods, Builder.AbstractBase.Adapter.this.auxiliaryTypes);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && MethodDefinitionAdapter.this.equals(((AnnotationAdapter)o).this$1)));
                        }
                        
                        @Override
                        public int hashCode() {
                            return super.hashCode() * 31 + MethodDefinitionAdapter.this.hashCode();
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class MethodMatchAdapter extends ImplementationDefinition.AbstractBase<U>
                {
                    private final LatentMatcher<? super MethodDescription> matcher;
                    final /* synthetic */ Adapter this$0;
                    
                    protected MethodMatchAdapter(final LatentMatcher<? super MethodDescription> matcher) {
                        this.matcher = matcher;
                    }
                    
                    public ReceiverTypeDefinition<U> intercept(final Implementation implementation) {
                        return this.materialize(new MethodRegistry.Handler.ForImplementation(implementation));
                    }
                    
                    public ReceiverTypeDefinition<U> withoutCode() {
                        return this.materialize(MethodRegistry.Handler.ForAbstractMethod.INSTANCE);
                    }
                    
                    public ReceiverTypeDefinition<U> defaultValue(final AnnotationValue<?, ?> annotationValue) {
                        return this.materialize(new MethodRegistry.Handler.ForAnnotationValue(annotationValue));
                    }
                    
                    private ReceiverTypeDefinition<U> materialize(final MethodRegistry.Handler handler) {
                        return new AnnotationAdapter(handler);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((MethodMatchAdapter)o).matcher) && Adapter.this.equals(((MethodMatchAdapter)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + Adapter.this.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                    protected class AnnotationAdapter extends MethodDefinition.AbstractBase.Adapter<U>
                    {
                        final /* synthetic */ MethodMatchAdapter this$1;
                        
                        protected AnnotationAdapter(final MethodMatchAdapter this$1, final MethodRegistry.Handler handler) {
                            this(handler, MethodAttributeAppender.NoOp.INSTANCE, Transformer.NoOp.make());
                        }
                        
                        protected AnnotationAdapter(final MethodRegistry.Handler handler, final MethodAttributeAppender.Factory methodAttributeAppenderFactory, final Transformer<MethodDescription> transformer) {
                            super(handler, methodAttributeAppenderFactory, transformer);
                        }
                        
                        public MethodDefinition<U> receiverType(final TypeDescription.Generic receiverType) {
                            return new AnnotationAdapter(this.handler, new MethodAttributeAppender.Factory.Compound(new MethodAttributeAppender.Factory[] { this.methodAttributeAppenderFactory, new MethodAttributeAppender.ForReceiverType(receiverType) }), this.transformer);
                        }
                        
                        public MethodDefinition<U> annotateMethod(final Collection<? extends AnnotationDescription> annotations) {
                            return new AnnotationAdapter(this.handler, new MethodAttributeAppender.Factory.Compound(new MethodAttributeAppender.Factory[] { this.methodAttributeAppenderFactory, new MethodAttributeAppender.Explicit(new ArrayList<AnnotationDescription>(annotations)) }), this.transformer);
                        }
                        
                        public MethodDefinition<U> annotateParameter(final int index, final Collection<? extends AnnotationDescription> annotations) {
                            return new AnnotationAdapter(this.handler, new MethodAttributeAppender.Factory.Compound(new MethodAttributeAppender.Factory[] { this.methodAttributeAppenderFactory, new MethodAttributeAppender.Explicit(index, new ArrayList<AnnotationDescription>(annotations)) }), this.transformer);
                        }
                        
                        @Override
                        protected MethodDefinition<U> materialize(final MethodRegistry.Handler handler, final MethodAttributeAppender.Factory methodAttributeAppenderFactory, final Transformer<MethodDescription> transformer) {
                            return new AnnotationAdapter(handler, methodAttributeAppenderFactory, transformer);
                        }
                        
                        @Override
                        protected Builder<U> materialize() {
                            return Builder.AbstractBase.Adapter.this.materialize(Builder.AbstractBase.Adapter.this.instrumentedType, Builder.AbstractBase.Adapter.this.fieldRegistry, Builder.AbstractBase.Adapter.this.methodRegistry.prepend(MethodMatchAdapter.this.matcher, this.handler, this.methodAttributeAppenderFactory, this.transformer), Builder.AbstractBase.Adapter.this.recordComponentRegistry, Builder.AbstractBase.Adapter.this.typeAttributeAppender, Builder.AbstractBase.Adapter.this.asmVisitorWrapper, Builder.AbstractBase.Adapter.this.classFileVersion, Builder.AbstractBase.Adapter.this.auxiliaryTypeNamingStrategy, Builder.AbstractBase.Adapter.this.annotationValueFilterFactory, Builder.AbstractBase.Adapter.this.annotationRetention, Builder.AbstractBase.Adapter.this.implementationContextFactory, Builder.AbstractBase.Adapter.this.methodGraphCompiler, Builder.AbstractBase.Adapter.this.typeValidation, Builder.AbstractBase.Adapter.this.visibilityBridgeStrategy, Builder.AbstractBase.Adapter.this.classReaderFactory, Builder.AbstractBase.Adapter.this.classWriterFactory, Builder.AbstractBase.Adapter.this.ignoredMethods, Builder.AbstractBase.Adapter.this.auxiliaryTypes);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && MethodMatchAdapter.this.equals(((AnnotationAdapter)o).this$1)));
                        }
                        
                        @Override
                        public int hashCode() {
                            return super.hashCode() * 31 + MethodMatchAdapter.this.hashCode();
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class OptionalMethodMatchAdapter extends Delegator<U> implements Optional<U>
                {
                    private final TypeList.Generic interfaces;
                    final /* synthetic */ Adapter this$0;
                    
                    protected OptionalMethodMatchAdapter(final TypeList.Generic interfaces) {
                        this.interfaces = interfaces;
                    }
                    
                    @Override
                    protected Builder<U> materialize() {
                        return Adapter.this.materialize(Adapter.this.instrumentedType.withInterfaces(this.interfaces), Adapter.this.fieldRegistry, Adapter.this.methodRegistry, Adapter.this.recordComponentRegistry, Adapter.this.typeAttributeAppender, Adapter.this.asmVisitorWrapper, Adapter.this.classFileVersion, Adapter.this.auxiliaryTypeNamingStrategy, Adapter.this.annotationValueFilterFactory, Adapter.this.annotationRetention, Adapter.this.implementationContextFactory, Adapter.this.methodGraphCompiler, Adapter.this.typeValidation, Adapter.this.visibilityBridgeStrategy, Adapter.this.classReaderFactory, Adapter.this.classWriterFactory, Adapter.this.ignoredMethods, Adapter.this.auxiliaryTypes);
                    }
                    
                    public ReceiverTypeDefinition<U> intercept(final Implementation implementation) {
                        return this.interfaceType().intercept(implementation);
                    }
                    
                    public ReceiverTypeDefinition<U> withoutCode() {
                        return this.interfaceType().withoutCode();
                    }
                    
                    public ReceiverTypeDefinition<U> defaultValue(final AnnotationValue<?, ?> annotationValue) {
                        return this.interfaceType().defaultValue(annotationValue);
                    }
                    
                    public <V> ReceiverTypeDefinition<U> defaultValue(final V value, final Class<? extends V> type) {
                        return this.interfaceType().defaultValue(value, type);
                    }
                    
                    private ImplementationDefinition<U> interfaceType() {
                        ElementMatcher.Junction<TypeDescription> elementMatcher = ElementMatchers.none();
                        for (final TypeDescription typeDescription : this.interfaces.asErasures()) {
                            elementMatcher = elementMatcher.or((ElementMatcher<? super TypeDescription>)ElementMatchers.isSuperTypeOf(typeDescription));
                        }
                        return this.materialize().invokable(ElementMatchers.isDeclaredBy(ElementMatchers.isInterface().and((ElementMatcher<? super Object>)elementMatcher)));
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.interfaces.equals(((OptionalMethodMatchAdapter)o).interfaces) && Adapter.this.equals(((OptionalMethodMatchAdapter)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.interfaces.hashCode()) * 31 + Adapter.this.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
                protected class RecordComponentDefinitionAdapter extends Optional.AbstractBase<U>
                {
                    private final RecordComponentAttributeAppender.Factory recordComponentAttributeAppenderFactory;
                    private final RecordComponentDescription.Token token;
                    private final Transformer<RecordComponentDescription> transformer;
                    final /* synthetic */ Adapter this$0;
                    
                    protected RecordComponentDefinitionAdapter(final Adapter this$0, final RecordComponentDescription.Token token) {
                        this(RecordComponentAttributeAppender.ForInstrumentedRecordComponent.INSTANCE, Transformer.NoOp.make(), token);
                    }
                    
                    protected RecordComponentDefinitionAdapter(final RecordComponentAttributeAppender.Factory recordComponentAttributeAppenderFactory, final Transformer<RecordComponentDescription> transformer, final RecordComponentDescription.Token token) {
                        this.recordComponentAttributeAppenderFactory = recordComponentAttributeAppenderFactory;
                        this.transformer = transformer;
                        this.token = token;
                    }
                    
                    public Optional<U> annotateRecordComponent(final Collection<? extends AnnotationDescription> annotations) {
                        return new RecordComponentDefinitionAdapter(this.recordComponentAttributeAppenderFactory, this.transformer, new RecordComponentDescription.Token(this.token.getName(), this.token.getType(), CompoundList.of((List<? extends AnnotationDescription>)this.token.getAnnotations(), (List<? extends AnnotationDescription>)new ArrayList<AnnotationDescription>(annotations))));
                    }
                    
                    public Optional<U> attribute(final RecordComponentAttributeAppender.Factory recordComponentAttributeAppenderFactory) {
                        return new RecordComponentDefinitionAdapter(new RecordComponentAttributeAppender.Factory.Compound(new RecordComponentAttributeAppender.Factory[] { this.recordComponentAttributeAppenderFactory, recordComponentAttributeAppenderFactory }), this.transformer, this.token);
                    }
                    
                    public Optional<U> transform(final Transformer<RecordComponentDescription> transformer) {
                        return new RecordComponentDefinitionAdapter(this.recordComponentAttributeAppenderFactory, new Transformer.Compound<RecordComponentDescription>((Transformer<RecordComponentDescription>[])new Transformer[] { this.transformer, transformer }), this.token);
                    }
                    
                    @Override
                    protected Builder<U> materialize() {
                        return Adapter.this.materialize(Adapter.this.instrumentedType.withRecordComponent(this.token), Adapter.this.fieldRegistry, Adapter.this.methodRegistry, Adapter.this.recordComponentRegistry.prepend(new LatentMatcher.ForRecordComponentToken(this.token), this.recordComponentAttributeAppenderFactory, this.transformer), Adapter.this.typeAttributeAppender, Adapter.this.asmVisitorWrapper, Adapter.this.classFileVersion, Adapter.this.auxiliaryTypeNamingStrategy, Adapter.this.annotationValueFilterFactory, Adapter.this.annotationRetention, Adapter.this.implementationContextFactory, Adapter.this.methodGraphCompiler, Adapter.this.typeValidation, Adapter.this.visibilityBridgeStrategy, Adapter.this.classReaderFactory, Adapter.this.classWriterFactory, Adapter.this.ignoredMethods, Adapter.this.auxiliaryTypes);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.recordComponentAttributeAppenderFactory.equals(((RecordComponentDefinitionAdapter)o).recordComponentAttributeAppenderFactory) && this.token.equals(((RecordComponentDefinitionAdapter)o).token) && this.transformer.equals(((RecordComponentDefinitionAdapter)o).transformer) && Adapter.this.equals(((RecordComponentDefinitionAdapter)o).this$0));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.recordComponentAttributeAppenderFactory.hashCode()) * 31 + this.token.hashCode()) * 31 + this.transformer.hashCode()) * 31 + Adapter.this.hashCode();
                    }
                }
                
                protected class RecordComponentMatchAdapter extends Optional.AbstractBase<U>
                {
                    private final LatentMatcher<? super RecordComponentDescription> matcher;
                    private final RecordComponentAttributeAppender.Factory recordComponentAttributeAppenderFactory;
                    private final Transformer<RecordComponentDescription> transformer;
                    
                    protected RecordComponentMatchAdapter(final Adapter this$0, final LatentMatcher<? super RecordComponentDescription> matcher) {
                        this(matcher, RecordComponentAttributeAppender.NoOp.INSTANCE, Transformer.NoOp.make());
                    }
                    
                    protected RecordComponentMatchAdapter(final LatentMatcher<? super RecordComponentDescription> matcher, final RecordComponentAttributeAppender.Factory recordComponentAttributeAppenderFactory, final Transformer<RecordComponentDescription> transformer) {
                        this.matcher = matcher;
                        this.recordComponentAttributeAppenderFactory = recordComponentAttributeAppenderFactory;
                        this.transformer = transformer;
                    }
                    
                    public Optional<U> annotateRecordComponent(final Collection<? extends AnnotationDescription> annotations) {
                        return this.attribute(new RecordComponentAttributeAppender.Explicit(new ArrayList<AnnotationDescription>(annotations)));
                    }
                    
                    public Optional<U> attribute(final RecordComponentAttributeAppender.Factory recordComponentAttributeAppenderFactory) {
                        return new RecordComponentMatchAdapter(this.matcher, new RecordComponentAttributeAppender.Factory.Compound(new RecordComponentAttributeAppender.Factory[] { this.recordComponentAttributeAppenderFactory, recordComponentAttributeAppenderFactory }), this.transformer);
                    }
                    
                    public Optional<U> transform(final Transformer<RecordComponentDescription> transformer) {
                        return new RecordComponentMatchAdapter(this.matcher, this.recordComponentAttributeAppenderFactory, new Transformer.Compound<RecordComponentDescription>((Transformer<RecordComponentDescription>[])new Transformer[] { this.transformer, transformer }));
                    }
                    
                    @Override
                    protected Builder<U> materialize() {
                        return Adapter.this.materialize(Adapter.this.instrumentedType, Adapter.this.fieldRegistry, Adapter.this.methodRegistry, Adapter.this.recordComponentRegistry.prepend(this.matcher, this.recordComponentAttributeAppenderFactory, this.transformer), Adapter.this.typeAttributeAppender, Adapter.this.asmVisitorWrapper, Adapter.this.classFileVersion, Adapter.this.auxiliaryTypeNamingStrategy, Adapter.this.annotationValueFilterFactory, Adapter.this.annotationRetention, Adapter.this.implementationContextFactory, Adapter.this.methodGraphCompiler, Adapter.this.typeValidation, Adapter.this.visibilityBridgeStrategy, Adapter.this.classReaderFactory, Adapter.this.classWriterFactory, Adapter.this.ignoredMethods, Adapter.this.auxiliaryTypes);
                    }
                }
            }
        }
        
        public interface RecordComponentDefinition<S>
        {
            Optional<S> annotateRecordComponent(final Annotation... p0);
            
            Optional<S> annotateRecordComponent(final List<? extends Annotation> p0);
            
            Optional<S> annotateRecordComponent(final AnnotationDescription... p0);
            
            Optional<S> annotateRecordComponent(final Collection<? extends AnnotationDescription> p0);
            
            Optional<S> attribute(final RecordComponentAttributeAppender.Factory p0);
            
            Optional<S> transform(final Transformer<RecordComponentDescription> p0);
            
            public interface Optional<U> extends RecordComponentDefinition<U>, Builder<U>
            {
                public abstract static class AbstractBase<U> extends Delegator<U> implements Optional<U>
                {
                    public Optional<U> annotateRecordComponent(final Annotation... annotation) {
                        return this.annotateRecordComponent(Arrays.asList((Annotation[])annotation));
                    }
                    
                    public Optional<U> annotateRecordComponent(final List<? extends Annotation> annotations) {
                        return this.annotateRecordComponent((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
                    }
                    
                    public Optional<U> annotateRecordComponent(final AnnotationDescription... annotation) {
                        return this.annotateRecordComponent(Arrays.asList(annotation));
                    }
                }
            }
        }
        
        public interface InnerTypeDefinition<S> extends Builder<S>
        {
            Builder<S> asAnonymousType();
            
            public interface ForType<U> extends InnerTypeDefinition<U>
            {
                Builder<U> asMemberType();
            }
        }
        
        public interface MethodDefinition<S> extends Builder<S>
        {
            MethodDefinition<S> annotateMethod(final Annotation... p0);
            
            MethodDefinition<S> annotateMethod(final List<? extends Annotation> p0);
            
            MethodDefinition<S> annotateMethod(final AnnotationDescription... p0);
            
            MethodDefinition<S> annotateMethod(final Collection<? extends AnnotationDescription> p0);
            
            MethodDefinition<S> annotateParameter(final int p0, final Annotation... p1);
            
            MethodDefinition<S> annotateParameter(final int p0, final List<? extends Annotation> p1);
            
            MethodDefinition<S> annotateParameter(final int p0, final AnnotationDescription... p1);
            
            MethodDefinition<S> annotateParameter(final int p0, final Collection<? extends AnnotationDescription> p1);
            
            MethodDefinition<S> attribute(final MethodAttributeAppender.Factory p0);
            
            MethodDefinition<S> transform(final Transformer<MethodDescription> p0);
            
            public abstract static class AbstractBase<U> extends Delegator<U> implements MethodDefinition<U>
            {
                public MethodDefinition<U> annotateMethod(final Annotation... annotation) {
                    return this.annotateMethod(Arrays.asList((Annotation[])annotation));
                }
                
                public MethodDefinition<U> annotateMethod(final List<? extends Annotation> annotations) {
                    return this.annotateMethod((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
                }
                
                public MethodDefinition<U> annotateMethod(final AnnotationDescription... annotation) {
                    return this.annotateMethod(Arrays.asList(annotation));
                }
                
                public MethodDefinition<U> annotateParameter(final int index, final Annotation... annotation) {
                    return this.annotateParameter(index, Arrays.asList((Annotation[])annotation));
                }
                
                public MethodDefinition<U> annotateParameter(final int index, final List<? extends Annotation> annotations) {
                    return this.annotateParameter(index, (Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
                }
                
                public MethodDefinition<U> annotateParameter(final int index, final AnnotationDescription... annotation) {
                    return this.annotateParameter(index, Arrays.asList(annotation));
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected abstract static class Adapter<V> extends ReceiverTypeDefinition.AbstractBase<V>
                {
                    protected final MethodRegistry.Handler handler;
                    protected final MethodAttributeAppender.Factory methodAttributeAppenderFactory;
                    protected final Transformer<MethodDescription> transformer;
                    
                    protected Adapter(final MethodRegistry.Handler handler, final MethodAttributeAppender.Factory methodAttributeAppenderFactory, final Transformer<MethodDescription> transformer) {
                        this.handler = handler;
                        this.methodAttributeAppenderFactory = methodAttributeAppenderFactory;
                        this.transformer = transformer;
                    }
                    
                    public MethodDefinition<V> attribute(final MethodAttributeAppender.Factory methodAttributeAppenderFactory) {
                        return this.materialize(this.handler, new MethodAttributeAppender.Factory.Compound(new MethodAttributeAppender.Factory[] { this.methodAttributeAppenderFactory, methodAttributeAppenderFactory }), this.transformer);
                    }
                    
                    public MethodDefinition<V> transform(final Transformer<MethodDescription> transformer) {
                        return this.materialize(this.handler, this.methodAttributeAppenderFactory, new Transformer.Compound<MethodDescription>((Transformer<MethodDescription>[])new Transformer[] { this.transformer, transformer }));
                    }
                    
                    protected abstract MethodDefinition<V> materialize(final MethodRegistry.Handler p0, final MethodAttributeAppender.Factory p1, final Transformer<MethodDescription> p2);
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.handler.equals(((Adapter)o).handler) && this.methodAttributeAppenderFactory.equals(((Adapter)o).methodAttributeAppenderFactory) && this.transformer.equals(((Adapter)o).transformer));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.handler.hashCode()) * 31 + this.methodAttributeAppenderFactory.hashCode()) * 31 + this.transformer.hashCode();
                    }
                }
            }
            
            public interface ReceiverTypeDefinition<U> extends MethodDefinition<U>
            {
                MethodDefinition<U> receiverType(final AnnotatedElement p0);
                
                MethodDefinition<U> receiverType(final TypeDescription.Generic p0);
                
                public abstract static class AbstractBase<V> extends MethodDefinition.AbstractBase<V> implements ReceiverTypeDefinition<V>
                {
                    public MethodDefinition<V> receiverType(final AnnotatedElement receiverType) {
                        return this.receiverType(TypeDefinition.Sort.describeAnnotated(receiverType));
                    }
                }
            }
            
            public interface ParameterDefinition<U> extends ExceptionDefinition<U>
            {
                Annotatable<U> withParameter(final Type p0, final String p1, final ModifierContributor.ForParameter... p2);
                
                Annotatable<U> withParameter(final Type p0, final String p1, final Collection<? extends ModifierContributor.ForParameter> p2);
                
                Annotatable<U> withParameter(final Type p0, final String p1, final int p2);
                
                Annotatable<U> withParameter(final TypeDefinition p0, final String p1, final ModifierContributor.ForParameter... p2);
                
                Annotatable<U> withParameter(final TypeDefinition p0, final String p1, final Collection<? extends ModifierContributor.ForParameter> p2);
                
                Annotatable<U> withParameter(final TypeDefinition p0, final String p1, final int p2);
                
                public abstract static class AbstractBase<V> extends ExceptionDefinition.AbstractBase<V> implements ParameterDefinition<V>
                {
                    public ParameterDefinition.Annotatable<V> withParameter(final Type type, final String name, final ModifierContributor.ForParameter... modifierContributor) {
                        return this.withParameter(type, name, Arrays.asList(modifierContributor));
                    }
                    
                    public ParameterDefinition.Annotatable<V> withParameter(final Type type, final String name, final Collection<? extends ModifierContributor.ForParameter> modifierContributors) {
                        return this.withParameter(type, name, ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)modifierContributors).resolve());
                    }
                    
                    public ParameterDefinition.Annotatable<V> withParameter(final Type type, final String name, final int modifiers) {
                        return this.withParameter(TypeDefinition.Sort.describe(type), name, modifiers);
                    }
                    
                    public ParameterDefinition.Annotatable<V> withParameter(final TypeDefinition type, final String name, final ModifierContributor.ForParameter... modifierContributor) {
                        return this.withParameter(type, name, Arrays.asList(modifierContributor));
                    }
                    
                    public ParameterDefinition.Annotatable<V> withParameter(final TypeDefinition type, final String name, final Collection<? extends ModifierContributor.ForParameter> modifierContributors) {
                        return this.withParameter(type, name, ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)modifierContributors).resolve());
                    }
                }
                
                public interface Annotatable<V> extends ParameterDefinition<V>
                {
                    Annotatable<V> annotateParameter(final Annotation... p0);
                    
                    Annotatable<V> annotateParameter(final List<? extends Annotation> p0);
                    
                    Annotatable<V> annotateParameter(final AnnotationDescription... p0);
                    
                    Annotatable<V> annotateParameter(final Collection<? extends AnnotationDescription> p0);
                    
                    public abstract static class AbstractBase<W> extends ParameterDefinition.AbstractBase<W> implements ParameterDefinition.Annotatable<W>
                    {
                        public ParameterDefinition.Annotatable<W> annotateParameter(final Annotation... annotation) {
                            return this.annotateParameter(Arrays.asList((Annotation[])annotation));
                        }
                        
                        public ParameterDefinition.Annotatable<W> annotateParameter(final List<? extends Annotation> annotations) {
                            return this.annotateParameter((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
                        }
                        
                        public ParameterDefinition.Annotatable<W> annotateParameter(final AnnotationDescription... annotation) {
                            return this.annotateParameter(Arrays.asList(annotation));
                        }
                        
                        protected abstract static class Adapter<X> extends AbstractBase<X>
                        {
                            public ParameterDefinition.Annotatable<X> withParameter(final TypeDefinition type, final String name, final int modifiers) {
                                return this.materialize().withParameter(type, name, modifiers);
                            }
                            
                            public ExceptionDefinition<X> throwing(final Collection<? extends TypeDefinition> types) {
                                return this.materialize().throwing(types);
                            }
                            
                            public TypeVariableDefinition.Annotatable<X> typeVariable(final String symbol, final Collection<? extends TypeDefinition> bounds) {
                                return this.materialize().typeVariable(symbol, bounds);
                            }
                            
                            public ReceiverTypeDefinition<X> intercept(final Implementation implementation) {
                                return this.materialize().intercept(implementation);
                            }
                            
                            public ReceiverTypeDefinition<X> withoutCode() {
                                return this.materialize().withoutCode();
                            }
                            
                            public ReceiverTypeDefinition<X> defaultValue(final AnnotationValue<?, ?> annotationValue) {
                                return this.materialize().defaultValue(annotationValue);
                            }
                            
                            @Override
                            public <V> ReceiverTypeDefinition<X> defaultValue(final V value, final Class<? extends V> type) {
                                return this.materialize().defaultValue(value, type);
                            }
                            
                            protected abstract ParameterDefinition<X> materialize();
                        }
                    }
                }
                
                public interface Initial<V> extends ParameterDefinition<V>, Simple<V>
                {
                    ExceptionDefinition<V> withParameters(final Type... p0);
                    
                    ExceptionDefinition<V> withParameters(final List<? extends Type> p0);
                    
                    ExceptionDefinition<V> withParameters(final TypeDefinition... p0);
                    
                    ExceptionDefinition<V> withParameters(final Collection<? extends TypeDefinition> p0);
                    
                    public abstract static class AbstractBase<W> extends ParameterDefinition.AbstractBase<W> implements Initial<W>
                    {
                        public ParameterDefinition.Simple.Annotatable<W> withParameter(final Type type) {
                            return this.withParameter(TypeDefinition.Sort.describe(type));
                        }
                        
                        public ExceptionDefinition<W> withParameters(final Type... type) {
                            return this.withParameters(Arrays.asList((Type[])type));
                        }
                        
                        public ExceptionDefinition<W> withParameters(final List<? extends Type> types) {
                            return this.withParameters((Collection<? extends TypeDefinition>)new TypeList.Generic.ForLoadedTypes(types));
                        }
                        
                        public ExceptionDefinition<W> withParameters(final TypeDefinition... type) {
                            return this.withParameters(Arrays.asList(type));
                        }
                        
                        public ExceptionDefinition<W> withParameters(final Collection<? extends TypeDefinition> types) {
                            ParameterDefinition.Simple<W> parameterDefinition = this;
                            for (final TypeDefinition type : types) {
                                parameterDefinition = parameterDefinition.withParameter(type);
                            }
                            return parameterDefinition;
                        }
                    }
                }
                
                public interface Simple<V> extends ExceptionDefinition<V>
                {
                    Annotatable<V> withParameter(final Type p0);
                    
                    Annotatable<V> withParameter(final TypeDefinition p0);
                    
                    public abstract static class AbstractBase<W> extends ExceptionDefinition.AbstractBase<W> implements ParameterDefinition.Simple<W>
                    {
                        public ParameterDefinition.Simple.Annotatable<W> withParameter(final Type type) {
                            return this.withParameter(TypeDefinition.Sort.describe(type));
                        }
                    }
                    
                    public interface Annotatable<V> extends Simple<V>
                    {
                        Annotatable<V> annotateParameter(final Annotation... p0);
                        
                        Annotatable<V> annotateParameter(final List<? extends Annotation> p0);
                        
                        Annotatable<V> annotateParameter(final AnnotationDescription... p0);
                        
                        Annotatable<V> annotateParameter(final Collection<? extends AnnotationDescription> p0);
                        
                        public abstract static class AbstractBase<W> extends ParameterDefinition.Simple.AbstractBase<W> implements ParameterDefinition.Simple.Annotatable<W>
                        {
                            public ParameterDefinition.Simple.Annotatable<W> annotateParameter(final Annotation... annotation) {
                                return this.annotateParameter(Arrays.asList((Annotation[])annotation));
                            }
                            
                            public ParameterDefinition.Simple.Annotatable<W> annotateParameter(final List<? extends Annotation> annotations) {
                                return this.annotateParameter((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
                            }
                            
                            public ParameterDefinition.Simple.Annotatable<W> annotateParameter(final AnnotationDescription... annotation) {
                                return this.annotateParameter(Arrays.asList(annotation));
                            }
                            
                            protected abstract static class Adapter<X> extends AbstractBase<X>
                            {
                                public ParameterDefinition.Simple.Annotatable<X> withParameter(final TypeDefinition type) {
                                    return this.materialize().withParameter(type);
                                }
                                
                                public ExceptionDefinition<X> throwing(final Collection<? extends TypeDefinition> types) {
                                    return this.materialize().throwing(types);
                                }
                                
                                public TypeVariableDefinition.Annotatable<X> typeVariable(final String symbol, final Collection<? extends TypeDefinition> bounds) {
                                    return this.materialize().typeVariable(symbol, bounds);
                                }
                                
                                public ReceiverTypeDefinition<X> intercept(final Implementation implementation) {
                                    return this.materialize().intercept(implementation);
                                }
                                
                                public ReceiverTypeDefinition<X> withoutCode() {
                                    return this.materialize().withoutCode();
                                }
                                
                                public ReceiverTypeDefinition<X> defaultValue(final AnnotationValue<?, ?> annotationValue) {
                                    return this.materialize().defaultValue(annotationValue);
                                }
                                
                                @Override
                                public <V> ReceiverTypeDefinition<X> defaultValue(final V value, final Class<? extends V> type) {
                                    return this.materialize().defaultValue(value, type);
                                }
                                
                                protected abstract ParameterDefinition.Simple<X> materialize();
                            }
                        }
                    }
                }
            }
            
            public interface ExceptionDefinition<U> extends TypeVariableDefinition<U>
            {
                ExceptionDefinition<U> throwing(final Type... p0);
                
                ExceptionDefinition<U> throwing(final List<? extends Type> p0);
                
                ExceptionDefinition<U> throwing(final TypeDefinition... p0);
                
                ExceptionDefinition<U> throwing(final Collection<? extends TypeDefinition> p0);
                
                public abstract static class AbstractBase<V> extends TypeVariableDefinition.AbstractBase<V> implements ExceptionDefinition<V>
                {
                    public ExceptionDefinition<V> throwing(final Type... type) {
                        return this.throwing(Arrays.asList((Type[])type));
                    }
                    
                    public ExceptionDefinition<V> throwing(final List<? extends Type> types) {
                        return this.throwing((Collection<? extends TypeDefinition>)new TypeList.Generic.ForLoadedTypes(types));
                    }
                    
                    public ExceptionDefinition<V> throwing(final TypeDefinition... type) {
                        return this.throwing(Arrays.asList(type));
                    }
                }
            }
            
            public interface TypeVariableDefinition<U> extends ImplementationDefinition<U>
            {
                Annotatable<U> typeVariable(final String p0);
                
                Annotatable<U> typeVariable(final String p0, final Type... p1);
                
                Annotatable<U> typeVariable(final String p0, final List<? extends Type> p1);
                
                Annotatable<U> typeVariable(final String p0, final TypeDefinition... p1);
                
                Annotatable<U> typeVariable(final String p0, final Collection<? extends TypeDefinition> p1);
                
                public abstract static class AbstractBase<V> extends ImplementationDefinition.AbstractBase<V> implements TypeVariableDefinition<V>
                {
                    public Annotatable<V> typeVariable(final String symbol) {
                        return this.typeVariable(symbol, Collections.singletonList(Object.class));
                    }
                    
                    public Annotatable<V> typeVariable(final String symbol, final Type... bound) {
                        return this.typeVariable(symbol, Arrays.asList((Type[])bound));
                    }
                    
                    public Annotatable<V> typeVariable(final String symbol, final List<? extends Type> bounds) {
                        return this.typeVariable(symbol, (Collection<? extends TypeDefinition>)new TypeList.Generic.ForLoadedTypes(bounds));
                    }
                    
                    public Annotatable<V> typeVariable(final String symbol, final TypeDefinition... bound) {
                        return this.typeVariable(symbol, Arrays.asList(bound));
                    }
                }
                
                public interface Annotatable<V> extends TypeVariableDefinition<V>
                {
                    Annotatable<V> annotateTypeVariable(final Annotation... p0);
                    
                    Annotatable<V> annotateTypeVariable(final List<? extends Annotation> p0);
                    
                    Annotatable<V> annotateTypeVariable(final AnnotationDescription... p0);
                    
                    Annotatable<V> annotateTypeVariable(final Collection<? extends AnnotationDescription> p0);
                    
                    public abstract static class AbstractBase<W> extends TypeVariableDefinition.AbstractBase<W> implements Annotatable<W>
                    {
                        public Annotatable<W> annotateTypeVariable(final Annotation... annotation) {
                            return this.annotateTypeVariable(Arrays.asList((Annotation[])annotation));
                        }
                        
                        public Annotatable<W> annotateTypeVariable(final List<? extends Annotation> annotations) {
                            return this.annotateTypeVariable((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
                        }
                        
                        public Annotatable<W> annotateTypeVariable(final AnnotationDescription... annotation) {
                            return this.annotateTypeVariable(Arrays.asList(annotation));
                        }
                        
                        protected abstract static class Adapter<X> extends AbstractBase<X>
                        {
                            public Annotatable<X> typeVariable(final String symbol, final Collection<? extends TypeDefinition> bounds) {
                                return this.materialize().typeVariable(symbol, bounds);
                            }
                            
                            public ReceiverTypeDefinition<X> intercept(final Implementation implementation) {
                                return this.materialize().intercept(implementation);
                            }
                            
                            public ReceiverTypeDefinition<X> withoutCode() {
                                return this.materialize().withoutCode();
                            }
                            
                            public ReceiverTypeDefinition<X> defaultValue(final AnnotationValue<?, ?> annotationValue) {
                                return this.materialize().defaultValue(annotationValue);
                            }
                            
                            @Override
                            public <V> ReceiverTypeDefinition<X> defaultValue(final V value, final Class<? extends V> type) {
                                return this.materialize().defaultValue(value, type);
                            }
                            
                            protected abstract ParameterDefinition<X> materialize();
                        }
                    }
                }
            }
            
            public interface ImplementationDefinition<U>
            {
                ReceiverTypeDefinition<U> intercept(final Implementation p0);
                
                ReceiverTypeDefinition<U> withoutCode();
                
                ReceiverTypeDefinition<U> defaultValue(final AnnotationValue<?, ?> p0);
                
                 <W> ReceiverTypeDefinition<U> defaultValue(final W p0, final Class<? extends W> p1);
                
                public abstract static class AbstractBase<V> implements ImplementationDefinition<V>
                {
                    public <W> ReceiverTypeDefinition<V> defaultValue(final W value, final Class<? extends W> type) {
                        return this.defaultValue(AnnotationDescription.ForLoadedAnnotation.asValue(value, type));
                    }
                }
                
                public interface Optional<V> extends ImplementationDefinition<V>, Builder<V>
                {
                }
            }
        }
        
        public interface TypeVariableDefinition<S> extends Builder<S>
        {
            TypeVariableDefinition<S> annotateTypeVariable(final Annotation... p0);
            
            TypeVariableDefinition<S> annotateTypeVariable(final List<? extends Annotation> p0);
            
            TypeVariableDefinition<S> annotateTypeVariable(final AnnotationDescription... p0);
            
            TypeVariableDefinition<S> annotateTypeVariable(final Collection<? extends AnnotationDescription> p0);
            
            public abstract static class AbstractBase<U> extends Delegator<U> implements TypeVariableDefinition<U>
            {
                public TypeVariableDefinition<U> annotateTypeVariable(final Annotation... annotation) {
                    return this.annotateTypeVariable(Arrays.asList((Annotation[])annotation));
                }
                
                public TypeVariableDefinition<U> annotateTypeVariable(final List<? extends Annotation> annotations) {
                    return this.annotateTypeVariable((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
                }
                
                public TypeVariableDefinition<U> annotateTypeVariable(final AnnotationDescription... annotation) {
                    return this.annotateTypeVariable(Arrays.asList(annotation));
                }
            }
        }
        
        public interface FieldDefinition<S>
        {
            Optional<S> annotateField(final Annotation... p0);
            
            Optional<S> annotateField(final List<? extends Annotation> p0);
            
            Optional<S> annotateField(final AnnotationDescription... p0);
            
            Optional<S> annotateField(final Collection<? extends AnnotationDescription> p0);
            
            Optional<S> attribute(final FieldAttributeAppender.Factory p0);
            
            Optional<S> transform(final Transformer<FieldDescription> p0);
            
            public interface Optional<U> extends FieldDefinition<U>, Builder<U>
            {
                public abstract static class AbstractBase<U> extends Delegator<U> implements Optional<U>
                {
                    public Optional<U> annotateField(final Annotation... annotation) {
                        return this.annotateField(Arrays.asList((Annotation[])annotation));
                    }
                    
                    public Optional<U> annotateField(final List<? extends Annotation> annotations) {
                        return this.annotateField((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
                    }
                    
                    public Optional<U> annotateField(final AnnotationDescription... annotation) {
                        return this.annotateField(Arrays.asList(annotation));
                    }
                }
                
                public interface Valuable<V> extends FieldDefinition.Valuable<V>, Optional<V>
                {
                    public abstract static class AbstractBase<U> extends Optional.AbstractBase<U> implements Valuable<U>
                    {
                        public Optional<U> value(final boolean value) {
                            return this.defaultValue((int)(value ? 1 : 0));
                        }
                        
                        public Optional<U> value(final int value) {
                            return this.defaultValue(value);
                        }
                        
                        public Optional<U> value(final long value) {
                            return this.defaultValue(value);
                        }
                        
                        public Optional<U> value(final float value) {
                            return this.defaultValue(value);
                        }
                        
                        public Optional<U> value(final double value) {
                            return this.defaultValue(value);
                        }
                        
                        public Optional<U> value(final String value) {
                            if (value == null) {
                                throw new IllegalArgumentException("Cannot define 'null' as constant value");
                            }
                            return this.defaultValue(value);
                        }
                        
                        protected abstract Optional<U> defaultValue(final Object p0);
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        private abstract static class Adapter<V> extends AbstractBase<V>
                        {
                            protected final FieldAttributeAppender.Factory fieldAttributeAppenderFactory;
                            protected final Transformer<FieldDescription> transformer;
                            @MaybeNull
                            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                            protected final Object defaultValue;
                            
                            protected Adapter(final FieldAttributeAppender.Factory fieldAttributeAppenderFactory, final Transformer<FieldDescription> transformer, @MaybeNull final Object defaultValue) {
                                this.fieldAttributeAppenderFactory = fieldAttributeAppenderFactory;
                                this.transformer = transformer;
                                this.defaultValue = defaultValue;
                            }
                            
                            public Optional<V> attribute(final FieldAttributeAppender.Factory fieldAttributeAppenderFactory) {
                                return this.materialize(new FieldAttributeAppender.Factory.Compound(new FieldAttributeAppender.Factory[] { this.fieldAttributeAppenderFactory, fieldAttributeAppenderFactory }), this.transformer, this.defaultValue);
                            }
                            
                            public Optional<V> transform(final Transformer<FieldDescription> transformer) {
                                return this.materialize(this.fieldAttributeAppenderFactory, new Transformer.Compound<FieldDescription>((Transformer<FieldDescription>[])new Transformer[] { this.transformer, transformer }), this.defaultValue);
                            }
                            
                            @Override
                            protected Optional<V> defaultValue(final Object defaultValue) {
                                return this.materialize(this.fieldAttributeAppenderFactory, this.transformer, defaultValue);
                            }
                            
                            protected abstract Optional<V> materialize(final FieldAttributeAppender.Factory p0, final Transformer<FieldDescription> p1, @MaybeNull final Object p2);
                            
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
                                if (!this.fieldAttributeAppenderFactory.equals(((Adapter)o).fieldAttributeAppenderFactory)) {
                                    return false;
                                }
                                if (!this.transformer.equals(((Adapter)o).transformer)) {
                                    return false;
                                }
                                final Object defaultValue = this.defaultValue;
                                final Object defaultValue2 = ((Adapter)o).defaultValue;
                                final Object o3;
                                final Object o2 = o3 = defaultValue;
                                if (defaultValue2 != null) {
                                    if (o3 != null) {
                                        if (!o2.equals(defaultValue2)) {
                                            return false;
                                        }
                                        return true;
                                    }
                                }
                                else if (o3 == null) {
                                    return true;
                                }
                                return false;
                            }
                            
                            @Override
                            public int hashCode() {
                                final int n = ((this.getClass().hashCode() * 31 + this.fieldAttributeAppenderFactory.hashCode()) * 31 + this.transformer.hashCode()) * 31;
                                final Object defaultValue = this.defaultValue;
                                if (defaultValue != null) {
                                    final int n2 = n + defaultValue.hashCode();
                                }
                                return n;
                            }
                        }
                    }
                }
            }
            
            public interface Valuable<U> extends FieldDefinition<U>
            {
                Optional<U> value(final boolean p0);
                
                Optional<U> value(final int p0);
                
                Optional<U> value(final long p0);
                
                Optional<U> value(final float p0);
                
                Optional<U> value(final double p0);
                
                Optional<U> value(final String p0);
            }
        }
    }
    
    public interface Unloaded<T> extends DynamicType
    {
        Loaded<T> load(@MaybeNull final ClassLoader p0);
        
         <S extends ClassLoader> Loaded<T> load(@MaybeNull final S p0, final ClassLoadingStrategy<? super S> p1);
        
        Unloaded<T> include(final DynamicType... p0);
        
        Unloaded<T> include(final List<? extends DynamicType> p0);
    }
    
    public interface Loaded<T> extends DynamicType
    {
        Class<? extends T> getLoaded();
        
        Map<TypeDescription, Class<?>> getLoadedAuxiliaryTypes();
        
        Map<TypeDescription, Class<?>> getAllLoaded();
    }
}
