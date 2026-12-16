// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.RecordComponentVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.TypePath;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.TypeReference;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.AnnotationVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;

public interface AnnotationAppender
{
    @AlwaysNull
    public static final String NO_NAME = null;
    
    AnnotationAppender append(final AnnotationDescription p0, final AnnotationValueFilter p1);
    
    AnnotationAppender append(final AnnotationDescription p0, final AnnotationValueFilter p1, final int p2, final String p3);
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Default implements AnnotationAppender
    {
        private final Target target;
        
        public Default(final Target target) {
            this.target = target;
        }
        
        private static void handle(final AnnotationVisitor annotationVisitor, final AnnotationDescription annotation, final AnnotationValueFilter annotationValueFilter) {
            for (final MethodDescription.InDefinedShape methodDescription : annotation.getAnnotationType().getDeclaredMethods()) {
                if (annotationValueFilter.isRelevant(annotation, methodDescription)) {
                    apply(annotationVisitor, methodDescription.getReturnType().asErasure(), methodDescription.getName(), annotation.getValue(methodDescription).resolve());
                }
            }
            annotationVisitor.visitEnd();
        }
        
        public static void apply(final AnnotationVisitor annotationVisitor, final TypeDescription valueType, @MaybeNull final String name, final Object value) {
            if (valueType.isArray()) {
                final AnnotationVisitor arrayVisitor = annotationVisitor.visitArray(name);
                final int length = Array.getLength(value);
                final TypeDescription componentType = valueType.getComponentType();
                for (int index = 0; index < length; ++index) {
                    apply(arrayVisitor, componentType, Default.NO_NAME, Array.get(value, index));
                }
                arrayVisitor.visitEnd();
            }
            else if (valueType.isAnnotation()) {
                handle(annotationVisitor.visitAnnotation(name, valueType.getDescriptor()), (AnnotationDescription)value, AnnotationValueFilter.Default.APPEND_DEFAULTS);
            }
            else if (valueType.isEnum()) {
                annotationVisitor.visitEnum(name, valueType.getDescriptor(), ((EnumerationDescription)value).getValue());
            }
            else if (valueType.represents(Class.class)) {
                annotationVisitor.visit(name, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(((TypeDescription)value).getDescriptor()));
            }
            else {
                annotationVisitor.visit(name, value);
            }
        }
        
        public AnnotationAppender append(final AnnotationDescription annotationDescription, final AnnotationValueFilter annotationValueFilter) {
            switch (annotationDescription.getRetention()) {
                case RUNTIME: {
                    this.doAppend(annotationDescription, true, annotationValueFilter);
                    break;
                }
                case CLASS: {
                    this.doAppend(annotationDescription, false, annotationValueFilter);
                    break;
                }
                case SOURCE: {
                    break;
                }
                default: {
                    throw new IllegalStateException("Unexpected retention policy: " + annotationDescription.getRetention());
                }
            }
            return this;
        }
        
        private void doAppend(final AnnotationDescription annotation, final boolean visible, final AnnotationValueFilter annotationValueFilter) {
            final AnnotationVisitor annotationVisitor = this.target.visit(annotation.getAnnotationType().getDescriptor(), visible);
            if (annotationVisitor != null) {
                handle(annotationVisitor, annotation, annotationValueFilter);
            }
        }
        
        public AnnotationAppender append(final AnnotationDescription annotationDescription, final AnnotationValueFilter annotationValueFilter, final int typeReference, final String typePath) {
            switch (annotationDescription.getRetention()) {
                case RUNTIME: {
                    this.doAppend(annotationDescription, true, annotationValueFilter, typeReference, typePath);
                    break;
                }
                case CLASS: {
                    this.doAppend(annotationDescription, false, annotationValueFilter, typeReference, typePath);
                    break;
                }
                case SOURCE: {
                    break;
                }
                default: {
                    throw new IllegalStateException("Unexpected retention policy: " + annotationDescription.getRetention());
                }
            }
            return this;
        }
        
        private void doAppend(final AnnotationDescription annotation, final boolean visible, final AnnotationValueFilter annotationValueFilter, final int typeReference, final String typePath) {
            final AnnotationVisitor annotationVisitor = this.target.visit(annotation.getAnnotationType().getDescriptor(), visible, typeReference, typePath);
            if (annotationVisitor != null) {
                handle(annotationVisitor, annotation, annotationValueFilter);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((Default)o).target));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.target.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForTypeAnnotations implements TypeDescription.Generic.Visitor<AnnotationAppender>
    {
        public static final boolean VARIABLE_ON_TYPE = true;
        public static final boolean VARIABLE_ON_INVOKEABLE = false;
        private static final String EMPTY_TYPE_PATH = "";
        private static final char COMPONENT_TYPE_PATH = '[';
        private static final char WILDCARD_TYPE_PATH = '*';
        private static final char INNER_CLASS_PATH = '.';
        private static final char INDEXED_TYPE_DELIMITER = ';';
        private static final int SUPER_CLASS_INDEX = -1;
        private final AnnotationAppender annotationAppender;
        private final AnnotationValueFilter annotationValueFilter;
        private final int typeReference;
        private final String typePath;
        
        protected ForTypeAnnotations(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter, final TypeReference typeReference) {
            this(annotationAppender, annotationValueFilter, typeReference.getValue(), "");
        }
        
        protected ForTypeAnnotations(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter, final int typeReference, final String typePath) {
            this.annotationAppender = annotationAppender;
            this.annotationValueFilter = annotationValueFilter;
            this.typeReference = typeReference;
            this.typePath = typePath;
        }
        
        public static TypeDescription.Generic.Visitor<AnnotationAppender> ofSuperClass(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter) {
            return new ForTypeAnnotations(annotationAppender, annotationValueFilter, TypeReference.newSuperTypeReference(-1));
        }
        
        public static TypeDescription.Generic.Visitor<AnnotationAppender> ofInterfaceType(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter, final int index) {
            return new ForTypeAnnotations(annotationAppender, annotationValueFilter, TypeReference.newSuperTypeReference(index));
        }
        
        public static TypeDescription.Generic.Visitor<AnnotationAppender> ofFieldType(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter) {
            return new ForTypeAnnotations(annotationAppender, annotationValueFilter, TypeReference.newTypeReference(19));
        }
        
        public static TypeDescription.Generic.Visitor<AnnotationAppender> ofMethodReturnType(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter) {
            return new ForTypeAnnotations(annotationAppender, annotationValueFilter, TypeReference.newTypeReference(20));
        }
        
        public static TypeDescription.Generic.Visitor<AnnotationAppender> ofMethodParameterType(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter, final int index) {
            return new ForTypeAnnotations(annotationAppender, annotationValueFilter, TypeReference.newFormalParameterReference(index));
        }
        
        public static TypeDescription.Generic.Visitor<AnnotationAppender> ofExceptionType(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter, final int index) {
            return new ForTypeAnnotations(annotationAppender, annotationValueFilter, TypeReference.newExceptionReference(index));
        }
        
        public static TypeDescription.Generic.Visitor<AnnotationAppender> ofReceiverType(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter) {
            return new ForTypeAnnotations(annotationAppender, annotationValueFilter, TypeReference.newTypeReference(21));
        }
        
        public static AnnotationAppender ofTypeVariable(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter, final boolean variableOnType, final List<? extends TypeDescription.Generic> typeVariables) {
            return ofTypeVariable(annotationAppender, annotationValueFilter, variableOnType, 0, typeVariables);
        }
        
        public static AnnotationAppender ofTypeVariable(AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter, final boolean variableOnType, final int subListIndex, final List<? extends TypeDescription.Generic> typeVariables) {
            int typeVariableIndex = subListIndex;
            int variableBaseReference;
            int variableBoundBaseBase;
            if (variableOnType) {
                variableBaseReference = 0;
                variableBoundBaseBase = 17;
            }
            else {
                variableBaseReference = 1;
                variableBoundBaseBase = 18;
            }
            for (final TypeDescription.Generic typeVariable : typeVariables.subList(subListIndex, typeVariables.size())) {
                final int typeReference = TypeReference.newTypeParameterReference(variableBaseReference, typeVariableIndex).getValue();
                for (final AnnotationDescription annotationDescription : typeVariable.getDeclaredAnnotations()) {
                    annotationAppender = annotationAppender.append(annotationDescription, annotationValueFilter, typeReference, "");
                }
                int boundIndex = (!typeVariable.getUpperBounds().get(0).getSort().isTypeVariable() && typeVariable.getUpperBounds().get(0).isInterface()) ? 1 : 0;
                for (final TypeDescription.Generic typeBound : typeVariable.getUpperBounds()) {
                    annotationAppender = typeBound.accept((TypeDescription.Generic.Visitor<AnnotationAppender>)new ForTypeAnnotations(annotationAppender, annotationValueFilter, TypeReference.newTypeParameterBoundReference(variableBoundBaseBase, typeVariableIndex, boundIndex++)));
                }
                ++typeVariableIndex;
            }
            return annotationAppender;
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public AnnotationAppender onGenericArray(final TypeDescription.Generic genericArray) {
            return genericArray.getComponentType().accept((TypeDescription.Generic.Visitor<AnnotationAppender>)new ForTypeAnnotations(this.apply(genericArray, this.typePath), this.annotationValueFilter, this.typeReference, this.typePath + '['));
        }
        
        public AnnotationAppender onWildcard(final TypeDescription.Generic wildcard) {
            final TypeList.Generic lowerBounds = wildcard.getLowerBounds();
            return (lowerBounds.isEmpty() ? ((FilterableList<TypeDescription.Generic, S>)wildcard.getUpperBounds()).getOnly() : ((FilterableList<TypeDescription.Generic, S>)lowerBounds).getOnly()).accept((TypeDescription.Generic.Visitor<AnnotationAppender>)new ForTypeAnnotations(this.apply(wildcard, this.typePath), this.annotationValueFilter, this.typeReference, this.typePath + '*'));
        }
        
        public AnnotationAppender onParameterizedType(final TypeDescription.Generic parameterizedType) {
            StringBuilder typePath = new StringBuilder(this.typePath);
            for (int index = 0; index < parameterizedType.asErasure().getInnerClassCount(); ++index) {
                typePath = typePath.append('.');
            }
            AnnotationAppender annotationAppender = this.apply(parameterizedType, typePath.toString());
            final TypeDescription.Generic ownerType = parameterizedType.getOwnerType();
            if (ownerType != null) {
                annotationAppender = ownerType.accept((TypeDescription.Generic.Visitor<AnnotationAppender>)new ForTypeAnnotations(annotationAppender, this.annotationValueFilter, this.typeReference, this.typePath));
            }
            int index2 = 0;
            for (final TypeDescription.Generic typeArgument : parameterizedType.getTypeArguments()) {
                annotationAppender = typeArgument.accept((TypeDescription.Generic.Visitor<AnnotationAppender>)new ForTypeAnnotations(annotationAppender, this.annotationValueFilter, this.typeReference, typePath.toString() + index2++ + ';'));
            }
            return annotationAppender;
        }
        
        public AnnotationAppender onTypeVariable(final TypeDescription.Generic typeVariable) {
            return this.apply(typeVariable, this.typePath);
        }
        
        public AnnotationAppender onNonGenericType(final TypeDescription.Generic typeDescription) {
            StringBuilder typePath = new StringBuilder(this.typePath);
            for (int index = 0; index < typeDescription.asErasure().getInnerClassCount(); ++index) {
                typePath = typePath.append('.');
            }
            AnnotationAppender annotationAppender = this.apply(typeDescription, typePath.toString());
            final TypeDescription.Generic componentType = typeDescription.getComponentType();
            if (componentType != null) {
                annotationAppender = componentType.accept((TypeDescription.Generic.Visitor<AnnotationAppender>)new ForTypeAnnotations(annotationAppender, this.annotationValueFilter, this.typeReference, this.typePath + '['));
            }
            return annotationAppender;
        }
        
        private AnnotationAppender apply(final TypeDescription.Generic typeDescription, final String typePath) {
            AnnotationAppender annotationAppender = this.annotationAppender;
            for (final AnnotationDescription annotationDescription : typeDescription.getDeclaredAnnotations()) {
                annotationAppender = annotationAppender.append(annotationDescription, this.annotationValueFilter, this.typeReference, typePath);
            }
            return annotationAppender;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.typeReference == ((ForTypeAnnotations)o).typeReference && this.typePath.equals(((ForTypeAnnotations)o).typePath) && this.annotationAppender.equals(((ForTypeAnnotations)o).annotationAppender) && this.annotationValueFilter.equals(((ForTypeAnnotations)o).annotationValueFilter));
        }
        
        @Override
        public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.annotationAppender.hashCode()) * 31 + this.annotationValueFilter.hashCode()) * 31 + this.typeReference) * 31 + this.typePath.hashCode();
        }
    }
    
    public interface Target
    {
        @MaybeNull
        AnnotationVisitor visit(final String p0, final boolean p1);
        
        @MaybeNull
        AnnotationVisitor visit(final String p0, final boolean p1, final int p2, final String p3);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class OnType implements Target
        {
            private final ClassVisitor classVisitor;
            
            public OnType(final ClassVisitor classVisitor) {
                this.classVisitor = classVisitor;
            }
            
            @MaybeNull
            public AnnotationVisitor visit(final String annotationTypeDescriptor, final boolean visible) {
                return this.classVisitor.visitAnnotation(annotationTypeDescriptor, visible);
            }
            
            @MaybeNull
            public AnnotationVisitor visit(final String annotationTypeDescriptor, final boolean visible, final int typeReference, final String typePath) {
                return this.classVisitor.visitTypeAnnotation(typeReference, TypePath.fromString(typePath), annotationTypeDescriptor, visible);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.classVisitor.equals(((OnType)o).classVisitor));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.classVisitor.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class OnField implements Target
        {
            private final FieldVisitor fieldVisitor;
            
            public OnField(final FieldVisitor fieldVisitor) {
                this.fieldVisitor = fieldVisitor;
            }
            
            @MaybeNull
            public AnnotationVisitor visit(final String annotationTypeDescriptor, final boolean visible) {
                return this.fieldVisitor.visitAnnotation(annotationTypeDescriptor, visible);
            }
            
            @MaybeNull
            public AnnotationVisitor visit(final String annotationTypeDescriptor, final boolean visible, final int typeReference, final String typePath) {
                return this.fieldVisitor.visitTypeAnnotation(typeReference, TypePath.fromString(typePath), annotationTypeDescriptor, visible);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldVisitor.equals(((OnField)o).fieldVisitor));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.fieldVisitor.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class OnMethod implements Target
        {
            private final MethodVisitor methodVisitor;
            
            public OnMethod(final MethodVisitor methodVisitor) {
                this.methodVisitor = methodVisitor;
            }
            
            @MaybeNull
            public AnnotationVisitor visit(final String annotationTypeDescriptor, final boolean visible) {
                return this.methodVisitor.visitAnnotation(annotationTypeDescriptor, visible);
            }
            
            @MaybeNull
            public AnnotationVisitor visit(final String annotationTypeDescriptor, final boolean visible, final int typeReference, final String typePath) {
                return this.methodVisitor.visitTypeAnnotation(typeReference, TypePath.fromString(typePath), annotationTypeDescriptor, visible);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.methodVisitor.equals(((OnMethod)o).methodVisitor));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.methodVisitor.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class OnMethodParameter implements Target
        {
            private final MethodVisitor methodVisitor;
            private final int parameterIndex;
            
            public OnMethodParameter(final MethodVisitor methodVisitor, final int parameterIndex) {
                this.methodVisitor = methodVisitor;
                this.parameterIndex = parameterIndex;
            }
            
            @MaybeNull
            public AnnotationVisitor visit(final String annotationTypeDescriptor, final boolean visible) {
                return this.methodVisitor.visitParameterAnnotation(this.parameterIndex, annotationTypeDescriptor, visible);
            }
            
            @MaybeNull
            public AnnotationVisitor visit(final String annotationTypeDescriptor, final boolean visible, final int typeReference, final String typePath) {
                return this.methodVisitor.visitTypeAnnotation(typeReference, TypePath.fromString(typePath), annotationTypeDescriptor, visible);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.parameterIndex == ((OnMethodParameter)o).parameterIndex && this.methodVisitor.equals(((OnMethodParameter)o).methodVisitor));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.methodVisitor.hashCode()) * 31 + this.parameterIndex;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class OnRecordComponent implements Target
        {
            private final RecordComponentVisitor recordComponentVisitor;
            
            public OnRecordComponent(final RecordComponentVisitor recordComponentVisitor) {
                this.recordComponentVisitor = recordComponentVisitor;
            }
            
            @MaybeNull
            public AnnotationVisitor visit(final String annotationTypeDescriptor, final boolean visible) {
                return this.recordComponentVisitor.visitAnnotation(annotationTypeDescriptor, visible);
            }
            
            @MaybeNull
            public AnnotationVisitor visit(final String annotationTypeDescriptor, final boolean visible, final int typeReference, final String typePath) {
                return this.recordComponentVisitor.visitTypeAnnotation(typeReference, TypePath.fromString(typePath), annotationTypeDescriptor, visible);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.recordComponentVisitor.equals(((OnRecordComponent)o).recordComponentVisitor));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.recordComponentVisitor.hashCode();
            }
        }
    }
}
