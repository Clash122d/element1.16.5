// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.mapreduce;

import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RInject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import java.io.Serializable;

public abstract class BaseMapperTask<KOut, VOut> implements Runnable, Serializable
{
    private static final long serialVersionUID = 6224632826989873592L;
    @RInject
    protected RedissonClient redisson;
    protected Class<?> objectClass;
    protected List<String> objectNames;
    protected Class<?> objectCodecClass;
    protected int workersAmount;
    protected String collectorMapName;
    protected long timeout;
    
    public BaseMapperTask() {
        this.objectNames = new ArrayList<String>();
    }
    
    public BaseMapperTask(final Class<?> objectClass, final Class<?> objectCodecClass) {
        this.objectNames = new ArrayList<String>();
        this.objectClass = objectClass;
        this.objectCodecClass = objectCodecClass;
    }
    
    public void addObjectName(final String objectName) {
        this.objectNames.add(objectName);
    }
    
    public void clearObjectNames() {
        this.objectNames.clear();
    }
    
    public void setTimeout(final long timeout) {
        this.timeout = timeout;
    }
    
    public void setWorkersAmount(final int workersAmount) {
        this.workersAmount = workersAmount;
    }
    
    public void setCollectorMapName(final String collatorMapName) {
        this.collectorMapName = collatorMapName;
    }
}
