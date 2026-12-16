/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.scheduling;

import kotlin.Metadata;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=3)
public final class CoroutineScheduler$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        $EnumSwitchMapping$0 = new int[CoroutineScheduler.WorkerState.values().length];
        CoroutineScheduler$WhenMappings.$EnumSwitchMapping$0[CoroutineScheduler.WorkerState.PARKING.ordinal()] = 1;
        CoroutineScheduler$WhenMappings.$EnumSwitchMapping$0[CoroutineScheduler.WorkerState.BLOCKING.ordinal()] = 2;
        CoroutineScheduler$WhenMappings.$EnumSwitchMapping$0[CoroutineScheduler.WorkerState.CPU_ACQUIRED.ordinal()] = 3;
        CoroutineScheduler$WhenMappings.$EnumSwitchMapping$0[CoroutineScheduler.WorkerState.DORMANT.ordinal()] = 4;
        CoroutineScheduler$WhenMappings.$EnumSwitchMapping$0[CoroutineScheduler.WorkerState.TERMINATED.ordinal()] = 5;
    }
}

