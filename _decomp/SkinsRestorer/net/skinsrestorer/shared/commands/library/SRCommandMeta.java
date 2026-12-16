// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import java.util.Objects;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import java.util.function.Predicate;

public final class SRCommandMeta
{
    private final String rootName;
    private final String[] aliases;
    private final Predicate<SRCommandSender> permission;
    private final CommandHelpData rootHelp;
    
    public SRCommandMeta(final String rootName, final String[] aliases, final Predicate<SRCommandSender> permission, final CommandHelpData rootHelp) {
        this.rootName = rootName;
        this.aliases = aliases;
        this.permission = permission;
        this.rootHelp = rootHelp;
    }
    
    public String rootName() {
        return this.rootName;
    }
    
    public String[] aliases() {
        return this.aliases;
    }
    
    public Predicate<SRCommandSender> permission() {
        return this.permission;
    }
    
    public CommandHelpData rootHelp() {
        return this.rootHelp;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SRCommandMeta)) {
            return false;
        }
        final SRCommandMeta srCommandMeta = (SRCommandMeta)o;
        return Objects.equals(this.rootName, srCommandMeta.rootName) && Objects.equals(this.aliases, srCommandMeta.aliases) && Objects.equals(this.permission, srCommandMeta.permission) && Objects.equals(this.rootHelp, srCommandMeta.rootHelp);
    }
    
    @Override
    public int hashCode() {
        return (((0 * 31 + Objects.hashCode(this.rootName)) * 31 + Objects.hashCode(this.aliases)) * 31 + Objects.hashCode(this.permission)) * 31 + Objects.hashCode(this.rootHelp);
    }
    
    @Override
    public String toString() {
        return String.format("%s[rootName=%s, aliases=%s, permission=%s, rootHelp=%s]", this.getClass().getSimpleName(), Objects.toString(this.rootName), Objects.toString(this.aliases), Objects.toString(this.permission), Objects.toString(this.rootHelp));
    }
}
