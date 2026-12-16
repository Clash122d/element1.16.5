// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.kernel;

import java.util.stream.Stream;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.by1337.bauction.serialize.SerializeUtils;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import java.util.function.Function;
import org.by1337.bauction.util.auction.Category;
import org.bukkit.Bukkit;
import org.by1337.bauction.lang.Lang;
import org.by1337.bauction.util.common.NumberUtil;
import java.util.function.Supplier;
import java.util.Objects;
import org.by1337.blib.BLib;
import org.by1337.blib.util.Pair;
import org.by1337.bauction.util.auction.TagUtil;
import org.bukkit.entity.Player;
import java.util.Collections;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.Main;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Arrays;
import org.by1337.bauction.util.id.CUniqueName;
import java.sql.ResultSet;
import java.util.Collection;
import org.by1337.bauction.db.kernel.util.InsertBuilder;
import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.by1337.bauction.api.util.UniqueName;
import java.util.Set;
import java.util.UUID;
import org.by1337.bauction.api.auc.ItemHolder;
import org.by1337.bauction.api.serialize.SerializableToByteArray;
import org.by1337.blib.chat.placeholder.Placeholder;

public class SellItem extends Placeholder implements SerializableToByteArray, ItemHolder
{
    final String item;
    final String sellerName;
    final UUID sellerUuid;
    final double price;
    final boolean saleByThePiece;
    final Set<String> tags;
    final long timeListedForSale;
    final long removalDate;
    final UniqueName uniqueName;
    final Material material;
    final int amount;
    final double priceForOne;
    final Set<String> sellFor;
    @Nullable
    transient ItemStack itemStack;
    final String server;
    final boolean compressed;
    
    public static CSellItemBuilder builder() {
        return new CSellItemBuilder();
    }
    
    public String toSql(final String table) {
        final InsertBuilder insertBuilder = new InsertBuilder(table);
        insertBuilder.add("uuid", this.uniqueName.getKey());
        insertBuilder.add("seller_uuid", this.sellerUuid.toString());
        insertBuilder.add("item", this.item);
        insertBuilder.add("seller_name", this.sellerName);
        insertBuilder.add("price", this.price);
        insertBuilder.add("sale_by_the_piece", this.saleByThePiece);
        insertBuilder.add("tags", listToString(this.tags));
        insertBuilder.add("time_listed_for_sale", this.timeListedForSale);
        insertBuilder.add("removal_date", this.removalDate);
        insertBuilder.add("material", this.material.name());
        insertBuilder.add("amount", this.amount);
        insertBuilder.add("price_for_one", this.priceForOne);
        insertBuilder.add("sell_for", listToString(this.sellFor));
        insertBuilder.add("server", this.server);
        insertBuilder.add("compressed", this.compressed);
        return insertBuilder.build();
    }
    
    public static SellItem fromResultSet(final ResultSet resultSet) throws SQLException {
        return builder().uniqueName(new CUniqueName(resultSet.getString("uuid"))).sellerUuid(UUID.fromString(resultSet.getString("seller_uuid"))).item(resultSet.getString("item")).sellerName(resultSet.getString("seller_name")).price(resultSet.getDouble("price")).saleByThePiece(resultSet.getBoolean("sale_by_the_piece")).tags(new HashSet<String>(Arrays.stream(resultSet.getString("tags").split(",")).filter(s -> !s.isEmpty()).toList())).timeListedForSale(resultSet.getLong("time_listed_for_sale")).removalDate(resultSet.getLong("removal_date")).material(Material.valueOf(resultSet.getString("material"))).amount(resultSet.getInt("amount")).priceForOne(resultSet.getDouble("price_for_one")).sellFor(new HashSet<String>(Arrays.stream(resultSet.getString("sell_for").split(",")).filter(s -> !s.isEmpty()).toList())).server(resultSet.getString("server")).compressed(resultSet.getBoolean("compressed")).build();
    }
    
    private static String listToString(final Collection<? extends CharSequence> collection) {
        return String.join(",", collection);
    }
    
