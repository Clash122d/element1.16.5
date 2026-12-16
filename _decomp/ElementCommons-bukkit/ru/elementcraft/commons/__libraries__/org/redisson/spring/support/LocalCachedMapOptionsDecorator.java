// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.springframework.core.Conventions;
import org.springframework.util.Assert;
import org.springframework.beans.factory.parsing.BeanComponentDefinition;
import org.w3c.dom.NodeList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LocalCachedMapOptions;
import org.springframework.beans.factory.config.RuntimeBeanReference;
import org.w3c.dom.Node;
import org.w3c.dom.Attr;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class LocalCachedMapOptionsDecorator implements RedissonNamespaceDecorator
{
    @Override
    public void decorate(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder, final RedissonNamespaceParserSupport helper) {
        final NodeList list = element.getElementsByTagNameNS("http://redisson.org/schema/redisson", "local-cached-map-options");
        Element options = null;
        String id;
        if (list.getLength() == 1) {
            options = (Element)list.item(0);
            id = this.invokeOptions(options, parserContext, helper);
            for (int i = 0; i < options.getAttributes().getLength(); ++i) {
                final Attr item = (Attr)options.getAttributes().item(i);
                if (helper.isEligibleAttribute(item) && !"time-to-live-unit".equals(item.getLocalName()) && !"max-idle-unit".equals(item.getLocalName())) {
                    helper.invoker(id, helper.getName(item), new Object[] { item.getValue() }, parserContext);
                }
            }
            this.invokeTimeUnitOptions(options, id, parserContext, helper, "time-to-live", "time-to-live-unit");
            this.invokeTimeUnitOptions(options, id, parserContext, helper, "max-idle", "max-idle-unit");
        }
        else {
            id = this.invokeOptions(options, parserContext, helper);
        }
        helper.addConstructorArgs(new RuntimeBeanReference(id), LocalCachedMapOptions.class, builder);
    }
    
    private String invokeOptions(final Element element, final ParserContext parserContext, final RedissonNamespaceParserSupport helper) {
        final BeanComponentDefinition defaultOption = helper.factoryInvoker(element, LocalCachedMapOptions.class, "defaults", null, parserContext);
        return defaultOption.getName();
    }
    
    private void invokeTimeUnitOptions(final Element element, final String id, final ParserContext parserContext, final RedissonNamespaceParserSupport helper, final String timeAttrubute, final String timeUnitAttribute) {
        if (helper.hasAttribute(element, timeUnitAttribute)) {
            Assert.state(helper.hasAttribute(element, timeAttrubute), "Missing \"" + timeAttrubute + "\" attribute in \"" + "local-cached-map-options" + "\" element.");
            helper.invoker(id, Conventions.attributeNameToPropertyName(timeAttrubute), new Object[] { Integer.parseInt(helper.getAttribute(element, timeAttrubute)), helper.getAttribute(element, timeUnitAttribute) }, parserContext);
        }
    }
}
