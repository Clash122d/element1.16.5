// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation;

import java.lang.annotation.IncompleteAnnotationException;
import java.lang.annotation.AnnotationTypeMismatchException;
import java.lang.reflect.Method;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import java.util.Map;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.ArrayList;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;

public interface AnnotationValue<T, S>
{
    @AlwaysNull
    public static final AnnotationValue<?, ?> UNDEFINED = null;
    
    State getState();
    
    Sort getSort();
    
    AnnotationValue<T, S> filter(final MethodDescription.InDefinedShape p0);
    
    AnnotationValue<T, S> filter(final MethodDescription.InDefinedShape p0, final TypeDefinition p1);
    
    T resolve();
    
     <W> W resolve(final Class<? extends W> p0);
    
    Loaded<S> load(@MaybeNull final ClassLoader p0);
    
    public enum RenderingDispatcher
    {
        LEGACY_VM('[', ']', true) {
            @Override
            public String toSourceString(final char value) {
                return Character.toString(value);
            }
            
            @Override
            public String toSourceString(final long value) {
                return Long.toString(value);
            }
            
            @Override
            public String toSourceString(final float value) {
                return Float.toString(value);
            }
            
            @Override
            public String toSourceString(final double value) {
                return Double.toString(value);
            }
            
            @Override
            public String toSourceString(final String value) {
                return value;
            }
            
            @Override
            public String toSourceString(final TypeDescription value) {
                return value.toString();
            }
        }, 
        JAVA_9_CAPABLE_VM('{', '}', true) {
            @Override
            public String toSourceString(final char value) {
                final StringBuilder stringBuilder = new StringBuilder().append('\'');
                if (value == '\'') {
                    stringBuilder.append("\\'");
                }
                else {
                    stringBuilder.append(value);
                }
                return stringBuilder.append('\'').toString();
            }
            
            @Override
            public String toSourceString(final long value) {
                return (Math.abs(value) <= 2147483647L) ? String.valueOf(value) : (value + "L");
            }
            
            @Override
            public String toSourceString(final float value) {
                return (Math.abs(value) <= Float.MAX_VALUE) ? (value + "f") : (Float.isInfinite(value) ? ((value < 0.0f) ? "-1.0f/0.0f" : "1.0f/0.0f") : "0.0f/0.0f");
            }
            
            @Override
            public String toSourceString(final double value) {
                return (Math.abs(value) <= Double.MAX_VALUE) ? Double.toString(value) : (Double.isInfinite(value) ? ((value < 0.0) ? "-1.0/0.0" : "1.0/0.0") : "0.0/0.0");
            }
            
            @Override
            public String toSourceString(final String value) {
                return "\"" + ((value.indexOf(34) == -1) ? value : value.replace("\"", "\\\"")) + "\"";
            }
            
            @Override
            public String toSourceString(final TypeDescription value) {
                return value.getActualName() + ".class";
            }
        }, 
        JAVA_14_CAPABLE_VM('{', '}', true) {
            @Override
            public String toSourceString(final byte value) {
                return "(byte)0x" + Integer.toHexString(value & 0xFF);
            }
            
            @Override
            public String toSourceString(final char value) {
                final StringBuilder stringBuilder = new StringBuilder().append('\'');
                if (value == '\'') {
                    stringBuilder.append("\\'");
                }
                else {
                    stringBuilder.append(value);
                }
                return stringBuilder.append('\'').toString();
            }
            
            @Override
            public String toSourceString(final long value) {
                return value + "L";
            }
            
            @Override
            public String toSourceString(final float value) {
                return (Math.abs(value) <= Float.MAX_VALUE) ? (value + "f") : (Float.isInfinite(value) ? ((value < 0.0f) ? "-1.0f/0.0f" : "1.0f/0.0f") : "0.0f/0.0f");
            }
            
            @Override
            public String toSourceString(final double value) {
                return (Math.abs(value) <= Double.MAX_VALUE) ? Double.toString(value) : (Double.isInfinite(value) ? ((value < 0.0) ? "-1.0/0.0" : "1.0/0.0") : "0.0/0.0");
            }
            
            @Override
            public String toSourceString(final String value) {
                return "\"" + ((value.indexOf(34) == -1) ? value : value.replace("\"", "\\\"")) + "\"";
            }
            
            @Override
            public String toSourceString(final TypeDescription value) {
                return value.getActualName() + ".class";
            }
        }, 
        JAVA_17_CAPABLE_VM('{', '}', false) {
            @Override
            public String toSourceString(final byte value) {
                return "(byte)0x" + Integer.toHexString(value & 0xFF);
            }
            
            @Override
            public String toSourceString(final char value) {
                final StringBuilder stringBuilder = new StringBuilder().append('\'');
                if (value == '\'') {
                    stringBuilder.append("\\'");
                }
                else {
                    stringBuilder.append(value);
                }
                return stringBuilder.append('\'').toString();
            }
            
            @Override
            public String toSourceString(final long value) {
                return value + "L";
            }
            
            @Override
            public String toSourceString(final float value) {
                return (Math.abs(value) <= Float.MAX_VALUE) ? (value + "f") : (Float.isInfinite(value) ? ((value < 0.0f) ? "-1.0f/0.0f" : "1.0f/0.0f") : "0.0f/0.0f");
            }
            
            @Override
            public String toSourceString(final double value) {
                return (Math.abs(value) <= Double.MAX_VALUE) ? Double.toString(value) : (Double.isInfinite(value) ? ((value < 0.0) ? "-1.0/0.0" : "1.0/0.0") : "0.0/0.0");
            }
            
            @Override
            public String toSourceString(final String value) {
                return "\"" + ((value.indexOf(34) == -1) ? value : value.replace("\"", "\\\"")) + "\"";
            }
            
            @Override
            public String toSourceString(final TypeDescription value) {
                return value.getActualName() + ".class";
            }
            
            @Override
            public String toTypeErrorString(final Class<?> type) {
                return type.getName();
            }
        }, 
        JAVA_19_CAPABLE_VM('{', '}', ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isLessThan(ClassFileVersion.JAVA_V17)) {
            @Override
            public String toSourceString(final byte value) {
                return "(byte)0x" + Integer.toHexString(value & 0xFF);
            }
            
            @Override
            public String toSourceString(final char value) {
                final StringBuilder stringBuilder = new StringBuilder().append('\'');
                if (value == '\'') {
                    stringBuilder.append("\\'");
                }
                else {
                    stringBuilder.append(value);
                }
                return stringBuilder.append('\'').toString();
            }
            
            @Override
            public String toSourceString(final long value) {
                return value + "L";
            }
            
            @Override
            public String toSourceString(final float value) {
                return (Math.abs(value) <= Float.MAX_VALUE) ? (value + "f") : (Float.isInfinite(value) ? ((value < 0.0f) ? "-1.0f/0.0f" : "1.0f/0.0f") : "0.0f/0.0f");
            }
            
            @Override
            public String toSourceString(final double value) {
                return (Math.abs(value) <= Double.MAX_VALUE) ? Double.toString(value) : (Double.isInfinite(value) ? ((value < 0.0) ? "-1.0/0.0" : "1.0/0.0") : "0.0/0.0");
            }
            
            @Override
            public String toSourceString(final String value) {
                return "\"" + ((value.indexOf(34) == -1) ? value : value.replace("\"", "\\\"")) + "\"";
            }
            
            @Override
            public String toSourceString(final TypeDescription value) {
                return value.getCanonicalName() + ".class";
            }
            
            @Override
            public String toTypeErrorString(final Class<?> type) {
                return type.getName();
            }
        };
        
