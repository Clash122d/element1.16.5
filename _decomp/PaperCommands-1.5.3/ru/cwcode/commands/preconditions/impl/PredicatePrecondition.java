// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.preconditions.impl;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.commands.api.Sender;
import java.util.function.Predicate;
import ru.cwcode.commands.preconditions.Precondition;

public class PredicatePrecondition implements Precondition
{
    @NotNull
    Predicate<Sender> predicate;
    @Nullable
    String cannotExecuteFeedback;
    
    public PredicatePrecondition(@NotNull final Predicate<Sender> predicate, @Nullable final String cannotExecuteFeedback) {
        this.cannotExecuteFeedback = null;
        this.predicate = predicate;
        this.cannotExecuteFeedback = cannotExecuteFeedback;
    }
    
    public PredicatePrecondition(@NotNull final Predicate<Sender> predicate) {
        this.cannotExecuteFeedback = null;
        this.predicate = predicate;
    }
    
    @Override
    public boolean canExecute(final Sender sender) {
        return this.predicate.test(sender);
    }
    
    @Override
    public boolean canSee(final Sender sender) {
        return this.cannotExecuteFeedback != null || this.canExecute(sender);
    }
    
    @Override
    public String cannotExecuteFeedback(final Sender sender) {
        return this.cannotExecuteFeedback;
    }
}
