// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.kernel;

import java.util.Arrays;
import java.util.Objects;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.by1337.bauction.serialize.SerializeUtils;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import org.by1337.blib.BLib;
import org.by1337.bauction.lang.Lang;
import org.by1337.bauction.Main;
import org.jetbrains.annotations.NotNull;
import java.sql.SQLException;
import org.by1337.bauction.util.id.CUniqueName;
import java.sql.ResultSet;
import org.by1337.bauction.db.kernel.util.InsertBuilder;
import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.ItemStack;
import org.by1337.bauction.api.util.UniqueName;
import java.util.UUID;
import org.by1337.bauction.api.auc.ItemHolder;
import org.by1337.bauction.api.serialize.SerializableToByteArray;
import org.by1337.blib.chat.placeholder.Placeholder;

public class UnsoldItem extends Placeholder implements SerializableToByteArray, ItemHolder
{
    final String item;
    final long expired;
    final UUID sellerUuid;
    final UniqueName uniqueName;
    final long deleteVia;
    @Nullable
    private transient ItemStack itemStack;
    final boolean compressed;
    
    public String toSql(final String table) {
        final InsertBuilder insertBuilder = new InsertBuilder(table);
        insertBuilder.add("uuid", this.uniqueName.getKey());
        insertBuilder.add("seller_uuid", this.sellerUuid.toString());
        insertBuilder.add("item", this.item);
        insertBuilder.add("delete_via", this.deleteVia);
        insertBuilder.add("expired", this.expired);
        insertBuilder.add("compressed", this.compressed);
        return insertBuilder.build();
    }
    
    public static UnsoldItem fromResultSet(final ResultSet resultSet) throws SQLException {
        final String item = resultSet.getString("item");
        final long expired = resultSet.getLong("expired");
        final String sellerUuidString = resultSet.getString("seller_uuid");
        final UniqueName uniqueName = new CUniqueName(resultSet.getString("uuid"));
        final long deleteVia = resultSet.getLong("delete_via");
        final boolean compressed = resultSet.getBoolean("compressed");
        return new UnsoldItem(item, expired, UUID.fromString(sellerUuidString), uniqueName, deleteVia, compressed);
    }
    
    public UnsoldItem(final String item, final long expired, final UUID sellerUuid, final UniqueName uniqueName, final long deleteVia, final boolean compressed) {
        this.item = item;
        this.expired = expired;
        this.sellerUuid = sellerUuid;
        this.uniqueName = uniqueName;
        this.deleteVia = deleteVia;
        this.compressed = compressed;
        this.init();
    }
    
    public UnsoldItem(final String item, final long expired, final UUID sellerUuid, final UniqueName uniqueName, final long deleteVia, @Nullable final ItemStack itemStack, final boolean compressed) {
        this.item = item;
        this.expired = expired;
        this.sellerUuid = sellerUuid;
        this.uniqueName = uniqueName;
        this.deleteVia = deleteVia;
        this.itemStack = itemStack;
        this.compressed = compressed;
        this.init();
    }
    
    public UnsoldItem(@NotNull final String item, @NotNull final UUID sellerUuid, final long expired, final long deleteVia, final boolean compressed) {
        this.item = item;
        this.expired = expired;
        this.sellerUuid = sellerUuid;
        this.deleteVia = deleteVia;
        this.compressed = compressed;
        this.uniqueName = Main.getUniqueNameGenerator().getNextCombination();
        this.init();
    }
    
    private void init() {
        this.registerPlaceholder("{expired}", () -> Main.getTimeUtil().getFormat(this.expired));
        this.registerPlaceholder("{delete_via}", () -> Main.getTimeUtil().getFormat(this.deleteVia));
        this.registerPlaceholder("{id}", () -> String.valueOf(this.uniqueName.getKey()));
        this.registerPlaceholder("{item_name}", () -> (this.getItemStack().getItemMeta() != null && this.getItemStack().getItemMeta().hasDisplayName()) ? this.getItemStack().getItemMeta().getDisplayName() : Lang.getMessage(this.getItemStack().getType().name().toLowerCase()));
    }
    
    public ItemStack getItemStack() {
        if (this.itemStack == null) {
            if (this.compressed) {
                this.itemStack = BLib.getApi().getItemStackSerialize().decompressAndDeserialize(this.item);
            }
            else {
                this.itemStack = BLib.getApi().getItemStackSerialize().deserialize(this.item);
            }
        }
        return this.itemStack.clone();
    }
    
    public boolean isValid() {
        return this.item != null && this.sellerUuid != null && this.uniqueName != null;
    }
    
    public byte[] getBytes() throws IOException {
        try (final ByteArrayOutputStream out = new ByteArrayOutputStream();
             final DataOutputStream data = new DataOutputStream(out)) {
            data.writeUTF(this.item);
            data.writeLong(this.expired);
            SerializeUtils.writeUUID(this.sellerUuid, data);
            data.writeUTF(this.uniqueName.getKey());
            data.writeLong(this.deleteVia);
            data.writeBoolean(this.compressed);
            data.flush();
            return out.toByteArray();
        }
    }
    
    public static UnsoldItem fromBytes(final byte[] arr) throws IOException {
        try (final DataInputStream in = new DataInputStream(new ByteArrayInputStream(arr))) {
            final String item = in.readUTF();
            final long expired = in.readLong();
            final UUID sellerUuid = SerializeUtils.readUUID(in);
            final UniqueName uniqueName = new CUniqueName(in.readUTF());
            final long deleteVia = in.readLong();
            final boolean compressed = in.readBoolean();
            return new UnsoldItem(item, expired, sellerUuid, uniqueName, deleteVia, compressed);
        }
    }
    
    public String getItem() {
        return this.item;
    }
    
    public long getExpired() {
        return this.expired;
    }
    
    public UUID getSellerUuid() {
        return this.sellerUuid;
    }
    
    public UniqueName getUniqueName() {
        return this.uniqueName;
    }
    
    public long getDeleteVia() {
        return this.deleteVia;
    }
    
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnsoldItem that = (UnsoldItem)o;
        return this.expired == that.expired && this.deleteVia == that.deleteVia && Objects.equals(this.item, that.item) && Objects.equals(this.sellerUuid, that.sellerUuid) && Objects.equals(this.uniqueName, that.uniqueName) && this.compressed == that.compressed;
    }
    
    public int hashCode() {
        return Arrays.hashCode(this.uniqueName.getKey().toCharArray());
    }
    
    public String toString() {
        return "UnsoldItem{item='" + this.item + "', expired=" + this.expired + ", sellerUuid=" + String.valueOf(this.sellerUuid) + ", uniqueName=" + String.valueOf(this.uniqueName) + ", deleteVia=" + this.deleteVia;
    }
}
