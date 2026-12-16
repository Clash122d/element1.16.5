// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.springframework.beans.factory.config.MethodInvokingFactoryBean;
import org.springframework.beans.factory.config.RuntimeBeanReference;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class RedissonRPCClientDefinitionParser extends AbstractRedissonNamespaceDefinitionParser
{
    public RedissonRPCClientDefinitionParser(final RedissonNamespaceParserSupport helper, final RedissonNamespaceDecorator decorator) {
        super(helper, "remote-service-ref", decorator);
    }
    
    @Override
    protected void parseNested(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder, final BeanDefinition bd) {
        Class<?> apiClass;
        try {
            apiClass = Class.forName(this.helper.getAttribute(element, "api-class"));
        }
        catch (final ClassNotFoundException ex) {
            throw new IllegalArgumentException("The class [" + this.helper.getAttribute(element, "api-class") + "] specified in \"" + "api-class" + "\" attribute has not found. Please check the class path.", ex);
        }
        builder.addPropertyValue("targetObject", (Object)new RuntimeBeanReference(this.helper.getAttribute(element, "remote-service-ref")));
        builder.addPropertyValue("targetMethod", (Object)"get");
        builder.addPropertyValue("arguments", (Object)new Object[] { apiClass });
    }
    
    protected Class<?> getBeanClass(final Element element) {
        return MethodInvokingFactoryBean.class;
    }
}
