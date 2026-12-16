// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.w3c.dom.NodeList;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.util.StringUtils;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class RedissonNestedElementAwareDecorator implements RedissonNamespaceDecorator
{
    private final String[] nestedElements;
    private final String referenceAttribute;
    
    public RedissonNestedElementAwareDecorator(final String[] nestedElements, final String referenceAttribute) {
        this.nestedElements = nestedElements;
        this.referenceAttribute = referenceAttribute;
    }
    
    @Override
    public void decorate(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder, final RedissonNamespaceParserSupport helper) {
        for (final String nestedElement : this.nestedElements) {
            this.parseNested(element, nestedElement, parserContext, builder, helper);
        }
    }
    
    private void parseNested(final Element element, final String eltType, final ParserContext parserContext, final BeanDefinitionBuilder builder, final RedissonNamespaceParserSupport helper) {
        final NodeList list = element.getElementsByTagNameNS("http://redisson.org/schema/redisson", eltType);
        if (list.getLength() == 1) {
            final Element elt = (Element)list.item(0);
            if (StringUtils.hasText(this.referenceAttribute)) {
                helper.setAttribute(elt, this.referenceAttribute, helper.getAttribute(element, "id"));
                helper.setAttribute(elt, "redisson-ref", helper.getAttribute(element, "redisson-ref"));
            }
            parserContext.getDelegate().parseCustomElement(elt, (BeanDefinition)builder.getRawBeanDefinition());
        }
    }
}
