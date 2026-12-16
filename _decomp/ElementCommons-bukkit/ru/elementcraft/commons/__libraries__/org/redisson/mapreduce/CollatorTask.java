// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.mapreduce;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Injector;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RInject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import java.util.concurrent.Callable;

public class CollatorTask<KOut, VOut, R> implements Callable<R>
{
    @RInject
    private RedissonClient redisson;
    private RCollator<KOut, VOut, R> collator;
    private String resultMapName;
    private Class<?> codecClass;
    private Codec codec;
    
    public CollatorTask() {
    }
    
    public CollatorTask(final RedissonClient redisson, final RCollator<KOut, VOut, R> collator, final String resultMapName, final Class<?> codecClass) {
        this.redisson = redisson;
        this.collator = collator;
        this.resultMapName = resultMapName;
        this.codecClass = codecClass;
    }
    
    @Override
    public R call() throws Exception {
        this.codec = (Codec)this.codecClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        Injector.inject(this.collator, this.redisson);
        final RMap<KOut, VOut> resultMap = this.redisson.getMap(this.resultMapName, this.codec);
        final R result = this.collator.collate(resultMap);
        resultMap.delete();
        return result;
    }
}
