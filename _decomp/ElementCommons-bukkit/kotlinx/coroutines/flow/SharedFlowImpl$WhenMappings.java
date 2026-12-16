/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlinx.coroutines.channels.BufferOverflow;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=3)
public final class SharedFlowImpl$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        $EnumSwitchMapping$0 = new int[BufferOverflow.values().length];
        SharedFlowImpl$WhenMappings.$EnumSwitchMapping$0[BufferOverflow.SUSPEND.ordinal()] = 1;
        SharedFlowImpl$WhenMappings.$EnumSwitchMapping$0[BufferOverflow.DROP_LATEST.ordinal()] = 2;
        SharedFlowImpl$WhenMappings.$EnumSwitchMapping$0[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
    }
}

