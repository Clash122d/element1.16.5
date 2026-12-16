// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import java.util.function.Consumer;
import java.util.Collection;

public class DelegateViewers<T extends Viewer> implements Viewers<T>
{
    private final Collection<T> viewers;
    
    public DelegateViewers(final Collection<T> viewers) {
        this.viewers = viewers;
    }
    
    @Override
    public void forEach(final Consumer<? super T> action) {
        this.viewers.forEach(action);
    }
}
