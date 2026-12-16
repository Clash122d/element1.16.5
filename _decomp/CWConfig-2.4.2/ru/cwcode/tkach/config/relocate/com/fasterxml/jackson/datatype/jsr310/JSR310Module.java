// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310;

import java.util.Iterator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.cfg.MapperConfig;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.ValueInstantiator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanDescription;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.ValueInstantiators;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.Module;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeWithZoneIdSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.ZoneOffsetKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.ZoneIdKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.ZonedDateTimeKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.YearMonthKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.YearKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.PeriodKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.OffsetTimeKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.OffsetDateTimeKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.MonthDayKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.LocalTimeKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.LocalDateKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.LocalDateTimeKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.InstantKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.KeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key.DurationKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.key.ZonedDateTimeKeySerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.ZoneIdSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.YearMonthSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.YearSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.MonthDaySerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer;
import java.time.ZoneOffset;
import java.time.ZoneId;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.YearMonthDeserializer;
import java.time.YearMonth;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer;
import java.time.Year;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer;
import java.time.Period;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer;
import java.time.OffsetTime;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer;
import java.time.MonthDay;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import java.time.LocalTime;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import java.time.LocalDate;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import java.time.LocalDateTime;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer;
import java.time.Instant;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.module.SimpleModule;

@Deprecated
public final class JSR310Module extends SimpleModule
{
    private static final long serialVersionUID = 1L;
    
    public JSR310Module() {
        super(PackageVersion.VERSION);
        this.addDeserializer(Instant.class, InstantDeserializer.INSTANT);
        this.addDeserializer(OffsetDateTime.class, InstantDeserializer.OFFSET_DATE_TIME);
        this.addDeserializer(ZonedDateTime.class, InstantDeserializer.ZONED_DATE_TIME);
        this.addDeserializer(Duration.class, DurationDeserializer.INSTANCE);
        this.addDeserializer(LocalDateTime.class, LocalDateTimeDeserializer.INSTANCE);
        this.addDeserializer(LocalDate.class, LocalDateDeserializer.INSTANCE);
        this.addDeserializer(LocalTime.class, LocalTimeDeserializer.INSTANCE);
        this.addDeserializer(MonthDay.class, MonthDayDeserializer.INSTANCE);
        this.addDeserializer(OffsetTime.class, OffsetTimeDeserializer.INSTANCE);
        this.addDeserializer(Period.class, JSR310StringParsableDeserializer.PERIOD);
        this.addDeserializer(Year.class, YearDeserializer.INSTANCE);
        this.addDeserializer(YearMonth.class, YearMonthDeserializer.INSTANCE);
        this.addDeserializer(ZoneId.class, JSR310StringParsableDeserializer.ZONE_ID);
        this.addDeserializer(ZoneOffset.class, JSR310StringParsableDeserializer.ZONE_OFFSET);
        this.addSerializer(Duration.class, (JsonSerializer<Object>)DurationSerializer.INSTANCE);
        this.addSerializer(Instant.class, (JsonSerializer<Object>)InstantSerializer.INSTANCE);
        this.addSerializer(LocalDateTime.class, (JsonSerializer<Object>)LocalDateTimeSerializer.INSTANCE);
        this.addSerializer(LocalDate.class, (JsonSerializer<Object>)LocalDateSerializer.INSTANCE);
        this.addSerializer(LocalTime.class, (JsonSerializer<Object>)LocalTimeSerializer.INSTANCE);
        this.addSerializer(MonthDay.class, (JsonSerializer<Object>)MonthDaySerializer.INSTANCE);
        this.addSerializer(OffsetDateTime.class, (JsonSerializer<Object>)OffsetDateTimeSerializer.INSTANCE);
        this.addSerializer(OffsetTime.class, (JsonSerializer<Object>)OffsetTimeSerializer.INSTANCE);
        this.addSerializer(Period.class, (JsonSerializer<Object>)new ToStringSerializer(Period.class));
        this.addSerializer(Year.class, (JsonSerializer<Object>)YearSerializer.INSTANCE);
        this.addSerializer(YearMonth.class, (JsonSerializer<Object>)YearMonthSerializer.INSTANCE);
        this.addSerializer(ZonedDateTime.class, _zonedWithZoneId());
        this.addSerializer(ZoneId.class, (JsonSerializer<Object>)new ZoneIdSerializer());
        this.addSerializer(ZoneOffset.class, (JsonSerializer<Object>)new ToStringSerializer(ZoneOffset.class));
        this.addKeySerializer(ZonedDateTime.class, (JsonSerializer<Object>)ZonedDateTimeKeySerializer.INSTANCE);
        this.addKeyDeserializer(Duration.class, DurationKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(Instant.class, InstantKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(LocalDateTime.class, LocalDateTimeKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(LocalDate.class, LocalDateKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(LocalTime.class, LocalTimeKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(MonthDay.class, MonthDayKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(OffsetDateTime.class, OffsetDateTimeKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(OffsetTime.class, OffsetTimeKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(Period.class, PeriodKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(Year.class, YearKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(YearMonth.class, YearMonthKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(ZonedDateTime.class, ZonedDateTimeKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(ZoneId.class, ZoneIdKeyDeserializer.INSTANCE);
        this.addKeyDeserializer(ZoneOffset.class, ZoneOffsetKeyDeserializer.INSTANCE);
    }
    
    private static JsonSerializer<ZonedDateTime> _zonedWithZoneId() {
        return ZonedDateTimeWithZoneIdSerializer.INSTANCE;
    }
    
    @Override
    public void setupModule(final SetupContext context) {
        super.setupModule(context);
        context.addValueInstantiators(new ValueInstantiators.Base() {
            @Override
            public ValueInstantiator findValueInstantiator(final DeserializationConfig config, final BeanDescription beanDesc, final ValueInstantiator defaultInstantiator) {
                final JavaType type = beanDesc.getType();
                final Class<?> raw = type.getRawClass();
                if (ZoneId.class.isAssignableFrom(raw) && defaultInstantiator instanceof StdValueInstantiator) {
                    final StdValueInstantiator inst = (StdValueInstantiator)defaultInstantiator;
                    AnnotatedClass ac;
                    if (raw == ZoneId.class) {
                        ac = beanDesc.getClassInfo();
                    }
                    else {
                        ac = AnnotatedClass.construct(config.constructType(ZoneId.class), config);
                    }
                    if (!inst.canCreateFromString()) {
                        final AnnotatedMethod factory = JSR310Module.this._findFactory(ac, "of", String.class);
                        if (factory != null) {
                            inst.configureFromStringCreator(factory);
                        }
                    }
                }
                return defaultInstantiator;
            }
        });
    }
    
    protected AnnotatedMethod _findFactory(final AnnotatedClass cls, final String name, final Class<?>... argTypes) {
        final int argCount = argTypes.length;
        for (final AnnotatedMethod method : cls.getFactoryMethods()) {
            if (name.equals(method.getName())) {
                if (method.getParameterCount() != argCount) {
                    continue;
                }
                for (int i = 0; i < argCount; ++i) {
                    final Class<?> argType = method.getParameter(i).getRawType();
                    if (!argType.isAssignableFrom(argTypes[i])) {}
                }
                return method;
            }
        }
        return null;
    }
}