    public SellItem(final String item, final String sellerName, final UUID sellerUuid, final double price, final boolean saleByThePiece, final Set<String> tags, final long timeListedForSale, final long removalDate, final UniqueName uniqueName, final Material material, final int amount, final double priceForOne, final Set<String> sellFor, @Nullable final ItemStack itemStack, final String server, final boolean compressed) {
        this.server = server;
        this.item = item;
        this.sellerName = sellerName;
        this.sellerUuid = sellerUuid;
        this.price = price;
        this.saleByThePiece = saleByThePiece;
        this.tags = tags;
        this.timeListedForSale = timeListedForSale;
        this.removalDate = removalDate;
        this.uniqueName = uniqueName;
        this.material = material;
        this.amount = amount;
        this.priceForOne = priceForOne;
        this.sellFor = sellFor;
        this.itemStack = itemStack;
        this.compressed = compressed;
        this.init();
    }
    
    public SellItem(final String item, final String sellerName, final UUID sellerUuid, final double price, final boolean saleByThePiece, final Set<String> tags, final long timeListedForSale, final long removalDate, final UniqueName uniqueName, final Material material, final int amount, final double priceForOne, @Nullable final ItemStack itemStack, final boolean compressed) {
        this.item = item;
        this.sellerName = sellerName;
        this.sellerUuid = sellerUuid;
        this.price = price;
        this.saleByThePiece = saleByThePiece;
        this.tags = tags;
        this.timeListedForSale = timeListedForSale;
        this.removalDate = removalDate;
        this.uniqueName = uniqueName;
        this.material = material;
        this.amount = amount;
        this.priceForOne = priceForOne;
        this.itemStack = itemStack;
        this.compressed = compressed;
        this.sellFor = new HashSet<String>();
        this.server = Main.getServerId();
        this.init();
    }
    
    public SellItem(final String item, final String sellerName, final UUID sellerUuid, final double price, final boolean saleByThePiece, final Set<String> tags, final long timeListedForSale, final long removalDate, final UniqueName uniqueName, final Material material, final int amount, final double priceForOne, final boolean compressed) {
        this.item = item;
        this.sellerName = sellerName;
        this.sellerUuid = sellerUuid;
        this.price = price;
        this.saleByThePiece = saleByThePiece;
        this.tags = tags;
        this.timeListedForSale = timeListedForSale;
        this.removalDate = removalDate;
        this.uniqueName = uniqueName;
        this.material = material;
        this.amount = amount;
        this.priceForOne = priceForOne;
        this.compressed = compressed;
        this.sellFor = new HashSet<String>();
        this.server = Main.getServerId();
        this.init();
    }
    
    public SellItem(@NotNull final String item, @NotNull final String sellerName, @NotNull final UUID sellerUuid, final double price, final boolean saleByThePiece, @NotNull final Set<String> tags, final long saleDuration, @NotNull final Material material, final int amount, final boolean compressed) {
        this.item = item;
        this.sellerName = sellerName;
        this.sellerUuid = sellerUuid;
        this.price = price;
        this.saleByThePiece = saleByThePiece;
        this.tags = Collections.unmodifiableSet((Set<? extends String>)tags);
        this.timeListedForSale = System.currentTimeMillis();
        this.removalDate = System.currentTimeMillis() + saleDuration;
        this.uniqueName = Main.getUniqueNameGenerator().getNextCombination();
        this.material = material;
        this.amount = amount;
        this.compressed = compressed;
        this.priceForOne = price / amount;
        this.sellFor = new HashSet<String>();
        this.server = Main.getServerId();
        this.init();
    }
    
    public SellItem(@NotNull final Player seller, @NotNull final ItemStack itemStack, final double price, final long saleDuration) {
        this(seller, itemStack, price, saleDuration, true);
    }
    
