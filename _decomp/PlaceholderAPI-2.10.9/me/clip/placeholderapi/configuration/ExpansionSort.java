// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.configuration;

import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.expansion.cloud.CloudExpansion;
import java.util.Comparator;

public enum ExpansionSort implements Comparator<CloudExpansion>
{
    NAME(Comparator.comparing((Function<? super CloudExpansion, ? extends Comparable>)CloudExpansion::getName)), 
    AUTHOR(Comparator.comparing((Function<? super CloudExpansion, ? extends Comparable>)CloudExpansion::getAuthor)), 
    LATEST(Comparator.comparing((Function<? super CloudExpansion, ? extends Comparable>)CloudExpansion::getLastUpdate).reversed());
    
    @NotNull
    private final Comparator<CloudExpansion> comparator;
    
    private ExpansionSort(final Comparator<CloudExpansion> comparator) {
        this.comparator = comparator;
    }
    
    @Override
    public final int compare(final CloudExpansion expansion1, final CloudExpansion expansion2) {
        return this.comparator.compare(expansion1, expansion2);
    }
}
