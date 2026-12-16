/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlinx.coroutines.channels.TickerMode;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=3)
public final class TickerChannelsKt$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        $EnumSwitchMapping$0 = new int[TickerMode.values().length];
        TickerChannelsKt$WhenMappings.$EnumSwitchMapping$0[TickerMode.FIXED_PERIOD.ordinal()] = 1;
        TickerChannelsKt$WhenMappings.$EnumSwitchMapping$0[TickerMode.FIXED_DELAY.ordinal()] = 2;
    }
}

