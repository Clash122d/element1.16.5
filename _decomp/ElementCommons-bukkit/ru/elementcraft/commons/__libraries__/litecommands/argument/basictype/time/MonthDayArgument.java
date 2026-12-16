// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.time.Month;
import java.util.List;
import java.time.MonthDay;

public class MonthDayArgument extends TemporalAccessorArgument<MonthDay>
{
    public MonthDayArgument() {
        super("MM-dd", MonthDay::from, () -> Stream.of(Month.values()).map(month -> MonthDay.of(month, 1)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
}
