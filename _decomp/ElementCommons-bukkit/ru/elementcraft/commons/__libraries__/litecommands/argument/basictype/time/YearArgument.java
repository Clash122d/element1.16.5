// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.Year;

public class YearArgument extends TemporalAccessorArgument<Year>
{
    public YearArgument() {
        super("yyyy", Year::from, () -> TemporalUtils.allYearsOfDecade(Year.now()));
    }
}
