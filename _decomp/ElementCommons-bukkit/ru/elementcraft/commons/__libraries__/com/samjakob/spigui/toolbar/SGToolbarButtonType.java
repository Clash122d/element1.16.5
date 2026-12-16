// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.samjakob.spigui.toolbar;

import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.AbstractMap;
import java.util.Map;

public enum SGToolbarButtonType
{
    PREV_BUTTON, 
    CURRENT_BUTTON, 
    NEXT_BUTTON, 
    UNASSIGNED;
    
    private static final Map<Integer, SGToolbarButtonType> DEFAULT_MAPPINGS;
    
    public static SGToolbarButtonType getDefaultForSlot(final int slot) {
        return SGToolbarButtonType.DEFAULT_MAPPINGS.getOrDefault(slot, SGToolbarButtonType.UNASSIGNED);
    }
    
    static {
        DEFAULT_MAPPINGS = Stream.of((AbstractMap.SimpleImmutableEntry[])new AbstractMap.SimpleImmutableEntry[] { new AbstractMap.SimpleImmutableEntry((K)3, (V)SGToolbarButtonType.PREV_BUTTON), new AbstractMap.SimpleImmutableEntry((K)4, (V)SGToolbarButtonType.CURRENT_BUTTON), new AbstractMap.SimpleImmutableEntry((K)5, (V)SGToolbarButtonType.NEXT_BUTTON) }).collect(Collectors.toMap((Function<? super AbstractMap.SimpleImmutableEntry, ? extends Integer>)Map.Entry::getKey, (Function<? super AbstractMap.SimpleImmutableEntry, ? extends SGToolbarButtonType>)Map.Entry::getValue));
    }
}
