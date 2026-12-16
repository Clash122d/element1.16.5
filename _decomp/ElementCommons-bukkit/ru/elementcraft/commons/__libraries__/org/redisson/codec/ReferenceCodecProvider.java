// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RObjectField;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.REntity;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface ReferenceCodecProvider
{
     <T extends Codec> T getCodec(final Class<T> p0);
    
     <T extends Codec> T getCodec(final REntity p0, final Class<?> p1, final Config p2);
    
     <T extends Codec, K extends RObject> T getCodec(final RObjectField p0, final Class<?> p1, final Class<K> p2, final String p3, final Config p4);
    
     <T extends Codec> void registerCodec(final Class<T> p0, final T p1);
}
