// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import net.skinsrestorer.shadow.brigadier.exceptions.CommandSyntaxException;
import java.util.Iterator;
import java.util.List;

public class ConditionCommand implements CommandWrapper
{
    private final List<ConditionRegistration> conditions;
    private final CommandWrapper delegate;
    
    @Override
    public int run(final ContextWrapper context) throws CommandSyntaxException {
        for (final ConditionRegistration condition : this.conditions) {
            if (!condition.condition().test(context.getSource())) {
                return 0;
            }
        }
        return this.delegate.run(context);
    }
    
    public ConditionCommand(final List<ConditionRegistration> conditions, final CommandWrapper delegate) {
        this.conditions = conditions;
        this.delegate = delegate;
    }
}
