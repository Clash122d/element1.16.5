// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description;

import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface CommandDescription extends Describable
{
    default CommandDescription empty() {
        return CommandDescriptionImpl.of(Description.empty(), Description.empty());
    }
    
    default CommandDescription commandDescription(final Description description, final Description verboseDescription) {
        return CommandDescriptionImpl.of(description, verboseDescription);
    }
    
    default CommandDescription commandDescription(final Description description) {
        return CommandDescriptionImpl.of(description, description);
    }
    
    default CommandDescription commandDescription(final String description, final String verboseDescription) {
        return CommandDescriptionImpl.of(Description.of(description), Description.of(verboseDescription));
    }
    
    default CommandDescription commandDescription(final String description) {
        return CommandDescriptionImpl.of(Description.of(description), Description.of(description));
    }
    
    Description description();
    
    Description verboseDescription();
    
    default boolean isEmpty() {
        return this.description().equals(Description.empty());
    }
}
