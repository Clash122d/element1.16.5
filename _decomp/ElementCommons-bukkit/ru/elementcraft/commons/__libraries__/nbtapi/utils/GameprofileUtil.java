// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.utils;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBTCompoundList;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBTList;
import java.util.Iterator;
import java.util.UUID;
import com.mojang.authlib.properties.Property;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTType;
import com.mojang.authlib.GameProfile;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;

public class GameprofileUtil
{
    @Nullable
    public static GameProfile readGameProfile(final ReadableNBT arg) {
        String string = null;
        UUID uUID = null;
        if (arg.hasTag("Name") && arg.getType("Name") == NBTType.NBTTagString) {
            string = arg.getString("Name");
        }
        if (arg.hasTag("Id") && arg.getType("Id") == NBTType.NBTTagIntArray && arg.getIntArray("Id").length == 4) {
            uUID = arg.getUUID("Id");
        }
        try {
            final GameProfile gameProfile = new GameProfile(uUID, string);
            if (arg.hasTag("Properties") && arg.getType("Properties") == NBTType.NBTTagCompound) {
                final ReadableNBT compoundTag = arg.getCompound("Properties");
                for (final String string2 : compoundTag.getKeys()) {
                    final ReadableNBTList<ReadWriteNBT> listTag = compoundTag.getCompoundList(string);
                    for (int i = 0; i < listTag.size(); ++i) {
                        final ReadableNBT compoundTag2 = listTag.get(i);
                        final String string3 = compoundTag2.getString("Value");
                        if (compoundTag2.hasTag("Signature") && compoundTag2.getType("Signature") == NBTType.NBTTagString) {
                            gameProfile.getProperties().put((Object)string2, (Object)new Property(string2, string3, compoundTag2.getString("Signature")));
                        }
                        else {
                            gameProfile.getProperties().put((Object)string2, (Object)new Property(string2, string3));
                        }
                    }
                }
            }
            return gameProfile;
        }
        catch (final Throwable var11) {
            return null;
        }
    }
    
    public static ReadWriteNBT writeGameProfile(final ReadWriteNBT arg, final GameProfile gameProfile) {
        if (gameProfile.getName() != null && !gameProfile.getName().isEmpty()) {
            arg.setString("Name", gameProfile.getName());
        }
        if (gameProfile.getId() != null) {
            arg.setUUID("Id", gameProfile.getId());
        }
        if (!gameProfile.getProperties().isEmpty()) {
            final ReadWriteNBT compoundTag = arg.getOrCreateCompound("Properties");
            for (final String string : gameProfile.getProperties().keySet()) {
                final ReadWriteNBTCompoundList list = compoundTag.getCompoundList(string);
                for (final Property property : gameProfile.getProperties().get((Object)string)) {
                    final ReadWriteNBT tag = list.addCompound();
                    tag.setString("Value", property.getValue());
                    if (property.hasSignature()) {
                        tag.setString("Signature", property.getSignature());
                    }
                }
            }
        }
        return arg;
    }
}
