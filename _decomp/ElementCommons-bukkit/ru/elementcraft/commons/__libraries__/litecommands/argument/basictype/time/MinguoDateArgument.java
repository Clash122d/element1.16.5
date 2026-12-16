// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.chrono.Chronology;
import java.time.chrono.MinguoChronology;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.time.chrono.MinguoDate;

public class MinguoDateArgument extends TemporalAccessorArgument<MinguoDate>
{
    public MinguoDateArgument() {
        super(DateTimeFormatter.ofPattern("GGGG yyyy-MM-dd", Locale.ROOT).withChronology(MinguoChronology.INSTANCE), MinguoDate::from, () -> TemporalUtils.allDaysOfWeek(MinguoDate.now()));
    }
}
