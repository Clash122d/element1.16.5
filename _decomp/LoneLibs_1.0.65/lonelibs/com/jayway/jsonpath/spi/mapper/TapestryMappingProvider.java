// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.mapper;

import lonelibs.com.jayway.jsonpath.TypeRef;
import java.util.Iterator;
import java.util.ArrayList;
import lonelibs.com.jayway.jsonpath.Configuration;

public class TapestryMappingProvider implements MappingProvider
{
    @Override
    public <T> T map(final Object source, final Class<T> targetType, final Configuration configuration) {
        if (source == null) {
            return null;
        }
        if (targetType.isAssignableFrom(source.getClass())) {
            return (T)source;
        }
        try {
            if (targetType.isAssignableFrom(ArrayList.class) && configuration.jsonProvider().isArray(source)) {
                final int length = configuration.jsonProvider().length(source);
                final ArrayList list = new ArrayList(length);
                for (final Object o : configuration.jsonProvider().toIterable(source)) {
                    list.add(o);
                }
                return (T)list;
            }
        }
        catch (final Exception ex) {}
        throw new MappingException("Cannot convert a " + source.getClass().getName() + " to a " + targetType + " use Tapestry's TypeCoercer instead.");
    }
    
    @Override
    public <T> T map(final Object source, final TypeRef<T> targetType, final Configuration configuration) {
        throw new UnsupportedOperationException("Tapestry JSON provider does not support TypeRef! Use a Jackson or Gson based provider");
    }
}
