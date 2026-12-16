// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.time.Instant;

public class InstantArgument extends TemporalAccessorArgument<Instant>
{
    public InstantArgument() {
        super(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss", Locale.ROOT).withZone(ZoneOffset.UTC), Instant::from, () -> TemporalUtils.allDaysOfWeek(Instant.now()));
    }
}
