// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.nbtapi;

import eu.decentsoftware.holograms.libs.nbtapi.iface.ReadableNBT;
import eu.decentsoftware.holograms.libs.nbtapi.utils.nmsmappings.ObjectCreator;
import eu.decentsoftware.holograms.libs.nbtapi.utils.nmsmappings.ReflectionMethod;
import eu.decentsoftware.holograms.libs.nbtapi.utils.GameprofileUtil;
import eu.decentsoftware.holograms.libs.nbtapi.utils.MinecraftVersion;
import com.mojang.authlib.GameProfile;

public class NBTGameProfile
{
    @Deprecated
    public static NBTCompound toNBT(final GameProfile profile) {
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
            return (NBTCompound)GameprofileUtil.writeGameProfile(NBT.createNBTObject(), profile);
        }
        return new NBTContainer(ReflectionMethod.GAMEPROFILE_SERIALIZE.run(null, ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]), profile));
    }
    
    @Deprecated
    public static GameProfile fromNBT(final NBTCompound compound) {
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
            return GameprofileUtil.readGameProfile(compound);
        }
        return (GameProfile)ReflectionMethod.GAMEPROFILE_DESERIALIZE.run(null, NBTReflectionUtil.getToCompount(compound.getCompound(), compound));
    }
}
