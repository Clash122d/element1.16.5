// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.chrono.Chronology;
import java.time.chrono.ThaiBuddhistChronology;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.time.chrono.ThaiBuddhistDate;

public class ThaiBuddhistDateArgument extends TemporalAccessorArgument<ThaiBuddhistDate>
{
    public ThaiBuddhistDateArgument() {
        super(DateTimeFormatter.ofPattern("GGGG yyyy-MM-dd", Locale.ROOT).withChronology(ThaiBuddhistChronology.INSTANCE), ThaiBuddhistDate::from, () -> TemporalUtils.allDaysOfWeek(ThaiBuddhistDate.now()));
    }
}
