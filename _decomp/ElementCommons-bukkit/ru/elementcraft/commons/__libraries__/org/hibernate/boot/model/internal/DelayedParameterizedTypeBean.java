// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.BootLogging;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.ParameterizedType;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;

public class DelayedParameterizedTypeBean<T> implements ManagedBean<T>
{
    private final ManagedBean<T> underlyingBean;
    private final Properties properties;
    private T instance;
    
    public DelayedParameterizedTypeBean(final ManagedBean<T> underlyingBean, final Properties properties) {
        assert ParameterizedType.class.isAssignableFrom(underlyingBean.getBeanClass());
        this.underlyingBean = underlyingBean;
        this.properties = properties;
    }
    
    @Override
    public Class<T> getBeanClass() {
        return this.underlyingBean.getBeanClass();
    }
    
    @Override
    public T getBeanInstance() {
        if (this.instance == null) {
            this.instance = this.underlyingBean.getBeanInstance();
            ((ParameterizedType)this.instance).setParameterValues(this.properties);
        }
        return this.instance;
    }
    
    public static <T> ManagedBean<T> delayedConfigBean(final String role, final ManagedBean<T> bean, final Properties properties) {
        if (CollectionHelper.isNotEmpty(properties)) {
            if (ParameterizedType.class.isAssignableFrom(bean.getBeanClass())) {
                return new DelayedParameterizedTypeBean<T>(bean, properties);
            }
            BootLogging.BOOT_LOGGER.debugf("`@CollectionType` (%s) specified parameters, but the implementation does not implement `%s` which is used to inject them - `%s`", role, ParameterizedType.class.getName(), bean.getBeanClass().getName());
        }
        return bean;
    }
}
