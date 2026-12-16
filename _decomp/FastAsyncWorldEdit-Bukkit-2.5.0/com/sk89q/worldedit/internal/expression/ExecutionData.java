// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

import java.util.Objects;
import java.time.Instant;

public class ExecutionData
{
    public static final ExecutionData CONSTANT_EVALUATOR;
    private final SlotTable slots;
    private final Functions functions;
    private final Instant deadline;
    
    public ExecutionData(final SlotTable slots, final Functions functions, final Instant deadline) {
        this.slots = slots;
        this.functions = functions;
        this.deadline = deadline;
    }
    
    public SlotTable getSlots() {
        return Objects.requireNonNull(this.slots, "Cannot use variables in a constant");
    }
    
    public Functions getFunctions() {
        return Objects.requireNonNull(this.functions, "Cannot use functions in a constant");
    }
    
    public Instant getDeadline() {
        return this.deadline;
    }
    
    public void checkDeadline() {
        if (Instant.now().isAfter(this.deadline)) {
            throw new ExpressionTimeoutException("Calculations exceeded time limit.");
        }
    }
    
    static {
        CONSTANT_EVALUATOR = new ExecutionData(null, null, Instant.MAX);
    }
}
