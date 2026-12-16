// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.strings;

import lombok.Generated;
import java.lang.reflect.Type;
import com.google.gson.reflect.TypeToken;
import java.util.HashSet;
import com.google.gson.Gson;
import java.util.Collection;

public final class JsonUtils
{
    public static String stringsCollectionToString(final Collection<String> strings) {
        return new Gson().toJson((Object)strings);
    }
    
    public static Collection<String> stringToStringsCollection(final String string) {
        if (string == null) {
            return new HashSet<String>();
        }
        final Type collectionType = new TypeToken<Collection<String>>() {}.getType();
        try {
            return (Collection)new Gson().fromJson(string, collectionType);
        }
        catch (final Exception e) {
            return new HashSet<String>();
        }
    }
    
    @Generated
    private JsonUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
