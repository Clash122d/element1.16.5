// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.util;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.Map;
import java.util.Collection;
import java.util.Iterator;
import com.google.gson.Gson;

public class OptionalType extends IterableType<Object>
{
    public static final OptionalType EMPTY;
    public static final Gson GSON;
    private Object value;
    
    public static OptionalType of(final Object value) {
        return (value != null) ? new OptionalType(value) : OptionalType.EMPTY;
    }
    
    public static <T> T cast(final Object object) {
        try {
            return (T)object;
        }
        catch (final ClassCastException e) {
            return null;
        }
    }
    
    public OptionalType(final Object value) {
        this.value = value;
    }
    
    @Override
    protected Object getIterable() {
        return this.value;
    }
    
    @Override
    protected void setIterable(final Object value) {
        this.value = value;
    }
    
    public boolean isEmpty() {
        return this.value == null;
    }
    
    public boolean isNotEmpty() {
        return !this.isEmpty();
    }
    
    public boolean isInstance(final Class<?> clazz) {
        return clazz.isInstance(this.value);
    }
    
    public boolean isNotInstance(final Class<?> clazz) {
        return !this.isInstance(clazz);
    }
    
    public OptionalType first() {
        if (this.isIterable()) {
            final Iterator<Object> iterator = this.iterator();
            return iterator.hasNext() ? of(iterator.next()) : OptionalType.EMPTY;
        }
        return this;
    }
    
    public OptionalType single() {
        if (this.isIterable()) {
            final Iterator<Object> iterator = this.iterator();
            return iterator.hasNext() ? of(iterator.next()).single() : OptionalType.EMPTY;
        }
        return this;
    }
    
    public <T> T value() {
        return cast(this.value);
    }
    
    public <T> T value(final Class<T> clazz) {
        return (T)(this.isInstance(clazz) ? this.value : null);
    }
    
    public void clear() {
        this.clear(false);
    }
    
    public void clear(final boolean deep) {
        if (this.value == null) {
            return;
        }
        this.clear(this.value, deep);
    }
    
