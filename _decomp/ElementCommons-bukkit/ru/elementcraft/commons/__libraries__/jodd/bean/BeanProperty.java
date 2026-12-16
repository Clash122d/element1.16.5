// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.bean;

import ru.elementcraft.commons.__libraries__.jodd.introspector.Setter;
import ru.elementcraft.commons.__libraries__.jodd.introspector.Getter;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.jodd.introspector.PropertyDescriptor;
import ru.elementcraft.commons.__libraries__.jodd.introspector.ClassDescriptor;
import ru.elementcraft.commons.__libraries__.jodd.introspector.ClassIntrospector;

public class BeanProperty
{
    final String fullName;
    final ClassIntrospector introspector;
    Object bean;
    private Object lastBean;
    private ClassDescriptor cd;
    String name;
    boolean last;
    boolean first;
    String indexString;
    final boolean isForced;
    String lastName;
    private boolean updateProperty;
    private PropertyDescriptor propertyDescriptor;
    private PropertyDescriptor lastPropertyDescriptor;
    String index;
    
    BeanProperty(final BeanUtilBean beanUtilBean, final Object bean, final String propertyName, final boolean isSet) {
        this.updateProperty = true;
        this.introspector = beanUtilBean.introspector;
        this.setName(propertyName);
        this.updateBean(bean);
        this.last = true;
        this.first = true;
        this.fullName = bean.getClass().getSimpleName() + '#' + propertyName;
        this.isForced = (isSet && beanUtilBean.isForced);
    }
    
    public void setName(final String name) {
        this.lastName = this.name;
        this.name = name;
        this.updateProperty = true;
    }
    
    private void setBean(final Object bean) {
        this.lastBean = this.bean;
        this.bean = bean;
        this.cd = ((bean == null) ? null : this.introspector.lookup(bean.getClass()));
        this.first = false;
        this.updateProperty = true;
    }
    
    public void updateBean(final Object bean) {
        this.setBean(bean);
        if (this.cd != null && this.cd.isSupplier()) {
            final Object newBean = ((Supplier)this.bean).get();
            this.setBean(newBean);
        }
        else {
            this.lastBean = null;
        }
    }
    
    public void updateBeanClassFromProperty() {
        final Class<?> c = this.propertyDescriptor.getType();
        this.setBean(null);
        this.cd = this.introspector.lookup(c);
    }
    
    public boolean isExistingParentNull() {
        return this.lastPropertyDescriptor != null && this.lastBean == null;
    }
    
    public boolean currentPropertyExistOnParent(final boolean declared) {
        PropertyDescriptor pd = this.propertyDescriptor;
        if (pd == null) {
            final ClassDescriptor lastClassDescriptor = this.lastPropertyDescriptor.getClassDescriptor();
            pd = lastClassDescriptor.getPropertyDescriptor(this.lastName, declared);
            final ClassDescriptor cs = this.introspector.lookup(pd.getType());
            pd = cs.getPropertyDescriptor(this.name, declared);
        }
        return pd != null;
    }
    
    private void loadPropertyDescriptor() {
        if (this.updateProperty) {
            this.lastPropertyDescriptor = this.propertyDescriptor;
            if (this.cd == null) {
                this.propertyDescriptor = null;
            }
            else {
                this.propertyDescriptor = this.cd.getPropertyDescriptor(this.name, true);
            }
            this.updateProperty = false;
        }
    }
    
    public Getter getGetter(final boolean declared) {
        this.loadPropertyDescriptor();
        return (this.propertyDescriptor != null) ? this.propertyDescriptor.getGetter(declared) : null;
    }
    
    public Setter getSetter(final boolean declared) {
        this.loadPropertyDescriptor();
        return (this.propertyDescriptor != null) ? this.propertyDescriptor.getSetter(declared) : null;
    }
    
    public boolean isMap() {
        return this.cd != null && this.cd.isMap();
    }
    
    @Override
    public String toString() {
        return this.fullName + " (" + ((this.bean != null) ? this.bean.getClass().getSimpleName() : "?") + '#' + this.name + ')';
    }
}
