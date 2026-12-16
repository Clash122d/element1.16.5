// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.LocalTime;

public class LocalTimeArgument extends TemporalAccessorArgument<LocalTime>
{
    public LocalTimeArgument() {
        super("HH:mm:ss", LocalTime::from, () -> TemporalUtils.allHoursOfDay(LocalTime.now()));
    }
}
