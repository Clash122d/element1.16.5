// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;

public class ImplicitNamingStrategyComponentPathImpl extends ImplicitNamingStrategyJpaCompliantImpl
{
    public static final ImplicitNamingStrategyComponentPathImpl INSTANCE;
    
    @Override
    protected String transformAttributePath(final AttributePath attributePath) {
        final StringBuilder sb = new StringBuilder();
        process(attributePath, sb);
        return sb.toString();
    }
    
    public static void process(final AttributePath attributePath, final StringBuilder sb) {
        String property = attributePath.getProperty();
        final AttributePath parent = attributePath.getParent();
        if (parent != null && StringHelper.isNotEmpty(parent.getProperty())) {
            process(parent, sb);
            sb.append('_');
        }
        else if ("_identifierMapper".equals(property)) {
            sb.append("id");
            return;
        }
        property = property.replace("<", "");
        property = property.replace(">", "");
        sb.append(property);
    }
    
    static {
        INSTANCE = new ImplicitNamingStrategyComponentPathImpl();
    }
}
