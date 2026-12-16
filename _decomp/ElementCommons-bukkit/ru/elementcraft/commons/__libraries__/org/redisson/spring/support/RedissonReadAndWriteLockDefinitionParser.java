// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.springframework.core.Conventions;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class RedissonReadAndWriteLockDefinitionParser extends AbstractRedissonNamespaceDefinitionParser
{
    public RedissonReadAndWriteLockDefinitionParser(final RedissonNamespaceParserSupport helper) {
        super(helper, "read-write-lock-ref");
    }
    
    @Override
    protected void parseNested(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder, final BeanDefinition bd) {
        bd.setFactoryBeanName(element.getAttribute("read-write-lock-ref"));
        final String typeName = Conventions.attributeNameToPropertyName(element.getLocalName());
        bd.setFactoryMethodName(typeName);
    }
    
    protected Class<?> getBeanClass(final Element element) {
        try {
            return Class.forName("ru.elementcraft.commons.__libraries__.org.redisson.api.RLock");
        }
        catch (final ClassNotFoundException ex) {
            throw new IllegalArgumentException(ex);
        }
    }
}
