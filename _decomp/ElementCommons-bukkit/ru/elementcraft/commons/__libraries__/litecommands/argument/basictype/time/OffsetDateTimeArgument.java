// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.OffsetDateTime;

public class OffsetDateTimeArgument extends TemporalAccessorArgument<OffsetDateTime>
{
    public OffsetDateTimeArgument() {
        super("yyyy-MM-dd HH:mm:ss xxx", OffsetDateTime::from, () -> TemporalUtils.allDaysOfWeek(OffsetDateTime.now()));
    }
}
