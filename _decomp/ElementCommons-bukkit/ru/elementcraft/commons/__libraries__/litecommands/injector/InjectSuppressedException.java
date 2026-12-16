// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.injector;

import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class InjectSuppressedException extends InjectException
{
    private final List<Throwable> causes;
    
    public InjectSuppressedException(final List<? extends Throwable> causes) {
        this.causes = new ArrayList<Throwable>(causes);
        for (final Throwable cause : causes) {
            this.addSuppressed(cause);
        }
    }
    
    public InjectSuppressedException(final String message, final List<? extends Throwable> causes) {
        super(message);
        this.causes = new ArrayList<Throwable>(causes);
        for (final Throwable cause : causes) {
            this.addSuppressed(cause);
        }
    }
    
    @NotNull
    public List<Throwable> getCauses() {
        return this.causes;
    }
}
