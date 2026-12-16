// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.springframework.beans.factory.config.MethodInvokingFactoryBean;
import org.springframework.beans.factory.support.ManagedList;
import org.springframework.beans.factory.config.RuntimeBeanReference;
import org.springframework.util.Assert;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class RedissonLiveObjectDefinitionParser extends AbstractRedissonNamespaceDefinitionParser
{
    public RedissonLiveObjectDefinitionParser(final RedissonNamespaceParserSupport helper) {
        super(helper, "live-object-service-ref");
    }
    
    @Override
    protected void parseNested(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder, final BeanDefinition bd) {
        Class<?> apiClass;
        try {
            apiClass = Class.forName(this.helper.getAttribute(element, "class"));
        }
        catch (final ClassNotFoundException ex) {
            throw new IllegalArgumentException("The class [" + this.helper.getAttribute(element, "class") + "] specified in \"api-class\" attribute has not found. Please check the class path.", ex);
        }
        Assert.state(this.helper.hasAttribute(element, "object-id") || this.helper.hasAttribute(element, "object-id-ref"), "One of \"object-id\" or \"object-id-ref\" attribute is required in the \"live-object\" element.");
        builder.addPropertyValue("targetObject", (Object)new RuntimeBeanReference(this.helper.getAttribute(element, "live-object-service-ref")));
        builder.addPropertyValue("targetMethod", (Object)"get");
        final ManagedList args = new ManagedList();
        args.add((Object)apiClass);
        if (this.helper.hasAttribute(element, "object-id")) {
            args.add((Object)this.helper.getAttribute(element, "object-id"));
        }
        if (this.helper.hasAttribute(element, "object-id-ref")) {
            args.add((Object)new RuntimeBeanReference(this.helper.getAttribute(element, "object-id-ref")));
        }
        builder.addPropertyValue("arguments", (Object)args);
    }
    
    protected Class<?> getBeanClass(final Element element) {
        return MethodInvokingFactoryBean.class;
    }
}
