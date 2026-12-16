// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.InvalidFormatException;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationUnit;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationFormat;
import org.jetbrains.annotations.NotNull;
import java.time.Duration;

public final class DurationSerializer
{
    @Contract(value = "_, _ -> new", pure = true)
    @NotNull
    public static String serialize(@NotNull Duration duration, @NotNull final DurationFormat format) {
        final StringBuilder resultBuilder = new StringBuilder();
        final long days = duration.toDays();
        if (days > 0L) {
            resultBuilder.append(format.serialize(DurationUnit.DAYS, days)).append(" ");
            duration = duration.minusDays(days);
        }
        final long hours = duration.toHours();
        if (hours > 0L) {
            resultBuilder.append(format.serialize(DurationUnit.HOURS, hours)).append(" ");
            duration = duration.minusHours(hours);
        }
        final long minutes = duration.toMinutes();
        if (minutes > 0L) {
            resultBuilder.append(format.serialize(DurationUnit.MINUTES, minutes)).append(" ");
            duration = duration.minusMinutes(minutes);
        }
        final long seconds = duration.getSeconds();
        if (seconds > 0L) {
            resultBuilder.append(format.serialize(DurationUnit.SECONDS, seconds)).append(" ");
            duration = duration.minusSeconds(seconds);
        }
        final long milliseconds = duration.toMillis();
        if (milliseconds > 0L) {
            resultBuilder.append(format.serialize(DurationUnit.MILLISECONDS, milliseconds)).append(" ");
            duration = duration.minusMillis(milliseconds);
        }
        final long nanoseconds = duration.toNanos();
        if (nanoseconds > 0L) {
            resultBuilder.append(format.serialize(DurationUnit.NANOSECONDS, nanoseconds));
        }
        return resultBuilder.toString().trim();
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static Duration deserialize(@NotNull final String durationString) throws InvalidFormatException {
        return deserialize(durationString, DurationFormats.allBundled());
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    @NotNull
    public static Duration deserialize(@NotNull final String durationString, @NotNull final DurationFormat... formats) throws InvalidFormatException {
        if (durationString.isEmpty()) {
            return Duration.ZERO;
        }
        final String[] stringParts = durationString.split(" ");
        if (stringParts.length % 2 != 0) {
            throw new InvalidFormatException(durationString);
        }
        Duration result = Duration.ZERO;
        for (int i = 0; i < stringParts.length; i += 2) {
            result = result.plus(parseDuration(stringParts[i], stringParts[i + 1], formats));
        }
        return result;
    }
    
    private static Duration parseDuration(final String amountString, final String unitString, final DurationFormat... formats) throws InvalidFormatException {
        final long amount = parseAmount(amountString);
        final int length = formats.length;
        int i = 0;
        while (i < length) {
            final DurationFormat format = formats[i];
            try {
                return format.deserialize(unitString, amount);
            }
            catch (final InvalidFormatException ex) {
                ++i;
                continue;
            }
            break;
        }
        throw new InvalidFormatException("Format was not accepted by any of the formats: " + amountString + " " + unitString);
    }
    
    private static long parseAmount(final String amountString) throws InvalidFormatException {
        try {
            return Long.parseLong(amountString);
        }
        catch (final NumberFormatException e) {
            throw new InvalidFormatException("Invalid amount: " + amountString);
        }
    }
    
    private DurationSerializer() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
