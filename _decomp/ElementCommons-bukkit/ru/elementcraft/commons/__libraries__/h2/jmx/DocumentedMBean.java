// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jmx;

import javax.management.MBeanAttributeInfo;
import javax.management.MBeanOperationInfo;
import javax.management.MBeanInfo;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import javax.management.NotCompliantMBeanException;
import java.util.Properties;
import javax.management.StandardMBean;

public class DocumentedMBean extends StandardMBean
{
    private final String interfaceName;
    private Properties resources;
    
    public <T> DocumentedMBean(final T implementation, final Class<T> mbeanInterface) throws NotCompliantMBeanException {
        super(implementation, mbeanInterface);
        this.interfaceName = implementation.getClass().getName() + "MBean";
    }
    
    private Properties getResources() {
        if (this.resources == null) {
            this.resources = new Properties();
            final String s = "/ru/elementcraft/commons/__libraries__/h2/res/javadoc.properties";
            try {
                final byte[] resource = Utils.getResource(s);
                if (resource != null) {
                    this.resources.load(new ByteArrayInputStream(resource));
                }
            }
            catch (final IOException ex) {}
        }
        return this.resources;
    }
    
    @Override
    protected String getDescription(final MBeanInfo info) {
        final String property = this.getResources().getProperty(this.interfaceName);
        return (property == null) ? super.getDescription(info) : property;
    }
    
    @Override
    protected String getDescription(final MBeanOperationInfo info) {
        final String property = this.getResources().getProperty(this.interfaceName + "." + info.getName());
        return (property == null) ? super.getDescription(info) : property;
    }
    
    @Override
    protected String getDescription(final MBeanAttributeInfo info) {
        final String property = this.getResources().getProperty(this.interfaceName + "." + (info.isIs() ? "is" : "get") + info.getName());
        return (property == null) ? super.getDescription(info) : property;
    }
    
    @Override
    protected int getImpact(final MBeanOperationInfo mBeanOperationInfo) {
        if (mBeanOperationInfo.getName().startsWith("list")) {
            return 0;
        }
        return 1;
    }
}
