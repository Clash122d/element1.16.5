// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import java.util.List;
import java.time.ZoneOffset;

public class ZoneOffsetArgument extends TemporalAccessorArgument<ZoneOffset>
{
    private static final List<ZoneOffset> ZONE_OFFSETS;
    
    public ZoneOffsetArgument() {
        super("xxx", ZoneOffset::from, () -> ZoneOffsetArgument.ZONE_OFFSETS);
    }
    
    static {
        ZONE_OFFSETS = IntStream.range(-18, 19).mapToObj((IntFunction<?>)ZoneOffset::ofHours).collect((Collector<? super Object, ?, List<ZoneOffset>>)Collectors.toList());
    }
}
