// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.w3c.dom.Element;

@Deprecated
public interface RedissonNamespaceDecorator
{
    void decorate(final Element p0, final ParserContext p1, final BeanDefinitionBuilder p2, final RedissonNamespaceParserSupport p3);
}
