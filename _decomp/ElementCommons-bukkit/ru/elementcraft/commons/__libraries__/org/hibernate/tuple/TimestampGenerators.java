// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import java.util.HashMap;
import java.util.Calendar;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Year;
import java.time.YearMonth;
import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Objects;
import java.util.Map;

@Deprecated
public final class TimestampGenerators
{
    private static final Map<Class<?>, ValueGenerator<?>> generators;
    
    private TimestampGenerators() {
    }
    
    public static <T> ValueGenerator<T> get(final Class<T> type) {
        final ValueGenerator<?> valueGeneratorSupplier = TimestampGenerators.generators.get(type);
        if (Objects.isNull(valueGeneratorSupplier)) {
            throw new HibernateException("Unsupported property type [" + type.getName() + "] for @CreationTimestamp or @UpdateTimestamp generator annotation");
        }
        return (ValueGenerator<T>)valueGeneratorSupplier;
    }
    
    static {
        (generators = new HashMap<Class<?>, ValueGenerator<?>>()).put(java.util.Date.class, (session, owner) -> new java.util.Date());
        TimestampGenerators.generators.put(Calendar.class, (session, owner) -> {
            final Calendar calendar = Calendar.getInstance();
            calendar.setTime(new java.util.Date());
            return calendar;
        });
        TimestampGenerators.generators.put(Date.class, (session, owner) -> new Date(System.currentTimeMillis()));
        TimestampGenerators.generators.put(Time.class, (session, owner) -> new Time(System.currentTimeMillis()));
        TimestampGenerators.generators.put(Timestamp.class, (session, owner) -> new Timestamp(System.currentTimeMillis()));
        TimestampGenerators.generators.put(Instant.class, (session, owner) -> Instant.now());
        TimestampGenerators.generators.put(LocalDate.class, (session, owner) -> LocalDate.now());
        TimestampGenerators.generators.put(LocalDateTime.class, (session, owner) -> LocalDateTime.now());
        TimestampGenerators.generators.put(LocalTime.class, (session, owner) -> LocalTime.now());
        TimestampGenerators.generators.put(MonthDay.class, (session, owner) -> MonthDay.now());
        TimestampGenerators.generators.put(OffsetDateTime.class, (session, owner) -> OffsetDateTime.now());
        TimestampGenerators.generators.put(OffsetTime.class, (session, owner) -> OffsetTime.now());
        TimestampGenerators.generators.put(Year.class, (session, owner) -> Year.now());
        TimestampGenerators.generators.put(YearMonth.class, (session, owner) -> YearMonth.now());
        TimestampGenerators.generators.put(ZonedDateTime.class, (session, owner) -> ZonedDateTime.now());
    }
}
