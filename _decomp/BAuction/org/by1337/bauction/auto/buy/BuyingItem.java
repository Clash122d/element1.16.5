// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.auto.buy;

import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.by1337.bauction.serialize.SerializeUtils;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.Collection;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.bauction.util.auction.TagUtil;
import org.by1337.blib.BLib;
import org.bukkit.inventory.ItemStack;
import java.util.HashSet;
import org.by1337.bauction.api.serialize.SerializableToByteArray;

public class BuyingItem implements SerializableToByteArray
{
    private final String item;
    private double maxPrice;
    private int buyChance;
    private boolean buyOnlyEquals;
    private final HashSet<String> tags;
    private transient ItemStack itemStack;
    private final int page;
    private final int slot;
    
    public BuyingItem(final double maxPrice, final int buyChance, final ItemStack itemStack, final int page, final int slot) {
        this.item = BLib.getApi().getItemStackSerialize().serialize(itemStack);
        this.maxPrice = maxPrice;
        this.buyChance = buyChance;
        this.itemStack = itemStack;
        this.tags = TagUtil.getTags(itemStack);
        this.page = page;
        this.slot = slot;
    }
    
    public BuyingItem(final String item, final double maxPrice, final int buyChance, final boolean buyOnlyEquals, final HashSet<String> tags, final int page, final int slot) {
        this.item = item;
        this.maxPrice = maxPrice;
        this.buyChance = buyChance;
        this.buyOnlyEquals = buyOnlyEquals;
        this.tags = tags;
        this.page = page;
        this.slot = slot;
    }
    
    public ItemStack getItemStack() {
        if (this.itemStack == null) {
            this.itemStack = BLib.getApi().getItemStackSerialize().deserialize(this.item);
        }
        return this.itemStack.clone();
    }
    
    public boolean canBuy(final SellItem sellItem) {
        if (sellItem.getPrice() / sellItem.getAmount() > this.maxPrice) {
            return false;
        }
        final TagsEqualsState state = this.checkTags(sellItem.getTags());
        return state != TagsEqualsState.NOT_EQUALS && (!this.buyOnlyEquals || state == TagsEqualsState.EQUALS);
    }
    
    public TagsEqualsState checkTags(final Collection<String> tags) {
        for (final String tag : this.tags) {
            if (!tags.contains(tag)) {
                return TagsEqualsState.NOT_EQUALS;
            }
        }
        return (this.tags.size() == tags.size()) ? TagsEqualsState.EQUALS : TagsEqualsState.HAS_ADDITIONAL_TAGS;
    }
    
    public void setMaxPrice(final double maxPrice) {
        this.maxPrice = maxPrice;
    }
    
    public void setBuyChance(final int buyChance) {
        this.buyChance = buyChance;
    }
    
    public void setBuyOnlyEquals(final boolean buyOnlyEquals) {
        this.buyOnlyEquals = buyOnlyEquals;
    }
    
    public String getItem() {
        return this.item;
    }
    
    public double getMaxPrice() {
        return this.maxPrice;
    }
    
    public int getBuyChance() {
        return this.buyChance;
    }
    
    public boolean isBuyOnlyEquals() {
        return this.buyOnlyEquals;
    }
    
    public HashSet<String> getTags() {
        return this.tags;
    }
    
    public int getPage() {
        return this.page;
    }
    
    public int getSlot() {
        return this.slot;
    }
    
    @Override
    public byte[] getBytes() throws IOException {
        try (final ByteArrayOutputStream out = new ByteArrayOutputStream();
             final DataOutputStream data = new DataOutputStream(out)) {
            data.writeUTF(this.item);
            data.writeDouble(this.maxPrice);
            data.writeInt(this.buyChance);
            data.writeBoolean(this.buyOnlyEquals);
            SerializeUtils.writeCollectionToStream(data, this.tags);
            data.writeInt(this.page);
            data.writeInt(this.slot);
            data.flush();
            return out.toByteArray();
        }
    }
    
    public static BuyingItem fromBytes(final byte[] arr) throws IOException {
        try (final DataInputStream in = new DataInputStream(new ByteArrayInputStream(arr))) {
            final String item = in.readUTF();
            final double maxPrice = in.readDouble();
            final int buyChance = in.readInt();
            final boolean buyOnlyEquals = in.readBoolean();
            final HashSet<String> tags = new HashSet<String>(SerializeUtils.readCollectionFromStream(in));
            final int page = in.readInt();
            final int slot = in.readInt();
            return new BuyingItem(item, maxPrice, buyChance, buyOnlyEquals, tags, page, slot);
        }
    }
    
    public enum TagsEqualsState
    {
        EQUALS, 
        NOT_EQUALS, 
        HAS_ADDITIONAL_TAGS;
    }
}