    public SellItem(@NotNull final Player seller, @NotNull final ItemStack itemStack, final double price, final long saleDuration, final boolean saleByThePiece) {
        final Pair<String, Boolean> pair = serializeItemStack(itemStack);
        this.item = (String)pair.getLeft();
        this.compressed = (boolean)pair.getRight();
        this.sellerName = seller.getName();
        this.sellerUuid = seller.getUniqueId();
        this.price = price;
        this.saleByThePiece = saleByThePiece;
        this.tags = Collections.unmodifiableSet((Set<? extends String>)TagUtil.getTags(itemStack));
        this.timeListedForSale = System.currentTimeMillis();
        this.removalDate = System.currentTimeMillis() + saleDuration;
        this.uniqueName = Main.getUniqueNameGenerator().getNextCombination();
        this.material = itemStack.getType();
        this.amount = itemStack.getAmount();
        this.priceForOne = price / this.amount;
        this.sellFor = new HashSet<String>();
        this.server = Main.getServerId();
        this.init();
    }
    
    public static Pair<String, Boolean> serializeItemStack(final ItemStack itemStack) {
        final String temp = BLib.getApi().getItemStackSerialize().serialize(itemStack);
        if (temp.getBytes().length > Main.getCfg().getCompressIfMoreThan()) {
            return (Pair<String, Boolean>)Pair.of((Object)BLib.getApi().getItemStackSerialize().serializeAndCompress(itemStack), (Object)true);
        }
        return (Pair<String, Boolean>)Pair.of((Object)temp, (Object)false);
    }
    
    public SellItem(final String sellerName, final UUID sellerUuid, @NotNull final ItemStack itemStack, final double price, final long saleDuration, final boolean saleByThePiece) {
        final Pair<String, Boolean> pair = serializeItemStack(itemStack);
        this.item = (String)pair.getLeft();
        this.compressed = (boolean)pair.getRight();
        this.sellerName = sellerName;
        this.sellerUuid = sellerUuid;
        this.price = price;
        this.saleByThePiece = saleByThePiece;
        this.tags = Collections.unmodifiableSet((Set<? extends String>)TagUtil.getTags(itemStack));
        this.timeListedForSale = System.currentTimeMillis();
        this.removalDate = System.currentTimeMillis() + saleDuration;
        this.uniqueName = Main.getUniqueNameGenerator().getNextCombination();
        this.material = itemStack.getType();
        this.amount = itemStack.getAmount();
        this.priceForOne = price / this.amount;
        this.sellFor = new HashSet<String>();
        this.server = Main.getServerId();
        this.init();
    }
    
    private void init() {
        final String s = "{seller_uuid}";
        final UUID sellerUuid = this.sellerUuid;
        Objects.requireNonNull(sellerUuid);
        this.registerPlaceholder(s, (Supplier)sellerUuid::toString);
        this.registerPlaceholder("{seller_name}", () -> this.sellerName);
        this.registerPlaceholder("{price}", () -> NumberUtil.format(this.price));
        this.registerPlaceholder("{price_format}", () -> NumberUtil.formatNumberWithThousandsSeparator(this.price));
        this.registerPlaceholder("{sale_by_the_piece}", () -> String.valueOf(this.saleByThePiece));
        this.registerPlaceholder("{sale_by_the_piece_format}", () -> this.saleByThePiece ? Lang.getMessage("sale-by-the-piece-format-on") : Lang.getMessage("sale-by-the-piece-format-off"));
        this.registerPlaceholder("{expires}", () -> Main.getTimeUtil().getFormat(this.removalDate));
        this.registerPlaceholder("{price_for_one}", () -> NumberUtil.format(this.priceForOne));
        this.registerPlaceholder("{price_for_one_format}", () -> NumberUtil.formatNumberWithThousandsSeparator(this.priceForOne));
        this.registerPlaceholder("{material}", () -> String.valueOf(this.material));
        this.registerPlaceholder("{amount}", () -> String.valueOf(this.amount));
        this.registerPlaceholder("{id}", () -> String.valueOf(this.uniqueName.getKey()));
        this.registerPlaceholder("{sale_time}", () -> String.valueOf(this.timeListedForSale / 1000L));
        this.registerPlaceholder("{item_name}", () -> (this.getItemStack().getItemMeta() != null && this.getItemStack().getItemMeta().hasDisplayName()) ? this.getItemStack().getItemMeta().getDisplayName() : Lang.getMessage(this.getMaterial().name().toLowerCase()));
        this.registerPlaceholder("{seller_is_online}", () -> Bukkit.getPlayer(this.sellerUuid) != null);
        this.registerPlaceholder("{seller_is_online_format}", () -> (Bukkit.getPlayer(this.sellerUuid) != null) ? Lang.getMessage("online-seller") : Lang.getMessage("offline-seller"));
        final String tags = this.tags.stream().flatMap(x -> Main.getCfg().getCategoryMap().values().stream().filter(a -> a.tags().contains(x))).distinct().map((Function<? super Object, ? extends String>)Category::rawName).reduce((s, s2) -> s + ", " + s2).orElse("\u041d\u0435\u0442");
        this.registerPlaceholder("{categories}", () -> tags);
    }
    
