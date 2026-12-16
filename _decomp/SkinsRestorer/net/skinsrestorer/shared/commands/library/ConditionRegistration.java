// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import java.util.Objects;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import java.util.function.Predicate;

public final class ConditionRegistration
{
    private final String name;
    private final Predicate<SRCommandSender> condition;
    
    public ConditionRegistration(final String name, final Predicate<SRCommandSender> condition) {
        this.name = name;
        this.condition = condition;
    }
    
    public String name() {
        return this.name;
    }
    
    public Predicate<SRCommandSender> condition() {
        return this.condition;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConditionRegistration)) {
            return false;
        }
        final ConditionRegistration conditionRegistration = (ConditionRegistration)o;
        return Objects.equals(this.name, conditionRegistration.name) && Objects.equals(this.condition, conditionRegistration.condition);
    }
    
    @Override
    public int hashCode() {
        return (0 * 31 + Objects.hashCode(this.name)) * 31 + Objects.hashCode(this.condition);
    }
    
    @Override
    public String toString() {
        return String.format("%s[name=%s, condition=%s]", this.getClass().getSimpleName(), Objects.toString(this.name), Objects.toString(this.condition));
    }
}
