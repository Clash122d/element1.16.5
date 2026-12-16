// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.identity;

import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.UUID;
import net.kyori.examination.Examinable;

public interface Identity extends Examinable
{
    default Identity nil() {
        return Identities.NIL;
    }
    
    default Identity identity(final UUID uuid) {
        if (uuid.equals(Identities.NIL.uuid())) {
            return Identities.NIL;
        }
        return new IdentityImpl(uuid);
    }
    
    UUID uuid();
    
    default Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("uuid", this.uuid()));
    }
}