        private static final String ARRAY_PREFIX = "Array with component tag: ";
        public static final RenderingDispatcher CURRENT;
        private final char openingBrace;
        private final char closingBrace;
        private final boolean componentAsInteger;
        
        private RenderingDispatcher(final char openingBrace, final char closingBrace, final boolean componentAsInteger) {
            this.openingBrace = openingBrace;
            this.closingBrace = closingBrace;
            this.componentAsInteger = componentAsInteger;
        }
        
        public String toSourceString(final boolean value) {
            return Boolean.toString(value);
        }
        
        public String toSourceString(final byte value) {
            return Byte.toString(value);
        }
        
        public String toSourceString(final short value) {
            return Short.toString(value);
        }
        
        public abstract String toSourceString(final char p0);
        
        public String toSourceString(final int value) {
            return Integer.toString(value);
        }
        
        public abstract String toSourceString(final long p0);
        
        public abstract String toSourceString(final float p0);
        
        public abstract String toSourceString(final double p0);
        
        public abstract String toSourceString(final String p0);
        
        public abstract String toSourceString(final TypeDescription p0);
        
        public String toSourceString(final List<?> values) {
            final StringBuilder stringBuilder = new StringBuilder().append(this.openingBrace);
            boolean first = true;
            for (final Object value : values) {
                if (first) {
                    first = false;
                }
                else {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(value);
            }
            return stringBuilder.append(this.closingBrace).toString();
        }
        
        public String toArrayErrorString(final Sort sort) {
            return "Array with component tag: " + ((this.componentAsInteger || !sort.isDefined()) ? Integer.toString(sort.getTag()) : Character.toString((char)sort.getTag()));
        }
        
        public String toTypeErrorString(final Class<?> type) {
            return type.toString();
        }
        
        static {
            final ClassFileVersion classFileVersion = ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5);
            if (classFileVersion.isAtLeast(ClassFileVersion.JAVA_V19)) {
                CURRENT = RenderingDispatcher.JAVA_19_CAPABLE_VM;
            }
            else if (classFileVersion.isAtLeast(ClassFileVersion.JAVA_V17)) {
                CURRENT = RenderingDispatcher.JAVA_17_CAPABLE_VM;
            }
            else if (classFileVersion.isAtLeast(ClassFileVersion.JAVA_V14)) {
                CURRENT = RenderingDispatcher.JAVA_14_CAPABLE_VM;
            }
            else if (classFileVersion.isAtLeast(ClassFileVersion.JAVA_V9)) {
                CURRENT = RenderingDispatcher.JAVA_9_CAPABLE_VM;
            }
            else {
                CURRENT = RenderingDispatcher.LEGACY_VM;
            }
        }
    }
    
    public enum State
    {
        UNDEFINED, 
        UNRESOLVED, 
        RESOLVED;
        
        public boolean isDefined() {
            return this != State.UNDEFINED;
        }
        
        public boolean isResolved() {
            return this == State.RESOLVED;
        }
    }
    
    public enum Sort
    {
        BOOLEAN(90), 
        BYTE(66), 
        SHORT(83), 
        CHARACTER(67), 
        INTEGER(73), 
        LONG(74), 
        FLOAT(70), 
        DOUBLE(68), 
        STRING(115), 
        TYPE(99), 
        ENUMERATION(101), 
        ANNOTATION(64), 
        ARRAY(91), 
        NONE(0);
        
        private final int tag;
        
        private Sort(final int tag) {
            this.tag = tag;
        }
        
        public static Sort of(final TypeDefinition typeDefinition) {
            if (typeDefinition.represents(Boolean.TYPE)) {
                return Sort.BOOLEAN;
            }
            if (typeDefinition.represents(Byte.TYPE)) {
                return Sort.BYTE;
            }
            if (typeDefinition.represents(Short.TYPE)) {
                return Sort.SHORT;
            }
            if (typeDefinition.represents(Character.TYPE)) {
                return Sort.CHARACTER;
            }
            if (typeDefinition.represents(Integer.TYPE)) {
                return Sort.INTEGER;
            }
            if (typeDefinition.represents(Long.TYPE)) {
                return Sort.LONG;
            }
            if (typeDefinition.represents(Float.TYPE)) {
                return Sort.FLOAT;
            }
            if (typeDefinition.represents(Double.TYPE)) {
                return Sort.DOUBLE;
            }
            if (typeDefinition.represents(String.class)) {
                return Sort.STRING;
            }
            if (typeDefinition.represents(Class.class)) {
                return Sort.TYPE;
            }
            if (typeDefinition.isEnum()) {
                return Sort.ENUMERATION;
            }
            if (typeDefinition.isAnnotation()) {
                return Sort.ANNOTATION;
            }
            if (typeDefinition.isArray()) {
                return Sort.ARRAY;
            }
            return Sort.NONE;
        }
        
        protected int getTag() {
            return this.tag;
        }
        
        public boolean isDefined() {
            return this != Sort.NONE;
        }
    }
    
    public abstract static class AbstractBase<U, V> implements AnnotationValue<U, V>
    {
        public <W> W resolve(final Class<? extends W> type) {
            return (W)type.cast(this.resolve());
        }
        
        public AnnotationValue<U, V> filter(final MethodDescription.InDefinedShape property) {
            return this.filter(property, property.getReturnType());
        }
    }
    
    public static class ForConstant<U> extends AbstractBase<U, U>
    {
        private final U value;
        private final PropertyDelegate propertyDelegate;
        private transient /* synthetic */ int hashCode;
        
        protected ForConstant(final U value, final PropertyDelegate propertyDelegate) {
            this.value = value;
            this.propertyDelegate = propertyDelegate;
        }
        
        public static AnnotationValue<Boolean, Boolean> of(final boolean value) {
            return (AnnotationValue<Boolean, Boolean>)new ForConstant(value, PropertyDelegate.ForNonArrayType.BOOLEAN);
        }
        
        public static AnnotationValue<Byte, Byte> of(final byte value) {
            return (AnnotationValue<Byte, Byte>)new ForConstant(value, PropertyDelegate.ForNonArrayType.BYTE);
        }
        
        public static AnnotationValue<Short, Short> of(final short value) {
            return (AnnotationValue<Short, Short>)new ForConstant(value, PropertyDelegate.ForNonArrayType.SHORT);
        }
        
