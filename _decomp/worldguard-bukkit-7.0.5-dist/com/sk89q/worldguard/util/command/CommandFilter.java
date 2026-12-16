// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.command;

import java.util.Arrays;
import java.util.HashSet;
import com.google.common.base.Preconditions;
import java.util.Set;
import java.util.Iterator;
import javax.annotation.Nullable;
import java.util.Collection;
import com.google.common.base.Predicate;

public class CommandFilter implements Predicate<String>
{
    @Nullable
    private final Collection<String> permitted;
    @Nullable
    private final Collection<String> denied;
    
    public CommandFilter(@Nullable final Collection<String> permitted, @Nullable final Collection<String> denied) {
        this.permitted = permitted;
        this.denied = denied;
    }
    
    public boolean apply(String command) {
        command = command.toLowerCase().replaceAll("^/([^ :]*:)?", "/");
        String result = "";
        final String[] usedParts = command.split("\\s+");
        Label_0141: {
            if (this.denied != null) {
                for (final String deniedCommand : this.denied) {
                    final String[] deniedParts = deniedCommand.split("\\s+");
                    for (int i = 0; i < deniedParts.length && i < usedParts.length; ++i) {
                        if (!deniedParts[i].equalsIgnoreCase(usedParts[i])) {
                            break;
                        }
                        if (i + 1 == deniedParts.length) {
                            result = deniedCommand;
                            break Label_0141;
                        }
                        if (i + 1 == usedParts.length) {
                            break;
                        }
                    }
                }
            }
        }
        Label_0267: {
            if (this.permitted != null) {
                for (final String permittedCommand : this.permitted) {
                    final String[] permittedParts = permittedCommand.split("\\s+");
                    for (int i = 0; i < permittedParts.length && i < usedParts.length; ++i) {
                        if (!permittedParts[i].equalsIgnoreCase(usedParts[i])) {
                            result = command;
                            break;
                        }
                        if (i + 1 == permittedParts.length) {
                            result = "";
                            break Label_0267;
                        }
                        if (i + 1 == usedParts.length) {
                            result = command;
                            break;
                        }
                    }
                }
            }
        }
        return result.isEmpty();
    }
    
    public static class Builder
    {
        private Set<String> permitted;
        private Set<String> denied;
        
        public Builder permit(final String... rules) {
            Preconditions.checkNotNull((Object)rules);
            if (this.permitted == null) {
                this.permitted = new HashSet<String>();
            }
            this.permitted.addAll(Arrays.asList(rules));
            return this;
        }
        
        public Builder deny(final String... rules) {
            Preconditions.checkNotNull((Object)rules);
            if (this.denied == null) {
                this.denied = new HashSet<String>();
            }
            this.denied.addAll(Arrays.asList(rules));
            return this;
        }
        
        public CommandFilter build() {
            return new CommandFilter((this.permitted != null) ? new HashSet<String>(this.permitted) : null, (this.denied != null) ? new HashSet<String>(this.denied) : null);
        }
    }
}
