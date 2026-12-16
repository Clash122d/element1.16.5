// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaModule;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import java.lang.annotation.ElementType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ModifierReviewable;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.NamedElement;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import java.util.Iterator;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class ElementMatchers
{
    private ElementMatchers() {
        throw new UnsupportedOperationException("This class is a utility class and not supposed to be instantiated");
    }
    
    public static <T> ElementMatcher.Junction<T> failSafe(final ElementMatcher<? super T> matcher) {
        return new FailSafeMatcher<T>(matcher, false);
    }
    
    public static <T> ElementMatcher.Junction<T> cached(final ElementMatcher<? super T> matcher, final ConcurrentMap<? super T, Boolean> map) {
        return new CachingMatcher<T>(matcher, map);
    }
    
    public static <T> ElementMatcher.Junction<T> cached(final ElementMatcher<? super T> matcher, final int evictionSize) {
        if (evictionSize < 1) {
            throw new IllegalArgumentException("Eviction size must be a positive number: " + evictionSize);
        }
        return new CachingMatcher.WithInlineEviction<T>(matcher, new ConcurrentHashMap<Object, Boolean>(), evictionSize);
    }
    
    public static <T> ElementMatcher.Junction<T> is(@MaybeNull final Object value) {
        return (value == null) ? NullMatcher.make() : new EqualityMatcher<T>(value);
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> is(final Field field) {
        return is(new FieldDescription.ForLoadedField(field));
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> is(final FieldDescription.InDefinedShape field) {
        return definedField(new EqualityMatcher<Object>(field));
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> definedField(final ElementMatcher<? super FieldDescription.InDefinedShape> matcher) {
        return (ElementMatcher.Junction<T>)new DefinedShapeMatcher((ElementMatcher<? super ByteCodeElement.TypeDependant>)matcher);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> is(final Method method) {
        return is(new MethodDescription.ForLoadedMethod(method));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> is(final Constructor<?> constructor) {
        return is(new MethodDescription.ForLoadedConstructor(constructor));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> is(final MethodDescription.InDefinedShape method) {
        return definedMethod(new EqualityMatcher<Object>(method));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> definedMethod(final ElementMatcher<? super MethodDescription.InDefinedShape> matcher) {
        return (ElementMatcher.Junction<T>)new DefinedShapeMatcher((ElementMatcher<? super ByteCodeElement.TypeDependant>)matcher);
    }
    
    public static <T extends ParameterDescription> ElementMatcher.Junction<T> is(final ParameterDescription.InDefinedShape parameter) {
        return definedParameter(new EqualityMatcher<Object>(parameter));
    }
    
    public static <T extends ParameterDescription> ElementMatcher.Junction<T> definedParameter(final ElementMatcher<? super ParameterDescription.InDefinedShape> matcher) {
        return (ElementMatcher.Junction<T>)new DefinedShapeMatcher((ElementMatcher<? super ByteCodeElement.TypeDependant>)matcher);
    }
    
    public static <T extends ParameterDescription> ElementMatcher.Junction<T> hasType(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)hasGenericType(erasure(matcher));
    }
    
    public static <T extends ParameterDescription> ElementMatcher.Junction<T> hasGenericType(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        return new MethodParameterTypeMatcher<T>(matcher);
    }
    
    public static <T extends ParameterDescription> ElementMatcher.Junction<T> isMandated() {
        return ModifierMatcher.of(ModifierMatcher.Mode.MANDATED);
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> is(final Type type) {
        return is(TypeDefinition.Sort.describe(type));
    }
    
    public static <T extends AnnotationDescription> ElementMatcher.Junction<T> is(final Annotation annotation) {
        return is(AnnotationDescription.ForLoadedAnnotation.of(annotation));
    }
    
    public static <T> ElementMatcher.Junction<T> not(final ElementMatcher<? super T> matcher) {
        return new NegatingMatcher<T>(matcher);
    }
    
    public static <T> ElementMatcher.Junction<T> any() {
        return BooleanMatcher.of(true);
    }
    
    public static <T> ElementMatcher.Junction<T> none() {
        return BooleanMatcher.of(false);
    }
    
    public static <T> ElementMatcher.Junction<T> anyOf(final Object... value) {
        return anyOf(Arrays.asList(value));
    }
    
    public static <T> ElementMatcher.Junction<T> anyOf(final Iterable<?> values) {
        ElementMatcher.Junction<T> matcher = null;
        for (final Object value : values) {
            matcher = ((matcher == null) ? is(value) : matcher.or((ElementMatcher<? super T>)is(value)));
        }
        return (matcher == null) ? none() : matcher;
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> anyOf(final Type... value) {
        return anyOf(new TypeList.Generic.ForLoadedTypes(value));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> anyOf(final Constructor<?>... value) {
        return definedMethod(anyOf(new MethodList.ForLoadedMethods(value, new Method[0])));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> anyOf(final Method... value) {
        return definedMethod(anyOf(new MethodList.ForLoadedMethods(new Constructor[0], value)));
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> anyOf(final Field... value) {
        return definedField(anyOf(new FieldList.ForLoadedFields(value)));
    }
    
    public static <T extends AnnotationDescription> ElementMatcher.Junction<T> anyOf(final Annotation... value) {
        return anyOf(new AnnotationList.ForLoadedAnnotations(value));
    }
    
    public static <T> ElementMatcher.Junction<T> noneOf(final Object... value) {
        return noneOf(Arrays.asList(value));
    }
    
    public static <T> ElementMatcher.Junction<T> noneOf(final Iterable<?> values) {
        ElementMatcher.Junction<T> matcher = null;
        for (final Object value : values) {
            matcher = ((matcher == null) ? not((ElementMatcher<? super T>)is(value)) : matcher.and((ElementMatcher<? super T>)not(is(value))));
        }
        return (matcher == null) ? any() : matcher;
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> noneOf(final Type... value) {
        return noneOf(new TypeList.Generic.ForLoadedTypes(value));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> noneOf(final Constructor<?>... value) {
        return definedMethod(noneOf(new MethodList.ForLoadedMethods(value, new Method[0])));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> noneOf(final Method... value) {
        return definedMethod(noneOf(new MethodList.ForLoadedMethods(new Constructor[0], value)));
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> noneOf(final Field... value) {
        return definedField(noneOf(new FieldList.ForLoadedFields(value)));
    }
    
    public static <T extends AnnotationDescription> ElementMatcher.Junction<T> noneOf(final Annotation... value) {
        return noneOf(new AnnotationList.ForLoadedAnnotations(value));
    }
    
    public static <T> ElementMatcher.Junction<Iterable<? extends T>> whereAny(final ElementMatcher<? super T> matcher) {
        return (ElementMatcher.Junction<Iterable<? extends T>>)new CollectionItemMatcher((ElementMatcher<? super Object>)matcher);
    }
    
    public static <T> ElementMatcher.Junction<Iterable<? extends T>> whereNone(final ElementMatcher<? super T> matcher) {
        return not((ElementMatcher<? super Iterable<? extends T>>)whereAny((ElementMatcher<? super Object>)matcher));
    }
    
    public static <T extends TypeDescription.Generic> ElementMatcher.Junction<T> erasure(final Class<?> type) {
        return erasure(is(type));
    }
    
    public static <T extends TypeDescription.Generic> ElementMatcher.Junction<T> erasure(final TypeDescription type) {
        return erasure(is(type));
    }
    
    public static <T extends TypeDescription.Generic> ElementMatcher.Junction<T> erasure(final ElementMatcher<? super TypeDescription> matcher) {
        return new ErasureMatcher<T>(matcher);
    }
    
    public static <T extends Iterable<? extends TypeDescription.Generic>> ElementMatcher.Junction<T> erasures(final Class<?>... type) {
        return erasures((Iterable<? extends TypeDescription>)new TypeList.ForLoadedTypes(type));
    }
    
    public static <T extends Iterable<? extends TypeDescription.Generic>> ElementMatcher.Junction<T> erasures(final TypeDescription... type) {
        return erasures(Arrays.asList(type));
    }
    
    public static <T extends Iterable<? extends TypeDescription.Generic>> ElementMatcher.Junction<T> erasures(final Iterable<? extends TypeDescription> types) {
        final List<ElementMatcher<? super TypeDescription>> typeMatchers = new ArrayList<ElementMatcher<? super TypeDescription>>();
        for (final TypeDescription type : types) {
            typeMatchers.add(is(type));
        }
        return erasures((ElementMatcher<? super Iterable<? extends TypeDescription>>)new CollectionOneToOneMatcher((List<? extends ElementMatcher<? super Object>>)typeMatchers));
    }
    
    public static <T extends Iterable<? extends TypeDescription.Generic>> ElementMatcher.Junction<T> erasures(final ElementMatcher<? super Iterable<? extends TypeDescription>> matcher) {
        return new CollectionErasureMatcher<T>(matcher);
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> isVariable(final String symbol) {
        return isVariable(named(symbol));
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> isVariable(final ElementMatcher<? super NamedElement> matcher) {
        return new TypeSortMatcher(anyOf(new Object[] { TypeDefinition.Sort.VARIABLE, TypeDefinition.Sort.VARIABLE_SYMBOLIC })).and((ElementMatcher)matcher);
    }
    
    public static <T extends NamedElement> ElementMatcher.Junction<T> named(final String name) {
        return new NameMatcher<T>(new StringMatcher(name, StringMatcher.Mode.EQUALS_FULLY));
    }
    
    public static <T extends NamedElement> ElementMatcher.Junction<T> namedOneOf(final String... names) {
        return new NameMatcher<T>(new StringSetMatcher(new HashSet<String>(Arrays.asList(names))));
    }
    
    public static <T extends NamedElement> ElementMatcher.Junction<T> namedIgnoreCase(final String name) {
        return new NameMatcher<T>(new StringMatcher(name, StringMatcher.Mode.EQUALS_FULLY_IGNORE_CASE));
    }
    
    public static <T extends NamedElement> ElementMatcher.Junction<T> nameStartsWith(final String prefix) {
        return new NameMatcher<T>(new StringMatcher(prefix, StringMatcher.Mode.STARTS_WITH));
    }
    
    public static <T extends NamedElement> ElementMatcher.Junction<T> nameStartsWithIgnoreCase(final String prefix) {
        return new NameMatcher<T>(new StringMatcher(prefix, StringMatcher.Mode.STARTS_WITH_IGNORE_CASE));
    }
    
    public static <T extends NamedElement> ElementMatcher.Junction<T> nameEndsWith(final String suffix) {
        return new NameMatcher<T>(new StringMatcher(suffix, StringMatcher.Mode.ENDS_WITH));
    }
    
    public static <T extends NamedElement> ElementMatcher.Junction<T> nameEndsWithIgnoreCase(final String suffix) {
        return new NameMatcher<T>(new StringMatcher(suffix, StringMatcher.Mode.ENDS_WITH_IGNORE_CASE));
    }
    
    public static <T extends NamedElement> ElementMatcher.Junction<T> nameContains(final String infix) {
        return new NameMatcher<T>(new StringMatcher(infix, StringMatcher.Mode.CONTAINS));
    }
    
    public static <T extends NamedElement> ElementMatcher.Junction<T> nameContainsIgnoreCase(final String infix) {
        return new NameMatcher<T>(new StringMatcher(infix, StringMatcher.Mode.CONTAINS_IGNORE_CASE));
    }
    
    public static <T extends NamedElement> ElementMatcher.Junction<T> nameMatches(final String regex) {
        return new NameMatcher<T>(new StringMatcher(regex, StringMatcher.Mode.MATCHES));
    }
    
    public static <T extends NamedElement.WithOptionalName> ElementMatcher.Junction<T> isNamed() {
        return new IsNamedMatcher<T>();
    }
    
    public static <T extends NamedElement.WithDescriptor> ElementMatcher.Junction<T> hasDescriptor(final String descriptor) {
        return new DescriptorMatcher<T>(new StringMatcher(descriptor, StringMatcher.Mode.EQUALS_FULLY));
    }
    
    public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredBy(final Class<?> type) {
        return isDeclaredBy(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredBy(final TypeDescription type) {
        return isDeclaredBy(is(type));
    }
    
    public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredBy(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)isDeclaredByGeneric(erasure(matcher));
    }
    
    public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredByGeneric(final Type type) {
        return isDeclaredByGeneric(TypeDefinition.Sort.describe(type));
    }
    
    public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredByGeneric(final TypeDescription.Generic type) {
        return isDeclaredByGeneric(is(type));
    }
    
    public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredByGeneric(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        return new DeclaringTypeMatcher<T>(matcher);
    }
    
    public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isVisibleTo(final Class<?> type) {
        return isVisibleTo(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isVisibleTo(final TypeDescription type) {
        return new VisibilityMatcher<T>(type);
    }
    
    public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isAccessibleTo(final Class<?> type) {
        return isAccessibleTo(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isAccessibleTo(final TypeDescription type) {
        return new AccessibilityMatcher<T>(type);
    }
    
    public static <T extends ModifierReviewable.OfAbstraction> ElementMatcher.Junction<T> isAbstract() {
        return ModifierMatcher.of(ModifierMatcher.Mode.ABSTRACT);
    }
    
    public static <T extends ModifierReviewable.OfEnumeration> ElementMatcher.Junction<T> isEnum() {
        return ModifierMatcher.of(ModifierMatcher.Mode.ENUMERATION);
    }
    
    public static <T extends AnnotationSource> ElementMatcher.Junction<T> isAnnotatedWith(final Class<? extends Annotation> type) {
        return isAnnotatedWith(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends AnnotationSource> ElementMatcher.Junction<T> isAnnotatedWith(final TypeDescription type) {
        return isAnnotatedWith(is(type));
    }
    
    public static <T extends AnnotationSource> ElementMatcher.Junction<T> isAnnotatedWith(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)declaresAnnotation(annotationType(matcher));
    }
    
    public static <T extends AnnotationSource> ElementMatcher.Junction<T> declaresAnnotation(final ElementMatcher<? super AnnotationDescription> matcher) {
        return new DeclaringAnnotationMatcher<T>((ElementMatcher<? super AnnotationList>)new CollectionItemMatcher((ElementMatcher<? super Object>)matcher));
    }
    
    public static <T extends ModifierReviewable.OfByteCodeElement> ElementMatcher.Junction<T> isPublic() {
        return ModifierMatcher.of(ModifierMatcher.Mode.PUBLIC);
    }
    
    public static <T extends ModifierReviewable.OfByteCodeElement> ElementMatcher.Junction<T> isProtected() {
        return ModifierMatcher.of(ModifierMatcher.Mode.PROTECTED);
    }
    
    public static <T extends ModifierReviewable.OfByteCodeElement> ElementMatcher.Junction<T> isPackagePrivate() {
        return not((ElementMatcher<? super T>)isPublic().or((ElementMatcher<? super Object>)isProtected()).or((ElementMatcher<? super Object>)isPrivate()));
    }
    
    public static <T extends ModifierReviewable.OfByteCodeElement> ElementMatcher.Junction<T> isPrivate() {
        return ModifierMatcher.of(ModifierMatcher.Mode.PRIVATE);
    }
    
    public static <T extends ModifierReviewable.OfByteCodeElement> ElementMatcher.Junction<T> isStatic() {
        return ModifierMatcher.of(ModifierMatcher.Mode.STATIC);
    }
    
    public static <T extends ModifierReviewable> ElementMatcher.Junction<T> isFinal() {
        return ModifierMatcher.of(ModifierMatcher.Mode.FINAL);
    }
    
    public static <T extends ModifierReviewable> ElementMatcher.Junction<T> isSynthetic() {
        return ModifierMatcher.of(ModifierMatcher.Mode.SYNTHETIC);
    }
    
    public static <T extends ModifierReviewable.ForMethodDescription> ElementMatcher.Junction<T> isSynchronized() {
        return ModifierMatcher.of(ModifierMatcher.Mode.SYNCHRONIZED);
    }
    
    public static <T extends ModifierReviewable.ForMethodDescription> ElementMatcher.Junction<T> isNative() {
        return ModifierMatcher.of(ModifierMatcher.Mode.NATIVE);
    }
    
    public static <T extends ModifierReviewable.ForMethodDescription> ElementMatcher.Junction<T> isStrict() {
        return ModifierMatcher.of(ModifierMatcher.Mode.STRICT);
    }
    
    public static <T extends ModifierReviewable.ForMethodDescription> ElementMatcher.Junction<T> isVarArgs() {
        return ModifierMatcher.of(ModifierMatcher.Mode.VAR_ARGS);
    }
    
    public static <T extends ModifierReviewable.ForMethodDescription> ElementMatcher.Junction<T> isBridge() {
        return ModifierMatcher.of(ModifierMatcher.Mode.BRIDGE);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> returnsGeneric(final Type type) {
        return returnsGeneric(TypeDefinition.Sort.describe(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> returnsGeneric(final TypeDescription.Generic type) {
        return returnsGeneric(is(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> returns(final Class<?> type) {
        return returnsGeneric(erasure(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> returns(final TypeDescription type) {
        return returns(is(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> returns(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)returnsGeneric(erasure(matcher));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> returnsGeneric(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        return new MethodReturnTypeMatcher<T>(matcher);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArgument(final int index, final Type type) {
        return takesGenericArgument(index, TypeDefinition.Sort.describe(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArgument(final int index, final TypeDescription.Generic type) {
        return takesGenericArgument(index, is(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArgument(final int index, final ElementMatcher<? super TypeDescription.Generic> matcher) {
        return takesGenericArguments((ElementMatcher<? super Iterable<? extends TypeDescription.Generic>>)new CollectionElementMatcher(index, (ElementMatcher<? super Object>)matcher));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArguments(final Type... type) {
        return takesGenericArguments((List<? extends TypeDefinition>)new TypeList.Generic.ForLoadedTypes(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArguments(final TypeDefinition... type) {
        return takesGenericArguments(Arrays.asList((TypeDefinition[])type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArguments(final List<? extends TypeDefinition> types) {
        final List<ElementMatcher<? super TypeDescription.Generic>> typeMatchers = new ArrayList<ElementMatcher<? super TypeDescription.Generic>>();
        for (final TypeDefinition type : types) {
            typeMatchers.add(is(type));
        }
        return takesGenericArguments((ElementMatcher<? super Iterable<? extends TypeDescription.Generic>>)new CollectionOneToOneMatcher((List<? extends ElementMatcher<? super Object>>)typeMatchers));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArguments(final ElementMatcher<? super Iterable<? extends TypeDescription.Generic>> matchers) {
        return new MethodParametersMatcher<T>(new MethodParameterTypesMatcher<Object>(matchers));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArgument(final int index, final Class<?> type) {
        return takesArgument(index, TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArgument(final int index, final TypeDescription type) {
        return takesArgument(index, is(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArgument(final int index, final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)takesGenericArgument(index, erasure(matcher));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArguments(final Class<?>... type) {
        return takesGenericArguments(erasures(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArguments(final TypeDescription... type) {
        return takesGenericArguments(erasures(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArguments(final Iterable<? extends TypeDescription> types) {
        final List<ElementMatcher<? super TypeDescription.Generic>> typeMatchers = new ArrayList<ElementMatcher<? super TypeDescription.Generic>>();
        for (final TypeDescription type : types) {
            typeMatchers.add(erasure(type));
        }
        return takesGenericArguments((ElementMatcher<? super Iterable<? extends TypeDescription.Generic>>)new CollectionOneToOneMatcher((List<? extends ElementMatcher<? super Object>>)typeMatchers));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArguments(final ElementMatcher<? super Iterable<? extends TypeDescription>> matchers) {
        return new MethodParametersMatcher<T>(new MethodParameterTypesMatcher<Object>(erasures(matchers)));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArguments(final int length) {
        return new MethodParametersMatcher<T>(new CollectionSizeMatcher<Object>(length));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> takesNoArguments() {
        return takesArguments(0);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> hasParameters(final ElementMatcher<? super Iterable<? extends ParameterDescription>> matcher) {
        return new MethodParametersMatcher<T>(matcher);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> canThrow(final Class<? extends Throwable> exceptionType) {
        return canThrow(TypeDescription.ForLoadedType.of(exceptionType));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> canThrow(final TypeDescription exceptionType) {
        return (exceptionType.isAssignableTo(RuntimeException.class) || exceptionType.isAssignableTo(Error.class)) ? BooleanMatcher.of(true) : declaresGenericException((ElementMatcher<? super Iterable<? extends TypeDescription.Generic>>)new CollectionItemMatcher((ElementMatcher<? super Object>)erasure(isSuperTypeOf(exceptionType))));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> declaresGenericException(final Type exceptionType) {
        return declaresGenericException(TypeDefinition.Sort.describe(exceptionType));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> declaresGenericException(final TypeDescription.Generic exceptionType) {
        return (!exceptionType.getSort().isWildcard() && exceptionType.asErasure().isAssignableTo(Throwable.class)) ? declaresGenericException((ElementMatcher<? super Iterable<? extends TypeDescription.Generic>>)new CollectionItemMatcher(is(exceptionType))) : BooleanMatcher.of(false);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> declaresException(final Class<? extends Throwable> exceptionType) {
        return declaresException(TypeDescription.ForLoadedType.of(exceptionType));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> declaresException(final TypeDescription exceptionType) {
        return exceptionType.isAssignableTo(Throwable.class) ? declaresGenericException((ElementMatcher<? super Iterable<? extends TypeDescription.Generic>>)new CollectionItemMatcher((ElementMatcher<? super Object>)erasure(exceptionType))) : BooleanMatcher.of(false);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> declaresGenericException(final ElementMatcher<? super Iterable<? extends TypeDescription.Generic>> matcher) {
        return new MethodExceptionTypeMatcher<T>(matcher);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFrom(final Class<?> type) {
        return isOverriddenFrom(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFrom(final TypeDescription type) {
        return isOverriddenFrom(is(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFrom(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)isOverriddenFromGeneric(erasure(matcher));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFromGeneric(final Type type) {
        return isOverriddenFromGeneric(TypeDefinition.Sort.describe(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFromGeneric(final TypeDescription.Generic type) {
        return isOverriddenFromGeneric(is(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFromGeneric(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        return new MethodOverrideMatcher<T>(matcher);
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> isInterface() {
        return ModifierMatcher.of(ModifierMatcher.Mode.INTERFACE);
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> isAnnotation() {
        return ModifierMatcher.of(ModifierMatcher.Mode.ANNOTATION);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isMethod() {
        return MethodSortMatcher.of(MethodSortMatcher.Sort.METHOD);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isConstructor() {
        return MethodSortMatcher.of(MethodSortMatcher.Sort.CONSTRUCTOR);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isTypeInitializer() {
        return MethodSortMatcher.of(MethodSortMatcher.Sort.TYPE_INITIALIZER);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isVirtual() {
        return MethodSortMatcher.of(MethodSortMatcher.Sort.VIRTUAL);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isDefaultMethod() {
        return MethodSortMatcher.of(MethodSortMatcher.Sort.DEFAULT_METHOD);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isDefaultConstructor() {
        return isConstructor().and((ElementMatcher<? super T>)takesNoArguments());
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isMain() {
        return named("main").and((ElementMatcher<? super Object>)takesArguments(String[].class)).and((ElementMatcher<? super T>)returns(TypeDescription.ForLoadedType.of(Void.TYPE)).and((ElementMatcher<? super Object>)isStatic()).and((ElementMatcher<? super Object>)isPublic()));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isDefaultFinalizer() {
        return isFinalizer().and((ElementMatcher<? super T>)isDeclaredBy(TypeDescription.ForLoadedType.of(Object.class)));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isFinalizer() {
        return named("finalize").and((ElementMatcher<? super Object>)takesNoArguments()).and((ElementMatcher<? super T>)returns(TypeDescription.ForLoadedType.of(Void.TYPE)));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isHashCode() {
        return named("hashCode").and((ElementMatcher<? super Object>)takesNoArguments()).and((ElementMatcher<? super T>)returns(Integer.TYPE));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isEquals() {
        return named("equals").and((ElementMatcher<? super Object>)takesArguments(TypeDescription.ForLoadedType.of(Object.class))).and((ElementMatcher<? super T>)returns(Boolean.TYPE));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isClone() {
        return named("clone").and((ElementMatcher<? super T>)takesNoArguments());
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isToString() {
        return named("toString").and((ElementMatcher<? super Object>)takesNoArguments()).and((ElementMatcher<? super T>)returns(TypeDescription.ForLoadedType.of(String.class)));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isSetter() {
        return nameStartsWith("set").and((ElementMatcher<? super Object>)takesArguments(1)).and((ElementMatcher<? super T>)returns(TypeDescription.ForLoadedType.of(Void.TYPE)));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isSetter(final String property) {
        return isSetter().and((ElementMatcher<? super T>)((property.length() == 0) ? named("set") : named("set" + Character.toUpperCase(property.charAt(0)) + property.substring(1))));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isSetter(final Class<?> type) {
        return isSetter(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericSetter(final Type type) {
        return isGenericSetter(TypeDefinition.Sort.describe(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isSetter(final TypeDescription type) {
        return isSetter(is(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericSetter(final TypeDescription.Generic type) {
        return isGenericSetter(is(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isSetter(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)isGenericSetter(erasure(matcher));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericSetter(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        return isSetter().and((ElementMatcher<? super T>)takesGenericArguments((ElementMatcher<? super Iterable<? extends TypeDescription.Generic>>)new CollectionOneToOneMatcher((List<? extends ElementMatcher<? super Object>>)Collections.singletonList(matcher))));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGetter() {
        return takesNoArguments().and(not((ElementMatcher<? super Object>)returns(TypeDescription.ForLoadedType.of(Void.TYPE)))).and((ElementMatcher<? super T>)nameStartsWith("get").or(nameStartsWith("is").and((ElementMatcher<? super Object>)returnsGeneric(anyOf(Boolean.TYPE, Boolean.class)))));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGetter(final String property) {
        return isGetter().and((ElementMatcher<? super T>)((property.length() == 0) ? named("get").or((ElementMatcher<? super Object>)named("is")) : named("get" + Character.toUpperCase(property.charAt(0)) + property.substring(1)).or((ElementMatcher<? super Object>)named("is" + Character.toUpperCase(property.charAt(0)) + property.substring(1)))));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGetter(final Class<?> type) {
        return isGetter(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericGetter(final Type type) {
        return isGenericGetter(TypeDefinition.Sort.describe(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGetter(final TypeDescription type) {
        return isGetter(is(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericGetter(final TypeDescription.Generic type) {
        return isGenericGetter(is(type));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGetter(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)isGenericGetter(erasure(matcher));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericGetter(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        return isGetter().and((ElementMatcher<? super T>)returnsGeneric(matcher));
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> hasMethodName(final String internalName) {
        if ("<init>".equals(internalName)) {
            return isConstructor();
        }
        if ("<clinit>".equals(internalName)) {
            return isTypeInitializer();
        }
        return (ElementMatcher.Junction<T>)named(internalName);
    }
    
    public static <T extends MethodDescription> ElementMatcher.Junction<T> hasSignature(final MethodDescription.SignatureToken token) {
        return new SignatureTokenMatcher<T>(is(token));
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> isSubTypeOf(final Class<?> type) {
        return isSubTypeOf(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> isSubTypeOf(final TypeDescription type) {
        return new SubTypeMatcher<T>(type);
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> isSuperTypeOf(final Class<?> type) {
        return isSuperTypeOf(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> isSuperTypeOf(final TypeDescription type) {
        return new SuperTypeMatcher<T>(type);
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> hasSuperClass(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)hasGenericSuperClass(erasure(matcher));
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> hasGenericSuperClass(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        return new HasSuperClassMatcher<T>(matcher);
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> hasSuperType(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)hasGenericSuperType(erasure(matcher));
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> hasGenericSuperType(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        return new HasSuperTypeMatcher<T>(matcher);
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> inheritsAnnotation(final Class<?> type) {
        return inheritsAnnotation(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> inheritsAnnotation(final TypeDescription type) {
        return inheritsAnnotation(is(type));
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> inheritsAnnotation(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)hasAnnotation(annotationType(matcher));
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> hasAnnotation(final ElementMatcher<? super AnnotationDescription> matcher) {
        return new InheritedAnnotationMatcher<T>((ElementMatcher<? super AnnotationList>)new CollectionItemMatcher((ElementMatcher<? super Object>)matcher));
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> hasClassFileVersionAtLeast(final ClassFileVersion classFileVersion) {
        return new ClassFileVersionMatcher<T>(classFileVersion, false);
    }
    
    public static <T extends TypeDescription> ElementMatcher.Junction<T> hasClassFileVersionAtMost(final ClassFileVersion classFileVersion) {
        return new ClassFileVersionMatcher<T>(classFileVersion, true);
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> declaresField(final ElementMatcher<? super FieldDescription> matcher) {
        return new DeclaringFieldMatcher<T>((ElementMatcher<? super FieldList<? extends FieldDescription>>)new CollectionItemMatcher((ElementMatcher<? super Object>)matcher));
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> declaresMethod(final ElementMatcher<? super MethodDescription> matcher) {
        return new DeclaringMethodMatcher<T>((ElementMatcher<? super MethodList<? extends MethodDescription>>)new CollectionItemMatcher((ElementMatcher<? super Object>)matcher));
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> ofSort(final TypeDefinition.Sort sort) {
        return ofSort(is(sort));
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> ofSort(final ElementMatcher<? super TypeDefinition.Sort> matcher) {
        return new TypeSortMatcher<T>(matcher);
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> isPrimitive() {
        return new PrimitiveTypeMatcher<T>();
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> isArray() {
        return new ArrayTypeMatcher<T>();
    }
    
    public static <T extends TypeDefinition> ElementMatcher.Junction<T> isRecord() {
        return new RecordMatcher<T>();
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> genericFieldType(final Type fieldType) {
        return genericFieldType(TypeDefinition.Sort.describe(fieldType));
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> genericFieldType(final TypeDescription.Generic fieldType) {
        return genericFieldType(is(fieldType));
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> genericFieldType(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        return new FieldTypeMatcher<T>(matcher);
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> fieldType(final Class<?> fieldType) {
        return fieldType(TypeDescription.ForLoadedType.of(fieldType));
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> fieldType(final TypeDescription fieldType) {
        return fieldType(is(fieldType));
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> fieldType(final ElementMatcher<? super TypeDescription> matcher) {
        return (ElementMatcher.Junction<T>)genericFieldType(erasure(matcher));
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> isVolatile() {
        return ModifierMatcher.of(ModifierMatcher.Mode.VOLATILE);
    }
    
    public static <T extends FieldDescription> ElementMatcher.Junction<T> isTransient() {
        return ModifierMatcher.of(ModifierMatcher.Mode.TRANSIENT);
    }
    
    public static <T extends AnnotationDescription> ElementMatcher.Junction<T> annotationType(final Class<? extends Annotation> type) {
        return annotationType(TypeDescription.ForLoadedType.of(type));
    }
    
    public static <T extends AnnotationDescription> ElementMatcher.Junction<T> annotationType(final TypeDescription type) {
        return annotationType(is(type));
    }
    
    public static <T extends AnnotationDescription> ElementMatcher.Junction<T> annotationType(final ElementMatcher<? super TypeDescription> matcher) {
        return new AnnotationTypeMatcher<T>(matcher);
    }
    
    public static <T extends AnnotationDescription> ElementMatcher.Junction<T> targetsElement(final ElementType elementType) {
        return new AnnotationTargetMatcher<T>(elementType);
    }
    
    public static <T extends ClassLoader> ElementMatcher.Junction<T> isBootstrapClassLoader() {
        return NullMatcher.make();
    }
    
    public static <T extends ClassLoader> ElementMatcher.Junction<T> isSystemClassLoader() {
        return new EqualityMatcher<T>(ClassLoader.getSystemClassLoader());
    }
    
    public static <T extends ClassLoader> ElementMatcher.Junction<T> isExtensionClassLoader() {
        final ClassLoader classLoader = ClassLoader.getSystemClassLoader().getParent();
        return (ElementMatcher.Junction<T>)((classLoader == null) ? none() : new EqualityMatcher<Object>(classLoader));
    }
    
    public static <T extends ClassLoader> ElementMatcher.Junction<T> isChildOf(@MaybeNull final ClassLoader classLoader) {
        return (classLoader == ClassLoadingStrategy.BOOTSTRAP_LOADER) ? BooleanMatcher.of(true) : hasChild(is(classLoader));
    }
    
    public static <T extends ClassLoader> ElementMatcher.Junction<T> hasChild(final ElementMatcher<? super ClassLoader> matcher) {
        return new ClassLoaderHierarchyMatcher<T>(matcher);
    }
    
    public static <T extends ClassLoader> ElementMatcher.Junction<T> isParentOf(@MaybeNull final ClassLoader classLoader) {
        return (classLoader == ClassLoadingStrategy.BOOTSTRAP_LOADER) ? isBootstrapClassLoader() : new ClassLoaderParentMatcher<T>(classLoader);
    }
    
    public static <T extends ClassLoader> ElementMatcher.Junction<T> ofType(final ElementMatcher<? super TypeDescription> matcher) {
        return new InstanceTypeMatcher<T>(matcher);
    }
    
    public static <T extends JavaModule> ElementMatcher.Junction<T> supportsModules() {
        return not((ElementMatcher<? super T>)NullMatcher.make());
    }
}
