// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.modules;

import java.lang.reflect.Method;
import java.lang.reflect.Field;
import lonelibs.com.alibaba.fastjson2.codec.FieldInfo;
import lonelibs.com.alibaba.fastjson2.codec.BeanInfo;

public interface ObjectWriterAnnotationProcessor
{
    default void getBeanInfo(final BeanInfo beanInfo, final Class objectClass) {
    }
    
    default void getFieldInfo(final BeanInfo beanInfo, final FieldInfo fieldInfo, final Class objectType, final Field field) {
    }
    
    default void getFieldInfo(final BeanInfo beanInfo, final FieldInfo fieldInfo, final Class objectType, final Method method) {
    }
}
