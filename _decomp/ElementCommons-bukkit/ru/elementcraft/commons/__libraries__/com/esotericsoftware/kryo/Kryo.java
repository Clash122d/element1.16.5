// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.NoGenerics;
import java.lang.reflect.Proxy;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.MapReferenceResolver;
import java.util.ConcurrentModificationException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.ClosureSerializer;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.RecordSerializer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.ImmutableCollectionsSerializers;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.TimeSerializers;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.OptionalSerializers;
import java.util.BitSet;
import java.util.PriorityQueue;
import java.util.Arrays;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Calendar;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.MapSerializer;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentSkipListMap;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.CollectionSerializer;
import java.util.Collection;
import java.util.TreeSet;
import java.util.Collections;
import java.util.Currency;
import java.util.EnumSet;
import java.util.Date;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.DefaultSerializers;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.DefaultArraySerializers;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.DefaultGenerics;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.DefaultInstantiatorStrategy;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.DefaultClassResolver;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Generics;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.IdentityMap;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.IntArray;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.ObjectMap;
import ru.elementcraft.commons.__libraries__.org.objenesis.strategy.InstantiatorStrategy;
import java.util.ArrayList;

public class Kryo
{
    public static final byte NULL = 0;
    public static final byte NOT_NULL = 1;
    private static final int REF = -1;
    private static final int NO_REF = -2;
    private static final int DEFAULT_SERIALIZER_SIZE = 68;
    private SerializerFactory defaultSerializer;
    private final ArrayList<DefaultSerializerEntry> defaultSerializers;
    private final int lowPriorityDefaultSerializerCount;
    private final ClassResolver classResolver;
    private int nextRegisterID;
    private ClassLoader classLoader;
    private InstantiatorStrategy strategy;
    private boolean registrationRequired;
    private boolean warnUnregisteredClasses;
    private int depth;
    private int maxDepth;
    private boolean autoReset;
    private volatile Thread thread;
    private ObjectMap context;
    private ObjectMap graphContext;
    private ReferenceResolver referenceResolver;
    private final IntArray readReferenceIds;
    private boolean references;
    private boolean copyReferences;
    private Object readObject;
    private int copyDepth;
    private boolean copyShallow;
    private IdentityMap originalToCopy;
    private Object needsCopyReference;
    private Generics generics;
    
    public Kryo() {
        this(new DefaultClassResolver(), null);
    }
    
    public Kryo(final ReferenceResolver referenceResolver) {
        this(new DefaultClassResolver(), referenceResolver);
    }
    
