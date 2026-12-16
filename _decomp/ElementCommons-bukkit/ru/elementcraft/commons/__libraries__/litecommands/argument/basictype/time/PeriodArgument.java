// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.litecommands.shared.EstimatedTemporalAmountParser;
import java.util.List;
import java.time.Period;

public class PeriodArgument extends TemporalAmountArgument<Period>
{
    private static final List<Period> SUGGESTED_PERIODS;
    
    public PeriodArgument() {
        super(EstimatedTemporalAmountParser.DATE_UNITS, () -> PeriodArgument.SUGGESTED_PERIODS);
    }
    
    static {
        SUGGESTED_PERIODS = Arrays.asList(Period.ofDays(1), Period.ofDays(7), Period.ofDays(30), Period.ofMonths(1), Period.ofMonths(3), Period.ofMonths(6), Period.ofYears(1));
    }
}
