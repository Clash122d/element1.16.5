/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.debug.internal;

public class DebugProbesImplSequenceNumberRefVolatile {
    volatile long sequenceNumber;

    public DebugProbesImplSequenceNumberRefVolatile(long l) {
        this.sequenceNumber = l;
    }
}

