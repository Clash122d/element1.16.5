// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.ZonedDateTime;

public class ZonedDateTimeArgument extends TemporalAccessorArgument<ZonedDateTime>
{
    public ZonedDateTimeArgument() {
        super("yyyy-MM-dd HH:mm:ss z", ZonedDateTime::from, () -> TemporalUtils.allDaysOfWeek(ZonedDateTime.now()));
    }
}
