// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import kotlin.enums.EnumEntries;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0002\b\u001c\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b	j\u0002\b
                                                   j\u0002\b\u000bj\u0002\b\fj\u0002\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d""" }, d2 = { "Lru/elementcraft/clans/model/MemberPermission;", "", "<init>", "(Ljava/lang/String;I)V", "DISBAND_CLAN", "TRANSFER_OWNERSHIP", "ASSIGN_DEPUTY", "ASSIGN_MODERATOR", "ASSIGN_WARRIOR", "ASSIGN_PLAYER", "KICK", "INVITE", "WAR_CONTROL", "TOGGLE_FRIENDLY_FIRE", "BROADCAST", "RATING", "MUTE", "MEMBER_MANAGEMENT", "RENAME_CLAN", "RECALL", "TOGGLE_PREFIX", "HOME_SET", "HOME_USE", "BANK_WITHDRAW", "BANK_DEPOSIT", "CHEST_WRITE", "CHEST_READ", "CHAT_WRITE", "CHAT_READ", "element-clans" })
public enum MemberPermission
{
    DISBAND_CLAN, 
    TRANSFER_OWNERSHIP, 
    ASSIGN_DEPUTY, 
    ASSIGN_MODERATOR, 
    ASSIGN_WARRIOR, 
    ASSIGN_PLAYER, 
    KICK, 
    INVITE, 
    WAR_CONTROL, 
    TOGGLE_FRIENDLY_FIRE, 
    BROADCAST, 
    RATING, 
    MUTE, 
    MEMBER_MANAGEMENT, 
    RENAME_CLAN, 
    RECALL, 
    TOGGLE_PREFIX, 
    HOME_SET, 
    HOME_USE, 
    BANK_WITHDRAW, 
    BANK_DEPOSIT, 
    CHEST_WRITE, 
    CHEST_READ, 
    CHAT_WRITE, 
    CHAT_READ;
    
    private static final /* synthetic */ MemberPermission[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    @NotNull
    public static EnumEntries<MemberPermission> getEntries() {
        return (EnumEntries<MemberPermission>)MemberPermission.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])MemberPermission.$VALUES);
    }
}
