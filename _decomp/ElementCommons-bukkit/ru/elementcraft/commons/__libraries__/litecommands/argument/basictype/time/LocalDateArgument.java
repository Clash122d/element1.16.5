// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.LocalDate;

public class LocalDateArgument extends TemporalAccessorArgument<LocalDate>
{
    public LocalDateArgument() {
        super("yyyy-MM-dd", LocalDate::from, () -> TemporalUtils.allDaysOfWeek(LocalDate.now()));
    }
}
