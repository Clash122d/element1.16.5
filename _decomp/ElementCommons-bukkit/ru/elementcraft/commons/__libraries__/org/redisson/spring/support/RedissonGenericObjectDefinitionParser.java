// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.springframework.beans.factory.support.AbstractBeanDefinition;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDestroyable;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import org.springframework.util.StringUtils;
import org.springframework.core.Conventions;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public class RedissonGenericObjectDefinitionParser extends AbstractRedissonNamespaceDefinitionParser
{
    private static final String KEY_ATTRIBUTE = "key";
    private static final String TOPIC_ATTRIBUTE = "topic";
    private static final String PATTERN_ATTRIBUTE = "pattern";
    private static final String SERVICE_ATTRIBUTE = "service";
    private static final String CODEC_REF_ATTRIBUTE = "codec-ref";
    private static final String FAIL_LOCK = "fairLock";
    
    RedissonGenericObjectDefinitionParser(final RedissonNamespaceParserSupport helper) {
        super(helper, "redisson-ref");
    }
    
    RedissonGenericObjectDefinitionParser(final RedissonNamespaceParserSupport helper, final RedissonNamespaceDecorator decorator) {
        super(helper, "redisson-ref", decorator);
    }
    
    @Override
    protected void parseNested(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder, final BeanDefinition bd) {
        bd.setFactoryBeanName(element.getAttribute("redisson-ref"));
        final String typeName = Conventions.attributeNameToPropertyName(element.getLocalName());
        bd.setFactoryMethodName("get" + StringUtils.capitalize(typeName));
        this.helper.addConstructorArgs(element, "key", String.class, builder);
        this.helper.addConstructorArgs(element, "topic", String.class, builder);
        this.helper.addConstructorArgs(element, "pattern", String.class, builder);
        this.helper.addConstructorArgs(element, "service", String.class, builder);
        this.helper.addConstructorArgs(element, "codec-ref", Codec.class, builder);
        if (RDestroyable.class.isAssignableFrom(this.getBeanClass(element))) {
            ((AbstractBeanDefinition)bd).setDestroyMethodName("destroy");
        }
    }
    
    protected Class<?> getBeanClass(final Element element) {
        final String elementName = Conventions.attributeNameToPropertyName(element.getLocalName());
        try {
            String name = "ru.elementcraft.commons.__libraries__.org.redisson.api.R";
            if ("fairLock".equals(elementName)) {
                name += StringUtils.capitalize("lock");
            }
            else {
                name += StringUtils.capitalize(elementName);
            }
            return Class.forName(name);
        }
        catch (final ClassNotFoundException ex) {
            throw new IllegalArgumentException(ex);
        }
    }
}
