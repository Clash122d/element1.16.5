// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310;

import java.util.Iterator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.introspect.ClassIntrospector;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.cfg.MapperConfig;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.ValueInstantiator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanDescription;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.ValueInstantiators;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.KeyDeserializers;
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
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.module.SimpleKeyDeserializers;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.key.ZonedDateTimeKeySerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser.Serializers;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.ZoneIdSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer;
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
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.module.SimpleSerializers;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.JavaTimeSerializerModifier;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.JavaTimeDeserializerModifier;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.Deserializers;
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
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.module.SimpleDeserializers;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.Module;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.util.JacksonFeatureSet;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.module.SimpleModule;

public final class JavaTimeModule extends SimpleModule
{
    private static final long serialVersionUID = 1L;
    private JacksonFeatureSet<JavaTimeFeature> _features;
    
    public JavaTimeModule() {
        super(PackageVersion.VERSION);
        this._features = JacksonFeatureSet.fromDefaults(JavaTimeFeature.values());
    }
    
    public JavaTimeModule enable(final JavaTimeFeature f) {
        this._features = this._features.with(f);
        return this;
    }
    
    public JavaTimeModule disable(final JavaTimeFeature f) {
        this._features = this._features.without(f);
        return this;
    }
    
    @Override
    public void setupModule(final SetupContext context) {
        super.setupModule(context);
        final SimpleDeserializers desers = new SimpleDeserializers();
        desers.addDeserializer(Instant.class, InstantDeserializer.INSTANT.withFeatures(this._features));
        desers.addDeserializer(OffsetDateTime.class, InstantDeserializer.OFFSET_DATE_TIME.withFeatures(this._features));
        desers.addDeserializer(ZonedDateTime.class, InstantDeserializer.ZONED_DATE_TIME.withFeatures(this._features));
        desers.addDeserializer(Duration.class, DurationDeserializer.INSTANCE);
        desers.addDeserializer(LocalDateTime.class, LocalDateTimeDeserializer.INSTANCE);
        desers.addDeserializer(LocalDate.class, LocalDateDeserializer.INSTANCE);
        desers.addDeserializer(LocalTime.class, LocalTimeDeserializer.INSTANCE);
        desers.addDeserializer(MonthDay.class, MonthDayDeserializer.INSTANCE);
        desers.addDeserializer(OffsetTime.class, OffsetTimeDeserializer.INSTANCE);
        desers.addDeserializer(Period.class, JSR310StringParsableDeserializer.PERIOD);
        desers.addDeserializer(Year.class, YearDeserializer.INSTANCE);
        desers.addDeserializer(YearMonth.class, YearMonthDeserializer.INSTANCE);
        desers.addDeserializer(ZoneId.class, JSR310StringParsableDeserializer.ZONE_ID);
        desers.addDeserializer(ZoneOffset.class, JSR310StringParsableDeserializer.ZONE_OFFSET);
        context.addDeserializers(desers);
        final boolean oneBasedMonthEnabled = this._features.isEnabled(JavaTimeFeature.ONE_BASED_MONTHS);
        context.addBeanDeserializerModifier(new JavaTimeDeserializerModifier(oneBasedMonthEnabled));
        context.addBeanSerializerModifier(new JavaTimeSerializerModifier(oneBasedMonthEnabled));
        if (this._deserializers != null) {
            context.addDeserializers(this._deserializers);
        }
        final SimpleSerializers sers = new SimpleSerializers();
        sers.addSerializer(Duration.class, (JsonSerializer<Object>)DurationSerializer.INSTANCE);
        sers.addSerializer(Instant.class, (JsonSerializer<Object>)InstantSerializer.INSTANCE);
        sers.addSerializer(LocalDateTime.class, (JsonSerializer<Object>)LocalDateTimeSerializer.INSTANCE);
        sers.addSerializer(LocalDate.class, (JsonSerializer<Object>)LocalDateSerializer.INSTANCE);
        sers.addSerializer(LocalTime.class, (JsonSerializer<Object>)LocalTimeSerializer.INSTANCE);
        sers.addSerializer(MonthDay.class, (JsonSerializer<Object>)MonthDaySerializer.INSTANCE);
        sers.addSerializer(OffsetDateTime.class, (JsonSerializer<Object>)OffsetDateTimeSerializer.INSTANCE);
        sers.addSerializer(OffsetTime.class, (JsonSerializer<Object>)OffsetTimeSerializer.INSTANCE);
        sers.addSerializer(Period.class, (JsonSerializer<Object>)new ToStringSerializer(Period.class));
        sers.addSerializer(Year.class, (JsonSerializer<Object>)YearSerializer.INSTANCE);
        sers.addSerializer(YearMonth.class, (JsonSerializer<Object>)YearMonthSerializer.INSTANCE);
        sers.addSerializer(ZonedDateTime.class, (JsonSerializer<Object>)ZonedDateTimeSerializer.INSTANCE);
        sers.addSerializer(ZoneId.class, (JsonSerializer<Object>)new ZoneIdSerializer());
        sers.addSerializer(ZoneOffset.class, (JsonSerializer<Object>)new ToStringSerializer(ZoneOffset.class));
        context.addSerializers(sers);
        if (this._serializers != null) {
            context.addSerializers(this._serializers);
        }
        final SimpleSerializers keySers = new SimpleSerializers();
        keySers.addSerializer(ZonedDateTime.class, (JsonSerializer<Object>)ZonedDateTimeKeySerializer.INSTANCE);
        context.addKeySerializers(keySers);
        if (this._keySerializers != null) {
            context.addKeySerializers(this._keySerializers);
        }
        final SimpleKeyDeserializers keyDesers = new SimpleKeyDeserializers();
        keyDesers.addDeserializer(Duration.class, DurationKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(Instant.class, InstantKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(LocalDateTime.class, LocalDateTimeKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(LocalDate.class, LocalDateKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(LocalTime.class, LocalTimeKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(MonthDay.class, MonthDayKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(OffsetDateTime.class, OffsetDateTimeKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(OffsetTime.class, OffsetTimeKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(Period.class, PeriodKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(Year.class, YearKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(YearMonth.class, YearMonthKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(ZonedDateTime.class, ZonedDateTimeKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(ZoneId.class, ZoneIdKeyDeserializer.INSTANCE);
        keyDesers.addDeserializer(ZoneOffset.class, ZoneOffsetKeyDeserializer.INSTANCE);
        context.addKeyDeserializers(keyDesers);
        if (this._keyDeserializers != null) {
            context.addKeyDeserializers(this._keyDeserializers);
        }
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
                        ac = AnnotatedClassResolver.resolve(config, config.constructType(ZoneId.class), config);
                    }
                    if (!inst.canCreateFromString()) {
                        final AnnotatedMethod factory = JavaTimeModule.this._findFactory(ac, "of", String.class);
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
