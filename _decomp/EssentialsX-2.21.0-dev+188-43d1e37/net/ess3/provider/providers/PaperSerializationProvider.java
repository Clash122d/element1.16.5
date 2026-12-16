// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.inventory.ItemStack;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.SerializationProvider;

@ProviderData(description = "Paper Serialization Provider")
public class PaperSerializationProvider implements SerializationProvider
{
    @Override
    public byte[] serializeItem(final ItemStack stack) {
        return stack.serializeAsBytes();
    }
    
    @Override
    public ItemStack deserializeItem(final byte[] bytes) {
        return ItemStack.deserializeBytes(bytes);
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            ItemStack.class.getDeclaredMethod("serializeAsBytes", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final NoSuchMethodException ignored) {
            return false;
        }
    }
}
