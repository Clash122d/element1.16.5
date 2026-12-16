// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc;

import ru.elementcraft.commons.__libraries__.jodd.bean.BeanUtil;
import ru.elementcraft.commons.__libraries__.jodd.bean.BeanVisitor;
import ru.elementcraft.commons.__libraries__.jodd.bean.BeanUtilBean;
import java.util.List;

public final class AdvBeanCopy
{
    private final Object source;
    private final Object destination;
    
    public AdvBeanCopy(final Object source, final Object destination) {
        this.source = source;
        this.destination = destination;
    }
    
    public void copy(final List<String> excludedFields) {
        final BeanUtil beanUtil = new BeanUtilBean();
        new BeanVisitor(this.source).ignoreNulls(true).visit((name, value) -> {
            if (!excludedFields.contains(name)) {
                beanUtil.setProperty(this.destination, name, value);
            }
        });
    }
}
