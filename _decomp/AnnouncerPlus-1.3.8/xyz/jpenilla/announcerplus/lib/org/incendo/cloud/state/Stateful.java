// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.state;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface Stateful<S extends State>
{
    S state();
    
    boolean transitionIfPossible(final S in, final S out);
    
    default void requireState(final S expected) {
        if (this.state().equals(expected)) {
            return;
        }
        throw new IllegalStateException(String.format("This operation requires the command manager to be in state '%s', but it is in '%s'", expected, this.state()));
    }
    
    default void transitionOrThrow(final S in, final S out) {
        if (this.transitionIfPossible(in, out)) {
            return;
        }
        throw new IllegalStateException(String.format("The current state is '%s' but we expected a state of '%s' or '%s'", this.state(), in, out));
    }
}
