// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.template;

import java.util.stream.Stream;
import java.util.StringJoiner;
import java.util.Arrays;
import java.util.HashMap;
import java.util.stream.IntStream;
import com.janboerman.invsee.utils.Compat;
import java.util.Map;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.api.template.Mirror;

public class EnderChestMirror implements Mirror<EnderChestSlot>
{
    public static final String DEFAULT_TEMPLATE = "e_00 e_01 e_02 e_03 e_04 e_05 e_06 e_07 e_08\ne_09 e_10 e_11 e_12 e_13 e_14 e_15 e_16 e_17\ne_18 e_19 e_20 e_21 e_22 e_23 e_24 e_25 e_26\ne_27 e_28 e_29 e_30 e_31 e_32 e_33 e_34 e_35\ne_36 e_37 e_38 e_39 e_40 e_41 e_42 e_43 e_44\ne_45 e_46 e_47 e_48 e_49 e_50 e_51 e_52 e_53";
    public static final EnderChestMirror DEFAULT;
    private EnderChestSlot[] slots;
    private Map<EnderChestSlot, Integer> indices;
    private static final int CONTAINER_LENGTH;
    
    @Deprecated
    public EnderChestMirror(final String template) {
        int i = 0;
        this.slots = Compat.lines(template).flatMap(line -> IntStream.range(0, 9).mapToObj(i -> convert(line.substring(i * 5, i * 5 + 4)))).toArray(EnderChestSlot[]::new);
        this.indices = new HashMap<EnderChestSlot, Integer>();
        for (i = 0; i < this.slots.length; ++i) {
            final EnderChestSlot slot = this.slots[i];
            if (slot != null) {
                this.indices.put(this.slots[i], i);
            }
        }
    }
    
    public static EnderChestMirror ofTemplate(final String template) {
        if (template == null) {
            throw new IllegalArgumentException("template cannot be null");
        }
        if (template == "e_00 e_01 e_02 e_03 e_04 e_05 e_06 e_07 e_08\ne_09 e_10 e_11 e_12 e_13 e_14 e_15 e_16 e_17\ne_18 e_19 e_20 e_21 e_22 e_23 e_24 e_25 e_26\ne_27 e_28 e_29 e_30 e_31 e_32 e_33 e_34 e_35\ne_36 e_37 e_38 e_39 e_40 e_41 e_42 e_43 e_44\ne_45 e_46 e_47 e_48 e_49 e_50 e_51 e_52 e_53") {
            return EnderChestMirror.DEFAULT;
        }
        return new EnderChestMirror(template);
    }
    
    private static EnderChestSlot convert(final String symbol) {
        if ("e_".equals(symbol.substring(0, 2))) {
            return EnderChestSlot.valueOf("CONTAINER_" + symbol.substring(2, 4));
        }
        return null;
    }
    
    @Override
    public Integer getIndex(final EnderChestSlot slot) {
        if (slot == null) {
            return null;
        }
        return this.indices.get(slot);
    }
    
    @Override
    public EnderChestSlot getSlot(final int index) {
        return this.slots[index];
    }
    
    public EnderChestSlot[] getSlots() {
        return Arrays.copyOf(this.slots, this.slots.length);
    }
    
    @Override
    public String toString() {
        final StringJoiner sj = new StringJoiner(" ", "EnderChestTemplate(", ")");
        for (final EnderChestSlot slot : this.slots) {
            sj.add(slot.toString());
        }
        return sj.toString();
    }
    
    public static String toTemplate(final Mirror<EnderChestSlot> mirror) {
        final StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < 54; ++i) {
            final EnderChestSlot slot = mirror.getSlot(i);
            if (slot != null) {
                final String slotName = slot.name();
                stringBuilder.append("e_" + slotName.substring(EnderChestMirror.CONTAINER_LENGTH, slotName.length()));
            }
            else {
                stringBuilder.append("_   ");
            }
            if (i % 9 == 0) {
                if (i != 0) {
                    stringBuilder.append(System.lineSeparator());
                }
            }
            else {
                stringBuilder.append(' ');
            }
        }
        return stringBuilder.toString();
    }
    
    static {
        DEFAULT = new EnderChestMirror("e_00 e_01 e_02 e_03 e_04 e_05 e_06 e_07 e_08\ne_09 e_10 e_11 e_12 e_13 e_14 e_15 e_16 e_17\ne_18 e_19 e_20 e_21 e_22 e_23 e_24 e_25 e_26\ne_27 e_28 e_29 e_30 e_31 e_32 e_33 e_34 e_35\ne_36 e_37 e_38 e_39 e_40 e_41 e_42 e_43 e_44\ne_45 e_46 e_47 e_48 e_49 e_50 e_51 e_52 e_53");
        CONTAINER_LENGTH = "CONTAINER_".length();
    }
}
