// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes;

import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.serializable.ConfigurationSerializableArrayDataType;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.serializable.ConfigurationSerializableDataType;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.persistence.PersistentDataType;

public interface DataType_1_18_1
{
    public static final PersistentDataType<byte[], PlayerProfile> PLAYER_PROFILE = new ConfigurationSerializableDataType((Class<ConfigurationSerializable>)PlayerProfile.class);
    public static final PersistentDataType<byte[], PlayerProfile[]> PLAYER_PROFILE_ARRAY = new ConfigurationSerializableArrayDataType((Class<ConfigurationSerializable[]>)PlayerProfile[].class);
}
