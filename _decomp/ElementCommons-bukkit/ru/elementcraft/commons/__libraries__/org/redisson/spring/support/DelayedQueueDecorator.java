// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueue;
import org.springframework.beans.factory.config.RuntimeBeanReference;
import org.springframework.util.Assert;
import org.w3c.dom.Node;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class DelayedQueueDecorator implements RedissonNamespaceDecorator
{
    private static final String DESTINATION_QUEUE_REF = "destination-queue-ref";
    
    @Override
    public void decorate(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder, final RedissonNamespaceParserSupport helper) {
        Assert.state(element.hasAttribute("destination-queue-ref"), "Illegal state. property \"destination-queue-ref\" is required in the \"" + helper.getName(element) + "\" element.");
        helper.addConstructorArgs(new RuntimeBeanReference(helper.getAttribute(element, "destination-queue-ref")), RQueue.class, builder);
    }
}
