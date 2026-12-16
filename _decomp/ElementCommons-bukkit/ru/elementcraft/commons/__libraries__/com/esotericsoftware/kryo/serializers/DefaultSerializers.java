// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.UUID;
import java.net.URISyntaxException;
import java.net.URI;
import java.util.regex.Pattern;
import java.util.BitSet;
import java.util.Arrays;
import java.util.ArrayList;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.GregorianCalendar;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoSerializable;
import java.util.Currency;
import java.util.Iterator;
import java.util.EnumSet;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Registration;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import java.math.BigDecimal;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;

public class DefaultSerializers
{
    public static class VoidSerializer extends ImmutableSerializer
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Object object) {
        }
        
        @Override
        public Object read(final Kryo kryo, final Input input, final Class type) {
            return null;
        }
    }
    
    public static class BooleanSerializer extends ImmutableSerializer<Boolean>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Boolean object) {
            output.writeBoolean(object);
        }
        
        @Override
        public Boolean read(final Kryo kryo, final Input input, final Class<? extends Boolean> type) {
            return input.readBoolean();
        }
    }
    
    public static class ByteSerializer extends ImmutableSerializer<Byte>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Byte object) {
            output.writeByte(object);
        }
        
        @Override
        public Byte read(final Kryo kryo, final Input input, final Class<? extends Byte> type) {
            return input.readByte();
        }
    }
    
    public static class CharSerializer extends ImmutableSerializer<Character>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Character object) {
            output.writeChar(object);
        }
        
        @Override
        public Character read(final Kryo kryo, final Input input, final Class<? extends Character> type) {
            return input.readChar();
        }
    }
    
    public static class ShortSerializer extends ImmutableSerializer<Short>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Short object) {
            output.writeShort(object);
        }
        
        @Override
        public Short read(final Kryo kryo, final Input input, final Class<? extends Short> type) {
            return input.readShort();
        }
    }
    
    public static class IntSerializer extends ImmutableSerializer<Integer>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Integer object) {
            output.writeInt(object, false);
        }
        
        @Override
        public Integer read(final Kryo kryo, final Input input, final Class<? extends Integer> type) {
            return input.readInt(false);
        }
    }
    
    public static class LongSerializer extends ImmutableSerializer<Long>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Long object) {
            output.writeVarLong(object, false);
        }
        
        @Override
        public Long read(final Kryo kryo, final Input input, final Class<? extends Long> type) {
            return input.readVarLong(false);
        }
    }
    
    public static class FloatSerializer extends ImmutableSerializer<Float>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Float object) {
            output.writeFloat(object);
        }
        
        @Override
        public Float read(final Kryo kryo, final Input input, final Class<? extends Float> type) {
            return input.readFloat();
        }
    }
    
    public static class DoubleSerializer extends ImmutableSerializer<Double>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Double object) {
            output.writeDouble(object);
        }
        
        @Override
        public Double read(final Kryo kryo, final Input input, final Class<? extends Double> type) {
            return input.readDouble();
        }
    }
    
    public static class StringSerializer extends ImmutableSerializer<String>
    {
        public StringSerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final String object) {
            output.writeString(object);
        }
        
        @Override
        public String read(final Kryo kryo, final Input input, final Class<? extends String> type) {
            return input.readString();
        }
    }
    
    public static class BigIntegerSerializer extends ImmutableSerializer<BigInteger>
    {
        public BigIntegerSerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final BigInteger object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            if (object == BigInteger.ZERO) {
                output.writeByte(2);
                output.writeByte(0);
                return;
            }
            final byte[] bytes = object.toByteArray();
            output.writeVarInt(bytes.length + 1, true);
            output.writeBytes(bytes);
        }
        
        @Override
        public BigInteger read(final Kryo kryo, final Input input, final Class<? extends BigInteger> type) {
            final int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            final byte[] bytes = input.readBytes(length - 1);
            if (type != BigInteger.class && type != null) {
                return newBigIntegerSubclass(type, bytes);
            }
            if (length == 2) {
                switch (bytes[0]) {
                    case 0: {
                        return BigInteger.ZERO;
                    }
                    case 1: {
                        return BigInteger.ONE;
                    }
                    case 10: {
                        return BigInteger.TEN;
                    }
                }
            }
            return new BigInteger(bytes);
        }
        
        private static BigInteger newBigIntegerSubclass(final Class<? extends BigInteger> type, final byte[] bytes) {
            try {
                final Constructor<? extends BigInteger> constructor = type.getConstructor(byte[].class);
                if (!constructor.isAccessible()) {
                    try {
                        constructor.setAccessible(true);
                    }
                    catch (final SecurityException ex2) {}
                }
                return (BigInteger)constructor.newInstance(bytes);
            }
            catch (final Exception ex) {
                throw new KryoException(ex);
            }
        }
    }
    
    public static class BigDecimalSerializer extends ImmutableSerializer<BigDecimal>
    {
        public BigDecimalSerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final BigDecimal object) {
            if (object == null) {
                output.writeByte((byte)0);
                return;
            }
            if (object == BigDecimal.ZERO) {
                output.writeVarInt(2, true);
                output.writeByte((byte)0);
                output.writeInt(0, false);
                return;
            }
            if (object == BigDecimal.ONE) {
                output.writeVarInt(2, true);
                output.writeByte((byte)1);
                output.writeInt(0, false);
                return;
            }
            BigInteger unscaledBig = null;
            boolean compactForm = object.precision() < 19;
            if (!compactForm) {
                unscaledBig = object.unscaledValue();
                compactForm = (unscaledBig.bitLength() <= 63);
            }
            if (!compactForm) {
                final byte[] bytes = unscaledBig.toByteArray();
                output.writeVarInt(bytes.length + 1, true);
                output.writeBytes(bytes);
            }
            else {
                final long unscaledLong = object.scaleByPowerOfTen(object.scale()).longValue();
                writeUnscaledLong(output, unscaledLong);
            }
            output.writeInt(object.scale(), false);
        }
        
        private static void writeUnscaledLong(final Output output, final long unscaledLong) {
            final int insignificantBits = (unscaledLong >= 0L) ? Long.numberOfLeadingZeros(unscaledLong) : Long.numberOfLeadingZeros(~unscaledLong);
            final int significantBits = 64 - insignificantBits + 1;
            final int length = significantBits + 7 >> 3;
            output.writeByte(length + 1);
            output.writeLong(unscaledLong, length);
        }
        
        @Override
        public BigDecimal read(final Kryo kryo, final Input input, final Class<? extends BigDecimal> type) {
            BigInteger unscaledBig = null;
            long unscaledLong = 0L;
            int length = input.readVarInt(true);
            if (length == 0) {
                return null;
            }
            if (--length > 8) {
                final byte[] bytes = input.readBytes(length);
                unscaledBig = new BigInteger(bytes);
            }
            else {
                unscaledLong = input.readLong(length);
            }
            final int scale = input.readInt(false);
            if (type != BigDecimal.class && type != null) {
                return newBigDecimalSubclass(type, (unscaledBig != null) ? unscaledBig : BigInteger.valueOf(unscaledLong), scale);
            }
            if (unscaledBig != null) {
                return new BigDecimal(unscaledBig, scale);
            }
            if (scale == 0) {
                if (unscaledLong == 0L) {
                    return BigDecimal.ZERO;
                }
                if (unscaledLong == 1L) {
                    return BigDecimal.ONE;
                }
            }
            return BigDecimal.valueOf(unscaledLong, scale);
        }
        
        private static BigDecimal newBigDecimalSubclass(final Class<? extends BigDecimal> type, final BigInteger unscaledValue, final int scale) {
            try {
                final Constructor<? extends BigDecimal> constructor = type.getConstructor(BigInteger.class, Integer.TYPE);
                if (!constructor.isAccessible()) {
                    try {
                        constructor.setAccessible(true);
                    }
                    catch (final SecurityException ex2) {}
                }
                return (BigDecimal)constructor.newInstance(unscaledValue, scale);
            }
            catch (final Exception ex) {
                throw new KryoException(ex);
            }
        }
    }
    
    public static class ClassSerializer extends ImmutableSerializer<Class>
    {
        public ClassSerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final Class type) {
            kryo.writeClass(output, type);
            if (type != null && (type.isPrimitive() || Util.isWrapperClass(type))) {
                output.writeBoolean(type.isPrimitive());
            }
        }
        
        @Override
        public Class read(final Kryo kryo, final Input input, final Class<? extends Class> ignored) {
            final Registration registration = kryo.readClass(input);
            if (registration == null) {
                return null;
            }
            final Class type = registration.getType();
            if (!type.isPrimitive() || input.readBoolean()) {
                return type;
            }
            return Util.getWrapperClass(type);
        }
    }
    
    public static class DateSerializer extends Serializer<Date>
    {
        private Date create(final Kryo kryo, final Class<? extends Date> type, final long time) throws KryoException {
            if (type == Date.class || type == null) {
                return new Date(time);
            }
            if (type == Timestamp.class) {
                return new Timestamp(time);
            }
            if (type == java.sql.Date.class) {
                return new java.sql.Date(time);
            }
            if (type == Time.class) {
                return new Time(time);
            }
            try {
                final Constructor<? extends Date> constructor = type.getConstructor(Long.TYPE);
                if (!constructor.isAccessible()) {
                    try {
                        constructor.setAccessible(true);
                    }
                    catch (final SecurityException ex2) {}
                }
                return (Date)constructor.newInstance(time);
            }
            catch (final Exception ex) {
                final Date d = kryo.newInstance(type);
                d.setTime(time);
                return d;
            }
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final Date object) {
            output.writeVarLong(object.getTime(), true);
        }
        
        @Override
        public Date read(final Kryo kryo, final Input input, final Class<? extends Date> type) {
            return this.create(kryo, type, input.readVarLong(true));
        }
        
        @Override
        public Date copy(final Kryo kryo, final Date original) {
            return this.create(kryo, original.getClass(), original.getTime());
        }
    }
    
    public static class TimestampSerializer extends Serializer<Timestamp>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Timestamp object) {
            output.writeVarLong(this.integralTimeComponent(object), true);
            output.writeVarInt(object.getNanos(), true);
        }
        
        @Override
        public Timestamp read(final Kryo kryo, final Input input, final Class<? extends Timestamp> type) {
            return this.create(input.readVarLong(true), input.readVarInt(true));
        }
        
        @Override
        public Timestamp copy(final Kryo kryo, final Timestamp original) {
            return this.create(this.integralTimeComponent(original), original.getNanos());
        }
        
        private long integralTimeComponent(final Timestamp object) {
            return object.getTime() - object.getNanos() / 1000000;
        }
        
        private Timestamp create(final long time, final int nanos) {
            final Timestamp t = new Timestamp(time);
            t.setNanos(nanos);
            return t;
        }
    }
    
    public static class EnumSerializer extends ImmutableSerializer<Enum>
    {
        private Object[] enumConstants;
        
        public EnumSerializer(final Class<? extends Enum> type) {
            this.setAcceptsNull(true);
            this.enumConstants = (Object[])type.getEnumConstants();
            if (this.enumConstants == null && !Enum.class.equals(type)) {
                throw new IllegalArgumentException("The type must be an enum: " + type);
            }
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final Enum object) {
            if (object == null) {
                output.writeVarInt(0, true);
                return;
            }
            output.writeVarInt(object.ordinal() + 1, true);
        }
        
        @Override
        public Enum read(final Kryo kryo, final Input input, final Class<? extends Enum> type) {
            int ordinal = input.readVarInt(true);
            if (ordinal == 0) {
                return null;
            }
            if (--ordinal < 0 || ordinal > this.enumConstants.length - 1) {
                throw new KryoException("Invalid ordinal for enum \"" + type.getName() + "\": " + ordinal);
            }
            final Object constant = this.enumConstants[ordinal];
            return (Enum)constant;
        }
    }
    
    public static class EnumSetSerializer extends Serializer<EnumSet>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final EnumSet object) {
            Serializer serializer;
            if (object.isEmpty()) {
                final EnumSet tmp = EnumSet.complementOf((EnumSet<Enum>)object);
                if (tmp.isEmpty()) {
                    throw new KryoException("An EnumSet must have a defined Enum to be serialized.");
                }
                serializer = kryo.writeClass(output, tmp.iterator().next().getClass()).getSerializer();
            }
            else {
                serializer = kryo.writeClass(output, object.iterator().next().getClass()).getSerializer();
            }
            output.writeVarInt(object.size(), true);
            for (final Object element : object) {
                serializer.write(kryo, output, element);
            }
        }
        
        @Override
        public EnumSet read(final Kryo kryo, final Input input, final Class<? extends EnumSet> type) {
            final Registration registration = kryo.readClass(input);
            final EnumSet object = EnumSet.noneOf((Class<Enum>)registration.getType());
            final Serializer serializer = registration.getSerializer();
            for (int length = input.readVarInt(true), i = 0; i < length; ++i) {
                object.add(serializer.read(kryo, input, null));
            }
            return object;
        }
        
        @Override
        public EnumSet copy(final Kryo kryo, final EnumSet original) {
            return EnumSet.copyOf((EnumSet<Enum>)original);
        }
    }
    
    public static class CurrencySerializer extends ImmutableSerializer<Currency>
    {
        public CurrencySerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final Currency object) {
            output.writeString((object == null) ? null : object.getCurrencyCode());
        }
        
        @Override
        public Currency read(final Kryo kryo, final Input input, final Class<? extends Currency> type) {
            final String currencyCode = input.readString();
            if (currencyCode == null) {
                return null;
            }
            return Currency.getInstance(currencyCode);
        }
    }
    
    public static class StringBufferSerializer extends Serializer<StringBuffer>
    {
        public StringBufferSerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final StringBuffer object) {
            output.writeString((object == null) ? null : object.toString());
        }
        
        @Override
        public StringBuffer read(final Kryo kryo, final Input input, final Class<? extends StringBuffer> type) {
            final String value = input.readString();
            if (value == null) {
                return null;
            }
            return new StringBuffer(value);
        }
        
        @Override
        public StringBuffer copy(final Kryo kryo, final StringBuffer original) {
            return new StringBuffer(original);
        }
    }
    
    public static class StringBuilderSerializer extends Serializer<StringBuilder>
    {
        public StringBuilderSerializer() {
            this.setAcceptsNull(true);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final StringBuilder object) {
            output.writeString((object == null) ? null : object.toString());
        }
        
        @Override
        public StringBuilder read(final Kryo kryo, final Input input, final Class<? extends StringBuilder> type) {
            return input.readStringBuilder();
        }
        
        @Override
        public StringBuilder copy(final Kryo kryo, final StringBuilder original) {
            return new StringBuilder(original);
        }
    }
    
    public static class KryoSerializableSerializer extends Serializer<KryoSerializable>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final KryoSerializable object) {
            object.write(kryo, output);
        }
        
        @Override
        public KryoSerializable read(final Kryo kryo, final Input input, final Class<? extends KryoSerializable> type) {
            final KryoSerializable object = kryo.newInstance(type);
            kryo.reference(object);
            object.read(kryo, input);
            return object;
        }
    }
    
    public static class CollectionsEmptyListSerializer extends ImmutableSerializer<Collection>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Collection object) {
        }
        
        @Override
        public Collection read(final Kryo kryo, final Input input, final Class<? extends Collection> type) {
            return Collections.EMPTY_LIST;
        }
    }
    
    public static class CollectionsEmptyMapSerializer extends ImmutableSerializer<Map>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Map object) {
        }
        
        @Override
        public Map read(final Kryo kryo, final Input input, final Class<? extends Map> type) {
            return Collections.EMPTY_MAP;
        }
    }
    
    public static class CollectionsEmptySetSerializer extends ImmutableSerializer<Set>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Set object) {
        }
        
        @Override
        public Set read(final Kryo kryo, final Input input, final Class<? extends Set> type) {
            return Collections.EMPTY_SET;
        }
    }
    
    public static class CollectionsSingletonListSerializer extends Serializer<List>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final List object) {
            kryo.writeClassAndObject(output, object.get(0));
        }
        
        @Override
        public List read(final Kryo kryo, final Input input, final Class<? extends List> type) {
            return Collections.singletonList(kryo.readClassAndObject(input));
        }
        
        @Override
        public List copy(final Kryo kryo, final List original) {
            return Collections.singletonList((Object)kryo.copy(original.get(0)));
        }
    }
    
    public static class CollectionsSingletonMapSerializer extends Serializer<Map>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Map object) {
            final Map.Entry entry = (Map.Entry)object.entrySet().iterator().next();
            kryo.writeClassAndObject(output, entry.getKey());
            kryo.writeClassAndObject(output, entry.getValue());
        }
        
        @Override
        public Map read(final Kryo kryo, final Input input, final Class<? extends Map> type) {
            final Object key = kryo.readClassAndObject(input);
            final Object value = kryo.readClassAndObject(input);
            return Collections.singletonMap(key, value);
        }
        
        @Override
        public Map copy(final Kryo kryo, final Map original) {
            final Map.Entry entry = (Map.Entry)original.entrySet().iterator().next();
            return Collections.singletonMap((Object)kryo.copy(entry.getKey()), (Object)kryo.copy(entry.getValue()));
        }
    }
    
    public static class CollectionsSingletonSetSerializer extends Serializer<Set>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Set object) {
            kryo.writeClassAndObject(output, object.iterator().next());
        }
        
        @Override
        public Set read(final Kryo kryo, final Input input, final Class<? extends Set> type) {
            return Collections.singleton(kryo.readClassAndObject(input));
        }
        
        @Override
        public Set copy(final Kryo kryo, final Set original) {
            return Collections.singleton((Object)kryo.copy((T)original.iterator().next()));
        }
    }
    
    public static class TimeZoneSerializer extends ImmutableSerializer<TimeZone>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final TimeZone object) {
            output.writeString(object.getID());
        }
        
        @Override
        public TimeZone read(final Kryo kryo, final Input input, final Class<? extends TimeZone> type) {
            return TimeZone.getTimeZone(input.readString());
        }
    }
    
    public static class CalendarSerializer extends Serializer<Calendar>
    {
        private static final long DEFAULT_GREGORIAN_CUTOVER = -12219292800000L;
        TimeZoneSerializer timeZoneSerializer;
        
        public CalendarSerializer() {
            this.timeZoneSerializer = new TimeZoneSerializer();
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final Calendar object) {
            this.timeZoneSerializer.write(kryo, output, object.getTimeZone());
            output.writeVarLong(object.getTimeInMillis(), true);
            output.writeBoolean(object.isLenient());
            output.writeInt(object.getFirstDayOfWeek(), true);
            output.writeInt(object.getMinimalDaysInFirstWeek(), true);
            if (object instanceof GregorianCalendar) {
                output.writeVarLong(((GregorianCalendar)object).getGregorianChange().getTime(), false);
            }
            else {
                output.writeVarLong(-12219292800000L, false);
            }
        }
        
        @Override
        public Calendar read(final Kryo kryo, final Input input, final Class<? extends Calendar> type) {
            final Calendar result = Calendar.getInstance(this.timeZoneSerializer.read(kryo, input, TimeZone.class));
            result.setTimeInMillis(input.readVarLong(true));
            result.setLenient(input.readBoolean());
            result.setFirstDayOfWeek(input.readInt(true));
            result.setMinimalDaysInFirstWeek(input.readInt(true));
            final long gregorianChange = input.readVarLong(false);
            if (gregorianChange != -12219292800000L && result instanceof GregorianCalendar) {
                ((GregorianCalendar)result).setGregorianChange(new Date(gregorianChange));
            }
            return result;
        }
        
        @Override
        public Calendar copy(final Kryo kryo, final Calendar original) {
            return (Calendar)original.clone();
        }
    }
    
    public static class TreeMapSerializer extends MapSerializer<TreeMap>
    {
        @Override
        protected void writeHeader(final Kryo kryo, final Output output, final TreeMap treeSet) {
            kryo.writeClassAndObject(output, treeSet.comparator());
        }
        
        @Override
        protected TreeMap create(final Kryo kryo, final Input input, final Class<? extends TreeMap> type, final int size) {
            return this.createTreeMap(type, (Comparator)kryo.readClassAndObject(input));
        }
        
        @Override
        protected TreeMap createCopy(final Kryo kryo, final TreeMap original) {
            return this.createTreeMap(original.getClass(), original.comparator());
        }
        
        private TreeMap createTreeMap(final Class<? extends TreeMap> type, final Comparator comparator) {
            if (type == TreeMap.class || type == null) {
                return new TreeMap(comparator);
            }
            try {
                final Constructor constructor = type.getConstructor(Comparator.class);
                if (!constructor.isAccessible()) {
                    try {
                        constructor.setAccessible(true);
                    }
                    catch (final SecurityException ex2) {}
                }
                return constructor.newInstance(comparator);
            }
            catch (final Exception ex) {
                throw new KryoException(ex);
            }
        }
    }
    
    public static class ConcurrentSkipListMapSerializer extends MapSerializer<ConcurrentSkipListMap>
    {
        @Override
        protected void writeHeader(final Kryo kryo, final Output output, final ConcurrentSkipListMap concurrentSkipListMap) {
            kryo.writeClassAndObject(output, concurrentSkipListMap.comparator());
        }
        
        @Override
        protected ConcurrentSkipListMap create(final Kryo kryo, final Input input, final Class<? extends ConcurrentSkipListMap> type, final int size) {
            return this.createConcurrentSkipListMap(type, (Comparator)kryo.readClassAndObject(input));
        }
        
        @Override
        protected ConcurrentSkipListMap createCopy(final Kryo kryo, final ConcurrentSkipListMap original) {
            return this.createConcurrentSkipListMap(original.getClass(), original.comparator());
        }
        
        private ConcurrentSkipListMap createConcurrentSkipListMap(final Class<? extends ConcurrentSkipListMap> type, final Comparator comparator) {
            if (type == ConcurrentSkipListMap.class || type == null) {
                return new ConcurrentSkipListMap(comparator);
            }
            try {
                final Constructor constructor = type.getConstructor(Comparator.class);
                if (!constructor.isAccessible()) {
                    try {
                        constructor.setAccessible(true);
                    }
                    catch (final SecurityException ex2) {}
                }
                return constructor.newInstance(comparator);
            }
            catch (final Exception ex) {
                throw new KryoException(ex);
            }
        }
    }
    
    public static class TreeSetSerializer extends CollectionSerializer<TreeSet>
    {
        @Override
        protected void writeHeader(final Kryo kryo, final Output output, final TreeSet treeSet) {
            kryo.writeClassAndObject(output, treeSet.comparator());
        }
        
        @Override
        protected TreeSet create(final Kryo kryo, final Input input, final Class<? extends TreeSet> type, final int size) {
            return this.createTreeSet(type, (Comparator)kryo.readClassAndObject(input));
        }
        
        @Override
        protected TreeSet createCopy(final Kryo kryo, final TreeSet original) {
            return this.createTreeSet(original.getClass(), original.comparator());
        }
        
        private TreeSet createTreeSet(final Class<? extends Collection> type, final Comparator comparator) {
            if (type == TreeSet.class || type == null) {
                return new TreeSet(comparator);
            }
            try {
                final Constructor constructor = type.getConstructor(Comparator.class);
                if (!constructor.isAccessible()) {
                    try {
                        constructor.setAccessible(true);
                    }
                    catch (final SecurityException ex2) {}
                }
                return constructor.newInstance(comparator);
            }
            catch (final Exception ex) {
                throw new KryoException(ex);
            }
        }
    }
    
    public static class PriorityQueueSerializer extends CollectionSerializer<PriorityQueue>
    {
        @Override
        protected void writeHeader(final Kryo kryo, final Output output, final PriorityQueue queue) {
            kryo.writeClassAndObject(output, queue.comparator());
        }
        
        @Override
        protected PriorityQueue create(final Kryo kryo, final Input input, final Class<? extends PriorityQueue> type, final int size) {
            return this.createPriorityQueue(type, size, (Comparator)kryo.readClassAndObject(input));
        }
        
        @Override
        protected PriorityQueue createCopy(final Kryo kryo, final PriorityQueue original) {
            return this.createPriorityQueue(original.getClass(), original.size(), original.comparator());
        }
        
        private PriorityQueue createPriorityQueue(final Class<? extends Collection> type, final int size, final Comparator comparator) {
            final int initialCapacity = Math.max(size, 1);
            if (type == PriorityQueue.class || type == null) {
                return new PriorityQueue(initialCapacity, comparator);
            }
            try {
                final Constructor constructor = type.getConstructor(Integer.TYPE, Comparator.class);
                if (!constructor.isAccessible()) {
                    try {
                        constructor.setAccessible(true);
                    }
                    catch (final SecurityException ex2) {}
                }
                return constructor.newInstance(initialCapacity, comparator);
            }
            catch (final Exception ex) {
                throw new KryoException(ex);
            }
        }
    }
    
    public static class LocaleSerializer extends ImmutableSerializer<Locale>
    {
        public static final Locale SPANISH;
        public static final Locale SPAIN;
        
        protected Locale create(final String language, final String country, final String variant) {
            final Locale defaultLocale = Locale.getDefault();
            if (isSameLocale(defaultLocale, language, country, variant)) {
                return defaultLocale;
            }
            if (defaultLocale != Locale.US && isSameLocale(Locale.US, language, country, variant)) {
                return Locale.US;
            }
            if (isSameLocale(Locale.ENGLISH, language, country, variant)) {
                return Locale.ENGLISH;
            }
            if (isSameLocale(Locale.GERMAN, language, country, variant)) {
                return Locale.GERMAN;
            }
            if (isSameLocale(LocaleSerializer.SPANISH, language, country, variant)) {
                return LocaleSerializer.SPANISH;
            }
            if (isSameLocale(Locale.FRENCH, language, country, variant)) {
                return Locale.FRENCH;
            }
            if (isSameLocale(Locale.ITALIAN, language, country, variant)) {
                return Locale.ITALIAN;
            }
            if (isSameLocale(Locale.JAPANESE, language, country, variant)) {
                return Locale.JAPANESE;
            }
            if (isSameLocale(Locale.KOREAN, language, country, variant)) {
                return Locale.KOREAN;
            }
            if (isSameLocale(Locale.SIMPLIFIED_CHINESE, language, country, variant)) {
                return Locale.SIMPLIFIED_CHINESE;
            }
            if (isSameLocale(Locale.CHINESE, language, country, variant)) {
                return Locale.CHINESE;
            }
            if (isSameLocale(Locale.TRADITIONAL_CHINESE, language, country, variant)) {
                return Locale.TRADITIONAL_CHINESE;
            }
            if (isSameLocale(Locale.UK, language, country, variant)) {
                return Locale.UK;
            }
            if (isSameLocale(Locale.GERMANY, language, country, variant)) {
                return Locale.GERMANY;
            }
            if (isSameLocale(LocaleSerializer.SPAIN, language, country, variant)) {
                return LocaleSerializer.SPAIN;
            }
            if (isSameLocale(Locale.FRANCE, language, country, variant)) {
                return Locale.FRANCE;
            }
            if (isSameLocale(Locale.ITALY, language, country, variant)) {
                return Locale.ITALY;
            }
            if (isSameLocale(Locale.JAPAN, language, country, variant)) {
                return Locale.JAPAN;
            }
            if (isSameLocale(Locale.KOREA, language, country, variant)) {
                return Locale.KOREA;
            }
            if (isSameLocale(Locale.CANADA, language, country, variant)) {
                return Locale.CANADA;
            }
            if (isSameLocale(Locale.CANADA_FRENCH, language, country, variant)) {
                return Locale.CANADA_FRENCH;
            }
            return new Locale(language, country, variant);
        }
        
        @Override
        public void write(final Kryo kryo, final Output output, final Locale l) {
            output.writeAscii(l.getLanguage());
            output.writeAscii(l.getCountry());
            output.writeString(l.getVariant());
        }
        
        @Override
        public Locale read(final Kryo kryo, final Input input, final Class<? extends Locale> type) {
            final String language = input.readString();
            final String country = input.readString();
            final String variant = input.readString();
            return this.create(language, country, variant);
        }
        
        protected static boolean isSameLocale(final Locale locale, final String language, final String country, final String variant) {
            return locale.getLanguage().equals(language) && locale.getCountry().equals(country) && locale.getVariant().equals(variant);
        }
        
        static {
            SPANISH = new Locale("es", "", "");
            SPAIN = new Locale("es", "ES", "");
        }
    }
    
    public static class CharsetSerializer extends ImmutableSerializer<Charset>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Charset object) {
            output.writeString(object.name());
        }
        
        @Override
        public Charset read(final Kryo kryo, final Input input, final Class<? extends Charset> type) {
            return Charset.forName(input.readString());
        }
    }
    
    public static class URLSerializer extends ImmutableSerializer<URL>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final URL object) {
            output.writeString(object.toExternalForm());
        }
        
        @Override
        public URL read(final Kryo kryo, final Input input, final Class<? extends URL> type) {
            try {
                return new URL(input.readString());
            }
            catch (final MalformedURLException ex) {
                throw new KryoException(ex);
            }
        }
    }
    
    public static class ArraysAsListSerializer extends CollectionSerializer<List>
    {
        @Override
        protected List create(final Kryo kryo, final Input input, final Class type, final int size) {
            return new ArrayList(size);
        }
        
        @Override
        public List read(final Kryo kryo, final Input input, final Class type) {
            final List list = super.read(kryo, input, type);
            if (list == null) {
                return null;
            }
            return Arrays.asList(list.toArray());
        }
        
        @Override
        public List copy(final Kryo kryo, final List original) {
            final Object[] copyArr = new Object[original.size()];
            final List<Object> copy = Arrays.asList(copyArr);
            kryo.reference(copy);
            for (int i = 0; i < original.size(); ++i) {
                copyArr[i] = kryo.copy(original.get(i));
            }
            return copy;
        }
    }
    
    public static class BitSetSerializer extends Serializer<BitSet>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final BitSet set) {
            final long[] values = set.toLongArray();
            output.writeVarInt(values.length, true);
            output.writeLongs(values, 0, values.length);
        }
        
        @Override
        public BitSet read(final Kryo kryo, final Input input, final Class type) {
            final int length = input.readVarInt(true);
            final long[] values = input.readLongs(length);
            return BitSet.valueOf(values);
        }
        
        @Override
        public BitSet copy(final Kryo kryo, final BitSet original) {
            return BitSet.valueOf(original.toLongArray());
        }
    }
    
    public static class PatternSerializer extends ImmutableSerializer<Pattern>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final Pattern pattern) {
            output.writeString(pattern.pattern());
            output.writeInt(pattern.flags(), true);
        }
        
        @Override
        public Pattern read(final Kryo kryo, final Input input, final Class<? extends Pattern> patternClass) {
            final String regex = input.readString();
            final int flags = input.readInt(true);
            return Pattern.compile(regex, flags);
        }
    }
    
    public static class URISerializer extends ImmutableSerializer<URI>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final URI uri) {
            output.writeString(uri.toString());
        }
        
        @Override
        public URI read(final Kryo kryo, final Input input, final Class<? extends URI> uriClass) {
            try {
                return new URI(input.readString());
            }
            catch (final URISyntaxException ex) {
                throw new KryoException(ex);
            }
        }
    }
    
    public static class UUIDSerializer extends ImmutableSerializer<UUID>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final UUID uuid) {
            output.writeLong(uuid.getMostSignificantBits());
            output.writeLong(uuid.getLeastSignificantBits());
        }
        
        @Override
        public UUID read(final Kryo kryo, final Input input, final Class<? extends UUID> uuidClass) {
            return new UUID(input.readLong(), input.readLong());
        }
    }
    
    public static class AtomicBooleanSerializer extends Serializer<AtomicBoolean>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final AtomicBoolean object) {
            output.writeBoolean(object.get());
        }
        
        @Override
        public AtomicBoolean read(final Kryo kryo, final Input input, final Class<? extends AtomicBoolean> type) {
            return new AtomicBoolean(input.readBoolean());
        }
        
        @Override
        public AtomicBoolean copy(final Kryo kryo, final AtomicBoolean original) {
            return new AtomicBoolean(original.get());
        }
    }
    
    public static class AtomicIntegerSerializer extends Serializer<AtomicInteger>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final AtomicInteger object) {
            output.writeInt(object.get());
        }
        
        @Override
        public AtomicInteger read(final Kryo kryo, final Input input, final Class<? extends AtomicInteger> type) {
            return new AtomicInteger(input.readInt());
        }
        
        @Override
        public AtomicInteger copy(final Kryo kryo, final AtomicInteger original) {
            return new AtomicInteger(original.get());
        }
    }
    
    public static class AtomicLongSerializer extends Serializer<AtomicLong>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final AtomicLong object) {
            output.writeLong(object.get());
        }
        
        @Override
        public AtomicLong read(final Kryo kryo, final Input input, final Class<? extends AtomicLong> type) {
            return new AtomicLong(input.readLong());
        }
        
        @Override
        public AtomicLong copy(final Kryo kryo, final AtomicLong original) {
            return new AtomicLong(original.get());
        }
    }
    
    public static class AtomicReferenceSerializer extends Serializer<AtomicReference>
    {
        @Override
        public void write(final Kryo kryo, final Output output, final AtomicReference object) {
            kryo.writeClassAndObject(output, object.get());
        }
        
        @Override
        public AtomicReference read(final Kryo kryo, final Input input, final Class<? extends AtomicReference> type) {
            final Object value = kryo.readClassAndObject(input);
            return new AtomicReference((V)value);
        }
        
        @Override
        public AtomicReference copy(final Kryo kryo, final AtomicReference original) {
            return new AtomicReference(kryo.copy(original.get()));
        }
    }
}
