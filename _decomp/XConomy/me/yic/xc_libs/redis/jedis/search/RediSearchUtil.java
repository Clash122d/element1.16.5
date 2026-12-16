// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.GeoCoordinate;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.HashMap;
import java.util.Map;

public class RediSearchUtil
{
    public static Map<String, String> toStringMap(final Map<String, Object> input) {
        final Map<String, String> output = new HashMap<String, String>(input.size());
        for (final Map.Entry<String, Object> entry : input.entrySet()) {
            final String key = entry.getKey();
            final Object obj = entry.getValue();
            if (key == null || obj == null) {
                throw new NullPointerException("A null argument cannot be sent to Redis.");
            }
            String str;
            if (obj instanceof byte[]) {
                str = SafeEncoder.encode((byte[])obj);
            }
            else if (obj instanceof GeoCoordinate) {
                final GeoCoordinate geo = (GeoCoordinate)obj;
                str = geo.getLongitude() + "," + geo.getLatitude();
            }
            else if (obj instanceof String) {
                str = (String)obj;
            }
            else {
                str = obj.toString();
            }
            output.put(key, str);
        }
        return output;
    }
    
    private RediSearchUtil() {
        throw new InstantiationError("Must not instantiate this class");
    }
}
