// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.setting;

public interface Setting<V extends State>
{
    int ordinal();
    
    V defaultState();
    
    public interface State
    {
        int ordinal();
    }
}
