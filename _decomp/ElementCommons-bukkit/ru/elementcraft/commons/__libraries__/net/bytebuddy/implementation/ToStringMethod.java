// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.Type;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.TextConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class ToStringMethod implements Implementation
{
    private static final MethodDescription.InDefinedShape STRING_BUILDER_CONSTRUCTOR;
    private static final MethodDescription.InDefinedShape TO_STRING;
    private final PrefixResolver prefixResolver;
    private final String start;
    private final String end;
    private final String separator;
    private final String definer;
    private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> ignored;
    
    protected ToStringMethod(final PrefixResolver prefixResolver) {
        this(prefixResolver, "{", "}", ", ", "=", ElementMatchers.none());
    }
    
    private ToStringMethod(final PrefixResolver prefixResolver, final String start, final String end, final String separator, final String definer, final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> ignored) {
        this.prefixResolver = prefixResolver;
        this.start = start;
        this.end = end;
        this.separator = separator;
        this.definer = definer;
        this.ignored = ignored;
    }
    
    public static ToStringMethod prefixedByFullyQualifiedClassName() {
        return prefixedBy(PrefixResolver.Default.FULLY_QUALIFIED_CLASS_NAME);
    }
    
    public static ToStringMethod prefixedByCanonicalClassName() {
        return prefixedBy(PrefixResolver.Default.CANONICAL_CLASS_NAME);
    }
    
    public static ToStringMethod prefixedBySimpleClassName() {
        return prefixedBy(PrefixResolver.Default.SIMPLE_CLASS_NAME);
    }
    
    public static ToStringMethod prefixedBy(final String prefix) {
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }
        return prefixedBy(new PrefixResolver.ForFixedValue(prefix));
    }
    
    public static ToStringMethod prefixedBy(final PrefixResolver prefixResolver) {
        return new ToStringMethod(prefixResolver);
    }
    
    public ToStringMethod withIgnoredFields(final ElementMatcher<? super FieldDescription.InDefinedShape> ignored) {
        return new ToStringMethod(this.prefixResolver, this.start, this.end, this.separator, this.definer, this.ignored.or(ignored));
    }
    
    public Implementation withTokens(final String start, final String end, final String separator, final String definer) {
        if (start == null || end == null || separator == null || definer == null) {
            throw new IllegalArgumentException("Token values cannot be null");
        }
        return new ToStringMethod(this.prefixResolver, start, end, separator, definer, this.ignored);
    }
    
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return instrumentedType;
    }
    
    public Appender appender(final Target implementationTarget) {
        if (implementationTarget.getInstrumentedType().isInterface()) {
            throw new IllegalStateException("Cannot implement meaningful toString method for " + implementationTarget.getInstrumentedType());
        }
        final String prefix = this.prefixResolver.resolve(implementationTarget.getInstrumentedType());
        if (prefix == null) {
            throw new IllegalStateException("Prefix for toString method cannot be null");
        }
        return new Appender(prefix, this.start, this.end, this.separator, this.definer, implementationTarget.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.not(ElementMatchers.isStatic().or((ElementMatcher<? super Object>)this.ignored))));
    }
    
    static {
        STRING_BUILDER_CONSTRUCTOR = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(StringBuilder.class).getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(String.class))).getOnly();
        TO_STRING = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(StringBuilder.class).getDeclaredMethods().filter(ElementMatchers.isToString()).getOnly();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.start.equals(((ToStringMethod)o).start) && this.end.equals(((ToStringMethod)o).end) && this.separator.equals(((ToStringMethod)o).separator) && this.definer.equals(((ToStringMethod)o).definer) && this.prefixResolver.equals(((ToStringMethod)o).prefixResolver) && this.ignored.equals(((ToStringMethod)o).ignored));
    }
    
    @Override
    public int hashCode() {
        return (((((this.getClass().hashCode() * 31 + this.prefixResolver.hashCode()) * 31 + this.start.hashCode()) * 31 + this.end.hashCode()) * 31 + this.separator.hashCode()) * 31 + this.definer.hashCode()) * 31 + this.ignored.hashCode();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class Appender implements ByteCodeAppender
    {
        private final String prefix;
        private final String start;
        private final String end;
        private final String separator;
        private final String definer;
        private final List<? extends FieldDescription.InDefinedShape> fieldDescriptions;
        
        protected Appender(final String prefix, final String start, final String end, final String separator, final String definer, final List<? extends FieldDescription.InDefinedShape> fieldDescriptions) {
            this.prefix = prefix;
            this.start = start;
            this.end = end;
            this.separator = separator;
            this.definer = definer;
            this.fieldDescriptions = fieldDescriptions;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
            if (instrumentedMethod.isStatic()) {
                throw new IllegalStateException("toString method must not be static: " + instrumentedMethod);
            }
            if (!instrumentedMethod.getReturnType().asErasure().isAssignableFrom(String.class)) {
                throw new IllegalStateException("toString method does not return String-compatible type: " + instrumentedMethod);
            }
            final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(Math.max(0, this.fieldDescriptions.size() * 7 - 2) + 10);
            stackManipulations.add(TypeCreation.of(TypeDescription.ForLoadedType.of(StringBuilder.class)));
            stackManipulations.add(Duplication.SINGLE);
            stackManipulations.add(new TextConstant(this.prefix));
            stackManipulations.add(MethodInvocation.invoke(ToStringMethod.STRING_BUILDER_CONSTRUCTOR));
            stackManipulations.add(new TextConstant(this.start));
            stackManipulations.add(ValueConsumer.STRING);
            boolean first = true;
            for (final FieldDescription.InDefinedShape fieldDescription : this.fieldDescriptions) {
                if (first) {
                    first = false;
                }
                else {
                    stackManipulations.add(new TextConstant(this.separator));
                    stackManipulations.add(ValueConsumer.STRING);
                }
                stackManipulations.add(new TextConstant(fieldDescription.getName() + this.definer));
                stackManipulations.add(ValueConsumer.STRING);
                stackManipulations.add(MethodVariableAccess.loadThis());
                stackManipulations.add(FieldAccess.forField(fieldDescription).read());
                stackManipulations.add(ValueConsumer.of(fieldDescription.getType().asErasure()));
            }
            stackManipulations.add(new TextConstant(this.end));
            stackManipulations.add(ValueConsumer.STRING);
            stackManipulations.add(MethodInvocation.invoke(ToStringMethod.TO_STRING));
            stackManipulations.add(MethodReturn.REFERENCE);
            return new Size(new StackManipulation.Compound(stackManipulations).apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.prefix.equals(((Appender)o).prefix) && this.start.equals(((Appender)o).start) && this.end.equals(((Appender)o).end) && this.separator.equals(((Appender)o).separator) && this.definer.equals(((Appender)o).definer) && this.fieldDescriptions.equals(((Appender)o).fieldDescriptions));
        }
        
        @Override
        public int hashCode() {
            return (((((this.getClass().hashCode() * 31 + this.prefix.hashCode()) * 31 + this.start.hashCode()) * 31 + this.end.hashCode()) * 31 + this.separator.hashCode()) * 31 + this.definer.hashCode()) * 31 + this.fieldDescriptions.hashCode();
        }
    }
    
    protected enum ValueConsumer implements StackManipulation
    {
        BOOLEAN {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Z)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        CHARACTER {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(C)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        INTEGER {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(I)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        LONG {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(J)Ljava/lang/StringBuilder;", false);
                return new Size(-1, 0);
            }
        }, 
        FLOAT {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(F)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        DOUBLE {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(D)Ljava/lang/StringBuilder;", false);
                return new Size(-1, 0);
            }
        }, 
        STRING {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        CHARACTER_SEQUENCE {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        OBJECT {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        BOOLEAN_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "toString", "([Z)Ljava/lang/String;", false);
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        BYTE_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "toString", "([B)Ljava/lang/String;", false);
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        SHORT_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "toString", "([S)Ljava/lang/String;", false);
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        CHARACTER_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "toString", "([C)Ljava/lang/String;", false);
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        INTEGER_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "toString", "([I)Ljava/lang/String;", false);
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        LONG_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "toString", "([J)Ljava/lang/String;", false);
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        FLOAT_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "toString", "([F)Ljava/lang/String;", false);
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        DOUBLE_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "toString", "([D)Ljava/lang/String;", false);
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        REFERENCE_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "toString", "([Ljava/lang/Object;)Ljava/lang/String;", false);
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        }, 
        NESTED_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "deepToString", "([Ljava/lang/Object;)Ljava/lang/String;", false);
                methodVisitor.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
                return Size.ZERO;
            }
        };
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        protected static StackManipulation of(final TypeDescription typeDescription) {
            if (typeDescription.represents(Boolean.TYPE)) {
                return ValueConsumer.BOOLEAN;
            }
            if (typeDescription.represents(Character.TYPE)) {
                return ValueConsumer.CHARACTER;
            }
            if (typeDescription.represents(Byte.TYPE) || typeDescription.represents(Short.TYPE) || typeDescription.represents(Integer.TYPE)) {
                return ValueConsumer.INTEGER;
            }
            if (typeDescription.represents(Long.TYPE)) {
                return ValueConsumer.LONG;
            }
            if (typeDescription.represents(Float.TYPE)) {
                return ValueConsumer.FLOAT;
            }
            if (typeDescription.represents(Double.TYPE)) {
                return ValueConsumer.DOUBLE;
            }
            if (typeDescription.represents(String.class)) {
                return ValueConsumer.STRING;
            }
            if (typeDescription.isAssignableTo(CharSequence.class)) {
                return ValueConsumer.CHARACTER_SEQUENCE;
            }
            if (typeDescription.represents(boolean[].class)) {
                return ValueConsumer.BOOLEAN_ARRAY;
            }
            if (typeDescription.represents(byte[].class)) {
                return ValueConsumer.BYTE_ARRAY;
            }
            if (typeDescription.represents(short[].class)) {
                return ValueConsumer.SHORT_ARRAY;
            }
            if (typeDescription.represents(char[].class)) {
                return ValueConsumer.CHARACTER_ARRAY;
            }
            if (typeDescription.represents(int[].class)) {
                return ValueConsumer.INTEGER_ARRAY;
            }
            if (typeDescription.represents(long[].class)) {
                return ValueConsumer.LONG_ARRAY;
            }
            if (typeDescription.represents(float[].class)) {
                return ValueConsumer.FLOAT_ARRAY;
            }
            if (typeDescription.represents(double[].class)) {
                return ValueConsumer.DOUBLE_ARRAY;
            }
            if (typeDescription.isArray()) {
                return typeDescription.getComponentType().isArray() ? ValueConsumer.NESTED_ARRAY : ValueConsumer.REFERENCE_ARRAY;
            }
            return ValueConsumer.OBJECT;
        }
        
        public boolean isValid() {
            return true;
        }
    }
    
    public interface PrefixResolver
    {
        @MaybeNull
        String resolve(final TypeDescription p0);
        
        public enum Default implements PrefixResolver
        {
            FULLY_QUALIFIED_CLASS_NAME {
                public String resolve(final TypeDescription instrumentedType) {
                    return instrumentedType.getName();
                }
            }, 
            CANONICAL_CLASS_NAME {
                @MaybeNull
                public String resolve(final TypeDescription instrumentedType) {
                    return instrumentedType.getCanonicalName();
                }
            }, 
            SIMPLE_CLASS_NAME {
                public String resolve(final TypeDescription instrumentedType) {
                    return instrumentedType.getSimpleName();
                }
            };
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForFixedValue implements PrefixResolver
        {
            private final String prefix;
            
            protected ForFixedValue(final String prefix) {
                this.prefix = prefix;
            }
            
            public String resolve(final TypeDescription instrumentedType) {
                return this.prefix;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.prefix.equals(((ForFixedValue)o).prefix));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.prefix.hashCode();
            }
        }
    }
}
