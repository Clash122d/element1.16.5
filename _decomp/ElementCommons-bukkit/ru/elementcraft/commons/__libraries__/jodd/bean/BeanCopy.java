// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.bean;

import java.util.Map;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class BeanCopy
{
    private final Object source;
    private Object destination;
    private boolean forced;
    private boolean declared;
    private boolean isTargetMap;
    private Predicate<String> filter;
    private BiPredicate<String, Object> filter2;
    private boolean includeFields;
    
    public BeanCopy(final Object source, final Object destination) {
        this.source = source;
        this.destination = destination;
        this.isTargetMap = (destination instanceof Map);
    }
    
    private BeanCopy(final Object source) {
        this.source = source;
    }
    
    public static BeanCopy from(final Object source) {
        return new BeanCopy(source);
    }
    
    public BeanCopy to(final Object destination) {
        this.destination = destination;
        this.isTargetMap = (destination instanceof Map);
        return this;
    }
    
    public BeanCopy declared(final boolean declared) {
        this.declared = declared;
        return this;
    }
    
    public BeanCopy forced(final boolean forced) {
        this.forced = forced;
        return this;
    }
    
    public BeanCopy filter(final Predicate<String> filter) {
        this.filter = filter;
        return this;
    }
    
    public BeanCopy filter(final BiPredicate<String, Object> filter) {
        this.filter2 = filter;
        return this;
    }
    
    public BeanCopy includeFields(final boolean includeFields) {
        this.includeFields = includeFields;
        return this;
    }
    
    public void copy() {
        final BeanUtil beanUtil = new BeanUtilBean().declared(this.declared).forced(this.forced).silent(true);
        new BeanVisitor(this.source).declared(this.declared).includeFields(this.includeFields).visit((name, value) -> {
            if (this.isTargetMap) {
                name = "[" + name + "]";
            }
            if (this.filter == null || this.filter.test(name)) {
                if (this.filter2 == null || this.filter2.test(name, value)) {
                    beanUtil.setProperty(this.destination, name, value);
                }
            }
        });
    }
}
