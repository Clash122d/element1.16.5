// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item.mirror;

import java.math.BigInteger;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagCompound;
import com.saicone.rtag.item.ItemMirror;

public class ISkullOwnerMirror implements ItemMirror
{
    @Override
    public float getDeprecationVersion() {
        return 16.0f;
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (to >= 19.0f && from < 16.0f && (id.equals("minecraft:player_head") || id.equals("minecraft:skull"))) {
            final Object skullOwner = TagCompound.get(components, "SkullOwner");
            if (skullOwner == null) {
                return;
            }
            final Object ownerID = TagBase.getValue(TagCompound.get(skullOwner, "Id"));
            if (ownerID instanceof String) {
                final int[] uuid = getIntArrayUUID((String)ownerID);
                if (uuid != null) {
                    TagCompound.set(skullOwner, "Id", TagBase.newTag(uuid));
                }
            }
        }
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (from >= 16.0f && to < 16.0f && id.equals("minecraft:player_head")) {
            final Object skullOwner = TagCompound.get(components, "SkullOwner");
            if (skullOwner == null) {
                return;
            }
            final Object ownerID = TagBase.getValue(TagCompound.get(skullOwner, "Id"));
            if (ownerID instanceof int[]) {
                final String uuid = getHexadecimalUUID((int[])ownerID);
                if (uuid != null) {
                    TagCompound.set(skullOwner, "Id", TagBase.newTag(uuid));
                }
            }
        }
    }
    
    public static String getHexadecimalUUID(final int[] array) {
        if (array.length == 4) {
            final StringBuilder builder = new StringBuilder();
            for (final int i : array) {
                final String hex = Integer.toHexString(i);
                builder.append(new String(new char[8 - hex.length()]).replace('\0', '0')).append(hex);
            }
            if (builder.length() == 32) {
                return builder.insert(20, '-').insert(16, '-').insert(12, '-').insert(8, '-').toString();
            }
        }
        return null;
    }
    
    public static int[] getIntArrayUUID(final String uuid) {
        final int[] array = new int[4];
        final String rawUUID = uuid.replace("-", "");
        try {
            for (int i = 0; i < 32; i += 8) {
                array[i / 8] = new BigInteger(rawUUID.substring(i, i + 8), 16).intValue();
            }
        }
        catch (final Throwable t) {
            return null;
        }
        return array;
    }
}
