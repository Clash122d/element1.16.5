// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.preconditions;

import java.util.Iterator;
import java.util.Collection;
import ru.cwcode.commands.api.Sender;

public class PreconditionProcessor
{
    public static PreconditionResult process(final Sender sender, final Collection<Precondition> preconditions) {
        final PreconditionResult feedback = new PreconditionResult();
        for (final Precondition precondition : preconditions) {
            if (feedback.canPerform() && !precondition.canExecute(sender)) {
                feedback.setCanPerform(false);
                feedback.setCannotPerformMessage(precondition.cannotExecuteFeedback(sender));
            }
            if (feedback.canSee() && !precondition.canSee(sender)) {
                feedback.setCanSee(false);
            }
        }
        return feedback;
    }
}
