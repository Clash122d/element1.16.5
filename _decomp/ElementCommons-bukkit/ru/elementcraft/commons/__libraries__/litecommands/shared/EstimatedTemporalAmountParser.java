// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.shared;

import java.util.Objects;
import java.time.LocalDate;
import java.util.Iterator;
import java.math.BigInteger;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalUnit;
import java.util.function.Predicate;
import java.util.LinkedHashMap;
import java.time.Period;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.time.temporal.TemporalAmount;

public class EstimatedTemporalAmountParser<T extends TemporalAmount>
{
    private static final Map<ChronoUnit, Long> UNIT_TO_NANO;
    private static final Map<ChronoUnit, Integer> PART_TIME_UNITS;
    public static final EstimatedTemporalAmountParser<Duration> TIME_UNITS;
    public static final EstimatedTemporalAmountParser<Period> DATE_UNITS;
    public static final EstimatedTemporalAmountParser<Duration> DATE_TIME_UNITS;
    private final Map<String, ChronoUnit> units;
    private final TemporalAmountFactory<T> temporalAmountFactory;
    private final DurationExtractor<T> durationExtractor;
    private final BasisForTimeEstimation baseForTimeEstimation;
    
    private EstimatedTemporalAmountParser(final TemporalAmountFactory<T> temporalAmountFactory, final DurationExtractor<T> durationExtractor, final BasisForTimeEstimation baseForTimeEstimation) {
        this.units = new LinkedHashMap<String, ChronoUnit>();
        this.temporalAmountFactory = temporalAmountFactory;
        this.durationExtractor = durationExtractor;
        this.baseForTimeEstimation = baseForTimeEstimation;
    }
    
    private EstimatedTemporalAmountParser(final Map<String, ChronoUnit> units, final TemporalAmountFactory<T> temporalAmountFactory, final DurationExtractor<T> durationExtractor, final BasisForTimeEstimation baseForTimeEstimation) {
        this.units = new LinkedHashMap<String, ChronoUnit>();
        this.temporalAmountFactory = temporalAmountFactory;
        this.durationExtractor = durationExtractor;
        this.baseForTimeEstimation = baseForTimeEstimation;
        this.units.putAll(units);
    }
    
    public EstimatedTemporalAmountParser<T> withUnit(final String symbol, final ChronoUnit chronoUnit) {
        if (this.units.containsKey(symbol)) {
            throw new IllegalArgumentException("Symbol " + symbol + " is already used");
        }
        if (!this.validCharacters(symbol, Character::isLetter)) {
            throw new IllegalArgumentException("Symbol " + symbol + " contains non-letter characters");
        }
        final Map<String, ChronoUnit> newUnits = new LinkedHashMap<String, ChronoUnit>(this.units);
        newUnits.put(symbol, chronoUnit);
        return new EstimatedTemporalAmountParser<T>(newUnits, this.temporalAmountFactory, this.durationExtractor, this.baseForTimeEstimation);
    }
    
    public EstimatedTemporalAmountParser<T> withBasisForTimeEstimation(final BasisForTimeEstimation baseForTimeEstimation) {
        return new EstimatedTemporalAmountParser<T>(this.units, this.temporalAmountFactory, this.durationExtractor, baseForTimeEstimation);
    }
    
