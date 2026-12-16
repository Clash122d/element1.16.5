// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3;

public interface BuildableComponent<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> extends Component
{
    B toBuilder();
}
