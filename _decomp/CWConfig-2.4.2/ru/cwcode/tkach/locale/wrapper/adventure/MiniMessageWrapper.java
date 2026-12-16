// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.wrapper.adventure;

import ru.cwcode.tkach.locale.Placeholders;
import java.util.List;
import net.kyori.adventure.text.Component;

public interface MiniMessageWrapper
{
    String serialize(final Component p0);
    
    List<String> serialize(final Component... p0);
    
    List<String> serialize(final List<Component> p0);
    
    List<Component> deserialize(final List<String> p0);
    
    List<Component> deserialize(final String... p0);
    
    Component deserialize(final String p0);
    
    Component deserialize(final String p0, final boolean p1);
    
    Component deserialize(final String p0, final Placeholders p1);
    
    Component deserialize(final String p0, final Placeholders p1, final boolean p2);
    
    List<Component> deserialize(final List<String> p0, final Placeholders p1, final boolean p2);
}
