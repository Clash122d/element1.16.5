// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import net.skinsrestorer.shared.subjects.SRCommandSender;

public abstract class ContextWrapper
{
    private final SRCommandSender source;
    
    public abstract <T> T getArgument(final String name, final Class<T> clazz);
    
    public SRCommandSender getSource() {
        return this.source;
    }
    
    public ContextWrapper(final SRCommandSender source) {
        this.source = source;
    }
}
