// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.guice;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.ShortSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.ObjectSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.LongSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.IntSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.FloatSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.DoubleSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.CharSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.ByteSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.BooleanSetFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.ShortListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.ObjectListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.LongListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.IntListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.FloatListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.DoubleListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.CharListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.ByteListFactory;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.FastList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl.BooleanListFactory;
import ru.elementcraft.commons.__libraries__.com.google.inject.AbstractModule;

public class FastUtilExtenderFactoriesModule extends AbstractModule
{
    @Override
    protected void configure() {
        this.bind(BooleanListFactory.class).toInstance(FastList.booleans);
        this.bind(ByteListFactory.class).toInstance(FastList.bytes);
        this.bind(CharListFactory.class).toInstance(FastList.chars);
        this.bind(DoubleListFactory.class).toInstance(FastList.doubles);
        this.bind(FloatListFactory.class).toInstance(FastList.floats);
        this.bind(IntListFactory.class).toInstance(FastList.ints);
        this.bind(LongListFactory.class).toInstance(FastList.longs);
        this.bind(ObjectListFactory.class).toInstance(FastList.objects);
        this.bind(ShortListFactory.class).toInstance(FastList.shorts);
        this.bind(BooleanSetFactory.class).toInstance(FastSet.booleans);
        this.bind(ByteSetFactory.class).toInstance(FastSet.bytes);
        this.bind(CharSetFactory.class).toInstance(FastSet.chars);
        this.bind(DoubleSetFactory.class).toInstance(FastSet.doubles);
        this.bind(FloatSetFactory.class).toInstance(FastSet.floats);
        this.bind(IntSetFactory.class).toInstance(FastSet.ints);
        this.bind(LongSetFactory.class).toInstance(FastSet.longs);
        this.bind(ObjectSetFactory.class).toInstance(FastSet.objects);
        this.bind(ShortSetFactory.class).toInstance(FastSet.shorts);
    }
}
