// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.asm;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class ModifierAdjustment extends AsmVisitorWrapper.AbstractBase
{
    private final List<Adjustment<TypeDescription>> typeAdjustments;
    private final List<Adjustment<FieldDescription.InDefinedShape>> fieldAdjustments;
    private final List<Adjustment<MethodDescription>> methodAdjustments;
    
    public ModifierAdjustment() {
        this(Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }
    
    protected ModifierAdjustment(final List<Adjustment<TypeDescription>> typeAdjustments, final List<Adjustment<FieldDescription.InDefinedShape>> fieldAdjustments, final List<Adjustment<MethodDescription>> methodAdjustments) {
        this.typeAdjustments = typeAdjustments;
        this.fieldAdjustments = fieldAdjustments;
        this.methodAdjustments = methodAdjustments;
    }
    
    public ModifierAdjustment withTypeModifiers(final ModifierContributor.ForType... modifierContributor) {
        return this.withTypeModifiers(Arrays.asList(modifierContributor));
    }
    
    public ModifierAdjustment withTypeModifiers(final List<? extends ModifierContributor.ForType> modifierContributors) {
        return this.withTypeModifiers(ElementMatchers.any(), modifierContributors);
    }
    
    public ModifierAdjustment withTypeModifiers(final ElementMatcher<? super TypeDescription> matcher, final ModifierContributor.ForType... modifierContributor) {
        return this.withTypeModifiers(matcher, Arrays.asList(modifierContributor));
    }
    
    public ModifierAdjustment withTypeModifiers(final ElementMatcher<? super TypeDescription> matcher, final List<? extends ModifierContributor.ForType> modifierContributors) {
        return new ModifierAdjustment(CompoundList.of(new Adjustment<TypeDescription>(matcher, ModifierContributor.Resolver.of((Collection<?>)modifierContributors)), this.typeAdjustments), this.fieldAdjustments, this.methodAdjustments);
    }
    
    public ModifierAdjustment withFieldModifiers(final ModifierContributor.ForField... modifierContributor) {
        return this.withFieldModifiers(Arrays.asList(modifierContributor));
    }
    
    public ModifierAdjustment withFieldModifiers(final List<? extends ModifierContributor.ForField> modifierContributors) {
        return this.withFieldModifiers(ElementMatchers.any(), modifierContributors);
    }
    
    public ModifierAdjustment withFieldModifiers(final ElementMatcher<? super FieldDescription.InDefinedShape> matcher, final ModifierContributor.ForField... modifierContributor) {
        return this.withFieldModifiers(matcher, Arrays.asList(modifierContributor));
    }
    
    public ModifierAdjustment withFieldModifiers(final ElementMatcher<? super FieldDescription.InDefinedShape> matcher, final List<? extends ModifierContributor.ForField> modifierContributors) {
        return new ModifierAdjustment(this.typeAdjustments, CompoundList.of(new Adjustment<FieldDescription.InDefinedShape>(matcher, ModifierContributor.Resolver.of((Collection<?>)modifierContributors)), this.fieldAdjustments), this.methodAdjustments);
    }
    
    public ModifierAdjustment withMethodModifiers(final ModifierContributor.ForMethod... modifierContributor) {
        return this.withMethodModifiers(Arrays.asList(modifierContributor));
    }
    
    public ModifierAdjustment withMethodModifiers(final List<? extends ModifierContributor.ForMethod> modifierContributors) {
        return this.withMethodModifiers(ElementMatchers.any(), modifierContributors);
    }
    
    public ModifierAdjustment withMethodModifiers(final ElementMatcher<? super MethodDescription> matcher, final ModifierContributor.ForMethod... modifierContributor) {
        return this.withMethodModifiers(matcher, Arrays.asList(modifierContributor));
    }
    
    public ModifierAdjustment withMethodModifiers(final ElementMatcher<? super MethodDescription> matcher, final List<? extends ModifierContributor.ForMethod> modifierContributors) {
        return this.withInvokableModifiers(ElementMatchers.isMethod().and((ElementMatcher<? super Object>)matcher), modifierContributors);
    }
    
    public ModifierAdjustment withConstructorModifiers(final ModifierContributor.ForMethod... modifierContributor) {
        return this.withConstructorModifiers(Arrays.asList(modifierContributor));
    }
    
    public ModifierAdjustment withConstructorModifiers(final List<? extends ModifierContributor.ForMethod> modifierContributors) {
        return this.withConstructorModifiers(ElementMatchers.any(), modifierContributors);
    }
    
    public ModifierAdjustment withConstructorModifiers(final ElementMatcher<? super MethodDescription> matcher, final ModifierContributor.ForMethod... modifierContributor) {
        return this.withConstructorModifiers(matcher, Arrays.asList(modifierContributor));
    }
    
    public ModifierAdjustment withConstructorModifiers(final ElementMatcher<? super MethodDescription> matcher, final List<? extends ModifierContributor.ForMethod> modifierContributors) {
        return this.withInvokableModifiers(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)matcher), modifierContributors);
    }
    
    public ModifierAdjustment withInvokableModifiers(final ModifierContributor.ForMethod... modifierContributor) {
        return this.withInvokableModifiers(Arrays.asList(modifierContributor));
    }
    
    public ModifierAdjustment withInvokableModifiers(final List<? extends ModifierContributor.ForMethod> modifierContributors) {
        return this.withInvokableModifiers(ElementMatchers.any(), modifierContributors);
    }
    
    public ModifierAdjustment withInvokableModifiers(final ElementMatcher<? super MethodDescription> matcher, final ModifierContributor.ForMethod... modifierContributor) {
        return this.withInvokableModifiers(matcher, Arrays.asList(modifierContributor));
    }
    
    public ModifierAdjustment withInvokableModifiers(final ElementMatcher<? super MethodDescription> matcher, final List<? extends ModifierContributor.ForMethod> modifierContributors) {
        return new ModifierAdjustment(this.typeAdjustments, this.fieldAdjustments, CompoundList.of(new Adjustment<MethodDescription>(matcher, ModifierContributor.Resolver.of((Collection<?>)modifierContributors)), this.methodAdjustments));
    }
    
    public ModifierAdjustingClassVisitor wrap(final TypeDescription instrumentedType, final ClassVisitor classVisitor, final Implementation.Context implementationContext, final TypePool typePool, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final int writerFlags, final int readerFlags) {
        final Map<String, FieldDescription.InDefinedShape> mappedFields = new HashMap<String, FieldDescription.InDefinedShape>();
        for (final FieldDescription.InDefinedShape fieldDescription : fields) {
            mappedFields.put(fieldDescription.getInternalName() + fieldDescription.getDescriptor(), fieldDescription);
        }
        final Map<String, MethodDescription> mappedMethods = new HashMap<String, MethodDescription>();
        for (final MethodDescription methodDescription : CompoundList.of((List<? extends MethodDescription.Latent.TypeInitializer>)methods, new MethodDescription.Latent.TypeInitializer(instrumentedType))) {
            mappedMethods.put(methodDescription.getInternalName() + methodDescription.getDescriptor(), methodDescription);
        }
        return new ModifierAdjustingClassVisitor(classVisitor, this.typeAdjustments, this.fieldAdjustments, this.methodAdjustments, instrumentedType, mappedFields, mappedMethods);
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.typeAdjustments.equals(((ModifierAdjustment)o).typeAdjustments) && this.fieldAdjustments.equals(((ModifierAdjustment)o).fieldAdjustments) && this.methodAdjustments.equals(((ModifierAdjustment)o).methodAdjustments));
    }
    
    @Override
    public int hashCode() {
        return ((this.getClass().hashCode() * 31 + this.typeAdjustments.hashCode()) * 31 + this.fieldAdjustments.hashCode()) * 31 + this.methodAdjustments.hashCode();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class Adjustment<T> implements ElementMatcher<T>
    {
        private final ElementMatcher<? super T> matcher;
        private final ModifierContributor.Resolver<?> resolver;
        
        protected Adjustment(final ElementMatcher<? super T> matcher, final ModifierContributor.Resolver<?> resolver) {
            this.matcher = matcher;
            this.resolver = resolver;
        }
        
        public boolean matches(@MaybeNull final T target) {
            return this.matcher.matches(target);
        }
        
        protected int resolve(final int modifiers) {
            return this.resolver.resolve(modifiers);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Adjustment)o).matcher) && this.resolver.equals(((Adjustment)o).resolver));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.resolver.hashCode();
        }
    }
    
    protected static class ModifierAdjustingClassVisitor extends ClassVisitor
    {
        private final List<Adjustment<TypeDescription>> typeAdjustments;
        private final List<Adjustment<FieldDescription.InDefinedShape>> fieldAdjustments;
        private final List<Adjustment<MethodDescription>> methodAdjustments;
        private final TypeDescription instrumentedType;
        private final Map<String, FieldDescription.InDefinedShape> fields;
        private final Map<String, MethodDescription> methods;
        
        protected ModifierAdjustingClassVisitor(final ClassVisitor classVisitor, final List<Adjustment<TypeDescription>> typeAdjustments, final List<Adjustment<FieldDescription.InDefinedShape>> fieldAdjustments, final List<Adjustment<MethodDescription>> methodAdjustments, final TypeDescription instrumentedType, final Map<String, FieldDescription.InDefinedShape> fields, final Map<String, MethodDescription> methods) {
            super(OpenedClassReader.ASM_API, classVisitor);
            this.typeAdjustments = typeAdjustments;
            this.fieldAdjustments = fieldAdjustments;
            this.methodAdjustments = methodAdjustments;
            this.instrumentedType = instrumentedType;
            this.fields = fields;
            this.methods = methods;
        }
        
        @Override
        public void visit(final int version, int modifiers, final String internalName, @MaybeNull final String signature, @MaybeNull final String superClassName, @MaybeNull final String[] interfaceName) {
            for (final Adjustment<TypeDescription> adjustment : this.typeAdjustments) {
                if (adjustment.matches(this.instrumentedType)) {
                    modifiers = adjustment.resolve(modifiers);
                    break;
                }
            }
            super.visit(version, modifiers, internalName, signature, superClassName, interfaceName);
        }
        
        @Override
        public void visitInnerClass(final String internalName, @MaybeNull final String outerName, @MaybeNull final String innerName, int modifiers) {
            if (this.instrumentedType.getInternalName().equals(internalName)) {
                for (final Adjustment<TypeDescription> adjustment : this.typeAdjustments) {
                    if (adjustment.matches(this.instrumentedType)) {
                        modifiers = adjustment.resolve(modifiers);
                        break;
                    }
                }
            }
            super.visitInnerClass(internalName, outerName, innerName, modifiers);
        }
        
        @MaybeNull
        @Override
        public FieldVisitor visitField(int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final Object value) {
            final FieldDescription.InDefinedShape fieldDescription = this.fields.get(internalName + descriptor);
            if (fieldDescription != null) {
                for (final Adjustment<FieldDescription.InDefinedShape> adjustment : this.fieldAdjustments) {
                    if (adjustment.matches(fieldDescription)) {
                        modifiers = adjustment.resolve(modifiers);
                        break;
                    }
                }
            }
            return super.visitField(modifiers, internalName, descriptor, signature, value);
        }
        
        @MaybeNull
        @Override
        public MethodVisitor visitMethod(int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exception) {
            final MethodDescription methodDescription = this.methods.get(internalName + descriptor);
            if (methodDescription != null) {
                for (final Adjustment<MethodDescription> adjustment : this.methodAdjustments) {
                    if (adjustment.matches(methodDescription)) {
                        modifiers = adjustment.resolve(modifiers);
                        break;
                    }
                }
            }
            return super.visitMethod(modifiers, internalName, descriptor, signature, exception);
        }
    }
}