    private void clear(final Object object, final boolean deep) {
        if (object instanceof Iterable) {
            if (deep) {
                for (final Object o : (Iterable)object) {
                    this.clear(o, true);
                }
            }
            if (object instanceof Collection) {
                ((Collection)object).clear();
            }
        }
        else if (object instanceof Map) {
            if (deep) {
                for (final Map.Entry<?, ?> entry : ((Map)object).entrySet()) {
                    this.clear(entry.getValue(), true);
                    this.clear(entry.getKey(), true);
                }
            }
            ((Map)object).clear();
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OptionalType objects = (OptionalType)o;
        return Objects.equals(this.value, objects.value);
    }
    
    @Override
    public int hashCode() {
        return (this.value != null) ? this.value.hashCode() : 0;
    }
    
    public <T> T or(final T def) {
        final T value = this.value();
        return (value != null) ? value : def;
    }
    
    public <T> T or(final Class<T> clazz, final T def) {
        return (T)(this.isInstance(clazz) ? this.value : def);
    }
    
    public <T> T by(final ThrowableFunction<Object, T> function) {
        try {
            return function.apply(this.value);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public <T> T by(final ThrowableFunction<Object, T> function, final T def) {
        if (this.value == null) {
            return def;
        }
        T obj;
        try {
            obj = function.apply(this.value);
        }
        catch (final Throwable t) {
            return def;
        }
        return (obj != null) ? obj : def;
    }
    
    public <T> T by(final Class<T> type, final ThrowableFunction<Object, T> function, final T def) {
        if (type.isInstance(this.value)) {
            return (T)this.value;
        }
        if (this.value instanceof Boolean && Number.class.isAssignableFrom(type)) {
            return this.by(object -> function.apply(Boolean.TRUE.equals(object) ? "1" : "0"), def);
        }
        return this.by(function, def);
    }
    
    public <T> T as(final Type type) {
        return (T)OptionalType.GSON.fromJson(OptionalType.GSON.toJsonTree(this.value), type);
    }
    
    public <T> T as(final Class<T> type) {
        return (T)OptionalType.GSON.fromJson(OptionalType.GSON.toJsonTree(this.value), (Class)type);
    }
    
    public <T> T[] asArray(final T[] array, final Function<OptionalType, T> function) {
        if (this.value == null) {
            return array;
        }
        try {
            return (T[])this.value;
        }
        catch (final ClassCastException ex) {
            return this.asList(function).toArray(array);
        }
    }
    
    public <T> List<T> asList(final Function<OptionalType, T> function) {
        return this.asCollection(new ArrayList(), function);
    }
    
    public <T, C extends Collection<T>> C asCollection(final C collection, final Function<OptionalType, T> function) {
        if (this.value == null) {
            return collection;
        }
        try {
            return (C)this.value;
        }
        catch (final ClassCastException ex) {
            if (this.isIterable()) {
                this.forEach(object -> {
                    final Object result2 = function.apply(of(object));
                    if (result2 != null) {
                        collection.add(result2);
                    }
                    return;
                });
            }
            else {
                final T result = function.apply(this);
                if (result != null) {
                    collection.add(result);
                }
            }
            return collection;
        }
    }
    
    public Object asObject() {
        return this.asObject(null);
    }
    
    public Object asObject(final Object def) {
        return (this.value != null) ? this.value : def;
    }
    
    public String asString() {
        return this.asString(null);
    }
    
    public String asString(final String def) {
        return (this.value != null) ? String.valueOf(this.value) : def;
    }
    
    public Character asChar() {
        return this.asChar(null);
    }
    
    public Character asChar(final Character def) {
        return this.by(Character.class, object -> {
            final String s = String.valueOf(object);
            return s.isBlank() ? null : Character.valueOf(s.charAt(0));
        }, def);
    }
    
    public Boolean asBoolean() {
        return this.asBoolean(null);
    }
    
    public Boolean asBoolean(final Boolean def) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             Ljava/lang/Boolean;.class
        //     3: invokedynamic   BootstrapMethod #3, apply:()Lcom/saicone/rtag/util/ThrowableFunction;
        //     8: aload_1         /* def */
        //     9: invokevirtual   com/saicone/rtag/util/OptionalType.by:(Ljava/lang/Class;Lcom/saicone/rtag/util/ThrowableFunction;Ljava/lang/Object;)Ljava/lang/Object;
        //    12: checkcast       Ljava/lang/Boolean;
        //    15: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public Byte asByte() {
        return this.asByte(null);
    }
    
    public Byte asByte(final Byte def) {
        return this.by(Byte.class, object -> (object instanceof Number) ? ((Number)object).byteValue() : Byte.parseByte(String.valueOf(object)), def);
    }
    
    public Short asShort() {
        return this.asShort(null);
    }
    
    public Short asShort(final Short def) {
        return this.by(Short.class, object -> (object instanceof Number) ? ((Number)object).shortValue() : Short.parseShort(String.valueOf(object)), def);
    }
    
    public Integer asInt() {
        return this.asInt(null);
    }
    
    public Integer asInt(final Integer def) {
        return this.by(Integer.class, object -> (object instanceof Number) ? ((Number)object).intValue() : Integer.parseInt(String.valueOf(object)), def);
    }
    
    public Float asFloat() {
        return this.asFloat(null);
    }
    
    public Float asFloat(final Float def) {
        return this.by(Float.class, object -> (object instanceof Number) ? ((Number)object).floatValue() : Float.parseFloat(String.valueOf(object)), def);
    }
    
    public Long asLong() {
        return this.asLong(null);
    }
    
    public Long asLong(final Long def) {
        return this.by(Long.class, object -> (object instanceof Number) ? ((Number)object).longValue() : Long.parseLong(String.valueOf(object)), def);
    }
    
    public Double asDouble() {
        return this.asDouble(null);
    }
    
    public Double asDouble(final Double def) {
        return this.by(Double.class, object -> (object instanceof Number) ? ((Number)object).doubleValue() : Double.parseDouble(String.valueOf(object)), def);
    }
    
    public UUID asUuid() {
        return this.asUuid(null);
    }
    
    public UUID asUuid(final UUID def) {
        return this.by(UUID.class, object -> {
            if (object instanceof int[]) {
                return getUUID((int[])object);
            }
            else if (object instanceof String) {
                return UUID.fromString((String)object);
            }
            else {
                return null;
            }
        }, def);
    }
    
    public <E extends Enum<E>> E asEnum(final Class<E> enumType) {
        return this.asEnum(enumType, (E)null);
    }
    
    public <E extends Enum<E>> E asEnum(final Class<E> enumType, final E def) {
        return this.by(enumType, object -> {
            if (object instanceof String) {
                final String name = String.valueOf(object);
                final Enum[] array = enumType.getEnumConstants();
                final int length = array.length;
                int i = 0;
                while (i < length) {
                    final Enum value = array[i];
                    if (value.name().equalsIgnoreCase(name)) {
                        return value;
                    }
                    else {
                        ++i;
                    }
                }
                return null;
            }
            else if (object instanceof Number) {
                final int ordinal = ((Number)object).intValue();
                return ((Enum[])enumType.getEnumConstants())[ordinal];
            }
            else {
                return null;
            }
        }, def);
    }
    
    public <E extends Enum<E>> Set<E> asEnumSet(final Class<E> enumType) {
        final E[] constants = enumType.getEnumConstants();
        return this.asElementSet(ordinal -> (ordinal < constants.length) ? constants[ordinal] : null, constants.length);
    }
    
    public <E> Set<E> asElementSet(final Function<Integer, E> element, final int size) {
        final Set<E> set = new HashSet<E>();
        for (final Integer ordinal : this.asOrdinalSet(size)) {
            final E e = element.apply(ordinal);
            if (e != null) {
                set.add(e);
            }
        }
        return set;
    }
    
    public Set<Integer> asOrdinalSet(final int size) {
        final Set<Integer> ordinals = new HashSet<Integer>();
        final Integer bitField = this.asInt();
        if (bitField == null) {
            return ordinals;
        }
        for (int i = 0; i < size; ++i) {
            final byte bit = (byte)(1 << i);
            if ((bitField & bit) == bit) {
                ordinals.add(i);
            }
        }
        return ordinals;
    }
    
    private static UUID getUUID(final int[] array) {
        if (array.length != 4) {
            throw new IllegalArgumentException("The provided int array isn't a 4-length array");
        }
        final StringBuilder builder = new StringBuilder();
        for (final int i : array) {
            final String hex = Integer.toHexString(i);
            builder.append(new String(new char[8 - hex.length()]).replace('\0', '0')).append(hex);
        }
        if (builder.length() == 32) {
            builder.insert(20, '-').insert(16, '-').insert(12, '-').insert(8, '-');
            return UUID.fromString(builder.toString());
        }
        throw new IllegalArgumentException("The final converted UUID '" + builder + "' doesn't is a 32-length string");
    }
    
    static {
        EMPTY = new OptionalType(null);
        GSON = new Gson();
    }
}
