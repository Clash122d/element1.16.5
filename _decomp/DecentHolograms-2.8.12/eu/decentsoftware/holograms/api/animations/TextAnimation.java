// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.animations;

import lombok.NonNull;

public abstract class TextAnimation extends Animation
{
    protected TextAnimation(@NonNull final String name, final int speed, final int pause) {
        super(name, speed, pause);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
    }
    
    protected TextAnimation(@NonNull final String name, final int speed, final int pause, final String... aliases) {
        super(name, speed, pause, aliases);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
    }
    
    public abstract String animate(@NonNull final String p0, final long p1, final String... p2);
}
