// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer;

import com.sk89q.worldedit.util.formatting.text.Component;

public interface ComponentSerializer<I extends Component, O extends Component, R>
{
    O deserialize(final R input);
    
    R serialize(final I component);
}
