// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection;

import java.util.List;

public interface XClass extends XAnnotatedElement
{
    public static final String ACCESS_PROPERTY = "property";
    public static final String ACCESS_FIELD = "field";
    public static final String ACCESS_RECORD = "record";
    public static final Filter DEFAULT_FILTER = new Filter() {
        @Override
        public boolean returnStatic() {
            return false;
        }
        
        @Override
        public boolean returnTransient() {
            return false;
        }
    };
    
    String getName();
    
    XClass getSuperclass();
    
    XAnnotatedElement getContainingElement();
    
    XClass[] getInterfaces();
    
    boolean isInterface();
    
    boolean isAbstract();
    
    boolean isPrimitive();
    
    boolean isEnum();
    
    boolean isAssignableFrom(final XClass p0);
    
    List<XProperty> getDeclaredProperties(final String p0);
    
    List<XProperty> getDeclaredProperties(final String p0, final Filter p1);
    
    List<XMethod> getDeclaredMethods();
}
