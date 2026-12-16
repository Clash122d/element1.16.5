// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador;

import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;
import ru.cwcode.tkach.comprador.data.player.PlayerData;

public class Keys
{
    public static PersistentFieldWrapper<PlayerData> PLAYER_DATA;
    
    static {
        Keys.PLAYER_DATA = new PersistentFieldWrapper<PlayerData>((org.bukkit.persistence.PersistentDataType<?, PlayerData>)new PlayerDataType(), NamespacedKey.fromString("comprador:player_data"));
    }
}