    public Kryo(final ClassResolver classResolver, final ReferenceResolver referenceResolver) {
        this.defaultSerializer = new SerializerFactory.FieldSerializerFactory();
        this.defaultSerializers = new ArrayList<DefaultSerializerEntry>(68);
        this.classLoader = this.getClass().getClassLoader();
        this.strategy = new DefaultInstantiatorStrategy();
        this.registrationRequired = true;
        this.maxDepth = Integer.MAX_VALUE;
        this.autoReset = true;
        this.readReferenceIds = new IntArray(0);
        this.copyReferences = true;
        this.generics = new DefaultGenerics(this);
        if (classResolver == null) {
            throw new IllegalArgumentException("classResolver cannot be null.");
        }
        (this.classResolver = classResolver).setKryo(this);
        if ((this.referenceResolver = referenceResolver) != null) {
            referenceResolver.setKryo(this);
            this.references = true;
        }
        this.addDefaultSerializer(byte[].class, DefaultArraySerializers.ByteArraySerializer.class);
        this.addDefaultSerializer(char[].class, DefaultArraySerializers.CharArraySerializer.class);
        this.addDefaultSerializer(short[].class, DefaultArraySerializers.ShortArraySerializer.class);
        this.addDefaultSerializer(int[].class, DefaultArraySerializers.IntArraySerializer.class);
        this.addDefaultSerializer(long[].class, DefaultArraySerializers.LongArraySerializer.class);
        this.addDefaultSerializer(float[].class, DefaultArraySerializers.FloatArraySerializer.class);
        this.addDefaultSerializer(double[].class, DefaultArraySerializers.DoubleArraySerializer.class);
        this.addDefaultSerializer(boolean[].class, DefaultArraySerializers.BooleanArraySerializer.class);
        this.addDefaultSerializer(String[].class, DefaultArraySerializers.StringArraySerializer.class);
        this.addDefaultSerializer(Object[].class, DefaultArraySerializers.ObjectArraySerializer.class);
        this.addDefaultSerializer(BigInteger.class, DefaultSerializers.BigIntegerSerializer.class);
        this.addDefaultSerializer(BigDecimal.class, DefaultSerializers.BigDecimalSerializer.class);
        this.addDefaultSerializer(Class.class, DefaultSerializers.ClassSerializer.class);
        this.addDefaultSerializer(Date.class, DefaultSerializers.DateSerializer.class);
        this.addDefaultSerializer(Enum.class, DefaultSerializers.EnumSerializer.class);
        this.addDefaultSerializer(EnumSet.class, DefaultSerializers.EnumSetSerializer.class);
        this.addDefaultSerializer(Currency.class, DefaultSerializers.CurrencySerializer.class);
        this.addDefaultSerializer(StringBuffer.class, DefaultSerializers.StringBufferSerializer.class);
        this.addDefaultSerializer(StringBuilder.class, DefaultSerializers.StringBuilderSerializer.class);
        this.addDefaultSerializer(Collections.EMPTY_LIST.getClass(), DefaultSerializers.CollectionsEmptyListSerializer.class);
        this.addDefaultSerializer(Collections.EMPTY_MAP.getClass(), DefaultSerializers.CollectionsEmptyMapSerializer.class);
        this.addDefaultSerializer(Collections.EMPTY_SET.getClass(), DefaultSerializers.CollectionsEmptySetSerializer.class);
        this.addDefaultSerializer(Collections.singletonList((Object)null).getClass(), DefaultSerializers.CollectionsSingletonListSerializer.class);
        this.addDefaultSerializer(Collections.singletonMap((Object)null, (Object)null).getClass(), DefaultSerializers.CollectionsSingletonMapSerializer.class);
        this.addDefaultSerializer(Collections.singleton((Object)null).getClass(), DefaultSerializers.CollectionsSingletonSetSerializer.class);
        this.addDefaultSerializer(TreeSet.class, DefaultSerializers.TreeSetSerializer.class);
        this.addDefaultSerializer(Collection.class, CollectionSerializer.class);
        this.addDefaultSerializer(ConcurrentSkipListMap.class, DefaultSerializers.ConcurrentSkipListMapSerializer.class);
        this.addDefaultSerializer(TreeMap.class, DefaultSerializers.TreeMapSerializer.class);
        this.addDefaultSerializer(Map.class, MapSerializer.class);
        this.addDefaultSerializer(TimeZone.class, DefaultSerializers.TimeZoneSerializer.class);
        this.addDefaultSerializer(Calendar.class, DefaultSerializers.CalendarSerializer.class);
        this.addDefaultSerializer(Locale.class, DefaultSerializers.LocaleSerializer.class);
        this.addDefaultSerializer(Charset.class, DefaultSerializers.CharsetSerializer.class);
        this.addDefaultSerializer(URL.class, DefaultSerializers.URLSerializer.class);
        this.addDefaultSerializer(Arrays.asList(new Object[0]).getClass(), DefaultSerializers.ArraysAsListSerializer.class);
        this.addDefaultSerializer(Void.TYPE, new DefaultSerializers.VoidSerializer());
        this.addDefaultSerializer(PriorityQueue.class, new DefaultSerializers.PriorityQueueSerializer());
        this.addDefaultSerializer(BitSet.class, new DefaultSerializers.BitSetSerializer());
        this.addDefaultSerializer(KryoSerializable.class, DefaultSerializers.KryoSerializableSerializer.class);
        OptionalSerializers.addDefaultSerializers(this);
        TimeSerializers.addDefaultSerializers(this);
        ImmutableCollectionsSerializers.addDefaultSerializers(this);
        if (Util.isClassAvailable("java.lang.Record")) {
            this.addDefaultSerializer("java.lang.Record", RecordSerializer.class);
        }
        this.lowPriorityDefaultSerializerCount = this.defaultSerializers.size();
        this.register(Integer.TYPE, new DefaultSerializers.IntSerializer());
        this.register(String.class, new DefaultSerializers.StringSerializer());
        this.register(Float.TYPE, new DefaultSerializers.FloatSerializer());
        this.register(Boolean.TYPE, new DefaultSerializers.BooleanSerializer());
        this.register(Byte.TYPE, new DefaultSerializers.ByteSerializer());
        this.register(Character.TYPE, new DefaultSerializers.CharSerializer());
        this.register(Short.TYPE, new DefaultSerializers.ShortSerializer());
        this.register(Long.TYPE, new DefaultSerializers.LongSerializer());
        this.register(Double.TYPE, new DefaultSerializers.DoubleSerializer());
    }
    
    public void setDefaultSerializer(final SerializerFactory serializer) {
        if (serializer == null) {
            throw new IllegalArgumentException("serializer cannot be null.");
        }
        this.defaultSerializer = serializer;
    }
    
    public void setDefaultSerializer(final Class<? extends Serializer> serializer) {
        if (serializer == null) {
            throw new IllegalArgumentException("serializer cannot be null.");
        }
        this.defaultSerializer = new SerializerFactory.ReflectionSerializerFactory(serializer);
    }
    
