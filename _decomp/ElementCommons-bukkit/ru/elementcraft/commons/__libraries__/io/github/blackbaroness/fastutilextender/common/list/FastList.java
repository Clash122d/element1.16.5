// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.ShortListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.ObjectListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.LongListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.IntListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.FloatListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.DoubleListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.CharListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.ByteListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.BooleanListFactory;

public final class FastList
{
    public static final BooleanListFactory booleans;
    public static final ByteListFactory bytes;
    public static final CharListFactory chars;
    public static final DoubleListFactory doubles;
    public static final FloatListFactory floats;
    public static final IntListFactory ints;
    public static final LongListFactory longs;
    public static final ObjectListFactory objects;
    public static final ShortListFactory shorts;
    
    private FastList() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        booleans = new BooleanListFactory();
        bytes = new ByteListFactory();
        chars = new CharListFactory();
        doubles = new DoubleListFactory();
        floats = new FloatListFactory();
        ints = new IntListFactory();
        longs = new LongListFactory();
        objects = new ObjectListFactory();
        shorts = new ShortListFactory();
    }
}