        public static AnnotationValue<Character, Character> of(final char value) {
            return (AnnotationValue<Character, Character>)new ForConstant(value, PropertyDelegate.ForNonArrayType.CHARACTER);
        }
        
        public static AnnotationValue<Integer, Integer> of(final int value) {
            return (AnnotationValue<Integer, Integer>)new ForConstant(value, PropertyDelegate.ForNonArrayType.INTEGER);
        }
        
        public static AnnotationValue<Long, Long> of(final long value) {
            return (AnnotationValue<Long, Long>)new ForConstant(value, PropertyDelegate.ForNonArrayType.LONG);
        }
        
        public static AnnotationValue<Float, Float> of(final float value) {
            return (AnnotationValue<Float, Float>)new ForConstant(value, PropertyDelegate.ForNonArrayType.FLOAT);
        }
        
        public static AnnotationValue<Double, Double> of(final double value) {
            return (AnnotationValue<Double, Double>)new ForConstant(value, PropertyDelegate.ForNonArrayType.DOUBLE);
        }
        
        public static AnnotationValue<String, String> of(final String value) {
            return (AnnotationValue<String, String>)new ForConstant(value, PropertyDelegate.ForNonArrayType.STRING);
        }
        
        public static AnnotationValue<boolean[], boolean[]> of(final boolean... value) {
            return (AnnotationValue<boolean[], boolean[]>)new ForConstant(value, PropertyDelegate.ForArrayType.BOOLEAN);
        }
        
        public static AnnotationValue<byte[], byte[]> of(final byte... value) {
            return (AnnotationValue<byte[], byte[]>)new ForConstant(value, PropertyDelegate.ForArrayType.BYTE);
        }
        
        public static AnnotationValue<short[], short[]> of(final short... value) {
            return (AnnotationValue<short[], short[]>)new ForConstant(value, PropertyDelegate.ForArrayType.SHORT);
        }
        
        public static AnnotationValue<char[], char[]> of(final char... value) {
            return (AnnotationValue<char[], char[]>)new ForConstant(value, PropertyDelegate.ForArrayType.CHARACTER);
        }
        
        public static AnnotationValue<int[], int[]> of(final int... value) {
            return (AnnotationValue<int[], int[]>)new ForConstant(value, PropertyDelegate.ForArrayType.INTEGER);
        }
        
        public static AnnotationValue<long[], long[]> of(final long... value) {
            return (AnnotationValue<long[], long[]>)new ForConstant(value, PropertyDelegate.ForArrayType.LONG);
        }
        
        public static AnnotationValue<float[], float[]> of(final float... value) {
            return (AnnotationValue<float[], float[]>)new ForConstant(value, PropertyDelegate.ForArrayType.FLOAT);
        }
        
        public static AnnotationValue<double[], double[]> of(final double... value) {
            return (AnnotationValue<double[], double[]>)new ForConstant(value, PropertyDelegate.ForArrayType.DOUBLE);
        }
        
        public static AnnotationValue<String[], String[]> of(final String... value) {
            return (AnnotationValue<String[], String[]>)new ForConstant(value, PropertyDelegate.ForArrayType.STRING);
        }
        
        public static AnnotationValue<?, ?> of(final Object value) {
            if (value instanceof Boolean) {
                return of((boolean)value);
            }
            if (value instanceof Byte) {
                return of((byte)value);
            }
            if (value instanceof Short) {
                return of((short)value);
            }
            if (value instanceof Character) {
                return of((char)value);
            }
            if (value instanceof Integer) {
                return of((int)value);
            }
            if (value instanceof Long) {
                return of((long)value);
            }
            if (value instanceof Float) {
                return of((float)value);
            }
            if (value instanceof Double) {
                return of((double)value);
            }
            if (value instanceof String) {
                return of((String)value);
            }
            if (value instanceof boolean[]) {
                return of((boolean[])value);
            }
            if (value instanceof byte[]) {
                return of((byte[])value);
            }
            if (value instanceof short[]) {
                return of((short[])value);
            }
            if (value instanceof char[]) {
                return of((char[])value);
            }
            if (value instanceof int[]) {
                return of((int[])value);
            }
            if (value instanceof long[]) {
                return of((long[])value);
            }
            if (value instanceof float[]) {
                return of((float[])value);
            }
            if (value instanceof double[]) {
                return of((double[])value);
            }
            if (value instanceof String[]) {
                return of((String[])value);
            }
            throw new IllegalArgumentException("Not a constant annotation value: " + value);
        }
        
        public State getState() {
            return State.RESOLVED;
        }
        
        public Sort getSort() {
            return Sort.of(TypeDescription.ForLoadedType.of(this.value.getClass()).asUnboxed());
        }
        
        public AnnotationValue<U, U> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
            if (typeDefinition.asErasure().asBoxed().represents(this.value.getClass())) {
                return this;
            }
            if (this.value.getClass().isArray()) {
                return new ForMismatchedType<U, U>(property, RenderingDispatcher.CURRENT.toArrayErrorString(Sort.of(TypeDescription.ForLoadedType.of(this.value.getClass().getComponentType()))));
            }
            if (this.value instanceof Enum) {
                return new ForMismatchedType<U, U>(property, this.value.getClass().getName() + '.' + ((Enum)this.value).name());
            }
            return new ForMismatchedType<U, U>(property, RenderingDispatcher.CURRENT.toTypeErrorString(this.value.getClass()) + '[' + this.value + ']');
        }
        
        public U resolve() {
            return this.value;
        }
        
        public AnnotationValue.Loaded<U> load(@MaybeNull final ClassLoader classLoader) {
            return new Loaded<U>(this.value, this.propertyDelegate);
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int hashCode = (this.hashCode != 0) ? 0 : this.propertyDelegate.hashCode(this.value);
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
            return this == other || (other instanceof AnnotationValue && this.propertyDelegate.equals(this.value, ((AnnotationValue)other).resolve()));
        }
        
        @Override
        public String toString() {
            return this.propertyDelegate.toString(this.value);
        }
        
        protected static class Loaded<V> extends AnnotationValue.Loaded.AbstractBase<V>
        {
            private final V value;
            private final PropertyDelegate propertyDelegate;
            private transient /* synthetic */ int hashCode;
            
            protected Loaded(final V value, final PropertyDelegate propertyDelegate) {
                this.value = value;
                this.propertyDelegate = propertyDelegate;
            }
            
            public State getState() {
                return State.RESOLVED;
            }
            
            public V resolve() {
                return this.propertyDelegate.copy(this.value);
            }
            
            public boolean represents(final Object value) {
                return this.propertyDelegate.equals(this.value, value);
            }
            
