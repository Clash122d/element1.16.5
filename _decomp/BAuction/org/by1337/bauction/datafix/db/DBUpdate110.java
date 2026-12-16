// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.datafix.db;

import java.util.Set;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.util.HashSet;
import org.by1337.bauction.api.util.UniqueName;
import java.util.UUID;
import org.by1337.bauction.util.id.CUniqueName;
import org.by1337.bauction.serialize.SerializeUtils;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.bauction.db.kernel.UnsoldItem;
import java.util.List;
import org.by1337.bauction.api.serialize.SerializableToByteArray;
import java.util.Collection;
import org.by1337.bauction.serialize.FileUtil;
import java.io.File;
import org.by1337.bauction.Main;
import java.io.IOException;

public class DBUpdate110
{
    public void update() throws IOException {
        this.updateSellItems();
        this.updateUnsoldItems();
    }
    
    private void updateUnsoldItems() throws IOException {
        final File home = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/data");
        if (!home.exists()) {
            home.mkdir();
        }
        final File fItems = new File(String.valueOf(home) + "/unsoldItems.bauc");
        if (!fItems.exists()) {
            return;
        }
        final List<UnsoldItem> items = FileUtil.read(fItems, DBUpdate110::fromBytesUnsoldItem);
        if (items.isEmpty()) {
            return;
        }
        Main.getMessage().logger("loaded %s deprecated unsold items!", new Object[] { items.size() });
        FileUtil.write(fItems, items);
        Main.getMessage().logger("unsold items updated!");
    }
    
    private void updateSellItems() throws IOException {
        final File home = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/data");
        if (!home.exists()) {
            home.mkdir();
        }
        final File fItems = new File(String.valueOf(home) + "/items.bauc");
        if (!fItems.exists()) {
            return;
        }
        final List<SellItem> items = FileUtil.read(fItems, DBUpdate110::fromBytesSellItem);
        if (items.isEmpty()) {
            return;
        }
        Main.getMessage().logger("loaded %s deprecated sell items!", new Object[] { items.size() });
        FileUtil.write(fItems, items);
        Main.getMessage().logger("sell items updated!");
    }
    
    private static UnsoldItem fromBytesUnsoldItem(final byte[] arr) throws IOException {
        try (final DataInputStream in = new DataInputStream(new ByteArrayInputStream(arr))) {
            final String item = in.readUTF();
            final long expired = in.readLong();
            final UUID sellerUuid = SerializeUtils.readUUID(in);
            final UniqueName uniqueName = new CUniqueName(in.readUTF());
            final long deleteVia = in.readLong();
            return new UnsoldItem(item, expired, sellerUuid, uniqueName, deleteVia, false);
        }
    }
    
    private static SellItem fromBytesSellItem(final byte[] arr) throws IOException {
        try (final DataInputStream in = new DataInputStream(new ByteArrayInputStream(arr))) {
            final String item = in.readUTF();
            final String sellerName = in.readUTF();
            final UUID sellerUuid = SerializeUtils.readUUID(in);
            final double price = in.readDouble();
            final boolean saleByThePiece = in.readBoolean();
            final Set<String> tags = new HashSet<String>(SerializeUtils.readCollectionFromStream(in));
            final long timeListedForSale = in.readLong();
            final long removalDate = in.readLong();
            final UniqueName uniqueName = new CUniqueName(in.readUTF());
            final Material material = Material.valueOf(in.readUTF());
            final int amount = in.readInt();
            final double priceForOne = in.readDouble();
            final Set<String> sellFor = new HashSet<String>(SerializeUtils.readCollectionFromStream(in));
            final String server = in.readUTF();
            return new SellItem(item, sellerName, sellerUuid, price, saleByThePiece, tags, timeListedForSale, removalDate, uniqueName, material, amount, priceForOne, sellFor, null, server, false);
        }
    }
}
