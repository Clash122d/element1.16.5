// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import java.util.Objects;

public final class SRRegisterPayload<T>
{
    private final SRCommandMeta meta;
    private final CommandExecutor<T> executor;
    
    public SRRegisterPayload(final SRCommandMeta meta, final CommandExecutor<T> executor) {
        this.meta = meta;
        this.executor = executor;
    }
    
    public SRCommandMeta meta() {
        return this.meta;
    }
    
    public CommandExecutor<T> executor() {
        return this.executor;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SRRegisterPayload)) {
            return false;
        }
        final SRRegisterPayload srRegisterPayload = (SRRegisterPayload)o;
        return Objects.equals(this.meta, srRegisterPayload.meta) && Objects.equals(this.executor, srRegisterPayload.executor);
    }
    
    @Override
    public int hashCode() {
        return (0 * 31 + Objects.hashCode(this.meta)) * 31 + Objects.hashCode(this.executor);
    }
    
    @Override
    public String toString() {
        return String.format("%s[meta=%s, executor=%s]", this.getClass().getSimpleName(), Objects.toString(this.meta), Objects.toString(this.executor));
    }
}
