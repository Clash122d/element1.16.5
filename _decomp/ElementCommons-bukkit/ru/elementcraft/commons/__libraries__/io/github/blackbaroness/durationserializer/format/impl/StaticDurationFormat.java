// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.impl;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.InvalidFormatException;
import java.time.Duration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationUnit;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationFormat;

public abstract class StaticDurationFormat implements DurationFormat
{
    private final String nanosecondsFormat;
    private final String millisecondsFormat;
    private final String secondsFormat;
    private final String minutesFormat;
    private final String hoursFormat;
    private final String daysFormat;
    
    public StaticDurationFormat(final String nanosecondsFormat, final String millisecondsFormat, final String secondsFormat, final String minutesFormat, final String hoursFormat, final String daysFormat) {
        this.nanosecondsFormat = nanosecondsFormat;
        this.millisecondsFormat = millisecondsFormat;
        this.secondsFormat = secondsFormat;
        this.minutesFormat = minutesFormat;
        this.hoursFormat = hoursFormat;
        this.daysFormat = daysFormat;
    }
    
    @NotNull
    @Override
    public String serialize(@NotNull final DurationUnit unit, final long amount) {
        return amount + " " + this.getDurationFormat(unit);
    }
    
    @NotNull
    @Override
    public Duration deserialize(@NotNull final String unitInput, final long amountInput) throws InvalidFormatException {
        switch (this.getDurationUnit(unitInput)) {
            case NANOSECONDS: {
                return Duration.ofNanos(amountInput);
            }
            case MILLISECONDS: {
                return Duration.ofMillis(amountInput);
            }
            case SECONDS: {
                return Duration.ofSeconds(amountInput);
            }
            case MINUTES: {
                return Duration.ofMinutes(amountInput);
            }
            case HOURS: {
                return Duration.ofHours(amountInput);
            }
            case DAYS: {
                return Duration.ofDays(amountInput);
            }
            default: {
                throw new InvalidFormatException("Unknown duration unit: " + unitInput);
            }
        }
    }
    
    private String getDurationFormat(final DurationUnit unit) {
        switch (unit) {
            case NANOSECONDS: {
                return this.nanosecondsFormat;
            }
            case MILLISECONDS: {
                return this.millisecondsFormat;
            }
            case SECONDS: {
                return this.secondsFormat;
            }
            case MINUTES: {
                return this.minutesFormat;
            }
            case HOURS: {
                return this.hoursFormat;
            }
            case DAYS: {
                return this.daysFormat;
            }
            default: {
                throw new IllegalStateException("Unsupported DurationUnit: " + unit);
            }
        }
    }
    
    private DurationUnit getDurationUnit(final String unitInput) throws InvalidFormatException {
        if (unitInput.equalsIgnoreCase(this.nanosecondsFormat)) {
            return DurationUnit.NANOSECONDS;
        }
        if (unitInput.equalsIgnoreCase(this.millisecondsFormat)) {
            return DurationUnit.MILLISECONDS;
        }
        if (unitInput.equalsIgnoreCase(this.secondsFormat)) {
            return DurationUnit.SECONDS;
        }
        if (unitInput.equalsIgnoreCase(this.minutesFormat)) {
            return DurationUnit.MINUTES;
        }
        if (unitInput.equalsIgnoreCase(this.hoursFormat)) {
            return DurationUnit.HOURS;
        }
        if (unitInput.equalsIgnoreCase(this.daysFormat)) {
            return DurationUnit.DAYS;
        }
        throw new InvalidFormatException("Unknown duration unit: " + unitInput);
    }
}
