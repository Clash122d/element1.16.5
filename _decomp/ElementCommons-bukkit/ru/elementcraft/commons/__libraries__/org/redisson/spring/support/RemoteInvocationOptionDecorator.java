// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.springframework.beans.factory.parsing.BeanComponentDefinition;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RemoteInvocationOptions;
import org.springframework.beans.PropertyValue;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.beans.factory.config.RuntimeBeanReference;
import java.util.Collection;
import java.util.Arrays;
import org.springframework.beans.factory.support.ManagedList;
import java.util.ArrayList;
import org.springframework.util.Assert;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class RemoteInvocationOptionDecorator implements RedissonNamespaceDecorator
{
    @Override
    public void decorate(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder, final RedissonNamespaceParserSupport helper) {
        if (helper.hasElement(element, "remote-invocation-options")) {
            final Element options = helper.getSingleElement(element, "remote-invocation-options");
            final String optionBeanId = this.invokeOptions(options, parserContext, helper);
            if (helper.hasElement(element, "remote-no-ack")) {
                helper.invoker(optionBeanId, "noAck", null, parserContext);
            }
            if (helper.hasElement(element, "remote-ack")) {
                final Element remoteAck = helper.getSingleElement(element, "remote-ack");
                Assert.state(helper.hasAttribute(remoteAck, "within"), "Missing \"within\" attribute in \"remote-ack\" element.");
                final ArrayList args = new ArrayList(2);
                args.add(helper.getAttribute(remoteAck, "within"));
                if (helper.hasAttribute(remoteAck, "time-unit")) {
                    args.add(helper.getAttribute(remoteAck, "time-unit"));
                }
                helper.invoker(optionBeanId, "expectAckWithin", args.toArray(), parserContext);
            }
            if (helper.hasElement(element, "remote-no-result")) {
                helper.invoker(optionBeanId, "noResult", null, parserContext);
            }
            if (helper.hasElement(element, "remote-result")) {
                final Element remoteResult = helper.getSingleElement(element, "remote-result");
                Assert.state(helper.hasAttribute(remoteResult, "within"), "Missing \"within\" attribute in \"remote-result\" element.");
                final ArrayList args = new ArrayList(2);
                args.add(helper.getAttribute(remoteResult, "within"));
                if (helper.hasAttribute(remoteResult, "time-unit")) {
                    args.add(helper.getAttribute(remoteResult, "time-unit"));
                }
                helper.invoker(optionBeanId, "expectResultWithin", args.toArray(), parserContext);
            }
            final MutablePropertyValues properties = builder.getRawBeanDefinition().getPropertyValues();
            final PropertyValue propertyValue = properties.getPropertyValue("arguments");
            final ManagedList<Object> args2 = (ManagedList<Object>)new ManagedList();
            args2.addAll((Collection)Arrays.asList((Object[])propertyValue.getValue()));
            args2.add((Object)new RuntimeBeanReference(optionBeanId));
            properties.removePropertyValue("arguments");
            properties.addPropertyValue("arguments", (Object)args2);
        }
    }
    
    private String invokeOptions(final Element element, final ParserContext parserContext, final RedissonNamespaceParserSupport helper) {
        final BeanComponentDefinition defaultOption = helper.factoryInvoker(element, RemoteInvocationOptions.class, "defaults", null, parserContext);
        return defaultOption.getName();
    }
}
