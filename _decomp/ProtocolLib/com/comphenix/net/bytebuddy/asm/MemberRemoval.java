// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.asm;

import com.comphenix.net.bytebuddy.utility.OpenedClassReader;
import com.comphenix.net.bytebuddy.utility.nullability.AlwaysNull;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;
import javax.annotation.meta.When;
import javax.annotation.Nonnull;
import com.comphenix.net.bytebuddy.jar.asm.FieldVisitor;
import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Map;
import java.util.List;
import com.comphenix.net.bytebuddy.utility.CompoundList;
import java.util.HashMap;
import com.comphenix.net.bytebuddy.description.method.MethodList;
import com.comphenix.net.bytebuddy.description.field.FieldList;
import com.comphenix.net.bytebuddy.pool.TypePool;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.jar.asm.ClassVisitor;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.description.field.FieldDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class MemberRemoval extends AsmVisitorWrapper.AbstractBase
{
    private final ElementMatcher.Junction<FieldDescription.InDefinedShape> fieldMatcher;
    private final ElementMatcher.Junction<MethodDescription> methodMatcher;
    
    public MemberRemoval() {
        this(ElementMatchers.none(), ElementMatchers.none());
    }
    
    protected MemberRemoval(final ElementMatcher.Junction<FieldDescription.InDefinedShape> fieldMatcher, final ElementMatcher.Junction<MethodDescription> methodMatcher) {
        this.fieldMatcher = fieldMatcher;
        this.methodMatcher = methodMatcher;
    }
    
    public MemberRemoval stripFields(final ElementMatcher<? super FieldDescription.InDefinedShape> matcher) {
        return new MemberRemoval(this.fieldMatcher.or(matcher), this.methodMatcher);
    }
    
    public MemberRemoval stripMethods(final ElementMatcher<? super MethodDescription> matcher) {
        return this.stripInvokables(ElementMatchers.isMethod().and((ElementMatcher<? super Object>)matcher));
    }
    
    public MemberRemoval stripConstructors(final ElementMatcher<? super MethodDescription> matcher) {
        return this.stripInvokables(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)matcher));
    }
    
    public MemberRemoval stripInvokables(final ElementMatcher<? super MethodDescription> matcher) {
        return new MemberRemoval(this.fieldMatcher, this.methodMatcher.or(matcher));
    }
    
    public ClassVisitor wrap(final TypeDescription instrumentedType, final ClassVisitor classVisitor, final Implementation.Context implementationContext, final TypePool typePool, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final int writerFlags, final int readerFlags) {
        final Map<String, FieldDescription.InDefinedShape> mappedFields = new HashMap<String, FieldDescription.InDefinedShape>();
        for (final FieldDescription.InDefinedShape fieldDescription : fields) {
            mappedFields.put(fieldDescription.getInternalName() + fieldDescription.getDescriptor(), fieldDescription);
        }
        final Map<String, MethodDescription> mappedMethods = new HashMap<String, MethodDescription>();
        for (final MethodDescription methodDescription : CompoundList.of((List<? extends MethodDescription.Latent.TypeInitializer>)methods, new MethodDescription.Latent.TypeInitializer(instrumentedType))) {
            mappedMethods.put(methodDescription.getInternalName() + methodDescription.getDescriptor(), methodDescription);
        }
        return new MemberRemovingClassVisitor(classVisitor, this.fieldMatcher, this.methodMatcher, mappedFields, mappedMethods);
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.fieldMatcher.equals(((MemberRemoval)o).fieldMatcher) && this.methodMatcher.equals(((MemberRemoval)o).methodMatcher));
    }
    
    @Override
    public int hashCode() {
        return (this.getClass().hashCode() * 31 + this.fieldMatcher.hashCode()) * 31 + this.methodMatcher.hashCode();
    }
    
    protected static class MemberRemovingClassVisitor extends ClassVisitor
    {
        @Nonnull(when = When.NEVER)
        private static final FieldVisitor REMOVE_FIELD;
        @AlwaysNull
        private static final MethodVisitor REMOVE_METHOD;
        private final ElementMatcher.Junction<FieldDescription.InDefinedShape> fieldMatcher;
        private final ElementMatcher.Junction<MethodDescription> methodMatcher;
        private final Map<String, FieldDescription.InDefinedShape> fields;
        private final Map<String, MethodDescription> methods;
        
        protected MemberRemovingClassVisitor(final ClassVisitor classVisitor, final ElementMatcher.Junction<FieldDescription.InDefinedShape> fieldMatcher, final ElementMatcher.Junction<MethodDescription> methodMatcher, final Map<String, FieldDescription.InDefinedShape> fields, final Map<String, MethodDescription> methods) {
            super(OpenedClassReader.ASM_API, classVisitor);
            this.fieldMatcher = fieldMatcher;
            this.methodMatcher = methodMatcher;
            this.fields = fields;
            this.methods = methods;
        }
        
        @MaybeNull
        @Override
        public FieldVisitor visitField(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final Object value) {
            final FieldDescription.InDefinedShape fieldDescription = this.fields.get(internalName + descriptor);
            return (fieldDescription != null && this.fieldMatcher.matches(fieldDescription)) ? MemberRemovingClassVisitor.REMOVE_FIELD : super.visitField(modifiers, internalName, descriptor, signature, value);
        }
        
        @MaybeNull
        @Override
        public MethodVisitor visitMethod(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exception) {
            final MethodDescription methodDescription = this.methods.get(internalName + descriptor);
            return (methodDescription != null && this.methodMatcher.matches(methodDescription)) ? MemberRemovingClassVisitor.REMOVE_METHOD : super.visitMethod(modifiers, internalName, descriptor, signature, exception);
        }
        
        static {
            REMOVE_FIELD = null;
            REMOVE_METHOD = null;
        }
    }
}
