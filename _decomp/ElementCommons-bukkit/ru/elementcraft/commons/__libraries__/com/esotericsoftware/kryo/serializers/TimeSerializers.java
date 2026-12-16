// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import java.time.Period;
import java.time.MonthDay;
import java.time.YearMonth;
import java.time.Year;
import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;

public final class TimeSerializers
{
    public static void addDefaultSerializers(final Kryo kryo) {
        if (Util.isClassAvailable("java.time.Duration")) {
            kryo.addDefaultSerializer(Duration.class, DurationSerializer.class);
        }
        if (Util.isClassAvailable("java.time.Instant")) {
            kryo.addDefaultSerializer(Instant.class, InstantSerializer.class);
        }
        if (Util.isClassAvailable("java.time.LocalDate")) {
            kryo.addDefaultSerializer(LocalDate.class, LocalDateSerializer.class);
        }
        if (Util.isClassAvailable("java.time.LocalTime")) {
            kryo.addDefaultSerializer(LocalTime.class, LocalTimeSerializer.class);
        }
        if (Util.isClassAvailable("java.time.LocalDateTime")) {
            kryo.addDefaultSerializer(LocalDateTime.class, LocalDateTimeSerializer.class);
        }
        if (Util.isClassAvailable("java.time.ZoneOffset")) {
            kryo.addDefaultSerializer(ZoneOffset.class, ZoneOffsetSerializer.class);
        }
        if (Util.isClassAvailable("java.time.ZoneId")) {
            kryo.addDefaultSerializer(ZoneId.class, ZoneIdSerializer.class);
        }
        if (Util.isClassAvailable("java.time.OffsetTime")) {
            kryo.addDefaultSerializer(OffsetTime.class, OffsetTimeSerializer.class);
        }
        if (Util.isClassAvailable("java.time.OffsetDateTime")) {
            kryo.addDefaultSerializer(OffsetDateTime.class, OffsetDateTimeSerializer.class);
        }
        if (Util.isClassAvailable("java.time.ZonedDateTime")) {
            kryo.addDefaultSerializer(ZonedDateTime.class, ZonedDateTimeSerializer.class);
        }
        if (Util.isClassAvailable("java.time.Year")) {
            kryo.addDefaultSerializer(Year.class, YearSerializer.class);
        }
        if (Util.isClassAvailable("java.time.YearMonth")) {
            kryo.addDefaultSerializer(YearMonth.class, YearMonthSerializer.class);
        }
        if (Util.isClassAvailable("java.time.MonthDay")) {
            kryo.addDefaultSerializer(MonthDay.class, MonthDaySerializer.class);
        }
        if (Util.isClassAvailable("java.time.Period")) {
            kryo.addDefaultSerializer(Period.class, PeriodSerializer.class);
        }
    }
    
