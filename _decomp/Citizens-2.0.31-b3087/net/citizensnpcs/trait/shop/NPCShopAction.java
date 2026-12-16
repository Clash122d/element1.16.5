// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.shop;

import org.bukkit.inventory.ItemStack;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.citizensnpcs.api.persistence.PersistenceLoader;
import java.util.WeakHashMap;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.persistence.PersisterRegistry;
import java.util.Map;

public abstract class NPCShopAction implements Cloneable
{
    private static final Map<Class<? extends NPCShopAction>, GUI> GUI;
    private static final PersisterRegistry<NPCShopAction> REGISTRY;
    
    public NPCShopAction clone() {
        try {
            return (NPCShopAction)super.clone();
        }
        catch (final CloneNotSupportedException e) {
            throw new Error(e);
        }
    }
    
    public abstract String describe();
    
    public abstract int getMaxRepeats(final Entity p0);
    
    public abstract Transaction grant(final Entity p0, final int p1);
    
    public abstract Transaction take(final Entity p0, final int p1);
    
    public static Iterable<GUI> getGUIs() {
        return NPCShopAction.GUI.values();
    }
    
    public static void register(final Class<? extends NPCShopAction> clazz, final String type, final GUI gui) {
        NPCShopAction.REGISTRY.register(type, clazz);
        NPCShopAction.GUI.put(clazz, gui);
    }
    
    static {
        GUI = new WeakHashMap<Class<? extends NPCShopAction>, GUI>();
        REGISTRY = PersistenceLoader.createRegistry(NPCShopAction.class);
    }
    
    public static class Transaction
    {
        private final Runnable execute;
        private final Supplier<Boolean> possible;
        private final Runnable rollback;
        
        public Transaction(final Supplier<Boolean> isPossible, final Runnable execute, final Runnable rollback) {
            this.possible = isPossible;
            this.execute = execute;
            this.rollback = rollback;
        }
        
        public boolean isPossible() {
            return this.possible.get();
        }
        
        public void rollback() {
            this.rollback.run();
        }
        
        public void run() {
            this.execute.run();
        }
        
        public static Transaction create(final Supplier<Boolean> isPossible, final Runnable execute, final Runnable rollback) {
            return new Transaction(isPossible, execute, rollback);
        }
        
        public static Transaction fail() {
            return create(() -> false, () -> {}, () -> {});
        }
        
        public static Transaction success() {
            return create(() -> true, () -> {}, () -> {});
        }
    }
    
    public interface GUI
    {
        InventoryMenuPage createEditor(final NPCShopAction p0, final Consumer<NPCShopAction> p1);
        
        ItemStack createMenuItem(final NPCShopAction p0);
        
        boolean manages(final NPCShopAction p0);
    }
}
