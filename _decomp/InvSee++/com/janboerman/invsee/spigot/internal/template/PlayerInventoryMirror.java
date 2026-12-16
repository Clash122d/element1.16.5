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
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.template.Mirror;

public class PlayerInventoryMirror implements Mirror<PlayerInventorySlot>
{
    public static final String DEFAULT_TEMPLATE = "i_00 i_01 i_02 i_03 i_04 i_05 i_06 i_07 i_08\ni_09 i_10 i_11 i_12 i_13 i_14 i_15 i_16 i_17\ni_18 i_19 i_20 i_21 i_22 i_23 i_24 i_25 i_26\ni_27 i_28 i_29 i_30 i_31 i_32 i_33 i_34 i_35\na_b  a_l  a_c  a_h  oh   c    _    _    _   \np_00 p_01 p_02 p_03 p_04 p_05 p_06 p_07 p_08";
    public static PlayerInventoryMirror DEFAULT;
    private PlayerInventorySlot[] slots;
    private Map<PlayerInventorySlot, Integer> indices;
    private static final int CONTAINER_LENGTH;
    private static final int PERSONAL_LENGTH;
    
    @Deprecated
    public PlayerInventoryMirror(final String template) {
        int i = 0;
        this.slots = Compat.lines(template).flatMap(line -> IntStream.range(0, 9).mapToObj(i -> convert(line.substring(i * 5, i * 5 + 4)))).toArray(PlayerInventorySlot[]::new);
        this.indices = new HashMap<PlayerInventorySlot, Integer>();
        for (i = 0; i < this.slots.length; ++i) {
            final PlayerInventorySlot slot = this.slots[i];
            if (slot != null) {
                this.indices.put(this.slots[i], i);
            }
        }
    }
    
    public static PlayerInventoryMirror ofTemplate(final String template) {
        if (template == null) {
            throw new IllegalArgumentException("template cannot be null");
        }
        if (template == "i_00 i_01 i_02 i_03 i_04 i_05 i_06 i_07 i_08\ni_09 i_10 i_11 i_12 i_13 i_14 i_15 i_16 i_17\ni_18 i_19 i_20 i_21 i_22 i_23 i_24 i_25 i_26\ni_27 i_28 i_29 i_30 i_31 i_32 i_33 i_34 i_35\na_b  a_l  a_c  a_h  oh   c    _    _    _   \np_00 p_01 p_02 p_03 p_04 p_05 p_06 p_07 p_08") {
            return PlayerInventoryMirror.DEFAULT;
        }
        return new PlayerInventoryMirror(template);
    }
    
    private static PlayerInventorySlot convert(final String symbol) {
        switch (symbol) {
            case "a_b ": {
                return PlayerInventorySlot.ARMOUR_BOOTS;
            }
            case "a_l ": {
                return PlayerInventorySlot.ARMOUR_LEGGINGS;
            }
            case "a_c ": {
                return PlayerInventorySlot.ARMOUR_CHESTPLATE;
            }
            case "a_h ": {
                return PlayerInventorySlot.ARMOUR_HELMET;
            }
            case "oh  ": {
                return PlayerInventorySlot.OFFHAND;
            }
            case "c   ": {
                return PlayerInventorySlot.CURSOR;
            }
            default: {
                final String prefix = symbol.substring(0, 2);
                if ("i_".equals(prefix)) {
                    return PlayerInventorySlot.valueOf("CONTAINER_" + symbol.substring(2, 4));
                }
                if ("p_".equals(prefix)) {
                    return PlayerInventorySlot.valueOf("PERSONAL_" + symbol.substring(2, 4));
                }
                return null;
            }
        }
    }
    
    @Override
    public Integer getIndex(final PlayerInventorySlot slot) {
        if (slot == null) {
            return null;
        }
        return this.indices.get(slot);
    }
    
    @Override
    public PlayerInventorySlot getSlot(final int index) {
        return this.slots[index];
    }
    
    public PlayerInventorySlot[] getSlots() {
        return Arrays.copyOf(this.slots, this.slots.length);
    }
    
    @Override
    public String toString() {
        final StringJoiner sj = new StringJoiner(" ", "PlayerInventoryTemplate(", ")");
        for (final PlayerInventorySlot slot : this.slots) {
            sj.add(slot.toString());
        }
        return sj.toString();
    }
    
    public static String toTemplate(final Mirror<PlayerInventorySlot> mirror) {
        final StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < 54; ++i) {
            final PlayerInventorySlot slot = mirror.getSlot(i);
            if (slot != null) {
                switch (slot) {
                    case ARMOUR_BOOTS: {
                        stringBuilder.append("a_b ");
                        break;
                    }
                    case ARMOUR_LEGGINGS: {
                        stringBuilder.append("a_l ");
                        break;
                    }
                    case ARMOUR_CHESTPLATE: {
                        stringBuilder.append("a_c ");
                        break;
                    }
                    case ARMOUR_HELMET: {
                        stringBuilder.append("a_h ");
                        break;
                    }
                    case OFFHAND: {
                        stringBuilder.append("oh  ");
                        break;
                    }
                    case CURSOR: {
                        stringBuilder.append("c   ");
                        break;
                    }
                    default: {
                        final String slotName = slot.name();
                        if (slot.isContainer()) {
                            stringBuilder.append("i_" + slotName.substring(PlayerInventoryMirror.CONTAINER_LENGTH, slotName.length()));
                            break;
                        }
                        if (slot.isPersonal()) {
                            stringBuilder.append("p_" + slotName.substring(PlayerInventoryMirror.PERSONAL_LENGTH, slotName.length()));
                            break;
                        }
                        stringBuilder.append("_   ");
                        break;
                    }
                }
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
        PlayerInventoryMirror.DEFAULT = new PlayerInventoryMirror("i_00 i_01 i_02 i_03 i_04 i_05 i_06 i_07 i_08\ni_09 i_10 i_11 i_12 i_13 i_14 i_15 i_16 i_17\ni_18 i_19 i_20 i_21 i_22 i_23 i_24 i_25 i_26\ni_27 i_28 i_29 i_30 i_31 i_32 i_33 i_34 i_35\na_b  a_l  a_c  a_h  oh   c    _    _    _   \np_00 p_01 p_02 p_03 p_04 p_05 p_06 p_07 p_08");
        CONTAINER_LENGTH = "CONTAINER_".length();
        PERSONAL_LENGTH = "PERSONAL_".length();
    }
}
