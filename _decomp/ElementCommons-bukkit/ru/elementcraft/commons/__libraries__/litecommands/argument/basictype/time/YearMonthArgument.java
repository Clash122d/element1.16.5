// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.List;
import java.time.YearMonth;

public class YearMonthArgument extends TemporalAccessorArgument<YearMonth>
{
    public YearMonthArgument() {
        super("yyyy-MM", YearMonth::from, () -> TemporalUtils.allYearsOfDecade(YearMonth.now()));
    }
}
