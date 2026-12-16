// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format;

import java.time.Duration;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface DurationFormat
{
    @Contract(value = "_, _ -> new", pure = true)
    @NotNull
    String serialize(@NotNull final DurationUnit p0, final long p1);
    
    @Contract(value = "_, _ -> new", pure = true)
    @NotNull
    Duration deserialize(@NotNull final String p0, final long p1) throws InvalidFormatException;
}