            @CachedReturnPlugin.Enhance("hashCode")
            @Override
            public int hashCode() {
                int hashCode = (this.hashCode != 0) ? 0 : this.propertyDelegate.hashCode(this.value);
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
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AnnotationValue.Loaded)) {
                    return false;
                }
                final AnnotationValue.Loaded<?> annotationValue = (AnnotationValue.Loaded<?>)other;
                return annotationValue.getState().isResolved() && this.propertyDelegate.equals(this.value, annotationValue.resolve());
            }
            
            @Override
            public String toString() {
                return this.propertyDelegate.toString(this.value);
            }
        }
        
        protected interface PropertyDelegate
        {
             <S> S copy(final S p0);
            
            int hashCode(final Object p0);
            
            boolean equals(final Object p0, final Object p1);
            
            String toString(final Object p0);
            
            public enum ForNonArrayType implements PropertyDelegate
            {
                BOOLEAN {
                    public String toString(final Object value) {
                        return RenderingDispatcher.CURRENT.toSourceString((boolean)value);
                    }
                }, 
                BYTE {
                    public String toString(final Object value) {
                        return RenderingDispatcher.CURRENT.toSourceString((byte)value);
                    }
                }, 
                SHORT {
                    public String toString(final Object value) {
                        return RenderingDispatcher.CURRENT.toSourceString((short)value);
                    }
                }, 
                CHARACTER {
                    public String toString(final Object value) {
                        return RenderingDispatcher.CURRENT.toSourceString((char)value);
                    }
                }, 
                INTEGER {
                    public String toString(final Object value) {
                        return RenderingDispatcher.CURRENT.toSourceString((int)value);
                    }
                }, 
                LONG {
                    public String toString(final Object value) {
                        return RenderingDispatcher.CURRENT.toSourceString((long)value);
                    }
                }, 
                FLOAT {
                    public String toString(final Object value) {
                        return RenderingDispatcher.CURRENT.toSourceString((float)value);
                    }
                }, 
                DOUBLE {
                    public String toString(final Object value) {
                        return RenderingDispatcher.CURRENT.toSourceString((double)value);
                    }
                }, 
                STRING {
                    public String toString(final Object value) {
                        return RenderingDispatcher.CURRENT.toSourceString((String)value);
                    }
                };
                
                public <S> S copy(final S value) {
                    return value;
                }
                
                public int hashCode(final Object value) {
                    return value.hashCode();
                }
                
                public boolean equals(final Object self, final Object other) {
                    return self.equals(other);
                }
            }
            
            public enum ForArrayType implements PropertyDelegate
            {
                BOOLEAN {
                    @Override
                    protected Object doCopy(final Object value) {
                        return ((boolean[])value).clone();
                    }
                    
                    public int hashCode(final Object value) {
                        return Arrays.hashCode((boolean[])value);
                    }
                    
                    public boolean equals(final Object self, final Object other) {
                        return other instanceof boolean[] && Arrays.equals((boolean[])self, (boolean[])other);
                    }
                    
                    @Override
                    protected String toString(final Object array, final int index) {
                        return ForNonArrayType.BOOLEAN.toString(Array.getBoolean(array, index));
                    }
                }, 
                BYTE {
                    @Override
                    protected Object doCopy(final Object value) {
                        return ((byte[])value).clone();
                    }
                    
                    public int hashCode(final Object value) {
                        return Arrays.hashCode((byte[])value);
                    }
                    
                    public boolean equals(final Object self, final Object other) {
                        return other instanceof byte[] && Arrays.equals((byte[])self, (byte[])other);
                    }
                    
                    @Override
                    protected String toString(final Object array, final int index) {
                        return ForNonArrayType.BYTE.toString(Array.getByte(array, index));
                    }
                }, 
                SHORT {
                    @Override
                    protected Object doCopy(final Object value) {
                        return ((short[])value).clone();
                    }
                    
                    public int hashCode(final Object value) {
                        return Arrays.hashCode((short[])value);
                    }
                    
                    public boolean equals(final Object self, final Object other) {
                        return other instanceof short[] && Arrays.equals((short[])self, (short[])other);
                    }
                    
                    @Override
                    protected String toString(final Object array, final int index) {
                        return ForNonArrayType.SHORT.toString(Array.getShort(array, index));
                    }
                }, 
                CHARACTER {
                    @Override
                    protected Object doCopy(final Object value) {
                        return ((char[])value).clone();
                    }
                    
                    public int hashCode(final Object value) {
                        return Arrays.hashCode((char[])value);
                    }
                    
                    public boolean equals(final Object self, final Object other) {
                        return other instanceof char[] && Arrays.equals((char[])self, (char[])other);
                    }
                    
                    @Override
                    protected String toString(final Object array, final int index) {
                        return ForNonArrayType.CHARACTER.toString(Array.getChar(array, index));
                    }
                }, 
                INTEGER {
                    @Override
                    protected Object doCopy(final Object value) {
                        return ((int[])value).clone();
                    }
                    
                    public int hashCode(final Object value) {
                        return Arrays.hashCode((int[])value);
                    }
                    
                    public boolean equals(final Object self, final Object other) {
                        return other instanceof int[] && Arrays.equals((int[])self, (int[])other);
                    }
                    
                    @Override
                    protected String toString(final Object array, final int index) {
                        return ForNonArrayType.INTEGER.toString(Array.getInt(array, index));
                    }
                }, 
                LONG {
                    @Override
                    protected Object doCopy(final Object value) {
                        return ((long[])value).clone();
                    }
                    
                    public int hashCode(final Object value) {
                        return Arrays.hashCode((long[])value);
                    }
                    
                    public boolean equals(final Object self, final Object other) {
                        return other instanceof long[] && Arrays.equals((long[])self, (long[])other);
                    }
                    
                    @Override
                    protected String toString(final Object array, final int index) {
                        return ForNonArrayType.LONG.toString(Array.getLong(array, index));
                    }
                }, 
                FLOAT {
                    @Override
                    protected Object doCopy(final Object value) {
                        return ((float[])value).clone();
                    }
                    
                    public int hashCode(final Object value) {
                        return Arrays.hashCode((float[])value);
                    }
                    
                    public boolean equals(final Object self, final Object other) {
                        return other instanceof float[] && Arrays.equals((float[])self, (float[])other);
                    }
                    
                    @Override
                    protected String toString(final Object array, final int index) {
                        return ForNonArrayType.FLOAT.toString(Array.getFloat(array, index));
                    }
                }, 
                DOUBLE {
                    @Override
                    protected Object doCopy(final Object value) {
                        return ((double[])value).clone();
                    }
                    
                    public int hashCode(final Object value) {
                        return Arrays.hashCode((double[])value);
                    }
                    
                    public boolean equals(final Object self, final Object other) {
                        return other instanceof double[] && Arrays.equals((double[])self, (double[])other);
                    }
                    
                    @Override
                    protected String toString(final Object array, final int index) {
                        return ForNonArrayType.DOUBLE.toString(Array.getDouble(array, index));
                    }
                }, 
                STRING {
                    @Override
                    protected Object doCopy(final Object value) {
                        return ((String[])value).clone();
                    }
                    
                    public int hashCode(final Object value) {
                        return Arrays.hashCode((Object[])value);
                    }
                    
                    public boolean equals(final Object self, final Object other) {
                        return other instanceof String[] && Arrays.equals((Object[])self, (Object[])other);
                    }
                    
                    @Override
                    protected String toString(final Object array, final int index) {
                        return ForNonArrayType.STRING.toString(Array.get(array, index));
                    }
                };
                
                public <S> S copy(final S value) {
                    return (S)this.doCopy(value);
                }
                
                protected abstract Object doCopy(final Object p0);
                
                public String toString(final Object value) {
                    final List<String> elements = new ArrayList<String>(Array.getLength(value));
                    for (int index = 0; index < Array.getLength(value); ++index) {
                        elements.add(this.toString(value, index));
                    }
                    return RenderingDispatcher.CURRENT.toSourceString(elements);
                }
                
                protected abstract String toString(final Object p0, final int p1);
            }
        }
    }
    
    public static class ForAnnotationDescription<U extends Annotation> extends AbstractBase<AnnotationDescription, U>
    {
        private final AnnotationDescription annotationDescription;
        
        public ForAnnotationDescription(final AnnotationDescription annotationDescription) {
            this.annotationDescription = annotationDescription;
        }
        
        public static <V extends Annotation> AnnotationValue<AnnotationDescription, V> of(final TypeDescription annotationType, final Map<String, ? extends AnnotationValue<?, ?>> annotationValues) {
            return (AnnotationValue<AnnotationDescription, V>)new ForAnnotationDescription(new AnnotationDescription.Latent(annotationType, annotationValues));
        }
        
        public State getState() {
            return State.RESOLVED;
        }
        
        public Sort getSort() {
            return Sort.ANNOTATION;
        }
        
        public AnnotationValue<AnnotationDescription, U> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
            return (AnnotationValue<AnnotationDescription, U>)(typeDefinition.asErasure().equals(this.annotationDescription.getAnnotationType()) ? this : new ForMismatchedType<AnnotationDescription, U>(property, property.getReturnType().isArray() ? RenderingDispatcher.CURRENT.toArrayErrorString(Sort.ANNOTATION) : this.annotationDescription.toString()));
        }
        
        public AnnotationDescription resolve() {
            return this.annotationDescription;
        }
        
        public AnnotationValue.Loaded<U> load(@MaybeNull final ClassLoader classLoader) {
            try {
                return new Loaded<U>((U)this.annotationDescription.prepare(Class.forName(this.annotationDescription.getAnnotationType().getName(), false, classLoader)).load());
            }
            catch (final ClassNotFoundException exception) {
                return new ForMissingType.Loaded<U>(this.annotationDescription.getAnnotationType().getName(), exception);
            }
        }
        
        @Override
        public int hashCode() {
            return this.annotationDescription.hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            return this == other || (other instanceof AnnotationValue && this.annotationDescription.equals(((AnnotationValue)other).resolve()));
        }
        
        @Override
        public String toString() {
            return this.annotationDescription.toString();
        }
        
        public static class Loaded<V extends Annotation> extends AnnotationValue.Loaded.AbstractBase<V>
        {
            private final V annotation;
            
            public Loaded(final V annotation) {
                this.annotation = annotation;
            }
            
            public State getState() {
                return State.RESOLVED;
            }
            
            public V resolve() {
                return this.annotation;
            }
            
            public boolean represents(final Object value) {
                return this.annotation.equals(value);
            }
            
            @Override
            public int hashCode() {
                return this.annotation.hashCode();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AnnotationValue.Loaded)) {
                    return false;
                }
                final AnnotationValue.Loaded<?> annotationValue = (AnnotationValue.Loaded<?>)other;
                return annotationValue.getState().isResolved() && this.annotation.equals(annotationValue.resolve());
            }
            
            @Override
            public String toString() {
                return this.annotation.toString();
            }
        }
    }
    
    public static class ForEnumerationDescription<U extends Enum<U>> extends AbstractBase<EnumerationDescription, U>
    {
        private final EnumerationDescription enumerationDescription;
        
        public ForEnumerationDescription(final EnumerationDescription enumerationDescription) {
            this.enumerationDescription = enumerationDescription;
        }
        
        public static <V extends Enum<V>> AnnotationValue<EnumerationDescription, V> of(final EnumerationDescription value) {
            return (AnnotationValue<EnumerationDescription, V>)new ForEnumerationDescription(value);
        }
        
        public EnumerationDescription resolve() {
            return this.enumerationDescription;
        }
        
        public State getState() {
            return State.RESOLVED;
        }
        
        public Sort getSort() {
            return Sort.ENUMERATION;
        }
        
        public AnnotationValue<EnumerationDescription, U> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
            AnnotationValue<EnumerationDescription, U> annotationValue;
            if (typeDefinition.asErasure().equals(this.enumerationDescription.getEnumerationType())) {
                annotationValue = this;
            }
            else {
                final ForMismatchedType<EnumerationDescription, U> forMismatchedType;
                annotationValue = forMismatchedType;
                forMismatchedType = new ForMismatchedType<EnumerationDescription, U>(property, property.getReturnType().isArray() ? RenderingDispatcher.CURRENT.toArrayErrorString(Sort.ENUMERATION) : (this.enumerationDescription.getEnumerationType().getName() + '.' + this.enumerationDescription.getValue()));
            }
            return annotationValue;
        }
        
        public AnnotationValue.Loaded<U> load(@MaybeNull final ClassLoader classLoader) {
            try {
                return new Loaded<U>(this.enumerationDescription.load(Class.forName(this.enumerationDescription.getEnumerationType().getName(), false, classLoader)));
            }
            catch (final ClassNotFoundException exception) {
                return new ForMissingType.Loaded<U>(this.enumerationDescription.getEnumerationType().getName(), exception);
            }
        }
        
        @Override
        public int hashCode() {
            return this.enumerationDescription.hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            return this == other || (other instanceof AnnotationValue && this.enumerationDescription.equals(((AnnotationValue)other).resolve()));
        }
        
        @Override
        public String toString() {
            return this.enumerationDescription.toString();
        }
        
        public static class Loaded<V extends Enum<V>> extends AnnotationValue.Loaded.AbstractBase<V>
        {
            private final V enumeration;
            
            public Loaded(final V enumeration) {
                this.enumeration = enumeration;
            }
            
            public State getState() {
                return State.RESOLVED;
            }
            
            public V resolve() {
                return this.enumeration;
            }
            
            public boolean represents(final Object value) {
                return this.enumeration.equals(value);
            }
            
            @Override
            public int hashCode() {
                return this.enumeration.hashCode();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AnnotationValue.Loaded)) {
                    return false;
                }
                final AnnotationValue.Loaded<?> annotationValue = (AnnotationValue.Loaded<?>)other;
                return annotationValue.getState().isResolved() && this.enumeration.equals(annotationValue.resolve());
            }
            
            @Override
            public String toString() {
                return this.enumeration.toString();
            }
            
            public static class WithIncompatibleRuntimeType extends AnnotationValue.Loaded.AbstractBase<Enum<?>>
            {
                private final Class<?> type;
                
                public WithIncompatibleRuntimeType(final Class<?> type) {
                    this.type = type;
                }
                
                public State getState() {
                    return State.UNRESOLVED;
                }
                
                public Enum<?> resolve() {
                    throw new IncompatibleClassChangeError("Not an enumeration type: " + this.type.getName());
                }
                
                public boolean represents(final Object value) {
                    return false;
                }
            }
        }
        
        public static class WithUnknownConstant<U extends Enum<U>> extends AbstractBase<EnumerationDescription, U>
        {
            private final TypeDescription typeDescription;
            private final String value;
            
            public WithUnknownConstant(final TypeDescription typeDescription, final String value) {
                this.typeDescription = typeDescription;
                this.value = value;
            }
            
            public State getState() {
                return State.UNRESOLVED;
            }
            
            public Sort getSort() {
                return Sort.NONE;
            }
            
            public AnnotationValue<EnumerationDescription, U> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
                return this;
            }
            
            public EnumerationDescription resolve() {
                throw new IllegalStateException(this.typeDescription + " does not declare enumeration constant " + this.value);
            }
            
            public AnnotationValue.Loaded<U> load(@MaybeNull final ClassLoader classLoader) {
                try {
                    return (AnnotationValue.Loaded<U>)new Loaded((Class<? extends Enum<?>>)Class.forName(this.typeDescription.getName(), false, classLoader), this.value);
                }
                catch (final ClassNotFoundException exception) {
                    return new ForMissingType.Loaded<U>(this.typeDescription.getName(), exception);
                }
            }
            
            @Override
            public String toString() {
                return this.value + " /* Warning: constant not present! */";
            }
            
            public static class Loaded extends ForUnresolvedProperty<Enum<?>>
            {
                private final Class<? extends Enum<?>> enumType;
                private final String value;
                
                public Loaded(final Class<? extends Enum<?>> enumType, final String value) {
                    this.enumType = enumType;
                    this.value = value;
                }
                
                public Enum<?> resolve() {
                    throw new EnumConstantNotPresentException(this.enumType, this.value);
                }
                
                @Override
                public String toString() {
                    return this.value + " /* Warning: constant not present! */";
                }
            }
        }
    }
    
    public static class ForTypeDescription<U extends Class<U>> extends AbstractBase<TypeDescription, U>
    {
        private static final boolean NO_INITIALIZATION = false;
        private static final Map<TypeDescription, Class<?>> PRIMITIVE_TYPES;
        private final TypeDescription typeDescription;
        
        public ForTypeDescription(final TypeDescription typeDescription) {
            this.typeDescription = typeDescription;
        }
        
        public static <V extends Class<V>> AnnotationValue<TypeDescription, V> of(final TypeDescription typeDescription) {
            return (AnnotationValue<TypeDescription, V>)new ForTypeDescription(typeDescription);
        }
        
        public State getState() {
            return State.RESOLVED;
        }
        
        public Sort getSort() {
            return Sort.TYPE;
        }
        
        public AnnotationValue<TypeDescription, U> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
            AnnotationValue<TypeDescription, U> annotationValue;
            if (typeDefinition.asErasure().represents(Class.class)) {
                annotationValue = this;
            }
            else {
                final ForMismatchedType<TypeDescription, U> forMismatchedType;
                annotationValue = forMismatchedType;
                forMismatchedType = new ForMismatchedType<TypeDescription, U>(property, property.getReturnType().isArray() ? RenderingDispatcher.CURRENT.toArrayErrorString(Sort.TYPE) : (Class.class.getName() + '[' + this.typeDescription.getName() + ']'));
            }
            return annotationValue;
        }
        
        public TypeDescription resolve() {
            return this.typeDescription;
        }
        
        public AnnotationValue.Loaded<U> load(@MaybeNull final ClassLoader classLoader) {
            try {
                return new Loaded<U>((U)(this.typeDescription.isPrimitive() ? ForTypeDescription.PRIMITIVE_TYPES.get(this.typeDescription) : Class.forName(this.typeDescription.getName(), false, classLoader)));
            }
            catch (final ClassNotFoundException exception) {
                return new ForMissingType.Loaded<U>(this.typeDescription.getName(), exception);
            }
        }
        
        @Override
        public int hashCode() {
            return this.typeDescription.hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            return this == other || (other instanceof AnnotationValue && this.typeDescription.equals(((AnnotationValue)other).resolve()));
        }
        
        @Override
        public String toString() {
            return RenderingDispatcher.CURRENT.toSourceString(this.typeDescription);
        }
        
        static {
            PRIMITIVE_TYPES = new HashMap<TypeDescription, Class<?>>();
            for (final Class<?> type : new Class[] { Boolean.TYPE, Byte.TYPE, Short.TYPE, Character.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Void.TYPE }) {
                ForTypeDescription.PRIMITIVE_TYPES.put(TypeDescription.ForLoadedType.of(type), type);
            }
        }
        
        protected static class Loaded<U extends Class<U>> extends AnnotationValue.Loaded.AbstractBase<U>
        {
            private final U type;
            
            public Loaded(final U type) {
                this.type = type;
            }
            
            public State getState() {
                return State.RESOLVED;
            }
            
            public U resolve() {
                return this.type;
            }
            
            public boolean represents(final Object value) {
                return this.type.equals(value);
            }
            
            @Override
            public int hashCode() {
                return this.type.hashCode();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AnnotationValue.Loaded)) {
                    return false;
                }
                final AnnotationValue.Loaded<?> annotationValue = (AnnotationValue.Loaded<?>)other;
                return annotationValue.getState().isResolved() && this.type.equals(annotationValue.resolve());
            }
            
            @Override
            public String toString() {
                return RenderingDispatcher.CURRENT.toSourceString(TypeDescription.ForLoadedType.of(this.type));
            }
        }
    }
    
    public static class ForDescriptionArray<U, V> extends AbstractBase<U, V>
    {
        private final Class<?> unloadedComponentType;
        private final TypeDescription componentType;
        private final List<? extends AnnotationValue<?, ?>> values;
        private transient /* synthetic */ int hashCode;
        
        public ForDescriptionArray(final Class<?> unloadedComponentType, final TypeDescription componentType, final List<? extends AnnotationValue<?, ?>> values) {
            this.unloadedComponentType = unloadedComponentType;
            this.componentType = componentType;
            this.values = values;
        }
        
        public static <W extends Enum<W>> AnnotationValue<EnumerationDescription[], W[]> of(final TypeDescription enumerationType, final EnumerationDescription[] enumerationDescription) {
            final List<AnnotationValue<EnumerationDescription, W>> values = new ArrayList<AnnotationValue<EnumerationDescription, W>>(enumerationDescription.length);
            for (final EnumerationDescription value : enumerationDescription) {
                if (!value.getEnumerationType().equals(enumerationType)) {
                    throw new IllegalArgumentException(value + " is not of " + enumerationType);
                }
                values.add(ForEnumerationDescription.of(value));
            }
            return new ForDescriptionArray<EnumerationDescription[], W[]>(EnumerationDescription.class, enumerationType, values);
        }
        
        public static <W extends Annotation> AnnotationValue<AnnotationDescription[], W[]> of(final TypeDescription annotationType, final AnnotationDescription[] annotationDescription) {
            final List<AnnotationValue<AnnotationDescription, W>> values = new ArrayList<AnnotationValue<AnnotationDescription, W>>(annotationDescription.length);
            for (final AnnotationDescription value : annotationDescription) {
                if (!value.getAnnotationType().equals(annotationType)) {
                    throw new IllegalArgumentException(value + " is not of " + annotationType);
                }
                values.add((AnnotationValue<AnnotationDescription, W>)new ForAnnotationDescription(value));
            }
            return new ForDescriptionArray<AnnotationDescription[], W[]>(AnnotationDescription.class, annotationType, values);
        }
        
        public static AnnotationValue<TypeDescription[], Class<?>[]> of(final TypeDescription[] typeDescription) {
            final List<AnnotationValue<TypeDescription, Class<?>>> values = new ArrayList<AnnotationValue<TypeDescription, Class<?>>>(typeDescription.length);
            for (final TypeDescription value : typeDescription) {
                values.add(ForTypeDescription.of(value));
            }
            return new ForDescriptionArray<TypeDescription[], Class<?>[]>(TypeDescription.class, TypeDescription.ForLoadedType.of(Class.class), values);
        }
        
        public State getState() {
            return State.RESOLVED;
        }
        
        public Sort getSort() {
            return Sort.ARRAY;
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public AnnotationValue<U, V> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
            if (typeDefinition.isArray() && typeDefinition.getComponentType().asErasure().equals(this.componentType)) {
                for (AnnotationValue<?, ?> value : this.values) {
                    if (value.getSort() != Sort.of(this.componentType)) {
                        return new ForMismatchedType<U, V>(property, RenderingDispatcher.CURRENT.toArrayErrorString(value.getSort()));
                    }
                    value = value.filter(property, typeDefinition.getComponentType());
                    if (value.getState() != State.RESOLVED) {
                        return (AnnotationValue<U, V>)value;
                    }
                }
                return this;
            }
            return new ForMismatchedType<U, V>(property, RenderingDispatcher.CURRENT.toArrayErrorString(Sort.of(this.componentType)));
        }
        
        public U resolve() {
            final U resolved = (U)Array.newInstance(this.unloadedComponentType, this.values.size());
            int index = 0;
            for (final AnnotationValue<?, ?> value : this.values) {
                Array.set(resolved, index++, value.resolve());
            }
            return resolved;
        }
        
        public AnnotationValue.Loaded<V> load(@MaybeNull final ClassLoader classLoader) {
            final List<AnnotationValue.Loaded<?>> values = new ArrayList<AnnotationValue.Loaded<?>>(this.values.size());
            for (final AnnotationValue<?, ?> value : this.values) {
                values.add(value.load(classLoader));
            }
            try {
                return new Loaded<V>((Class<V>)(this.componentType.isPrimitive() ? this.unloadedComponentType : Class.forName(this.componentType.getName(), false, classLoader)), values);
            }
            catch (final ClassNotFoundException exception) {
                return new ForMissingType.Loaded<V>(this.componentType.getName(), exception);
            }
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int n;
            if (this.hashCode != 0) {
                n = 0;
            }
            else {
                int result = 1;
                for (final AnnotationValue<?, ?> value : this.values) {
                    result = 31 * result + value.hashCode();
                }
                n = result;
            }
            int hashCode = n;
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
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnnotationValue)) {
                return false;
            }
            final AnnotationValue<?, ?> annotationValue = (AnnotationValue<?, ?>)other;
            final Object value = annotationValue.resolve();
            if (!value.getClass().isArray()) {
                return false;
            }
            if (this.values.size() != Array.getLength(value)) {
                return false;
            }
            final Iterator<? extends AnnotationValue<?, ?>> iterator = this.values.iterator();
            for (int index = 0; index < this.values.size(); ++index) {
                final AnnotationValue<?, ?> self = (AnnotationValue<?, ?>)iterator.next();
                if (!self.resolve().equals(Array.get(value, index))) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public String toString() {
            return RenderingDispatcher.CURRENT.toSourceString(this.values);
        }
        
        protected static class Loaded<W> extends AnnotationValue.Loaded.AbstractBase<W>
        {
            private final Class<W> componentType;
            private final List<AnnotationValue.Loaded<?>> values;
            private transient /* synthetic */ int hashCode;
            
            protected Loaded(final Class<W> componentType, final List<AnnotationValue.Loaded<?>> values) {
                this.componentType = componentType;
                this.values = values;
            }
            
            public State getState() {
                for (final AnnotationValue.Loaded<?> value : this.values) {
                    if (!value.getState().isResolved()) {
                        return State.UNRESOLVED;
                    }
                }
                return State.RESOLVED;
            }
            
            public W resolve() {
                final W array = (W)Array.newInstance(this.componentType, this.values.size());
                int index = 0;
                for (final AnnotationValue.Loaded<?> annotationValue : this.values) {
                    Array.set(array, index++, annotationValue.resolve());
                }
                return array;
            }
            
            public boolean represents(final Object value) {
                if (!value.getClass().isArray()) {
                    return false;
                }
                if (value.getClass().getComponentType() != this.componentType) {
                    return false;
                }
                if (this.values.size() != Array.getLength(value)) {
                    return false;
                }
                final Iterator<AnnotationValue.Loaded<?>> iterator = this.values.iterator();
                for (int index = 0; index < Array.getLength(value); ++index) {
                    final AnnotationValue.Loaded<?> self = iterator.next();
                    if (!self.represents(Array.get(value, index))) {
                        return false;
                    }
                }
                return true;
            }
            
            @CachedReturnPlugin.Enhance("hashCode")
            @Override
            public int hashCode() {
                int n;
                if (this.hashCode != 0) {
                    n = 0;
                }
                else {
                    int result = 1;
                    for (final AnnotationValue.Loaded<?> value : this.values) {
                        result = 31 * result + value.hashCode();
                    }
                    n = result;
                }
                int hashCode = n;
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
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AnnotationValue.Loaded)) {
                    return false;
                }
                final AnnotationValue.Loaded<?> annotationValue = (AnnotationValue.Loaded<?>)other;
                if (!annotationValue.getState().isResolved()) {
                    return false;
                }
                final Object value = annotationValue.resolve();
                if (!value.getClass().isArray()) {
                    return false;
                }
                if (this.values.size() != Array.getLength(value)) {
                    return false;
                }
                final Iterator<AnnotationValue.Loaded<?>> iterator = this.values.iterator();
                for (int index = 0; index < Array.getLength(value); ++index) {
                    final AnnotationValue.Loaded<?> self = iterator.next();
                    if (!self.getState().isResolved() || !self.resolve().equals(Array.get(value, index))) {
                        return false;
                    }
                }
                return true;
            }
            
            @Override
            public String toString() {
                return RenderingDispatcher.CURRENT.toSourceString(this.values);
            }
        }
    }
    
    public static class ForMissingType<U, V> extends AbstractBase<U, V>
    {
        private final String typeName;
        
        public ForMissingType(final String typeName) {
            this.typeName = typeName;
        }
        
        public State getState() {
            return State.UNRESOLVED;
        }
        
        public Sort getSort() {
            return Sort.NONE;
        }
        
        public AnnotationValue<U, V> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
            return this;
        }
        
        public U resolve() {
            throw new IllegalStateException("Type not found: " + this.typeName);
        }
        
        public AnnotationValue.Loaded<V> load(@MaybeNull final ClassLoader classLoader) {
            return new Loaded<V>(this.typeName, new ClassNotFoundException(this.typeName));
        }
        
        @Override
        public String toString() {
            return this.typeName + ".class /* Warning: type not present! */";
        }
        
        public static class Loaded<U> extends ForUnresolvedProperty<U>
        {
            private final String typeName;
            private final ClassNotFoundException exception;
            
            public Loaded(final String typeName, final ClassNotFoundException exception) {
                this.typeName = typeName;
                this.exception = exception;
            }
            
            public U resolve() {
                throw new TypeNotPresentException(this.typeName, this.exception);
            }
            
            @Override
            public String toString() {
                return this.typeName + ".class /* Warning: type not present! */";
            }
        }
    }
    
    public static class ForMismatchedType<U, V> extends AbstractBase<U, V>
    {
        private final MethodDescription.InDefinedShape property;
        private final String value;
        
        public ForMismatchedType(final MethodDescription.InDefinedShape property, final String value) {
            this.property = property;
            this.value = value;
        }
        
        public State getState() {
            return State.UNRESOLVED;
        }
        
        public Sort getSort() {
            return Sort.NONE;
        }
        
        public AnnotationValue<U, V> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
            return new ForMismatchedType(property, this.value);
        }
        
        public U resolve() {
            throw new IllegalStateException(this.value + " cannot be used as value for " + this.property);
        }
        
        public AnnotationValue.Loaded<V> load(@MaybeNull final ClassLoader classLoader) {
            try {
                final Class<?> type = Class.forName(this.property.getDeclaringType().getName(), false, classLoader);
                try {
                    return new Loaded<V>(type.getMethod(this.property.getName(), (Class<?>[])new Class[0]), this.value);
                }
                catch (final NoSuchMethodException exception) {
                    return new ForIncompatibleType.Loaded<V>(type);
                }
            }
            catch (final ClassNotFoundException exception2) {
                return new ForMissingType.Loaded<V>(this.property.getDeclaringType().getName(), exception2);
            }
        }
        
        @Override
        public String toString() {
            return "/* Warning type mismatch! \"" + this.value + "\" */";
        }
        
        public static class Loaded<W> extends ForUnresolvedProperty<W>
        {
            private final Method property;
            private final String value;
            
            public Loaded(final Method property, final String value) {
                this.property = property;
                this.value = value;
            }
            
            public W resolve() {
                throw new AnnotationTypeMismatchException(this.property, this.value);
            }
            
            @Override
            public String toString() {
                return "/* Warning type mismatch! \"" + this.value + "\" */";
            }
        }
    }
    
    public static class ForMissingValue<U, V> extends AbstractBase<U, V>
    {
        private final TypeDescription typeDescription;
        private final String property;
        
        public ForMissingValue(final TypeDescription typeDescription, final String property) {
            this.typeDescription = typeDescription;
            this.property = property;
        }
        
        public State getState() {
            return State.UNDEFINED;
        }
        
        public Sort getSort() {
            return Sort.NONE;
        }
        
        public AnnotationValue<U, V> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
            return this;
        }
        
        public AnnotationValue.Loaded<V> load(@MaybeNull final ClassLoader classLoader) {
            try {
                final Class<? extends Annotation> type = (Class<? extends Annotation>)Class.forName(this.typeDescription.getName(), false, classLoader);
                return (AnnotationValue.Loaded<V>)(type.isAnnotation() ? new Loaded<V>(type, this.property) : new ForIncompatibleType.Loaded<V>(type));
            }
            catch (final ClassNotFoundException exception) {
                return new ForMissingType.Loaded<V>(this.typeDescription.getName(), exception);
            }
        }
        
        public U resolve() {
            throw new IllegalStateException(this.typeDescription + " does not define " + this.property);
        }
        
        public static class Loaded<W> extends AnnotationValue.Loaded.AbstractBase<W>
        {
            private final Class<? extends Annotation> type;
            private final String property;
            
            public Loaded(final Class<? extends Annotation> type, final String property) {
                this.type = type;
                this.property = property;
            }
            
            public State getState() {
                return State.UNDEFINED;
            }
            
            public W resolve() {
                throw new IncompleteAnnotationException(this.type, this.property);
            }
            
            public boolean represents(final Object value) {
                return false;
            }
        }
    }
    
    public static class ForIncompatibleType<U, V> extends AbstractBase<U, V>
    {
        private final TypeDescription typeDescription;
        
        public ForIncompatibleType(final TypeDescription typeDescription) {
            this.typeDescription = typeDescription;
        }
        
        public State getState() {
            return State.UNRESOLVED;
        }
        
        public Sort getSort() {
            return Sort.NONE;
        }
        
        public AnnotationValue<U, V> filter(final MethodDescription.InDefinedShape property, final TypeDefinition typeDefinition) {
            return this;
        }
        
        public U resolve() {
            throw new IllegalStateException("Property is defined with an incompatible runtime type: " + this.typeDescription);
        }
        
        public AnnotationValue.Loaded<V> load(@MaybeNull final ClassLoader classLoader) {
            try {
                return new Loaded<V>(Class.forName(this.typeDescription.getName(), false, classLoader));
            }
            catch (final ClassNotFoundException exception) {
                return new ForMissingType.Loaded<V>(this.typeDescription.getName(), exception);
            }
        }
        
        @Override
        public String toString() {
            return "/* Warning type incompatibility! \"" + this.typeDescription.getName() + "\" */";
        }
        
        public static class Loaded<W> extends ForUnresolvedProperty<W>
        {
            private final Class<?> type;
            
            public Loaded(final Class<?> type) {
                this.type = type;
            }
            
            public W resolve() {
                throw new IncompatibleClassChangeError(this.type.toString());
            }
            
            @Override
            public String toString() {
                return "/* Warning type incompatibility! \"" + this.type.getName() + "\" */";
            }
        }
    }
    
    public interface Loaded<U>
    {
        State getState();
        
        U resolve();
        
         <V> V resolve(final Class<? extends V> p0);
        
        boolean represents(final Object p0);
        
        public abstract static class AbstractBase<W> implements Loaded<W>
        {
            public <X> X resolve(final Class<? extends X> type) {
                return (X)type.cast(this.resolve());
            }
            
            public abstract static class ForUnresolvedProperty<Z> extends AbstractBase<Z>
            {
                public State getState() {
                    return State.UNRESOLVED;
                }
                
                public boolean represents(final Object value) {
                    return false;
                }
            }
        }
    }
}
