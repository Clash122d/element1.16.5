// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.placeholder;

import java.util.Collection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import java.util.List;
import com.google.common.collect.ImmutableList;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholder;

public class AnimationPlaceholder implements GlobalPlaceholder
{
    private final int refreshIntervalTicks;
    private final ImmutableList<String> frames;
    private int currentIndex;
    
    public AnimationPlaceholder(final int refreshIntervalTicks, final List<String> frames) {
        Preconditions.notEmpty(frames, "frames");
        this.refreshIntervalTicks = refreshIntervalTicks;
        this.frames = (ImmutableList<String>)ImmutableList.copyOf((Collection)frames);
    }
    
    @Override
    public int getRefreshIntervalTicks() {
        return this.refreshIntervalTicks;
    }
    
    @Override
    public String getReplacement(final String argument) {
        final String result = (String)this.frames.get(this.currentIndex);
        ++this.currentIndex;
        if (this.currentIndex >= this.frames.size()) {
            this.currentIndex = 0;
        }
        return result;
    }
}