    public void addDefaultSerializer(final Class type, final Serializer serializer) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (serializer == null) {
            throw new IllegalArgumentException("serializer cannot be null.");
        }
        this.insertDefaultSerializer(type, new SerializerFactory.SingletonSerializerFactory(serializer));
    }
    
    public void addDefaultSerializer(final Class type, final SerializerFactory serializerFactory) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (serializerFactory == null) {
            throw new IllegalArgumentException("serializerFactory cannot be null.");
        }
        this.insertDefaultSerializer(type, serializerFactory);
    }
    
    private void addDefaultSerializer(final String className, final Class<? extends Serializer> serializer) {
        try {
            this.addDefaultSerializer(Class.forName(className), serializer);
        }
        catch (final ClassNotFoundException e) {
            throw new KryoException("default serializer cannot be added: " + className);
        }
    }
    
    public void addDefaultSerializer(final Class type, final Class<? extends Serializer> serializerClass) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (serializerClass == null) {
            throw new IllegalArgumentException("serializerClass cannot be null.");
        }
        this.insertDefaultSerializer(type, new SerializerFactory.ReflectionSerializerFactory(serializerClass));
    }
    
    private int insertDefaultSerializer(final Class type, final SerializerFactory factory) {
        int lowest = 0;
        for (int i = 0, n = this.defaultSerializers.size() - this.lowPriorityDefaultSerializerCount; i < n; ++i) {
            if (type.isAssignableFrom(this.defaultSerializers.get(i).type)) {
                lowest = i + 1;
            }
        }
        this.defaultSerializers.add(lowest, new DefaultSerializerEntry(type, factory));
        return lowest;
    }
    
    public Serializer getDefaultSerializer(final Class type) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        final Serializer serializerForAnnotation = this.getDefaultSerializerForAnnotatedType(type);
        if (serializerForAnnotation != null) {
            return serializerForAnnotation;
        }
        for (int i = 0, n = this.defaultSerializers.size(); i < n; ++i) {
            final DefaultSerializerEntry entry = this.defaultSerializers.get(i);
            if (entry.type.isAssignableFrom(type) && entry.serializerFactory.isSupported(type)) {
                return entry.serializerFactory.newSerializer(this, type);
            }
        }
        return this.newDefaultSerializer(type);
    }
    
    protected Serializer getDefaultSerializerForAnnotatedType(final Class type) {
        if (type.isAnnotationPresent(DefaultSerializer.class)) {
            final DefaultSerializer annotation = type.getAnnotation(DefaultSerializer.class);
            return ((SerializerFactory<Serializer>)Util.newFactory(annotation.serializerFactory(), annotation.value())).newSerializer(this, type);
        }
        return null;
    }
    
    protected Serializer newDefaultSerializer(final Class type) {
        return this.defaultSerializer.newSerializer(this, type);
    }
    
    public Registration register(final Class type) {
        final Registration registration = this.classResolver.getRegistration(type);
        if (registration != null) {
            return registration;
        }
        return this.register(type, this.getDefaultSerializer(type));
    }
    
    public Registration register(final Class type, final int id) {
        final Registration registration = this.classResolver.getRegistration(type);
        if (registration != null) {
            return registration;
        }
        return this.register(type, this.getDefaultSerializer(type), id);
    }
    
    public Registration register(final Class type, final Serializer serializer) {
        final Registration registration = this.classResolver.getRegistration(type);
        if (registration != null) {
            registration.setSerializer(serializer);
            return registration;
        }
        return this.classResolver.register(new Registration(type, serializer, this.getNextRegistrationId()));
    }
    
    public Registration register(final Class type, final Serializer serializer, final int id) {
        if (id < 0) {
            throw new IllegalArgumentException("id must be >= 0: " + id);
        }
        return this.register(new Registration(type, serializer, id));
    }
    
    public Registration register(final Registration registration) {
        final int id = registration.getId();
        if (id < 0) {
            throw new IllegalArgumentException("id must be > 0: " + id);
        }
        final Registration existing = this.classResolver.unregister(id);
        if (Log.DEBUG && existing != null && existing.getType() != registration.getType()) {
            Log.debug("kryo", "Registration overwritten: " + existing + " -> " + registration);
        }
        return this.classResolver.register(registration);
    }
    
    public int getNextRegistrationId() {
        while (this.nextRegisterID != -2) {
            if (this.classResolver.getRegistration(this.nextRegisterID) == null) {
                return this.nextRegisterID;
            }
            ++this.nextRegisterID;
        }
        throw new KryoException("No registration IDs are available.");
    }
    
    public Registration getRegistration(Class type) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        Registration registration = this.classResolver.getRegistration(type);
        if (registration == null) {
            Label_0152: {
                if (this.isProxy(type)) {
                    registration = this.getRegistration(InvocationHandler.class);
                }
                else if (!type.isEnum() && Enum.class.isAssignableFrom(type) && type != Enum.class) {
                    do {
                        type = type.getSuperclass();
                        if (type == null) {
                            break Label_0152;
                        }
                    } while (!type.isEnum());
                    registration = this.classResolver.getRegistration(type);
                }
                else if (EnumSet.class.isAssignableFrom(type)) {
                    registration = this.classResolver.getRegistration(EnumSet.class);
                }
                else if (this.isClosure(type)) {
                    registration = this.classResolver.getRegistration(ClosureSerializer.Closure.class);
                }
            }
            if (registration == null) {
                if (this.registrationRequired) {
                    throw new IllegalArgumentException(this.unregisteredClassMessage(type));
                }
                if (Log.WARN && this.warnUnregisteredClasses) {
                    Log.warn(this.unregisteredClassMessage(type));
                }
                registration = this.classResolver.registerImplicit(type);
            }
        }
        return registration;
    }
    
    protected String unregisteredClassMessage(final Class type) {
        return "Class is not registered: " + Util.className(type) + "\nNote: To register this class use: kryo.register(" + Util.canonicalName(type) + ".class);";
    }
    
    public Registration getRegistration(final int classID) {
        return this.classResolver.getRegistration(classID);
    }
    
    public Serializer getSerializer(final Class type) {
        return this.getRegistration(type).getSerializer();
    }
    
    public Registration writeClass(final Output output, final Class type) {
        if (output == null) {
            throw new IllegalArgumentException("output cannot be null.");
        }
        try {
            return this.classResolver.writeClass(output, type);
        }
        finally {
            if (this.depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    public void writeObject(final Output output, final Object object) {
        if (output == null) {
            throw new IllegalArgumentException("output cannot be null.");
        }
        if (object == null) {
            throw new IllegalArgumentException("object cannot be null.");
        }
        this.beginObject();
        try {
            if (this.references && this.writeReferenceOrNull(output, object, false)) {
                return;
            }
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Write", object, output.position());
            }
            this.getRegistration(object.getClass()).getSerializer().write(this, output, object);
        }
        finally {
            final int depth = this.depth - 1;
            this.depth = depth;
            if (depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    public void writeObject(final Output output, final Object object, final Serializer serializer) {
        if (output == null) {
            throw new IllegalArgumentException("output cannot be null.");
        }
        if (object == null) {
            throw new IllegalArgumentException("object cannot be null.");
        }
        if (serializer == null) {
            throw new IllegalArgumentException("serializer cannot be null.");
        }
        this.beginObject();
        try {
            if (this.references && this.writeReferenceOrNull(output, object, false)) {
                return;
            }
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Write", object, output.position());
            }
            serializer.write(this, output, object);
        }
        finally {
            final int depth = this.depth - 1;
            this.depth = depth;
            if (depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    public void writeObjectOrNull(final Output output, final Object object, final Class type) {
        if (output == null) {
            throw new IllegalArgumentException("output cannot be null.");
        }
        this.beginObject();
        try {
            final Serializer serializer = this.getRegistration(type).getSerializer();
            if (this.references) {
                if (this.writeReferenceOrNull(output, object, true)) {
                    return;
                }
            }
            else if (!serializer.getAcceptsNull()) {
                if (object == null) {
                    if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                        Util.log("Write", object, output.position());
                    }
                    output.writeByte((byte)0);
                    return;
                }
                if (Log.TRACE) {
                    Log.trace("kryo", "Write: <not null>" + Util.pos(output.position()));
                }
                output.writeByte((byte)1);
            }
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Write", object, output.position());
            }
            serializer.write(this, output, object);
        }
        finally {
            final int depth = this.depth - 1;
            this.depth = depth;
            if (depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    public void writeObjectOrNull(final Output output, final Object object, final Serializer serializer) {
        if (output == null) {
            throw new IllegalArgumentException("output cannot be null.");
        }
        if (serializer == null) {
            throw new IllegalArgumentException("serializer cannot be null.");
        }
        this.beginObject();
        try {
            if (this.references) {
                if (this.writeReferenceOrNull(output, object, true)) {
                    return;
                }
            }
            else if (!serializer.getAcceptsNull()) {
                if (object == null) {
                    if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                        Util.log("Write", null, output.position());
                    }
                    output.writeByte((byte)0);
                    return;
                }
                if (Log.TRACE) {
                    Log.trace("kryo", "Write: <not null>" + Util.pos(output.position()));
                }
                output.writeByte((byte)1);
            }
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Write", object, output.position());
            }
            serializer.write(this, output, object);
        }
        finally {
            final int depth = this.depth - 1;
            this.depth = depth;
            if (depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    public void writeClassAndObject(final Output output, final Object object) {
        if (output == null) {
            throw new IllegalArgumentException("output cannot be null.");
        }
        this.beginObject();
        try {
            if (object == null) {
                this.writeClass(output, null);
                return;
            }
            final Registration registration = this.writeClass(output, object.getClass());
            if (this.references && this.writeReferenceOrNull(output, object, false)) {
                return;
            }
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Write", object, output.position());
            }
            registration.getSerializer().write(this, output, object);
        }
        finally {
            final int depth = this.depth - 1;
            this.depth = depth;
            if (depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    boolean writeReferenceOrNull(final Output output, final Object object, final boolean mayBeNull) {
        if (object == null) {
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Write", null, output.position());
            }
            output.writeByte((byte)0);
            return true;
        }
        if (!this.referenceResolver.useReferences(object.getClass())) {
            if (mayBeNull) {
                if (Log.TRACE) {
                    Log.trace("kryo", "Write: <not null>" + Util.pos(output.position()));
                }
                output.writeByte((byte)1);
            }
            return false;
        }
        int id = this.referenceResolver.getWrittenId(object);
        if (id != -1) {
            if (Log.DEBUG) {
                Log.debug("kryo", "Write reference " + id + ": " + Util.string(object) + Util.pos(output.position()));
            }
            output.writeVarInt(id + 2, true);
            return true;
        }
        id = this.referenceResolver.addWrittenObject(object);
        if (Log.TRACE) {
            Log.trace("kryo", "Write: <not null>" + Util.pos(output.position()));
        }
        output.writeByte((byte)1);
        if (Log.TRACE) {
            Log.trace("kryo", "Write initial reference " + id + ": " + Util.string(object) + Util.pos(output.position()));
        }
        return false;
    }
    
    public Registration readClass(final Input input) {
        if (input == null) {
            throw new IllegalArgumentException("input cannot be null.");
        }
        try {
            return this.classResolver.readClass(input);
        }
        finally {
            if (this.depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    public <T> T readObject(final Input input, final Class<T> type) {
        if (input == null) {
            throw new IllegalArgumentException("input cannot be null.");
        }
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        this.beginObject();
        try {
            T object;
            if (this.references) {
                final int stackSize = this.readReferenceOrNull(input, type, false);
                if (stackSize == -1) {
                    return (T)this.readObject;
                }
                object = this.getRegistration(type).getSerializer().read(this, input, type);
                if (stackSize == this.readReferenceIds.size) {
                    this.reference(object);
                }
            }
            else {
                object = this.getRegistration(type).getSerializer().read(this, input, type);
            }
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Read", object, input.position());
            }
            return object;
        }
        finally {
            final int depth = this.depth - 1;
            this.depth = depth;
            if (depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    public <T> T readObject(final Input input, final Class<T> type, final Serializer serializer) {
        if (input == null) {
            throw new IllegalArgumentException("input cannot be null.");
        }
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (serializer == null) {
            throw new IllegalArgumentException("serializer cannot be null.");
        }
        this.beginObject();
        try {
            T object;
            if (this.references) {
                final int stackSize = this.readReferenceOrNull(input, type, false);
                if (stackSize == -1) {
                    return (T)this.readObject;
                }
                object = serializer.read(this, input, type);
                if (stackSize == this.readReferenceIds.size) {
                    this.reference(object);
                }
            }
            else {
                object = serializer.read(this, input, type);
            }
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Read", object, input.position());
            }
            return object;
        }
        finally {
            final int depth = this.depth - 1;
            this.depth = depth;
            if (depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    public <T> T readObjectOrNull(final Input input, final Class<T> type) {
        if (input == null) {
            throw new IllegalArgumentException("input cannot be null.");
        }
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        this.beginObject();
        try {
            T object;
            if (this.references) {
                final int stackSize = this.readReferenceOrNull(input, type, true);
                if (stackSize == -1) {
                    return (T)this.readObject;
                }
                object = this.getRegistration(type).getSerializer().read(this, input, type);
                if (stackSize == this.readReferenceIds.size) {
                    this.reference(object);
                }
            }
            else {
                final Serializer serializer = this.getRegistration(type).getSerializer();
                if (!serializer.getAcceptsNull() && input.readByte() == 0) {
                    if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                        Util.log("Read", null, input.position());
                    }
                    return null;
                }
                object = serializer.read(this, input, type);
            }
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Read", object, input.position());
            }
            return object;
        }
        finally {
            final int depth = this.depth - 1;
            this.depth = depth;
            if (depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    public <T> T readObjectOrNull(final Input input, final Class<T> type, final Serializer serializer) {
        if (input == null) {
            throw new IllegalArgumentException("input cannot be null.");
        }
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (serializer == null) {
            throw new IllegalArgumentException("serializer cannot be null.");
        }
        this.beginObject();
        try {
            T object;
            if (this.references) {
                final int stackSize = this.readReferenceOrNull(input, type, true);
                if (stackSize == -1) {
                    return (T)this.readObject;
                }
                object = serializer.read(this, input, type);
                if (stackSize == this.readReferenceIds.size) {
                    this.reference(object);
                }
            }
            else {
                if (!serializer.getAcceptsNull() && input.readByte() == 0) {
                    if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                        Util.log("Read", null, input.position());
                    }
                    return null;
                }
                object = serializer.read(this, input, type);
            }
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Read", object, input.position());
            }
            return object;
        }
        finally {
            final int depth = this.depth - 1;
            this.depth = depth;
            if (depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    public Object readClassAndObject(final Input input) {
        if (input == null) {
            throw new IllegalArgumentException("input cannot be null.");
        }
        this.beginObject();
        try {
            final Registration registration = this.readClass(input);
            if (registration == null) {
                return null;
            }
            final Class type = registration.getType();
            Object object;
            if (this.references) {
                final int stackSize = this.readReferenceOrNull(input, type, false);
                if (stackSize == -1) {
                    return this.readObject;
                }
                object = registration.getSerializer().read(this, input, type);
                if (stackSize == this.readReferenceIds.size) {
                    this.reference(object);
                }
            }
            else {
                object = registration.getSerializer().read(this, input, type);
            }
            if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                Util.log("Read", object, input.position());
            }
            return object;
        }
        finally {
            final int depth = this.depth - 1;
            this.depth = depth;
            if (depth == 0 && this.autoReset) {
                this.reset();
            }
        }
    }
    
    int readReferenceOrNull(final Input input, Class type, final boolean mayBeNull) {
        if (type.isPrimitive()) {
            type = Util.getWrapperClass(type);
        }
        final boolean referencesSupported = this.referenceResolver.useReferences(type);
        int id;
        if (mayBeNull) {
            id = input.readVarInt(true);
            if (id == 0) {
                if (Log.TRACE || (Log.DEBUG && this.depth == 1)) {
                    Util.log("Read", null, input.position());
                }
                this.readObject = null;
                return -1;
            }
            if (!referencesSupported) {
                this.readReferenceIds.add(-2);
                return this.readReferenceIds.size;
            }
        }
        else {
            if (!referencesSupported) {
                this.readReferenceIds.add(-2);
                return this.readReferenceIds.size;
            }
            id = input.readVarInt(true);
        }
        if (id == 1) {
            if (Log.TRACE) {
                Log.trace("kryo", "Read: <not null>" + Util.pos(input.position()));
            }
            id = this.referenceResolver.nextReadId(type);
            if (Log.TRACE) {
                Log.trace("kryo", "Read initial reference " + id + ": " + Util.className(type) + Util.pos(input.position()));
            }
            this.readReferenceIds.add(id);
            return this.readReferenceIds.size;
        }
        id -= 2;
        try {
            this.readObject = this.referenceResolver.getReadObject(type, id);
        }
        catch (final Exception e) {
            throw new KryoException("Unable to resolve reference for " + Util.className(type) + " with id: " + id, e);
        }
        if (Log.DEBUG) {
            Log.debug("kryo", "Read reference " + id + ": " + Util.string(this.readObject) + Util.pos(input.position()));
        }
        return -1;
    }
    
    public void reference(final Object object) {
        if (this.copyDepth > 0) {
            if (this.needsCopyReference != null) {
                if (object == null) {
                    throw new IllegalArgumentException("object cannot be null.");
                }
                this.originalToCopy.put(this.needsCopyReference, object);
                this.needsCopyReference = null;
            }
        }
        else if (this.references && object != null) {
            final int id = this.readReferenceIds.pop();
            if (id != -2) {
                this.referenceResolver.setReadObject(id, object);
            }
        }
    }
    
    public void reset() {
        this.depth = 0;
        if (this.graphContext != null) {
            this.graphContext.clear(2048);
        }
        this.classResolver.reset();
        if (this.references) {
            this.referenceResolver.reset();
            this.readObject = null;
        }
        this.copyDepth = 0;
        if (this.originalToCopy != null) {
            this.originalToCopy.clear(2048);
        }
        if (Log.TRACE) {
            Log.trace("kryo", "Object graph complete.");
        }
    }
    
    public <T> T copy(final T object) {
        if (object == null) {
            return null;
        }
        if (this.copyShallow) {
            return object;
        }
        ++this.copyDepth;
        try {
            if (this.originalToCopy == null) {
                this.originalToCopy = new IdentityMap();
            }
            final Object existingCopy = this.originalToCopy.get(object);
            if (existingCopy != null) {
                return (T)existingCopy;
            }
            if (this.copyReferences) {
                this.needsCopyReference = object;
            }
            Object copy;
            if (object instanceof KryoCopyable) {
                copy = ((KryoCopyable)object).copy(this);
            }
            else {
                copy = this.getSerializer(object.getClass()).copy(this, object);
            }
            if (this.needsCopyReference != null) {
                this.reference(copy);
            }
            if (Log.TRACE || (Log.DEBUG && this.copyDepth == 1)) {
                Util.log("Copy", copy, -1);
            }
            return (T)copy;
        }
        finally {
            final int copyDepth = this.copyDepth - 1;
            this.copyDepth = copyDepth;
            if (copyDepth == 0) {
                this.reset();
            }
        }
    }
    
    public <T> T copy(final T object, final Serializer serializer) {
        if (object == null) {
            return null;
        }
        if (this.copyShallow) {
            return object;
        }
        ++this.copyDepth;
        try {
            if (this.originalToCopy == null) {
                this.originalToCopy = new IdentityMap();
            }
            final Object existingCopy = this.originalToCopy.get(object);
            if (existingCopy != null) {
                return (T)existingCopy;
            }
            if (this.copyReferences) {
                this.needsCopyReference = object;
            }
            Object copy;
            if (object instanceof KryoCopyable) {
                copy = ((KryoCopyable)object).copy(this);
            }
            else {
                copy = serializer.copy(this, object);
            }
            if (this.needsCopyReference != null) {
                this.reference(copy);
            }
            if (Log.TRACE || (Log.DEBUG && this.copyDepth == 1)) {
                Util.log("Copy", copy, -1);
            }
            return (T)copy;
        }
        finally {
            final int copyDepth = this.copyDepth - 1;
            this.copyDepth = copyDepth;
            if (copyDepth == 0) {
                this.reset();
            }
        }
    }
    
    public <T> T copyShallow(final T object) {
        if (object == null) {
            return null;
        }
        ++this.copyDepth;
        this.copyShallow = true;
        try {
            if (this.originalToCopy == null) {
                this.originalToCopy = new IdentityMap();
            }
            final Object existingCopy = this.originalToCopy.get(object);
            if (existingCopy != null) {
                return (T)existingCopy;
            }
            if (this.copyReferences) {
                this.needsCopyReference = object;
            }
            Object copy;
            if (object instanceof KryoCopyable) {
                copy = ((KryoCopyable)object).copy(this);
            }
            else {
                copy = this.getSerializer(object.getClass()).copy(this, object);
            }
            if (this.needsCopyReference != null) {
                this.reference(copy);
            }
            if (Log.TRACE || (Log.DEBUG && this.copyDepth == 1)) {
                Util.log("Shallow copy", copy, -1);
            }
            return (T)copy;
        }
        finally {
            this.copyShallow = false;
            final int copyDepth = this.copyDepth - 1;
            this.copyDepth = copyDepth;
            if (copyDepth == 0) {
                this.reset();
            }
        }
    }
    
    public <T> T copyShallow(final T object, final Serializer serializer) {
        if (object == null) {
            return null;
        }
        ++this.copyDepth;
        this.copyShallow = true;
        try {
            if (this.originalToCopy == null) {
                this.originalToCopy = new IdentityMap();
            }
            final Object existingCopy = this.originalToCopy.get(object);
            if (existingCopy != null) {
                return (T)existingCopy;
            }
            if (this.copyReferences) {
                this.needsCopyReference = object;
            }
            Object copy;
            if (object instanceof KryoCopyable) {
                copy = ((KryoCopyable)object).copy(this);
            }
            else {
                copy = serializer.copy(this, object);
            }
            if (this.needsCopyReference != null) {
                this.reference(copy);
            }
            if (Log.TRACE || (Log.DEBUG && this.copyDepth == 1)) {
                Util.log("Shallow copy", copy, -1);
            }
            return (T)copy;
        }
        finally {
            this.copyShallow = false;
            final int copyDepth = this.copyDepth - 1;
            this.copyDepth = copyDepth;
            if (copyDepth == 0) {
                this.reset();
            }
        }
    }
    
    private void beginObject() {
        if (Log.DEBUG) {
            if (this.depth == 0) {
                this.thread = Thread.currentThread();
            }
            else if (this.thread != Thread.currentThread()) {
                throw new ConcurrentModificationException("Kryo must not be accessed concurrently by multiple threads.");
            }
        }
        if (this.depth == this.maxDepth) {
            throw new KryoException("Max depth exceeded: " + this.depth);
        }
        ++this.depth;
    }
    
    public ClassResolver getClassResolver() {
        return this.classResolver;
    }
    
    public ReferenceResolver getReferenceResolver() {
        return this.referenceResolver;
    }
    
    public void setClassLoader(final ClassLoader classLoader) {
        if (classLoader == null) {
            throw new IllegalArgumentException("classLoader cannot be null.");
        }
        this.classLoader = classLoader;
    }
    
    public ClassLoader getClassLoader() {
        return this.classLoader;
    }
    
    public void setRegistrationRequired(final boolean registrationRequired) {
        this.registrationRequired = registrationRequired;
        if (Log.TRACE) {
            Log.trace("kryo", "Registration required: " + registrationRequired);
        }
    }
    
    public boolean isRegistrationRequired() {
        return this.registrationRequired;
    }
    
    public void setWarnUnregisteredClasses(final boolean warnUnregisteredClasses) {
        this.warnUnregisteredClasses = warnUnregisteredClasses;
        if (Log.TRACE) {
            Log.trace("kryo", "Warn unregistered classes: " + warnUnregisteredClasses);
        }
    }
    
    public boolean getWarnUnregisteredClasses() {
        return this.warnUnregisteredClasses;
    }
    
    public boolean setReferences(final boolean references) {
        final boolean old = this.references;
        if (references == old) {
            return references;
        }
        if (old) {
            this.referenceResolver.reset();
            this.readObject = null;
        }
        this.references = references;
        if (references && this.referenceResolver == null) {
            this.referenceResolver = new MapReferenceResolver();
        }
        if (Log.TRACE) {
            Log.trace("kryo", "References: " + references);
        }
        return !references;
    }
    
    public void setCopyReferences(final boolean copyReferences) {
        this.copyReferences = copyReferences;
    }
    
    public void setReferenceResolver(final ReferenceResolver referenceResolver) {
        if (referenceResolver == null) {
            throw new IllegalArgumentException("referenceResolver cannot be null.");
        }
        this.references = true;
        this.referenceResolver = referenceResolver;
        if (Log.TRACE) {
            Log.trace("kryo", "Reference resolver: " + referenceResolver.getClass().getName());
        }
    }
    
    public boolean getReferences() {
        return this.references;
    }
    
    public void setInstantiatorStrategy(final InstantiatorStrategy strategy) {
        this.strategy = strategy;
    }
    
    public InstantiatorStrategy getInstantiatorStrategy() {
        return this.strategy;
    }
    
    protected ObjectInstantiator newInstantiator(final Class type) {
        return this.strategy.newInstantiatorOf((Class<Object>)type);
    }
    
    public <T> T newInstance(final Class<T> type) {
        final Registration registration = this.getRegistration(type);
        ObjectInstantiator instantiator = registration.getInstantiator();
        if (instantiator == null) {
            instantiator = this.newInstantiator(type);
            registration.setInstantiator(instantiator);
        }
        return instantiator.newInstance();
    }
    
    public ObjectMap getContext() {
        if (this.context == null) {
            this.context = new ObjectMap();
        }
        return this.context;
    }
    
    public ObjectMap getGraphContext() {
        if (this.graphContext == null) {
            this.graphContext = new ObjectMap();
        }
        return this.graphContext;
    }
    
    public int getDepth() {
        return this.depth;
    }
    
    public IdentityMap getOriginalToCopyMap() {
        return this.originalToCopy;
    }
    
    public void setAutoReset(final boolean autoReset) {
        this.autoReset = autoReset;
    }
    
    public void setMaxDepth(final int maxDepth) {
        if (maxDepth <= 0) {
            throw new IllegalArgumentException("maxDepth must be > 0.");
        }
        this.maxDepth = maxDepth;
    }
    
    public boolean isFinal(final Class type) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (type.isArray()) {
            return Modifier.isFinal(Util.getElementClass(type).getModifiers());
        }
        return Modifier.isFinal(type.getModifiers());
    }
    
    public boolean isClosure(final Class type) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        return type.isSynthetic() && type.getName().indexOf(47) >= 0;
    }
    
    public boolean isProxy(final Class type) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        return Proxy.isProxyClass(type);
    }
    
    public Generics getGenerics() {
        return this.generics;
    }
    
    public void setOptimizedGenerics(final boolean optimizedGenerics) {
        this.generics = (optimizedGenerics ? new DefaultGenerics(this) : NoGenerics.INSTANCE);
    }
    
    static final class DefaultSerializerEntry
    {
        final Class type;
        final SerializerFactory serializerFactory;
        
        DefaultSerializerEntry(final Class type, final SerializerFactory serializerFactory) {
            this.type = type;
            this.serializerFactory = serializerFactory;
        }
    }
}
