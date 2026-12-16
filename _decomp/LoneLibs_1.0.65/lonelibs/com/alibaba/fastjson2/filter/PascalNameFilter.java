// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.filter;

import lonelibs.com.alibaba.fastjson2.util.BeanUtils;
import lonelibs.com.alibaba.fastjson2.PropertyNamingStrategy;

public class PascalNameFilter implements NameFilter
{
    @Override
    public String process(final Object source, final String name, final Object value) {
        return BeanUtils.fieldName(name, PropertyNamingStrategy.PascalCase.name());
    }
}
