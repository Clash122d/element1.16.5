// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.springframework.util.StringUtils;
import org.springframework.core.Conventions;
import java.util.Iterator;
import java.util.List;
import org.springframework.beans.factory.config.RuntimeBeanReference;
import org.springframework.beans.factory.support.ManagedList;
import org.springframework.beans.factory.config.ConstructorArgumentValues;
import org.springframework.util.xml.DomUtils;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class RedissonMultiLockDefinitionParser extends AbstractRedissonNamespaceDefinitionParser
{
    public RedissonMultiLockDefinitionParser(final RedissonNamespaceParserSupport helper) {
        super(helper, "redisson-ref");
    }
    
    @Override
    protected void parseNested(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder, final BeanDefinition bd) {
        bd.setDependsOn(new String[] { element.getAttribute("redisson-ref") });
        final List<Element> childElements = DomUtils.getChildElements(element);
        for (final Element elt : childElements) {
            final String localName = elt.getLocalName();
            if ("qualifier".equals(localName)) {
                continue;
            }
            String id;
            if ("ref".equals(localName)) {
                id = elt.getAttribute("bean");
            }
            else {
                if (!elt.hasAttribute("redisson-ref")) {
                    this.helper.setAttribute(elt, "redisson-ref", element.getAttribute("redisson-ref"));
                }
                this.helper.populateIdAttribute(elt, builder, parserContext);
                parserContext.getDelegate().parseCustomElement(elt, bd);
                id = elt.getAttribute("id");
            }
            final ConstructorArgumentValues args = builder.getRawBeanDefinition().getConstructorArgumentValues();
            if (args.getArgumentCount() > 0) {
                final ConstructorArgumentValues.ValueHolder value = args.getIndexedArgumentValues().get(0);
                ManagedList list;
                if (value.getValue() instanceof ManagedList) {
                    list = (ManagedList)value.getValue();
                }
                else {
                    list = new ManagedList();
                    list.add(value.getValue());
                    value.setValue((Object)list);
                    value.setType(ManagedList.class.getName());
                }
                list.add((Object)new RuntimeBeanReference(id));
            }
            else {
                builder.addConstructorArgReference(id);
            }
        }
    }
    
    protected String getBeanClassName(final Element element) {
        final String elementName = Conventions.attributeNameToPropertyName(element.getLocalName());
        return "ru.elementcraft.commons.__libraries__.org.redisson.Redisson" + StringUtils.capitalize(elementName);
    }
}
