// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view;

import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.function.Consumer;
import java.util.HashMap;

public class Behavior
{
    HashMap<ClickData, Consumer<InventoryClickEvent>> binds;
    
    public Behavior() {
        this.binds = new HashMap<ClickData, Consumer<InventoryClickEvent>>();
    }
    
    public void bind(final char character, final ClickType clickType, final Runnable runnable) {
        this.bind(new ClickData(character, clickType), runnable);
    }
    
    public void bind(final char character, final ClickType clickType, final Consumer<InventoryClickEvent> runnable) {
        this.bind(new ClickData(character, clickType), runnable);
    }
    
    public void bind(final ClickData clickData, final Runnable runnable) {
        this.binds.put(clickData, e -> runnable.run());
    }
    
    public void bind(final ClickData clickData, final Consumer<InventoryClickEvent> consumer) {
        this.binds.put(clickData, consumer);
    }
    
    public void unbind(final char character, final ClickType clickType) {
        this.unbind(new ClickData(character, clickType));
    }
    
    public void unbind(final ClickData clickData) {
        this.binds.remove(clickData);
    }
    
    public void execute(final InventoryClickEvent event, final char character, final ClickType clickType) {
        this.execute(event, new ClickData(character, clickType));
    }
    
    public boolean execute(final InventoryClickEvent event, final ClickData clickData) {
        if (this.binds.containsKey(clickData)) {
            this.binds.get(clickData).accept(event);
            return true;
        }
        return false;
    }
    
    public static class ClickData
    {
        char character;
        ClickType clickType;
        
        public ClickData(final char character, final ClickType clickType) {
            this.character = character;
            this.clickType = clickType;
        }
        
        public char getCharacter() {
            return this.character;
        }
        
        public ClickType getClickType() {
            return this.clickType;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ClickData clickData = (ClickData)o;
            return this.character == clickData.character && this.clickType == clickData.clickType;
        }
        
        @Override
        public int hashCode() {
            int result = this.character;
            result = 31 * result + ((this.clickType != null) ? this.clickType.hashCode() : 0);
            return result;
        }
    }
}
