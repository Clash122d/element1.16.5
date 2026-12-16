// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.platform.serverconfig;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Arrays;
import com.google.gson.JsonElement;
import java.util.Collection;

public class ExcludedConfigFilter
{
    private final Collection<String> pathsToExclude;
    
    public ExcludedConfigFilter(final Collection<String> pathsToExclude) {
        this.pathsToExclude = pathsToExclude;
    }
    
    public JsonElement apply(final JsonElement json) {
        for (final String path : this.pathsToExclude) {
            final Deque<String> pathDeque = new LinkedList<String>(Arrays.asList(path.split("\\.")));
            delete(json, pathDeque);
        }
        return json;
    }
    
    private static void delete(final JsonElement json, final Deque<String> path) {
        if (path.isEmpty()) {
            return;
        }
        if (!json.isJsonObject()) {
            return;
        }
        final JsonObject jsonObject = json.getAsJsonObject();
        final String expected = path.removeFirst().replace("<dot>", ".");
        Collection<String> keys;
        if (expected.equals("*")) {
            keys = (Collection)jsonObject.entrySet().stream().map(Map.Entry::getKey).collect(Collectors.toList());
        }
        else if (expected.endsWith("*")) {
            final String pattern = expected.substring(0, expected.length() - 1);
            final String key;
            keys = (Collection)jsonObject.entrySet().stream().map(Map.Entry::getKey).filter(key -> key.startsWith(pattern)).collect(Collectors.toList());
        }
        else if (jsonObject.has(expected)) {
            keys = Collections.singletonList(expected);
        }
        else {
            keys = (Collection<String>)Collections.emptyList();
        }
        final Iterator<String> iterator = keys.iterator();
        while (iterator.hasNext()) {
            final String key = iterator.next();
            if (path.isEmpty()) {
                jsonObject.remove(key);
            }
            else {
                final Deque<String> pathCopy = (keys.size() > 1) ? new LinkedList<String>(path) : path;
                delete(jsonObject.get(key), pathCopy);
            }
        }
    }
}
