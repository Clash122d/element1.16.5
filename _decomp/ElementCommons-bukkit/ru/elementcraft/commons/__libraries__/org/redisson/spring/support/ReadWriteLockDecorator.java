// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.w3c.dom.NodeList;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class ReadWriteLockDecorator implements RedissonNamespaceDecorator
{
    @Override
    public void decorate(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder, final RedissonNamespaceParserSupport helper) {
        this.parseNested(element, "read-lock", parserContext, builder, helper);
        this.parseNested(element, "write-lock", parserContext, builder, helper);
    }
    
    private void parseNested(final Element element, final String eltType, final ParserContext parserContext, final BeanDefinitionBuilder builder, final RedissonNamespaceParserSupport helper) {
        final NodeList list = element.getElementsByTagNameNS("http://redisson.org/schema/redisson", eltType);
        if (list.getLength() == 1) {
            final Element elt = (Element)list.item(0);
            helper.setAttribute(elt, "read-write-lock-ref", helper.getAttribute(element, "id"));
            parserContext.getDelegate().parseCustomElement(elt, (BeanDefinition)builder.getRawBeanDefinition());
        }
    }
}
