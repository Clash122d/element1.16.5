// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.LocalDateTime;

public class LocalDateTimeArgument extends TemporalAccessorArgument<LocalDateTime>
{
    public LocalDateTimeArgument() {
        super("yyyy-MM-dd HH:mm:ss", LocalDateTime::from, () -> TemporalUtils.allDaysOfWeek(LocalDateTime.now()));
    }
}
