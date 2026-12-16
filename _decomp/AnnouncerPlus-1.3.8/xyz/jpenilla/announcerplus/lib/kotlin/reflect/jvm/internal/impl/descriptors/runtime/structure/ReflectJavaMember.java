// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import java.lang.reflect.Modifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import org.jetbrains.annotations.Nullable;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import java.util.List;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.AnnotatedElement;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Member;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;

@SourceDebugExtension({ "SMAP\nReflectJavaMember.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaMember.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaMember\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n1#2:106\n*E\n" })
public abstract class ReflectJavaMember extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, JavaMember
{
    @NotNull
    public abstract Member getMember();
    
    @NotNull
    @Override
    public AnnotatedElement getElement() {
        final Member member = this.getMember();
        Intrinsics.checkNotNull(member, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement)member;
    }
    
    @Override
    public int getModifiers() {
        return this.getMember().getModifiers();
    }
    
    @NotNull
    @Override
    public Name getName() {
        final String name = this.getMember().getName();
        if (name != null) {
            final String it = name;
            final int n = 0;
            final Name name2;
            if ((name2 = Name.identifier(it)) != null) {
                return name2;
            }
        }
        return SpecialNames.NO_NAME_PROVIDED;
    }
    
    @NotNull
    @Override
    public ReflectJavaClass getContainingClass() {
        final Class<?> declaringClass = this.getMember().getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
        return new ReflectJavaClass(declaringClass);
    }
    
    @NotNull
    protected final List<JavaValueParameter> getValueParameters(@NotNull final Type[] parameterTypes, @NotNull final Annotation[][] parameterAnnotations, final boolean isVararg) {
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(parameterAnnotations, "parameterAnnotations");
        final ArrayList result = new ArrayList(parameterTypes.length);
        final List<String> loadParameterNames;
        final List names = loadParameterNames = Java8ParameterNamesLoader.INSTANCE.loadParameterNames(this.getMember());
        final int shift = (loadParameterNames != null) ? (loadParameterNames.size() - parameterTypes.length) : 0;
        for (int i = 0; i < parameterTypes.length; ++i) {
            final ReflectJavaType type = ReflectJavaType.Factory.create(parameterTypes[i]);
            final List list = names;
            String s;
            if (list != null) {
                final List $this$getValueParameters_u24lambda_u241 = list;
                final int n = 0;
                if ((s = CollectionsKt___CollectionsKt.getOrNull((List<? extends String>)$this$getValueParameters_u24lambda_u241, i + shift)) == null) {
                    throw new IllegalStateException(("No parameter with index " + i + '+' + shift + " (name=" + this.getName() + " type=" + type + ") in " + this).toString());
                }
            }
            else {
                s = null;
            }
            final String name = s;
            final boolean isParamVararg = isVararg && i == ArraysKt___ArraysKt.getLastIndex(parameterTypes);
            result.add(new ReflectJavaValueParameter(type, parameterAnnotations[i], name, isParamVararg));
        }
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ReflectJavaMember && Intrinsics.areEqual(this.getMember(), ((ReflectJavaMember)other).getMember());
    }
    
    @Override
    public int hashCode() {
        return this.getMember().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.getMember();
    }
    
    @NotNull
    @Override
    public List<ReflectJavaAnnotation> getAnnotations() {
        final AnnotatedElement element = this.getElement();
        if (element != null) {
            final Annotation[] declaredAnnotations = element.getDeclaredAnnotations();
            final Object o;
            if (declaredAnnotations != null && (o = ReflectJavaAnnotationOwnerKt.getAnnotations(declaredAnnotations)) != null) {
                return (List<ReflectJavaAnnotation>)o;
            }
        }
        Object o = CollectionsKt__CollectionsKt.emptyList();
        return (List<ReflectJavaAnnotation>)o;
    }
    
    @Nullable
    @Override
    public ReflectJavaAnnotation findAnnotation(final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        final AnnotatedElement element = this.getElement();
        if (element != null) {
            final Annotation[] declaredAnnotations = element.getDeclaredAnnotations();
            if (declaredAnnotations != null) {
                return ReflectJavaAnnotationOwnerKt.findAnnotation(declaredAnnotations, fqName);
            }
        }
        return null;
    }
    
    @Override
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }
    
    @Override
    public boolean isAbstract() {
        return Modifier.isAbstract(this.getModifiers());
    }
    
    @Override
    public boolean isStatic() {
        return Modifier.isStatic(this.getModifiers());
    }
    
    @Override
    public boolean isFinal() {
        return Modifier.isFinal(this.getModifiers());
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final int modifiers = this.getModifiers();
        final int n = 0;
        return Modifier.isPublic(modifiers) ? Visibilities.Public.INSTANCE : (Modifier.isPrivate(modifiers) ? Visibilities.Private.INSTANCE : (Modifier.isProtected(modifiers) ? (Modifier.isStatic(modifiers) ? JavaVisibilities.ProtectedStaticVisibility.INSTANCE : ((Visibility)JavaVisibilities.ProtectedAndPackage.INSTANCE)) : JavaVisibilities.PackageVisibility.INSTANCE));
    }
}