    @Deprecated(forRemoval = true)
    static SellItem parse(final SellItem item) {
        return item;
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
        return this.item != null && this.sellerName != null && this.sellerUuid != null && this.tags != null && this.uniqueName != null && this.material != null && this.sellFor != null && this.server != null;
    }
    
    public byte[] getBytes() throws IOException {
        try (final ByteArrayOutputStream out = new ByteArrayOutputStream();
             final DataOutputStream data = new DataOutputStream(out)) {
            data.writeUTF(this.item);
            data.writeUTF(this.sellerName);
            SerializeUtils.writeUUID(this.sellerUuid, data);
            data.writeDouble(this.price);
            data.writeBoolean(this.saleByThePiece);
            SerializeUtils.writeCollectionToStream(data, this.tags);
            data.writeLong(this.timeListedForSale);
            data.writeLong(this.removalDate);
            data.writeUTF(this.uniqueName.getKey());
            data.writeUTF(this.material.name());
            data.writeInt(this.amount);
            data.writeDouble(this.priceForOne);
            SerializeUtils.writeCollectionToStream(data, this.sellFor);
            data.writeUTF(this.server);
            data.writeBoolean(this.compressed);
            data.flush();
            return out.toByteArray();
        }
    }
    
    public static SellItem fromBytes(final byte[] arr) throws IOException {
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
            final boolean compressed = in.readBoolean();
            return new SellItem(item, sellerName, sellerUuid, price, saleByThePiece, tags, timeListedForSale, removalDate, uniqueName, material, amount, priceForOne, sellFor, null, server, compressed);
        }
    }
    
    public boolean hasAllTags(final Category category) {
        return this.tags.containsAll(category.tags());
    }
    
    public String getItem() {
        return this.item;
    }
    
    public String getSellerName() {
        return this.sellerName;
    }
    
    public UUID getSellerUuid() {
        return this.sellerUuid;
    }
    
    public double getPrice() {
        return this.price;
    }
    
    public boolean isSaleByThePiece() {
        return this.saleByThePiece;
    }
    
    public Set<String> getTags() {
        return this.tags;
    }
    
    public long getTimeListedForSale() {
        return this.timeListedForSale;
    }
    
    public long getRemovalDate() {
        return this.removalDate;
    }
    
    public UniqueName getUniqueName() {
        return this.uniqueName;
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public double getPriceForOne() {
        return this.priceForOne;
    }
    
    public String toString() {
        return "SellItem{item='" + this.item + "', sellerName='" + this.sellerName + "', sellerUuid=" + String.valueOf(this.sellerUuid) + ", price=" + this.price + ", saleByThePiece=" + this.saleByThePiece + ", tags=" + String.valueOf(this.tags) + ", timeListedForSale=" + this.timeListedForSale + ", removalDate=" + this.removalDate + ", uniqueName=" + String.valueOf(this.uniqueName) + ", material=" + String.valueOf(this.material) + ", amount=" + this.amount + ", priceForOne=" + this.priceForOne + ", sellFor=" + String.valueOf(this.sellFor) + ", server='" + this.server + "'}";
    }
    
    public String getServer() {
        return this.server;
    }
    
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SellItem sellItem = (SellItem)o;
        return Double.compare(this.price, sellItem.price) == 0 && this.saleByThePiece == sellItem.saleByThePiece && this.timeListedForSale == sellItem.timeListedForSale && this.removalDate == sellItem.removalDate && this.amount == sellItem.amount && Double.compare(this.priceForOne, sellItem.priceForOne) == 0 && Objects.equals(this.item, sellItem.item) && Objects.equals(this.sellerName, sellItem.sellerName) && Objects.equals(this.sellerUuid, sellItem.sellerUuid) && Objects.equals(this.tags, sellItem.tags) && Objects.equals(this.uniqueName, sellItem.uniqueName) && this.material == sellItem.material && Objects.equals(this.sellFor, sellItem.sellFor) && Objects.equals(this.server, sellItem.server) && this.compressed == sellItem.compressed;
    }
    
    public int hashCode() {
        return Objects.hash(this.item, this.sellerName, this.sellerUuid, this.price, this.saleByThePiece, this.tags, this.timeListedForSale, this.removalDate, this.uniqueName, this.material, this.amount, this.priceForOne, this.sellFor, this.server, this.compressed);
    }
    
    public boolean isCompressed() {
        return this.compressed;
    }
    
    public static class CSellItemBuilder
    {
        private String item;
        private String sellerName;
        private UUID sellerUuid;
        private double price;
        private boolean saleByThePiece;
        private Set<String> tags;
        private long timeListedForSale;
        private long removalDate;
        private UniqueName uniqueName;
        private Material material;
        private int amount;
        private double priceForOne;
        private Set<String> sellFor;
        private ItemStack itemStack;
        private String server;
        private boolean compressed;
        
        CSellItemBuilder() {
        }
        
        public CSellItemBuilder item(final String item) {
            this.item = item;
            return this;
        }
        
        public CSellItemBuilder sellerName(final String sellerName) {
            this.sellerName = sellerName;
            return this;
        }
        
        public CSellItemBuilder server(final String server) {
            this.server = server;
            return this;
        }
        
        public CSellItemBuilder sellerUuid(final UUID sellerUuid) {
            this.sellerUuid = sellerUuid;
            return this;
        }
        
        public CSellItemBuilder price(final double price) {
            this.price = price;
            return this;
        }
        
        public CSellItemBuilder saleByThePiece(final boolean saleByThePiece) {
            this.saleByThePiece = saleByThePiece;
            return this;
        }
        
        public CSellItemBuilder tags(final Set<String> tags) {
            this.tags = tags;
            return this;
        }
        
        public CSellItemBuilder timeListedForSale(final long timeListedForSale) {
            this.timeListedForSale = timeListedForSale;
            return this;
        }
        
        public CSellItemBuilder removalDate(final long removalDate) {
            this.removalDate = removalDate;
            return this;
        }
        
        public CSellItemBuilder uniqueName(final UniqueName uniqueName) {
            this.uniqueName = uniqueName;
            return this;
        }
        
        public CSellItemBuilder material(final Material material) {
            this.material = material;
            return this;
        }
        
        public CSellItemBuilder amount(final int amount) {
            this.amount = amount;
            return this;
        }
        
        public CSellItemBuilder priceForOne(final double priceForOne) {
            this.priceForOne = priceForOne;
            return this;
        }
        
        public CSellItemBuilder sellFor(final Set<String> sellFor) {
            this.sellFor = sellFor;
            return this;
        }
        
        public CSellItemBuilder itemStack(final ItemStack itemStack) {
            this.itemStack = itemStack;
            return this;
        }
        
        public CSellItemBuilder compressed(final boolean compressed) {
            this.compressed = compressed;
            return this;
        }
        
        public SellItem build() {
            return new SellItem(this.item, this.sellerName, this.sellerUuid, this.price, this.saleByThePiece, this.tags, this.timeListedForSale, this.removalDate, this.uniqueName, this.material, this.amount, this.priceForOne, this.sellFor, this.itemStack, this.server, this.compressed);
        }
    }
}
