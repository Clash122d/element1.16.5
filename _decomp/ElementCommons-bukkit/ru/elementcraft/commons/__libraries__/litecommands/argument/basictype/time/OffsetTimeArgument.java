// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.OffsetTime;

public class OffsetTimeArgument extends TemporalAccessorArgument<OffsetTime>
{
    public OffsetTimeArgument() {
        super("HH:mm:ss xxx", OffsetTime::from, () -> TemporalUtils.allHoursOfDay(OffsetTime.now()));
    }
}
