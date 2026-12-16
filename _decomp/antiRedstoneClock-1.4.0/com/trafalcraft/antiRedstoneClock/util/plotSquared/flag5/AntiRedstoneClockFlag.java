// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.util.plotSquared.flag5;

import com.plotsquared.core.plot.flag.PlotFlag;
import org.jetbrains.annotations.NotNull;
import com.plotsquared.core.configuration.Caption;
import com.plotsquared.core.plot.flag.types.BooleanFlag;

public class AntiRedstoneClockFlag extends BooleanFlag<AntiRedstoneClockFlag>
{
    public static final AntiRedstoneClockFlag REDSTONE_TRUE;
    public static final AntiRedstoneClockFlag REDSTONE_FALSE;
    
    public AntiRedstoneClockFlag(final boolean defaultValue) {
        super(defaultValue, (Caption)new Caption() {
            public String getTranslated() {
                return "Set to `false` to disable antiRedstoneClock in the plot.";
            }
            
            public boolean usePrefix() {
                return true;
            }
        });
    }
    
    protected AntiRedstoneClockFlag flagOf(@NotNull final Boolean aBoolean) {
        return aBoolean ? AntiRedstoneClockFlag.REDSTONE_TRUE : AntiRedstoneClockFlag.REDSTONE_FALSE;
    }
    
    public AntiRedstoneClockFlag merge(@NotNull final Boolean newValue) {
        return this.flagOf(newValue);
    }
    
    static {
        REDSTONE_TRUE = new AntiRedstoneClockFlag(true);
        REDSTONE_FALSE = new AntiRedstoneClockFlag(false);
    }
}
