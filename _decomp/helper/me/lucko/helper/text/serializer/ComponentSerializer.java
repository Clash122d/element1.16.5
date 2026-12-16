// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.serializer;

import me.lucko.helper.text.Component;

public interface ComponentSerializer<I extends Component, O extends Component, R>
{
    O deserialize(final R input);
    
    R serialize(final I component);
}
