// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.type.PrimitiveWrapperHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.HCANNHelper;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.ResolvedField;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.ResolvedMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedTypeWithMembers;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ClassmateContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.AnnotationOverrides;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.AnnotationConfiguration;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.ResolvedMember;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.GenericsHelper;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;

public class ConverterHelper
{
    public static ParameterizedType extractAttributeConverterParameterizedType(final Class<? extends AttributeConverter<?, ?>> base) {
        return GenericsHelper.extractParameterizedType(base);
    }
    
    public static ResolvedType resolveAttributeType(final XProperty xProperty, final MetadataBuildingContext context) {
        return resolveMember(xProperty, context).getType();
    }
    
    public static ResolvedMember<? extends Member> resolveMember(final XProperty xProperty, final MetadataBuildingContext buildingContext) {
        final ClassmateContext classmateContext = buildingContext.getBootstrapContext().getClassmateContext();
        final ReflectionManager reflectionManager = buildingContext.getBootstrapContext().getReflectionManager();
        final ResolvedType declaringClassType = classmateContext.getTypeResolver().resolve(reflectionManager.toClass(xProperty.getDeclaringClass()), new Type[0]);
        final ResolvedTypeWithMembers declaringClassWithMembers = classmateContext.getMemberResolver().resolve(declaringClassType, null, null);
        final Member member = toMember(xProperty);
        if (member instanceof Method) {
            for (final ResolvedMethod resolvedMember : declaringClassWithMembers.getMemberMethods()) {
                if (resolvedMember.getName().equals(member.getName())) {
                    return resolvedMember;
                }
            }
        }
        else {
            if (!(member instanceof Field)) {
                throw new HibernateException("Unexpected java.lang.reflect.Member type from org.hibernate.annotations.common.reflection.java.JavaXMember : " + member);
            }
            for (final ResolvedField resolvedMember2 : declaringClassWithMembers.getMemberFields()) {
                if (resolvedMember2.getName().equals(member.getName())) {
                    return resolvedMember2;
                }
            }
        }
        throw new HibernateException("Could not locate resolved type information for attribute [" + member.getName() + "] from Classmate");
    }
    
    public static Member toMember(final XProperty xProperty) {
        try {
            return HCANNHelper.getUnderlyingMember(xProperty);
        }
        catch (final Exception e) {
            throw new HibernateException("Could not resolve member signature from XProperty reference", e);
        }
    }
    
    public static List<ResolvedType> resolveConverterClassParamTypes(final Class<? extends AttributeConverter<?, ?>> converterClass, final ClassmateContext context) {
        final ResolvedType converterType = context.getTypeResolver().resolve(converterClass, new Type[0]);
        final List<ResolvedType> converterParamTypes = converterType.typeParametersFor(AttributeConverter.class);
        if (converterParamTypes == null) {
            throw new AnnotationException("Could not extract type argument from attribute converter class '" + converterClass.getName());
        }
        if (converterParamTypes.size() != 2) {
            throw new AnnotationException("Unexpected type argument for attribute converter class '" + converterClass.getName() + "' (expected 2 type arguments, but found " + converterParamTypes.size());
        }
        return converterParamTypes;
    }
    
    public static boolean typesMatch(final ResolvedType converterDefinedType, final ResolvedType checkType) {
        Class<?> erasedCheckType = checkType.getErasedType();
        if (erasedCheckType.isPrimitive()) {
            erasedCheckType = PrimitiveWrapperHelper.getDescriptorByPrimitiveType(erasedCheckType).getWrapperClass();
        }
        else if (erasedCheckType.isArray()) {
            return converterDefinedType.getErasedType() == erasedCheckType;
        }
        if (!converterDefinedType.getErasedType().isAssignableFrom(erasedCheckType)) {
            return false;
        }
        if (converterDefinedType.getTypeParameters().isEmpty()) {
            return true;
        }
        if (checkType.getTypeParameters().isEmpty()) {
            return false;
        }
        if (converterDefinedType.getTypeParameters().size() != checkType.getTypeParameters().size()) {
            return false;
        }
        for (int i = 0; i < converterDefinedType.getTypeParameters().size(); ++i) {
            if (!typesMatch(converterDefinedType.getTypeParameters().get(i), checkType.getTypeParameters().get(i))) {
                return false;
            }
        }
        return true;
    }
}
