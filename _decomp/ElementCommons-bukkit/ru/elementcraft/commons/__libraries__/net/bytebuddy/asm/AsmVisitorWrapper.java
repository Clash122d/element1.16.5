// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.asm;

import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface AsmVisitorWrapper
{
    public static final int NO_FLAGS = 0;
    
    int mergeWriter(final int p0);
    
    int mergeReader(final int p0);
    
    ClassVisitor wrap(final TypeDescription p0, final ClassVisitor p1, final Implementation.Context p2, final TypePool p3, final FieldList<FieldDescription.InDefinedShape> p4, final MethodList<?> p5, final int p6, final int p7);
    
    public enum NoOp implements AsmVisitorWrapper
    {
        INSTANCE;
        
        public int mergeWriter(final int flags) {
            return flags;
        }
        
        public int mergeReader(final int flags) {
            return flags;
        }
        
        public ClassVisitor wrap(final TypeDescription instrumentedType, final ClassVisitor classVisitor, final Implementation.Context implementationContext, final TypePool typePool, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final int writerFlags, final int readerFlags) {
            return classVisitor;
        }
    }
    
    public abstract static class AbstractBase implements AsmVisitorWrapper
    {
        public int mergeWriter(final int flags) {
            return flags;
        }
        
        public int mergeReader(final int flags) {
            return flags;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForDeclaredFields extends AbstractBase
    {
        private final List<Entry> entries;
        
        public ForDeclaredFields() {
            this(Collections.emptyList());
        }
        
        protected ForDeclaredFields(final List<Entry> entries) {
            this.entries = entries;
        }
        
        public ForDeclaredFields field(final ElementMatcher<? super FieldDescription.InDefinedShape> matcher, final FieldVisitorWrapper... fieldVisitorWrapper) {
            return this.field(matcher, Arrays.asList(fieldVisitorWrapper));
        }
        
        public ForDeclaredFields field(final ElementMatcher<? super FieldDescription.InDefinedShape> matcher, final List<? extends FieldVisitorWrapper> fieldVisitorWrappers) {
            return new ForDeclaredFields(CompoundList.of(this.entries, new Entry(matcher, fieldVisitorWrappers)));
        }
        
        public ClassVisitor wrap(final TypeDescription instrumentedType, final ClassVisitor classVisitor, final Implementation.Context implementationContext, final TypePool typePool, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final int writerFlags, final int readerFlags) {
            final Map<String, FieldDescription.InDefinedShape> mapped = new HashMap<String, FieldDescription.InDefinedShape>();
            for (final FieldDescription.InDefinedShape fieldDescription : fields) {
                mapped.put(fieldDescription.getInternalName() + fieldDescription.getDescriptor(), fieldDescription);
            }
            return new DispatchingVisitor(classVisitor, instrumentedType, mapped);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.entries.equals(((ForDeclaredFields)o).entries));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.entries.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Entry implements ElementMatcher<FieldDescription.InDefinedShape>, FieldVisitorWrapper
        {
            private final ElementMatcher<? super FieldDescription.InDefinedShape> matcher;
            private final List<? extends FieldVisitorWrapper> fieldVisitorWrappers;
            
            protected Entry(final ElementMatcher<? super FieldDescription.InDefinedShape> matcher, final List<? extends FieldVisitorWrapper> fieldVisitorWrappers) {
                this.matcher = matcher;
                this.fieldVisitorWrappers = fieldVisitorWrappers;
            }
            
            public boolean matches(@MaybeNull final FieldDescription.InDefinedShape target) {
                return this.matcher.matches(target);
            }
            
            public FieldVisitor wrap(final TypeDescription instrumentedType, final FieldDescription.InDefinedShape fieldDescription, FieldVisitor fieldVisitor) {
                for (final FieldVisitorWrapper fieldVisitorWrapper : this.fieldVisitorWrappers) {
                    fieldVisitor = fieldVisitorWrapper.wrap(instrumentedType, fieldDescription, fieldVisitor);
                }
                return fieldVisitor;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Entry)o).matcher) && this.fieldVisitorWrappers.equals(((Entry)o).fieldVisitorWrappers));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.fieldVisitorWrappers.hashCode();
            }
        }
        
        protected class DispatchingVisitor extends ClassVisitor
        {
            private final TypeDescription instrumentedType;
            private final Map<String, FieldDescription.InDefinedShape> fields;
            
            protected DispatchingVisitor(final ClassVisitor classVisitor, final TypeDescription instrumentedType, final Map<String, FieldDescription.InDefinedShape> fields) {
                super(OpenedClassReader.ASM_API, classVisitor);
                this.instrumentedType = instrumentedType;
                this.fields = fields;
            }
            
            @MaybeNull
            @Override
            public FieldVisitor visitField(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final Object value) {
                FieldVisitor fieldVisitor = super.visitField(modifiers, internalName, descriptor, signature, value);
                final FieldDescription.InDefinedShape fieldDescription = this.fields.get(internalName + descriptor);
                if (fieldVisitor != null && fieldDescription != null) {
                    for (final Entry entry : ForDeclaredFields.this.entries) {
                        if (entry.matches(fieldDescription)) {
                            fieldVisitor = entry.wrap(this.instrumentedType, fieldDescription, fieldVisitor);
                        }
                    }
                }
                return fieldVisitor;
            }
        }
        
        public interface FieldVisitorWrapper
        {
            FieldVisitor wrap(final TypeDescription p0, final FieldDescription.InDefinedShape p1, final FieldVisitor p2);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForDeclaredMethods implements AsmVisitorWrapper
    {
        private final List<Entry> entries;
        private final int writerFlags;
        private final int readerFlags;
        
        public ForDeclaredMethods() {
            this(Collections.emptyList(), 0, 0);
        }
        
        protected ForDeclaredMethods(final List<Entry> entries, final int writerFlags, final int readerFlags) {
            this.entries = entries;
            this.writerFlags = writerFlags;
            this.readerFlags = readerFlags;
        }
        
        public ForDeclaredMethods method(final ElementMatcher<? super MethodDescription> matcher, final MethodVisitorWrapper... methodVisitorWrapper) {
            return this.method(matcher, Arrays.asList(methodVisitorWrapper));
        }
        
        public ForDeclaredMethods method(final ElementMatcher<? super MethodDescription> matcher, final List<? extends MethodVisitorWrapper> methodVisitorWrappers) {
            return this.invokable(ElementMatchers.isMethod().and((ElementMatcher<? super Object>)matcher), methodVisitorWrappers);
        }
        
        public ForDeclaredMethods constructor(final ElementMatcher<? super MethodDescription> matcher, final MethodVisitorWrapper... methodVisitorWrapper) {
            return this.constructor(matcher, Arrays.asList(methodVisitorWrapper));
        }
        
        public ForDeclaredMethods constructor(final ElementMatcher<? super MethodDescription> matcher, final List<? extends MethodVisitorWrapper> methodVisitorWrappers) {
            return this.invokable(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)matcher), methodVisitorWrappers);
        }
        
        public ForDeclaredMethods invokable(final ElementMatcher<? super MethodDescription> matcher, final MethodVisitorWrapper... methodVisitorWrapper) {
            return this.invokable(matcher, Arrays.asList(methodVisitorWrapper));
        }
        
        public ForDeclaredMethods invokable(final ElementMatcher<? super MethodDescription> matcher, final List<? extends MethodVisitorWrapper> methodVisitorWrappers) {
            return new ForDeclaredMethods(CompoundList.of(this.entries, new Entry(matcher, methodVisitorWrappers)), this.writerFlags, this.readerFlags);
        }
        
        public ForDeclaredMethods writerFlags(final int flags) {
            return new ForDeclaredMethods(this.entries, this.writerFlags | flags, this.readerFlags);
        }
        
        public ForDeclaredMethods readerFlags(final int flags) {
            return new ForDeclaredMethods(this.entries, this.writerFlags, this.readerFlags | flags);
        }
        
        public int mergeWriter(final int flags) {
            return flags | this.writerFlags;
        }
        
        public int mergeReader(final int flags) {
            return flags | this.readerFlags;
        }
        
        public ClassVisitor wrap(final TypeDescription instrumentedType, final ClassVisitor classVisitor, final Implementation.Context implementationContext, final TypePool typePool, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final int writerFlags, final int readerFlags) {
            final Map<String, MethodDescription> mapped = new HashMap<String, MethodDescription>();
            for (final MethodDescription methodDescription : CompoundList.of((List<? extends MethodDescription.Latent.TypeInitializer>)methods, new MethodDescription.Latent.TypeInitializer(instrumentedType))) {
                mapped.put(methodDescription.getInternalName() + methodDescription.getDescriptor(), methodDescription);
            }
            return new DispatchingVisitor(classVisitor, instrumentedType, implementationContext, typePool, mapped, writerFlags, readerFlags);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.writerFlags == ((ForDeclaredMethods)o).writerFlags && this.readerFlags == ((ForDeclaredMethods)o).readerFlags && this.entries.equals(((ForDeclaredMethods)o).entries));
        }
        
        @Override
        public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.entries.hashCode()) * 31 + this.writerFlags) * 31 + this.readerFlags;
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Entry implements ElementMatcher<MethodDescription>, MethodVisitorWrapper
        {
            private final ElementMatcher<? super MethodDescription> matcher;
            private final List<? extends MethodVisitorWrapper> methodVisitorWrappers;
            
            protected Entry(final ElementMatcher<? super MethodDescription> matcher, final List<? extends MethodVisitorWrapper> methodVisitorWrappers) {
                this.matcher = matcher;
                this.methodVisitorWrappers = methodVisitorWrappers;
            }
            
            public boolean matches(@MaybeNull final MethodDescription target) {
                return this.matcher.matches(target);
            }
            
            public MethodVisitor wrap(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, MethodVisitor methodVisitor, final Implementation.Context implementationContext, final TypePool typePool, final int writerFlags, final int readerFlags) {
                for (final MethodVisitorWrapper methodVisitorWrapper : this.methodVisitorWrappers) {
                    methodVisitor = methodVisitorWrapper.wrap(instrumentedType, instrumentedMethod, methodVisitor, implementationContext, typePool, writerFlags, readerFlags);
                }
                return methodVisitor;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Entry)o).matcher) && this.methodVisitorWrappers.equals(((Entry)o).methodVisitorWrappers));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.methodVisitorWrappers.hashCode();
            }
        }
        
        protected class DispatchingVisitor extends ClassVisitor
        {
            private final TypeDescription instrumentedType;
            private final Implementation.Context implementationContext;
            private final TypePool typePool;
            private final int writerFlags;
            private final int readerFlags;
            private final Map<String, MethodDescription> methods;
            
            protected DispatchingVisitor(final ClassVisitor classVisitor, final TypeDescription instrumentedType, final Implementation.Context implementationContext, final TypePool typePool, final Map<String, MethodDescription> methods, final int writerFlags, final int readerFlags) {
                super(OpenedClassReader.ASM_API, classVisitor);
                this.instrumentedType = instrumentedType;
                this.implementationContext = implementationContext;
                this.typePool = typePool;
                this.methods = methods;
                this.writerFlags = writerFlags;
                this.readerFlags = readerFlags;
            }
            
            @MaybeNull
            @Override
            public MethodVisitor visitMethod(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exceptions) {
                MethodVisitor methodVisitor = super.visitMethod(modifiers, internalName, descriptor, signature, exceptions);
                final MethodDescription methodDescription = this.methods.get(internalName + descriptor);
                if (methodVisitor != null && methodDescription != null) {
                    for (final Entry entry : ForDeclaredMethods.this.entries) {
                        if (entry.matches(methodDescription)) {
                            methodVisitor = entry.wrap(this.instrumentedType, methodDescription, methodVisitor, this.implementationContext, this.typePool, this.writerFlags, this.readerFlags);
                        }
                    }
                }
                return methodVisitor;
            }
        }
        
        public interface MethodVisitorWrapper
        {
            MethodVisitor wrap(final TypeDescription p0, final MethodDescription p1, final MethodVisitor p2, final Implementation.Context p3, final TypePool p4, final int p5, final int p6);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Compound implements AsmVisitorWrapper
    {
        private final List<AsmVisitorWrapper> asmVisitorWrappers;
        
        public Compound(final AsmVisitorWrapper... asmVisitorWrapper) {
            this(Arrays.asList(asmVisitorWrapper));
        }
        
        public Compound(final List<? extends AsmVisitorWrapper> asmVisitorWrappers) {
            this.asmVisitorWrappers = new ArrayList<AsmVisitorWrapper>();
            for (final AsmVisitorWrapper asmVisitorWrapper : asmVisitorWrappers) {
                if (asmVisitorWrapper instanceof Compound) {
                    this.asmVisitorWrappers.addAll(((Compound)asmVisitorWrapper).asmVisitorWrappers);
                }
                else {
                    if (asmVisitorWrapper instanceof NoOp) {
                        continue;
                    }
                    this.asmVisitorWrappers.add(asmVisitorWrapper);
                }
            }
        }
        
        public int mergeWriter(int flags) {
            for (final AsmVisitorWrapper asmVisitorWrapper : this.asmVisitorWrappers) {
                flags = asmVisitorWrapper.mergeWriter(flags);
            }
            return flags;
        }
        
        public int mergeReader(int flags) {
            for (final AsmVisitorWrapper asmVisitorWrapper : this.asmVisitorWrappers) {
                flags = asmVisitorWrapper.mergeReader(flags);
            }
            return flags;
        }
        
        public ClassVisitor wrap(final TypeDescription instrumentedType, ClassVisitor classVisitor, final Implementation.Context implementationContext, final TypePool typePool, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final int writerFlags, final int readerFlags) {
            for (final AsmVisitorWrapper asmVisitorWrapper : this.asmVisitorWrappers) {
                classVisitor = asmVisitorWrapper.wrap(instrumentedType, classVisitor, implementationContext, typePool, fields, methods, writerFlags, readerFlags);
            }
            return classVisitor;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.asmVisitorWrappers.equals(((Compound)o).asmVisitorWrappers));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.asmVisitorWrappers.hashCode();
        }
    }
}
