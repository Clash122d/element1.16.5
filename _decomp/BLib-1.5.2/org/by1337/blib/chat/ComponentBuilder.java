// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat;

import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.Gson;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

@Deprecated(since = "1.0.7", forRemoval = true)
public class ComponentBuilder
{
    private final List<Component> list;
    
    public ComponentBuilder() {
        this.list = new ArrayList<Component>();
    }
    
    public ComponentBuilder component(final Component component) {
        this.list.add(component);
        return this;
    }
    
    public String toSource() {
        final StringBuilder sb = new StringBuilder("new ComponentBuilder()\n");
        for (final Component component : this.list) {
            sb.append(component.toSource().replaceAll("\n", "\\\\n")).append("\n");
        }
        sb.setLength();
        sb.append(";");
        return sb.toString();
    }
    
    public ComponentBuilder parse(final String json) {
        final Gson gson = new Gson();
        final Object[] array;
        final Object[] jsonArray = array = (Object[])gson.fromJson(json, (Class)Object[].class);
        for (final Object obj : array) {
            if (obj instanceof final LinkedTreeMap linkedTreeMap) {
                this.component(Component.parse((LinkedTreeMap<Object, Object>)linkedTreeMap));
            }
        }
        return this;
    }
    
    public String build() {
        final StringBuilder sb = new StringBuilder("[\"\",");
        for (final Component component : this.list) {
            sb.append(component).append(",");
        }
        sb.setLength();
        sb.append("]");
        return sb.toString();
    }
}
