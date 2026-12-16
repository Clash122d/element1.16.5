// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.misc.RandomXoshiro256PlusPlus;
import io.netty.buffer.ByteBufUtil;
import java.util.Random;

public class RandomIdGenerator implements IdGenerator
{
    private static final Random RANDOM;
    
    @Override
    public String generateId() {
        final byte[] id = new byte[16];
        RandomIdGenerator.RANDOM.nextBytes(id);
        return ByteBufUtil.hexDump(id);
    }
    
    static {
        RANDOM = RandomXoshiro256PlusPlus.create();
    }
}
