// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.inventory.material;

import de.Keyle.MyPet.util.gson.JsonElement;
import org.bukkit.Material;
import de.Keyle.MyPet.util.gson.JsonObject;
import de.Keyle.MyPet.util.gson.JsonArray;
import de.Keyle.MyPet.util.gson.Gson;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import de.Keyle.MyPet.MyPetApi;
import java.util.HashMap;
import java.util.Map;
import de.Keyle.MyPet.api.util.service.ServiceName;
import de.Keyle.MyPet.api.util.service.ServiceContainer;

@ServiceName("ItemDatabase")
public class ItemDatabase implements ServiceContainer
{
    Map<String, MaterialHolder> byID;
    Map<LegacyIdData, MaterialHolder> byLegacyId;
    Map<LegacyNamedData, MaterialHolder> byLegacyName;
    
    public ItemDatabase() {
        this.byID = new HashMap<String, MaterialHolder>();
        this.byLegacyId = new HashMap<LegacyIdData, MaterialHolder>();
        this.byLegacyName = new HashMap<LegacyNamedData, MaterialHolder>();
    }
    
    @Override
    public boolean onEnable() {
        try {
            this.loadFile();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return true;
    }
    
    @Override
    public void onDisable() {
        this.byID.clear();
        this.byLegacyId.clear();
        this.byLegacyName.clear();
    }
    
    protected void loadFile() {
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(MyPetApi.getPlugin().getResource("items.json"), StandardCharsets.UTF_8))) {
            final Gson gson = new Gson();
            final JsonArray obj = gson.fromJson(reader, JsonArray.class);
            obj.forEach(jsonElement -> this.loadEntry(jsonElement.getAsJsonObject()));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void loadEntry(final JsonObject entryObject) {
        final String introduced = entryObject.get("introduced").getAsString();
        if (MyPetApi.getCompatUtil().isCompatible(introduced)) {
            if (entryObject.has("last-used") && MyPetApi.getCompatUtil().compareWithMinecraftVersion(entryObject.get("last-used").getAsString()) > 0) {
                return;
            }
            final String id = entryObject.get("id").getAsString();
            short legacyData = 0;
            String legacyName = null;
            int legacyId = -1;
            if (entryObject.has("legacy-data")) {
                legacyData = Short.parseShort(entryObject.get("legacy-data").getAsString());
            }
            if (entryObject.has("legacy-name")) {
                legacyName = entryObject.get("legacy-name").getAsString();
            }
            if (entryObject.has("legacy-id")) {
                legacyId = Integer.parseInt(entryObject.get("legacy-id").getAsString());
            }
            MaterialHolder materialHolder;
            if (legacyId >= 0) {
                if (legacyName != null) {
                    materialHolder = new MaterialHolder(introduced, id, legacyName, legacyId, legacyData);
                    this.byLegacyName.put(materialHolder.getLegacyName(), materialHolder);
                }
                else {
                    materialHolder = new MaterialHolder(introduced, id, legacyId, legacyData);
                }
                this.byLegacyId.put(materialHolder.getLegacyId(), materialHolder);
            }
            else {
                materialHolder = new MaterialHolder(introduced, id);
            }
            this.byID.put(id, materialHolder);
        }
    }
    
    public MaterialHolder getByID(String id) {
        id = id.toLowerCase();
        if (id.startsWith("minecraft:")) {
            id = id.substring(10);
        }
        return this.byID.get(id);
    }
    
    public MaterialHolder getByLegacyId(final LegacyIdData legacyIdData) {
        return this.byLegacyId.get(legacyIdData);
    }
    
    public MaterialHolder getByLegacyId(final int id, final short data) {
        return this.getByLegacyId(new LegacyIdData(id, data));
    }
    
    public MaterialHolder getByLegacyId(final int id) {
        return this.getByLegacyId(id, (short)0);
    }
    
    public MaterialHolder getByLegacyName(final LegacyNamedData legacyNamedData) {
        return this.byLegacyName.get(legacyNamedData);
    }
    
    public MaterialHolder getByLegacyName(String name, final short data) {
        name = name.toLowerCase();
        if (name.startsWith("minecraft:")) {
            name = name.substring(10);
        }
        return this.getByLegacyName(new LegacyNamedData(name, data));
    }
    
    public MaterialHolder getByLegacyName(final String name) {
        return this.getByLegacyName(name, (short)0);
    }
    
    public Material getMaterialById(final String id) {
        final MaterialHolder materialHolder = this.getByID(id);
        if (materialHolder != null) {
            return MyPetApi.getPlatformHelper().getMaterial(materialHolder);
        }
        return null;
    }
}
