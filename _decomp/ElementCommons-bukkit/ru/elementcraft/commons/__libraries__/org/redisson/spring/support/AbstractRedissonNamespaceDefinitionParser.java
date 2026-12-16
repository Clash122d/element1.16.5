// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.springframework.beans.factory.support.AbstractBeanDefinition;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.util.Assert;
import org.w3c.dom.Node;
import org.springframework.beans.factory.xml.ParserContext;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.w3c.dom.Element;
import org.springframework.beans.factory.xml.AbstractSingleBeanDefinitionParser;

@Deprecated
public abstract class AbstractRedissonNamespaceDefinitionParser extends AbstractSingleBeanDefinitionParser
{
    protected final RedissonNamespaceParserSupport helper;
    private final RedissonNamespaceDecorator decorator;
    private final String parentRefAttribute;
    
    protected AbstractRedissonNamespaceDefinitionParser(final RedissonNamespaceParserSupport helper, final String parentRefAttribute) {
        this.helper = helper;
        this.parentRefAttribute = parentRefAttribute;
        this.decorator = new RedissonNamespaceDefaultDecorator();
    }
    
    public AbstractRedissonNamespaceDefinitionParser(final RedissonNamespaceParserSupport helper, final String parentRefAttribute, final RedissonNamespaceDecorator decorator) {
        this.helper = helper;
        this.parentRefAttribute = parentRefAttribute;
        this.decorator = decorator;
    }
    
    protected final void doParse(final Element element, final BeanDefinitionBuilder builder) {
    }
    
    protected final void doParse(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder) {
        Assert.state(this.helper.isRedissonNS(element), "Illegal state. " + this.getClass().getName() + " can only parse " + "http://redisson.org/schema/redisson" + " namespace elements");
        Assert.state(element.hasAttribute(this.parentRefAttribute), "Illegal state. property \"" + this.parentRefAttribute + "\" is required in the \"" + this.helper.getName(element) + "\" element.");
        this.helper.populateIdAttribute(element, builder, parserContext);
        final AbstractBeanDefinition bd = builder.getRawBeanDefinition();
        this.parseNested(element, parserContext, builder, (BeanDefinition)bd);
        this.decorator.decorate(element, parserContext, builder, this.helper);
        parserContext.getDelegate().parseQualifierElements(element, bd);
        if (parserContext.isNested()) {
            this.helper.registerBeanDefinition(builder, element, parserContext);
        }
    }
    
    protected abstract void parseNested(final Element p0, final ParserContext p1, final BeanDefinitionBuilder p2, final BeanDefinition p3);
    
    protected final boolean shouldGenerateIdAsFallback() {
        return true;
    }
}
