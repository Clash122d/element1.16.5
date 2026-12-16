// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.w3c.dom.Attr;
import org.springframework.beans.factory.parsing.BeanComponentDefinition;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClientConfig;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import org.w3c.dom.Element;
import org.springframework.beans.factory.xml.AbstractSimpleBeanDefinitionParser;

@Deprecated
public final class RedisDefinitionParser extends AbstractSimpleBeanDefinitionParser
{
    private static final String ADDRESS_ATTRIBUTE = "address";
    private static final String HOST_ATTRIBUTE = "host";
    private static final String PORT_ATTRIBUTE = "port";
    private static final String CONNECTION_TIMEOUT_ATTRIBUTE = "connectionTimeout";
    private static final String COMMAND_TIMEOUT_ATTRIBUTE = "commandTimeout";
    private final RedissonNamespaceParserSupport helper;
    
    public RedisDefinitionParser(final RedissonNamespaceParserSupport helper) {
        this.helper = helper;
    }
    
    protected Class<RedisClient> getBeanClass(final Element element) {
        return RedisClient.class;
    }
    
    protected void doParse(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder) {
        builder.getRawBeanDefinition().setBeanClass((Class)RedisClient.class);
        if (this.helper.hasAttribute(element, "host")) {
            this.helper.addConstructorArgs(element, "host", String.class, builder);
            this.helper.addConstructorArgs(element, "port", Integer.TYPE, builder);
            this.helper.addConstructorArgs(element, "connectionTimeout", Integer.TYPE, builder);
            this.helper.addConstructorArgs(element, "commandTimeout", Integer.TYPE, builder);
        }
        else {
            final BeanDefinitionBuilder b = this.helper.createBeanDefinitionBuilder(element, parserContext, RedisClientConfig.class);
            final String configId = this.helper.getId(null, b, parserContext);
            this.helper.parseAttributes(element, parserContext, b);
            final BeanComponentDefinition def = this.helper.registerBeanDefinition(b, configId, null, parserContext);
            this.helper.addConstructorArgs(def, RedisClientConfig.class, builder);
        }
        builder.setDestroyMethodName("shutdown");
        parserContext.getDelegate().parseQualifierElements(element, builder.getRawBeanDefinition());
    }
    
    protected boolean shouldGenerateIdAsFallback() {
        return true;
    }
    
    protected boolean isEligibleAttribute(final String attributeName) {
        return this.helper.isEligibleAttribute(attributeName);
    }
    
    protected boolean isEligibleAttribute(final Attr attribute, final ParserContext parserContext) {
        return this.helper.isEligibleAttribute(attribute);
    }
}
