// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.HashBasedTable;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Table;

class CooldownStorage
{
    private final Table<UUID, String, Cooldown> cooldownTable;
    
    CooldownStorage() {
        this.cooldownTable = (Table<UUID, String, Cooldown>)HashBasedTable.create();
    }
    
    Table<UUID, String, Cooldown> getCooldownTable() {
        return this.cooldownTable;
    }
}
