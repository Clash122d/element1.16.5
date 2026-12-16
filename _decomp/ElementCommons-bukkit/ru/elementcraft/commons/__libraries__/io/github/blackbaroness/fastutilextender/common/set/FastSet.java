// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.ShortSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.ObjectSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.LongSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.IntSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.FloatSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.DoubleSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.CharSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.ByteSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.BooleanSetFactory;

public final class FastSet
{
    public static final BooleanSetFactory booleans;
    public static final ByteSetFactory bytes;
    public static final CharSetFactory chars;
    public static final DoubleSetFactory doubles;
    public static final FloatSetFactory floats;
    public static final IntSetFactory ints;
    public static final LongSetFactory longs;
    public static final ObjectSetFactory objects;
    public static final ShortSetFactory shorts;
    
    private FastSet() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        booleans = new BooleanSetFactory();
        bytes = new ByteSetFactory();
        chars = new CharSetFactory();
        doubles = new DoubleSetFactory();
        floats = new FloatSetFactory();
        ints = new IntSetFactory();
        longs = new LongSetFactory();
        objects = new ObjectSetFactory();
        shorts = new ShortSetFactory();
    }
}
