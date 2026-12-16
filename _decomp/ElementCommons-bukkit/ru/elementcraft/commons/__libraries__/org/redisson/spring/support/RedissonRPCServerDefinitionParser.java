// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import ru.elementcraft.commons.__libraries__.org.redisson.spring.misc.BeanMethodInvoker;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.beans.factory.support.ManagedList;
import org.springframework.beans.factory.config.RuntimeBeanReference;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class RedissonRPCServerDefinitionParser extends AbstractRedissonNamespaceDefinitionParser
{
    public RedissonRPCServerDefinitionParser(final RedissonNamespaceParserSupport helper) {
        super(helper, "remote-service-ref");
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
        builder.addPropertyValue("targetMethod", (Object)"register");
        final ManagedList args = new ManagedList();
        args.add((Object)apiClass);
        args.add((Object)new RuntimeBeanReference(this.helper.getAttribute(element, "bean")));
        String workers = null;
        if (this.helper.hasAttribute(element, "concurrent-workers")) {
            workers = this.helper.getAttribute(element, "concurrent-workers");
        }
        if (StringUtils.hasText(workers)) {
            args.add((Object)Integer.parseInt(workers));
        }
        if (this.helper.hasAttribute(element, "executor-ref")) {
            Assert.state(this.helper.hasAttribute(element, "concurrent-workers"), "The \"concurrent-workers\" attribute in \"rpc-server\" element is required when \"executor-ref\" attribute is specified.");
            args.add((Object)new RuntimeBeanReference(this.helper.getAttribute(element, "executor-ref")));
        }
        builder.addPropertyValue("arguments", (Object)args);
    }
    
    protected Class<?> getBeanClass(final Element element) {
        return BeanMethodInvoker.class;
    }
}
