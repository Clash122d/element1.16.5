// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.kernel;

import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.by1337.bauction.serialize.SerializeUtils;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import java.sql.SQLException;
import java.sql.ResultSet;
import org.by1337.bauction.Main;
import org.jetbrains.annotations.NotNull;
import java.util.Objects;
import java.util.UUID;
import org.by1337.bauction.api.serialize.SerializableToByteArray;
import org.by1337.blib.chat.placeholder.Placeholder;

public class User extends Placeholder implements SerializableToByteArray
{
    final String nickName;
    final UUID uuid;
    int dealCount;
    double dealSum;
    private transient int externalSlots;
    private transient long externalSellTime;
    private transient int lastHash;
    
    public boolean hasChanges() {
        return Objects.hash(this.dealCount, this.dealSum) != this.lastHash;
    }
    
    public void updateHash() {
        this.lastHash = Objects.hash(this.dealCount, this.dealSum);
    }
    
    public User(final String nickName, final UUID uuid, final int dealCount, final double dealSum) {
        this.externalSlots = 0;
        this.externalSellTime = 0L;
        this.nickName = nickName;
        this.uuid = uuid;
        this.dealCount = dealCount;
        this.dealSum = dealSum;
        this.init();
    }
    
    public User(@NotNull final String nickName, @NotNull final UUID uuid) {
        this.externalSlots = 0;
        this.externalSellTime = 0L;
        this.nickName = nickName;
        this.uuid = uuid;
        this.init();
    }
    
    private void init() {
        this.registerPlaceholder("{user_uuid}", () -> String.valueOf(this.uuid));
        this.registerPlaceholder("{deal_sum}", () -> String.valueOf(this.dealSum));
        this.registerPlaceholder("{nick_name}", () -> String.valueOf(this.nickName));
        this.registerPlaceholder("{deal_count}", () -> String.valueOf(this.dealCount));
        this.registerPlaceholder("{selling_item_count}", () -> String.valueOf(Main.getStorage().sellItemsCountByUser(this.uuid)));
        this.registerPlaceholder("{not_sold_item_count}", () -> String.valueOf(Main.getStorage().unsoldItemsCountByUser(this.uuid)));
        this.registerPlaceholder("{external_slots}", () -> String.valueOf(this.externalSlots));
        this.registerPlaceholder("{slots_count}", () -> String.valueOf(Main.getCfg().getMaxSlots() + this.externalSlots));
        this.registerPlaceholder("{external_sell_time}", () -> String.valueOf(Main.getTimeUtil().getFormat(this.externalSellTime, false)));
    }
    
    public String toSql(final String table) {
        return String.format("INSERT INTO %s (uuid, name, deal_count, deal_sum) VALUES ('%s', '%s', %s, %s)", table, this.uuid, this.nickName, this.dealCount, this.dealSum);
    }
    
    public String toSqlUpdate(final String table) {
        return String.format("UPDATE %s SET name = '%s', deal_count = %s, deal_sum = %s WHERE uuid = '%s'", table, this.nickName, this.dealCount, this.dealSum, this.uuid);
    }
    
    public static User fromResultSet(final ResultSet resultSet) throws SQLException {
        final String nickName = resultSet.getString("name");
        final UUID uuid = UUID.fromString(resultSet.getString("uuid"));
        final int dealCount = resultSet.getInt("deal_count");
        final double dealSum = resultSet.getDouble("deal_sum");
        return new User(nickName, uuid, dealCount, dealSum);
    }
    
    public boolean isValid() {
        return this.nickName != null && this.uuid != null;
    }
    
    public void setExternalSlots(final int externalSlots) {
        this.externalSlots = externalSlots;
    }
    
    public void setExternalSellTime(final long externalSellTime) {
        this.externalSellTime = externalSellTime;
    }
    
    public String toString() {
        return "User{nickName='" + this.nickName + "', uuid=" + String.valueOf(this.uuid) + ", externalSlots=" + this.externalSlots + ", externalSellTime=" + this.externalSellTime + ", dealCount=" + this.dealCount + ", dealSum=" + this.dealSum;
    }
    
    public byte[] getBytes() throws IOException {
        try (final ByteArrayOutputStream out = new ByteArrayOutputStream();
             final DataOutputStream data = new DataOutputStream(out)) {
            data.writeUTF(this.nickName);
            SerializeUtils.writeUUID(this.uuid, data);
            data.writeInt(this.dealCount);
            data.writeDouble(this.dealSum);
            data.flush();
            return out.toByteArray();
        }
    }
    
    public static User fromBytes(final byte[] arr) throws IOException {
        try (final DataInputStream in = new DataInputStream(new ByteArrayInputStream(arr))) {
            final String nickName = in.readUTF();
            final UUID uuid = SerializeUtils.readUUID(in);
            final int dealCount = in.readInt();
            final double dealSum = in.readDouble();
            return new User(nickName, uuid, dealCount, dealSum);
        }
    }
    
    public String getNickName() {
        return this.nickName;
    }
    
    public UUID getUuid() {
        return this.uuid;
    }
    
    public int getDealCount() {
        return this.dealCount;
    }
    
    public double getDealSum() {
        return this.dealSum;
    }
    
    public int getExternalSlots() {
        return this.externalSlots;
    }
    
    public long getExternalSellTime() {
        return this.externalSellTime;
    }
    
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof final User user) {
            return Objects.equals(this.getNickName(), user.getNickName()) && Objects.equals(this.getUuid(), user.getUuid());
        }
        return false;
    }
    
    public int hashCode() {
        return Objects.hash(this.getNickName(), this.getUuid());
    }
}
