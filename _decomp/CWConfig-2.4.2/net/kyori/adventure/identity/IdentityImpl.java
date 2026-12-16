// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.identity;

import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import java.util.UUID;
import net.kyori.examination.Examinable;

final class IdentityImpl implements Examinable, Identity
{
    private final UUID uuid;
    
    IdentityImpl(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Override
    public UUID uuid() {
        return this.uuid;
    }
    
    @Override
    public String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Identity)) {
            return false;
        }
        final Identity that = (Identity)other;
        return this.uuid.equals(that.uuid());
    }
    
    @Override
    public int hashCode() {
        return this.uuid.hashCode();
    }
}
