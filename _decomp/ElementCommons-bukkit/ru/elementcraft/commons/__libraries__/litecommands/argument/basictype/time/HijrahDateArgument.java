// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.chrono.Chronology;
import java.time.chrono.HijrahChronology;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.time.chrono.HijrahDate;

public class HijrahDateArgument extends TemporalAccessorArgument<HijrahDate>
{
    public HijrahDateArgument() {
        super(DateTimeFormatter.ofPattern("GGGG yyyy-MM-dd", Locale.ROOT).withChronology(HijrahChronology.INSTANCE), HijrahDate::from, () -> TemporalUtils.allDaysOfWeek(HijrahDate.now()));
    }
}
