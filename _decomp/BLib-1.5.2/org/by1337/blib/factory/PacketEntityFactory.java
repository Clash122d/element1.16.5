// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.factory;

import org.by1337.blib.world.entity.PacketEntity;
import org.by1337.blib.world.BLocation;

@Deprecated(forRemoval = true)
public interface PacketEntityFactory
{
     <T extends PacketEntity> T create(final BLocation p0, final Class<T> p1);
}
