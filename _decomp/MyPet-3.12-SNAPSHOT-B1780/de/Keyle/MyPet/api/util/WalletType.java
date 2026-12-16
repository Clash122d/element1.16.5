// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

public enum WalletType
{
    Private, 
    Player, 
    Bank, 
    None;
    
    public static WalletType getByName(final String name) {
        for (final WalletType walletType : values()) {
            if (walletType.name().equalsIgnoreCase(name)) {
                return walletType;
            }
        }
        return null;
    }
}
