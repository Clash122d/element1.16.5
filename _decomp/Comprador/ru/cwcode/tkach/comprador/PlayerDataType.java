// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador;

import java.util.HashMap;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import ru.cwcode.tkach.comprador.data.player.SellItemData;
import org.bukkit.Material;
import java.util.Map;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.tkach.comprador.data.player.PlayerData;
import org.bukkit.persistence.PersistentDataType;

public class PlayerDataType implements PersistentDataType<byte[], PlayerData>
{
    @NotNull
    public Class<byte[]> getPrimitiveType() {
        return byte[].class;
    }
    
    @NotNull
    public Class<PlayerData> getComplexType() {
        return PlayerData.class;
    }
    
    public byte[] toPrimitive(@NotNull final PlayerData complex, @NotNull final PersistentDataAdapterContext context) {
        try (final ByteArrayOutputStream baos = new ByteArrayOutputStream();
             final DataOutputStream dataOutputStream = new DataOutputStream(baos)) {
            dataOutputStream.writeInt(complex.getClickSellAmount());
            final Map<Material, Integer> hotItemSoldAmountMap = complex.getHotItemSoldAmountMap();
            dataOutputStream.write(hotItemSoldAmountMap.size());
            for (final Map.Entry<Material, Integer> entry : hotItemSoldAmountMap.entrySet()) {
                dataOutputStream.writeUTF(entry.getKey().toString());
                dataOutputStream.writeInt(entry.getValue());
            }
            final Map<String, Integer> categoryLevels = complex.getCategoryLevels();
            dataOutputStream.write(categoryLevels.size());
            for (final Map.Entry<String, Integer> entry2 : categoryLevels.entrySet()) {
                dataOutputStream.writeUTF(entry2.getKey());
                dataOutputStream.writeInt(entry2.getValue());
            }
            final Map<Material, SellItemData> sellItemDataMap = complex.getSellItemDataMap();
            dataOutputStream.writeInt(sellItemDataMap.size());
            for (final Map.Entry<Material, SellItemData> entry3 : sellItemDataMap.entrySet()) {
                dataOutputStream.writeUTF(entry3.getKey().toString());
                dataOutputStream.writeInt(entry3.getValue().getSold());
                dataOutputStream.writeBoolean(entry3.getValue().isAutoSellEnabled());
            }
            return baos.toByteArray();
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    @NotNull
    public PlayerData fromPrimitive(final byte[] primitive, @NotNull final PersistentDataAdapterContext context) {
        try (final ByteArrayInputStream bais = new ByteArrayInputStream(primitive);
             final DataInputStream dataInputStream = new DataInputStream(bais)) {
            final int clickSellAmount = dataInputStream.readInt();
            final int hotItemSoldAmountMapSize = dataInputStream.read();
            final Map<Material, Integer> hotItemSoldAmountMap = new HashMap<Material, Integer>(hotItemSoldAmountMapSize);
            for (int i = 0; i < hotItemSoldAmountMapSize; ++i) {
                final String materialName = dataInputStream.readUTF();
                final Material material = Material.valueOf(materialName);
                final int amount = dataInputStream.readInt();
                hotItemSoldAmountMap.put(material, amount);
            }
            final int categoryLevels = dataInputStream.read();
            final Map<String, Integer> categoryLevelsMap = new HashMap<String, Integer>(categoryLevels);
            for (int j = 0; j < categoryLevels; ++j) {
                categoryLevelsMap.put(dataInputStream.readUTF(), dataInputStream.readInt());
            }
            final int sellItemDataMapSize = dataInputStream.readInt();
            final Map<Material, SellItemData> sellItemDataMap = new HashMap<Material, SellItemData>(sellItemDataMapSize);
            for (int k = 0; k < sellItemDataMapSize; ++k) {
                final String materialName2 = dataInputStream.readUTF();
                final Material material2 = Material.valueOf(materialName2);
                final int sold = dataInputStream.readInt();
                final boolean autoSellEnabled = dataInputStream.readBoolean();
                final SellItemData sellItemData = new SellItemData(sold, autoSellEnabled);
                sellItemDataMap.put(material2, sellItemData);
            }
            return new PlayerData(sellItemDataMap, hotItemSoldAmountMap, categoryLevelsMap, clickSellAmount);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
}