    private boolean validCharacters(final String content, final Predicate<Character> predicate) {
        for (int i = 0; i < content.length(); ++i) {
            if (!predicate.test(content.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    public T parse(final String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Input is empty");
        }
        Duration total = Duration.ZERO;
        boolean negative = false;
        final StringBuilder number = new StringBuilder();
        final StringBuilder unit = new StringBuilder();
        for (int i = 0; i < input.length(); ++i) {
            final char c = input.charAt(i);
            if (c == '-') {
                if (i != 0) {
                    throw new IllegalArgumentException("Minus sign is only allowed at the start of the input");
                }
                negative = true;
            }
            else if (Character.isDigit(c)) {
                number.append(c);
            }
            else {
                if (!Character.isLetter(c)) {
                    throw new IllegalArgumentException("Invalid character " + c + " in input");
                }
                unit.append(c);
                if (i == input.length() - 1 || Character.isDigit(input.charAt(i + 1))) {
                    final Duration duration = this.parseDuration(number.toString(), unit.toString());
                    total = total.plus(duration);
                    number.setLength();
                    unit.setLength();
                }
            }
        }
        if (number.length() > 0 || unit.length() > 0) {
            throw new IllegalArgumentException("Input is not in the format of <number><unit>");
        }
        if (negative) {
            total = total.negated();
        }
        return this.temporalAmountFactory.create(this.baseForTimeEstimation, total);
    }
    
    private Duration parseDuration(final String number, final String unit) {
        if (number.isEmpty()) {
            throw new IllegalArgumentException("Missing number before unit " + unit);
        }
        final ChronoUnit chronoUnit = this.units.get(unit);
        if (chronoUnit == null) {
            throw new IllegalArgumentException("Unknown unit " + unit);
        }
        try {
            final long count = Long.parseLong(number);
            if (chronoUnit.isDurationEstimated()) {
                final LocalDateTime localDate = this.baseForTimeEstimation.get();
                final LocalDateTime estimatedDate = localDate.plus(count, (TemporalUnit)chronoUnit);
                return Duration.between(localDate, estimatedDate);
            }
            return Duration.of(count, chronoUnit);
        }
        catch (final NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number " + number);
        }
    }
    
    public String format(final T temporalAmount) {
        final StringBuilder builder = new StringBuilder();
        Duration duration = this.durationExtractor.extract(this.baseForTimeEstimation, temporalAmount);
        if (duration.isNegative()) {
            builder.append('-');
            duration = duration.negated();
        }
        final List<String> keys = new ArrayList<String>(this.units.keySet());
        Collections.reverse(keys);
        for (final String key : keys) {
            final ChronoUnit chronoUnit = this.units.get(key);
            final Long part = EstimatedTemporalAmountParser.UNIT_TO_NANO.get(chronoUnit);
            if (part == null) {
                throw new IllegalArgumentException("Unsupported unit " + chronoUnit);
            }
            final BigInteger currentCount = this.durationToNano(duration).divide(BigInteger.valueOf(part));
            final BigInteger maxCount = BigInteger.valueOf(EstimatedTemporalAmountParser.PART_TIME_UNITS.get(chronoUnit));
            final BigInteger count = currentCount.equals(maxCount) ? BigInteger.ONE : currentCount.mod(maxCount);
            if (count.equals(BigInteger.ZERO)) {
                continue;
            }
            builder.append(count).append(key);
            duration = duration.minusNanos(count.longValue() * part);
        }
        return builder.toString();
    }
    
    public static EstimatedTemporalAmountParser<Duration> createDuration() {
        return new EstimatedTemporalAmountParser<Duration>((basisEstimation, duration) -> duration, (basisEstimation, duration) -> duration, BasisForTimeEstimation.now());
    }
    
    public static EstimatedTemporalAmountParser<Period> createPeriod() {
        return new EstimatedTemporalAmountParser<Period>((basisEstimation, duration) -> {
            final LocalDateTime localDate = basisEstimation.get();
            final LocalDateTime estimatedDate = localDate.plus((TemporalAmount)duration);
            return Period.between(localDate.toLocalDate(), estimatedDate.toLocalDate());
        }, (basisEstimation, period) -> {
            final LocalDateTime localDate2 = basisEstimation.get();
            final LocalDateTime estimatedDate2 = localDate2.plus((TemporalAmount)period);
            return Duration.between(localDate2, estimatedDate2);
        }, BasisForTimeEstimation.now());
    }
    
    BigInteger durationToNano(final Duration duration) {
        return BigInteger.valueOf(duration.getSeconds()).multiply(BigInteger.valueOf(1000000000L)).add(BigInteger.valueOf(duration.getNano()));
    }
    
    static {
        UNIT_TO_NANO = new LinkedHashMap<ChronoUnit, Long>();
        PART_TIME_UNITS = new LinkedHashMap<ChronoUnit, Integer>();
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.NANOS, 1L);
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.MICROS, 1000L);
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.MILLIS, 1000000L);
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.SECONDS, 1000000000L);
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.MINUTES, 60000000000L);
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.HOURS, 3600000000000L);
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.DAYS, 86400000000000L);
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.WEEKS, 604800000000000L);
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.MONTHS, 2592000000000000L);
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.YEARS, 31536000000000000L);
        EstimatedTemporalAmountParser.UNIT_TO_NANO.put(ChronoUnit.DECADES, 315360000000000000L);
        EstimatedTemporalAmountParser.PART_TIME_UNITS.put(ChronoUnit.NANOS, 1000);
        EstimatedTemporalAmountParser.PART_TIME_UNITS.put(ChronoUnit.MICROS, 1000);
        EstimatedTemporalAmountParser.PART_TIME_UNITS.put(ChronoUnit.MILLIS, 1000);
        EstimatedTemporalAmountParser.PART_TIME_UNITS.put(ChronoUnit.SECONDS, 60);
        EstimatedTemporalAmountParser.PART_TIME_UNITS.put(ChronoUnit.MINUTES, 60);
        EstimatedTemporalAmountParser.PART_TIME_UNITS.put(ChronoUnit.HOURS, 24);
        EstimatedTemporalAmountParser.PART_TIME_UNITS.put(ChronoUnit.DAYS, 7);
        EstimatedTemporalAmountParser.PART_TIME_UNITS.put(ChronoUnit.WEEKS, 4);
        EstimatedTemporalAmountParser.PART_TIME_UNITS.put(ChronoUnit.MONTHS, 12);
        EstimatedTemporalAmountParser.PART_TIME_UNITS.put(ChronoUnit.YEARS, Integer.MAX_VALUE);
        TIME_UNITS = createDuration().withUnit("ms", ChronoUnit.MILLIS).withUnit("s", ChronoUnit.SECONDS).withUnit("m", ChronoUnit.MINUTES).withUnit("h", ChronoUnit.HOURS);
        DATE_UNITS = createPeriod().withUnit("d", ChronoUnit.DAYS).withUnit("w", ChronoUnit.WEEKS).withUnit("mo", ChronoUnit.MONTHS).withUnit("y", ChronoUnit.YEARS);
        DATE_TIME_UNITS = createDuration().withUnit("ns", ChronoUnit.NANOS).withUnit("us", ChronoUnit.MICROS).withUnit("ms", ChronoUnit.MILLIS).withUnit("s", ChronoUnit.SECONDS).withUnit("m", ChronoUnit.MINUTES).withUnit("h", ChronoUnit.HOURS).withUnit("d", ChronoUnit.DAYS).withUnit("w", ChronoUnit.WEEKS).withUnit("mo", ChronoUnit.MONTHS).withUnit("y", ChronoUnit.YEARS);
    }
    
    public interface BasisForTimeEstimation
    {
        LocalDateTime get();
        
        default BasisForTimeEstimation now() {
            return LocalDateTime::now;
        }
        
        default BasisForTimeEstimation startOfToday() {
            return of(LocalDate.now());
        }
        
        default BasisForTimeEstimation of(final LocalDateTime localDateTime) {
            return () -> localDateTime;
        }
        
        default BasisForTimeEstimation of(final LocalDate localDate) {
            Objects.requireNonNull(localDate);
            return localDate::atStartOfDay;
        }
    }
    
    private interface TemporalAmountFactory<T extends TemporalAmount>
    {
        T create(final BasisForTimeEstimation p0, final Duration p1);
    }
    
    private interface DurationExtractor<T extends TemporalAmount>
    {
        Duration extract(final BasisForTimeEstimation p0, final T p1);
    }
}
