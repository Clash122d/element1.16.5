/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlinx.coroutines.flow.SharingCommand;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=3)
public final class FlowKt$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        $EnumSwitchMapping$0 = new int[SharingCommand.values().length];
        FlowKt$WhenMappings.$EnumSwitchMapping$0[SharingCommand.START.ordinal()] = 1;
        FlowKt$WhenMappings.$EnumSwitchMapping$0[SharingCommand.STOP.ordinal()] = 2;
        FlowKt$WhenMappings.$EnumSwitchMapping$0[SharingCommand.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
    }
}

