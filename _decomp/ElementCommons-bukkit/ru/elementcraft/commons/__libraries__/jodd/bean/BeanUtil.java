// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.bean;

public interface BeanUtil
{
    public static final BeanUtil pojo = new BeanUtilBean();
    public static final BeanUtil declared = new BeanUtilBean().declared(true);
    public static final BeanUtil silent = new BeanUtilBean().silent(true);
    public static final BeanUtil forced = new BeanUtilBean().forced(true);
    public static final BeanUtil declaredSilent = new BeanUtilBean().declared(true).silent(true);
    public static final BeanUtil declaredForced = new BeanUtilBean().declared(true).forced(true);
    public static final BeanUtil declaredForcedSilent = new BeanUtilBean().declared(true).forced(true).silent(true);
    public static final BeanUtil forcedSilent = new BeanUtilBean().forced(true).silent(true);
    
    void setProperty(final Object p0, final String p1, final Object p2);
    
    void setIndexProperty(final Object p0, final String p1, final int p2, final Object p3);
    
    void setSimpleProperty(final Object p0, final String p1, final Object p2);
    
     <T> T getProperty(final Object p0, final String p1);
    
     <T> T getIndexProperty(final Object p0, final String p1, final int p2);
    
     <T> T getSimpleProperty(final Object p0, final String p1);
    
    boolean hasProperty(final Object p0, final String p1);
    
    boolean hasRootProperty(final Object p0, final String p1);
    
    boolean hasSimpleProperty(final Object p0, final String p1);
    
    Class<?> getPropertyType(final Object p0, final String p1);
    
    String extractThisReference(final String p0);
}
