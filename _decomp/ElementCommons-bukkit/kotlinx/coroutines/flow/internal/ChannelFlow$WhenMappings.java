/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlinx.coroutines.channels.BufferOverflow;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=3)
public final class ChannelFlow$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        $EnumSwitchMapping$0 = new int[BufferOverflow.values().length];
        ChannelFlow$WhenMappings.$EnumSwitchMapping$0[BufferOverflow.SUSPEND.ordinal()] = 1;
        ChannelFlow$WhenMappings.$EnumSwitchMapping$0[BufferOverflow.DROP_OLDEST.ordinal()] = 2;
        ChannelFlow$WhenMappings.$EnumSwitchMapping$0[BufferOverflow.DROP_LATEST.ordinal()] = 3;
    }
}

