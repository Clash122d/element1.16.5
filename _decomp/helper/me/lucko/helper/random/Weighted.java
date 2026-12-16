// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.random;

import javax.annotation.Nonnegative;

public interface Weighted
{
    public static final Weigher<? super Weighted> WEIGHER = Weighted::getWeight;
    
    @Nonnegative
    double getWeight();
}