    public static class DurationSerializer extends ImmutableSerializer<Duration>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final Duration duration) {
            out.writeLong(duration.getSeconds());
            out.writeInt(duration.getNano(), true);
        }
        
        @Override
        public Duration read(final Kryo kryo, final Input in, final Class type) {
            final long seconds = in.readLong();
            final int nanos = in.readInt(true);
            return Duration.ofSeconds(seconds, nanos);
        }
    }
    
    public static class InstantSerializer extends ImmutableSerializer<Instant>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final Instant instant) {
            out.writeVarLong(instant.getEpochSecond(), true);
            out.writeInt(instant.getNano(), true);
        }
        
        @Override
        public Instant read(final Kryo kryo, final Input in, final Class type) {
            final long seconds = in.readVarLong(true);
            final int nanos = in.readInt(true);
            return Instant.ofEpochSecond(seconds, nanos);
        }
    }
    
    public static class LocalDateSerializer extends ImmutableSerializer<LocalDate>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final LocalDate date) {
            write(out, date);
        }
        
        static void write(final Output out, final LocalDate date) {
            out.writeInt(date.getYear(), true);
            out.writeByte(date.getMonthValue());
            out.writeByte(date.getDayOfMonth());
        }
        
        @Override
        public LocalDate read(final Kryo kryo, final Input in, final Class type) {
            return read(in);
        }
        
        static LocalDate read(final Input in) {
            final int year = in.readInt(true);
            final int month = in.readByte();
            final int dayOfMonth = in.readByte();
            return LocalDate.of(year, month, dayOfMonth);
        }
    }
    
    public static class LocalDateTimeSerializer extends ImmutableSerializer<LocalDateTime>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final LocalDateTime dateTime) {
            LocalDateSerializer.write(out, dateTime.toLocalDate());
            LocalTimeSerializer.write(out, dateTime.toLocalTime());
        }
        
        @Override
        public LocalDateTime read(final Kryo kryo, final Input in, final Class type) {
            final LocalDate date = LocalDateSerializer.read(in);
            final LocalTime time = LocalTimeSerializer.read(in);
            return LocalDateTime.of(date, time);
        }
    }
    
    public static class LocalTimeSerializer extends ImmutableSerializer<LocalTime>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final LocalTime time) {
            write(out, time);
        }
        
        static void write(final Output out, final LocalTime time) {
            if (time.getNano() == 0) {
                if (time.getSecond() == 0) {
                    if (time.getMinute() == 0) {
                        out.writeByte(~time.getHour());
                    }
                    else {
                        out.writeByte(time.getHour());
                        out.writeByte(~time.getMinute());
                    }
                }
                else {
                    out.writeByte(time.getHour());
                    out.writeByte(time.getMinute());
                    out.writeByte(~time.getSecond());
                }
            }
            else {
                out.writeByte(time.getHour());
                out.writeByte(time.getMinute());
                out.writeByte(time.getSecond());
                out.writeInt(time.getNano(), true);
            }
        }
        
        @Override
        public LocalTime read(final Kryo kryo, final Input in, final Class type) {
            return read(in);
        }
        
        static LocalTime read(final Input in) {
            int hour = in.readByte();
            int minute = 0;
            int second = 0;
            int nano = 0;
            if (hour < 0) {
                hour ^= -1;
            }
            else {
                minute = in.readByte();
                if (minute < 0) {
                    minute ^= -1;
                }
                else {
                    second = in.readByte();
                    if (second < 0) {
                        second ^= -1;
                    }
                    else {
                        nano = in.readInt(true);
                    }
                }
            }
            return LocalTime.of(hour, minute, second, nano);
        }
    }
    
    public static class ZoneOffsetSerializer extends ImmutableSerializer<ZoneOffset>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final ZoneOffset obj) {
            write(out, obj);
        }
        
        static void write(final Output out, final ZoneOffset obj) {
            final int offsetSecs = obj.getTotalSeconds();
            final int offsetByte = (offsetSecs % 900 == 0) ? (offsetSecs / 900) : 127;
            out.writeByte(offsetByte);
            if (offsetByte == 127) {
                out.writeInt(offsetSecs);
            }
        }
        
        @Override
        public ZoneOffset read(final Kryo kryo, final Input in, final Class type) {
            return read(in);
        }
        
        static ZoneOffset read(final Input in) {
            final int offsetByte = in.readByte();
            return (offsetByte == 127) ? ZoneOffset.ofTotalSeconds(in.readInt()) : ZoneOffset.ofTotalSeconds(offsetByte * 900);
        }
    }
    
    public static class ZoneIdSerializer extends ImmutableSerializer<ZoneId>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final ZoneId obj) {
            write(out, obj);
        }
        
        static void write(final Output out, final ZoneId obj) {
            out.writeString(obj.getId());
        }
        
        @Override
        public ZoneId read(final Kryo kryo, final Input in, final Class type) {
            return read(in);
        }
        
        static ZoneId read(final Input in) {
            final String id = in.readString();
            return ZoneId.of(id);
        }
    }
    
    public static class OffsetTimeSerializer extends ImmutableSerializer<OffsetTime>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final OffsetTime obj) {
            LocalTimeSerializer.write(out, obj.toLocalTime());
            ZoneOffsetSerializer.write(out, obj.getOffset());
        }
        
        @Override
        public OffsetTime read(final Kryo kryo, final Input in, final Class type) {
            final LocalTime time = LocalTimeSerializer.read(in);
            final ZoneOffset offset = ZoneOffsetSerializer.read(in);
            return OffsetTime.of(time, offset);
        }
    }
    
    public static class OffsetDateTimeSerializer extends ImmutableSerializer<OffsetDateTime>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final OffsetDateTime obj) {
            LocalDateSerializer.write(out, obj.toLocalDate());
            LocalTimeSerializer.write(out, obj.toLocalTime());
            ZoneOffsetSerializer.write(out, obj.getOffset());
        }
        
        @Override
        public OffsetDateTime read(final Kryo kryo, final Input in, final Class type) {
            final LocalDate date = LocalDateSerializer.read(in);
            final LocalTime time = LocalTimeSerializer.read(in);
            final ZoneOffset offset = ZoneOffsetSerializer.read(in);
            return OffsetDateTime.of(date, time, offset);
        }
    }
    
    public static class ZonedDateTimeSerializer extends ImmutableSerializer<ZonedDateTime>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final ZonedDateTime obj) {
            LocalDateSerializer.write(out, obj.toLocalDate());
            LocalTimeSerializer.write(out, obj.toLocalTime());
            ZoneIdSerializer.write(out, obj.getZone());
        }
        
        @Override
        public ZonedDateTime read(final Kryo kryo, final Input in, final Class type) {
            final LocalDate date = LocalDateSerializer.read(in);
            final LocalTime time = LocalTimeSerializer.read(in);
            final ZoneId zone = ZoneIdSerializer.read(in);
            return ZonedDateTime.of(date, time, zone);
        }
    }
    
    public static class YearSerializer extends ImmutableSerializer<Year>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final Year obj) {
            out.writeVarInt(obj.getValue(), true);
        }
        
        @Override
        public Year read(final Kryo kryo, final Input in, final Class type) {
            return Year.of(in.readInt(true));
        }
    }
    
    public static class YearMonthSerializer extends ImmutableSerializer<YearMonth>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final YearMonth obj) {
            out.writeVarInt(obj.getYear(), true);
            out.writeByte(obj.getMonthValue());
        }
        
        @Override
        public YearMonth read(final Kryo kryo, final Input in, final Class type) {
            final int year = in.readInt(true);
            final byte month = in.readByte();
            return YearMonth.of(year, month);
        }
    }
    
    public static class MonthDaySerializer extends ImmutableSerializer<MonthDay>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final MonthDay obj) {
            out.writeByte(obj.getMonthValue());
            out.writeByte(obj.getDayOfMonth());
        }
        
        @Override
        public MonthDay read(final Kryo kryo, final Input in, final Class type) {
            final byte month = in.readByte();
            final byte day = in.readByte();
            return MonthDay.of(month, day);
        }
    }
    
    public static class PeriodSerializer extends ImmutableSerializer<Period>
    {
        @Override
        public void write(final Kryo kryo, final Output out, final Period obj) {
            out.writeVarInt(obj.getYears(), true);
            out.writeVarInt(obj.getMonths(), true);
            out.writeVarInt(obj.getDays(), true);
        }
        
        @Override
        public Period read(final Kryo kryo, final Input in, final Class type) {
            final int years = in.readInt(true);
            final int months = in.readInt(true);
            final int days = in.readInt(true);
            return Period.of(years, months, days);
        }
    }
}
