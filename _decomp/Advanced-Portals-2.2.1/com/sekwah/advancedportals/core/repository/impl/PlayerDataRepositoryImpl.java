// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.repository.impl;

import java.util.List;
import com.sekwah.advancedportals.core.serializeddata.PlayerData;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.serializeddata.DataStorage;
import com.sekwah.advancedportals.core.repository.IPlayerDataRepository;

public class PlayerDataRepositoryImpl implements IPlayerDataRepository
{
    private final String fileLocation = "playerData/";
    @Inject
    DataStorage dataStorage;
    
    @Override
    public boolean save(final String name, final PlayerData playerData) {
        return this.dataStorage.storeFile((Object)playerData, "playerData/" + name + ".yaml");
    }
    
    @Override
    public boolean containsKey(final String name) {
        return false;
    }
    
    @Override
    public boolean delete(final String name) {
        return this.dataStorage.deleteFile("playerData/" + name + ".yaml");
    }
    
    @Override
    public PlayerData get(final String name) {
        return this.dataStorage.loadFile(PlayerData.class, "playerData/" + name + ".yaml");
    }
    
    @Override
    public List<String> getAllNames() {
        return null;
    }
    
    @Override
    public List<PlayerData> getAll() {
        return null;
    }
}
