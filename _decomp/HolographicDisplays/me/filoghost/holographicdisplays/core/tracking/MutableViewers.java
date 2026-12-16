// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;

public class MutableViewers<T extends Viewer> implements Viewers<T>
{
    private T viewer;
    private List<T> additionalViewers;
    
    public void add(final T viewer) {
        if (this.viewer == null) {
            this.viewer = viewer;
        }
        else {
            if (this.additionalViewers == null) {
                this.additionalViewers = new ArrayList<T>();
            }
            this.additionalViewers.add(viewer);
        }
    }
    
    @Override
    public void forEach(final Consumer<? super T> action) {
        if (this.viewer != null) {
            action.accept(this.viewer);
            if (this.additionalViewers != null) {
                this.additionalViewers.forEach(action);
            }
        }
    }
}
