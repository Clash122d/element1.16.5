// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.statefull;

public interface State<H extends StateHolder<H, S>, S extends State<H, S>>
{
    void onEnable(final H p0);
    
    void onDisable(final H p0);
}
