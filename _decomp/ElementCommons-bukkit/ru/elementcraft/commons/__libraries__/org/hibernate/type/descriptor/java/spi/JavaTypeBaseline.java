// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardSortedMapSemantics;
import java.util.SortedMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardMapSemantics;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardSortedSetSemantics;
import java.util.SortedSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardSetSemantics;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardListSemantics;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardArraySemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardBagSemantics;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.InetAddressJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.UUIDJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.UrlJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.LocaleJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.CurrencyJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ClassJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.TimeZoneJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcTimestampJavaType;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcTimeJavaType;
import java.sql.Time;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcDateJavaType;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.DateJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.CalendarJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ZoneOffsetJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ZoneIdJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.YearJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ZonedDateTimeJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.OffsetTimeJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.OffsetDateTimeJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.LocalTimeJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.LocalDateTimeJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.LocalDateJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.InstantJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.DurationJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.DoublePrimitiveArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.FloatPrimitiveArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.LongPrimitiveArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.IntegerPrimitiveArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ShortPrimitiveArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BooleanPrimitiveArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.PrimitiveCharacterArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.PrimitiveByteArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.NClobJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ClobJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BlobJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.StringJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BigIntegerJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BigDecimalJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ObjectJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.DoubleJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.FloatJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.LongJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.IntegerJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ShortJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.CharacterJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BooleanJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ByteJavaType;

public class JavaTypeBaseline
{
    public static void prime(final BaselineTarget target) {
        primePrimitive(target, ByteJavaType.INSTANCE);
        primePrimitive(target, BooleanJavaType.INSTANCE);
        primePrimitive(target, CharacterJavaType.INSTANCE);
        primePrimitive(target, ShortJavaType.INSTANCE);
        primePrimitive(target, IntegerJavaType.INSTANCE);
        primePrimitive(target, LongJavaType.INSTANCE);
        primePrimitive(target, FloatJavaType.INSTANCE);
        primePrimitive(target, DoubleJavaType.INSTANCE);
        target.addBaselineDescriptor(ObjectJavaType.INSTANCE);
        target.addBaselineDescriptor(BigDecimalJavaType.INSTANCE);
        target.addBaselineDescriptor(BigIntegerJavaType.INSTANCE);
        target.addBaselineDescriptor(StringJavaType.INSTANCE);
        target.addBaselineDescriptor(BlobJavaType.INSTANCE);
        target.addBaselineDescriptor(ClobJavaType.INSTANCE);
        target.addBaselineDescriptor(NClobJavaType.INSTANCE);
        target.addBaselineDescriptor(PrimitiveByteArrayJavaType.INSTANCE);
        target.addBaselineDescriptor(PrimitiveCharacterArrayJavaType.INSTANCE);
        target.addBaselineDescriptor(BooleanPrimitiveArrayJavaType.INSTANCE);
        target.addBaselineDescriptor(ShortPrimitiveArrayJavaType.INSTANCE);
        target.addBaselineDescriptor(IntegerPrimitiveArrayJavaType.INSTANCE);
        target.addBaselineDescriptor(LongPrimitiveArrayJavaType.INSTANCE);
        target.addBaselineDescriptor(FloatPrimitiveArrayJavaType.INSTANCE);
        target.addBaselineDescriptor(DoublePrimitiveArrayJavaType.INSTANCE);
        target.addBaselineDescriptor(DurationJavaType.INSTANCE);
        target.addBaselineDescriptor(InstantJavaType.INSTANCE);
        target.addBaselineDescriptor(LocalDateJavaType.INSTANCE);
        target.addBaselineDescriptor(LocalDateTimeJavaType.INSTANCE);
        target.addBaselineDescriptor(LocalTimeJavaType.INSTANCE);
        target.addBaselineDescriptor(OffsetDateTimeJavaType.INSTANCE);
        target.addBaselineDescriptor(OffsetTimeJavaType.INSTANCE);
        target.addBaselineDescriptor(ZonedDateTimeJavaType.INSTANCE);
        target.addBaselineDescriptor(YearJavaType.INSTANCE);
        target.addBaselineDescriptor(ZoneIdJavaType.INSTANCE);
        target.addBaselineDescriptor(ZoneOffsetJavaType.INSTANCE);
        target.addBaselineDescriptor(CalendarJavaType.INSTANCE);
        target.addBaselineDescriptor(DateJavaType.INSTANCE);
        target.addBaselineDescriptor(Date.class, JdbcDateJavaType.INSTANCE);
        target.addBaselineDescriptor(Time.class, JdbcTimeJavaType.INSTANCE);
        target.addBaselineDescriptor(Timestamp.class, JdbcTimestampJavaType.INSTANCE);
        target.addBaselineDescriptor(TimeZoneJavaType.INSTANCE);
        target.addBaselineDescriptor(ClassJavaType.INSTANCE);
        target.addBaselineDescriptor(CurrencyJavaType.INSTANCE);
        target.addBaselineDescriptor(LocaleJavaType.INSTANCE);
        target.addBaselineDescriptor(UrlJavaType.INSTANCE);
        target.addBaselineDescriptor(UUIDJavaType.INSTANCE);
        target.addBaselineDescriptor(InetAddressJavaType.INSTANCE);
        registerCollectionTypes(target);
        target.addBaselineDescriptor(MapEntryJavaType.INSTANCE);
    }
    
    private static void registerCollectionTypes(final BaselineTarget target) {
        target.addBaselineDescriptor(new CollectionJavaType<Object>(Collection.class, StandardBagSemantics.INSTANCE));
        target.addBaselineDescriptor(new CollectionJavaType<Object>(Object[].class, StandardArraySemantics.INSTANCE));
        target.addBaselineDescriptor(new CollectionJavaType<Object>(List.class, StandardListSemantics.INSTANCE));
        target.addBaselineDescriptor(new CollectionJavaType<Object>(Set.class, StandardSetSemantics.INSTANCE));
        target.addBaselineDescriptor(new CollectionJavaType<Object>(SortedSet.class, StandardSortedSetSemantics.INSTANCE));
        target.addBaselineDescriptor(new CollectionJavaType<Object>(Map.class, StandardMapSemantics.INSTANCE));
        target.addBaselineDescriptor(new CollectionJavaType<Object>(SortedMap.class, StandardSortedMapSemantics.INSTANCE));
    }
    
    private static void primePrimitive(final BaselineTarget target, final JavaType<?> descriptor) {
        target.addBaselineDescriptor(descriptor);
        target.addBaselineDescriptor(((PrimitiveJavaType)descriptor).getPrimitiveClass(), descriptor);
    }
    
    public interface BaselineTarget
    {
        void addBaselineDescriptor(final JavaType<?> p0);
        
        void addBaselineDescriptor(final Type p0, final JavaType<?> p1);
    }
}
