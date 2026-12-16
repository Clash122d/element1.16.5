// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient;

import ru.cwcode.tkach.locale.Placeholders;
import com.destroystokyo.paper.profile.PlayerProfile;
import ru.cwcode.cwutils.items.ItemBuilder;
import com.destroystokyo.paper.profile.ProfileProperty;
import org.bukkit.Bukkit;
import java.util.UUID;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.refreshmenu.Utils;
import ru.cwcode.cwutils.items.ItemBuilderFactory;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import java.util.List;

public class HeadIngredient implements Ingredient
{
    String name;
    List<String> description;
    int amount;
    String texture;
    
    public HeadIngredient() {
    }
    
    public HeadIngredient(final String name, final List<String> description, final int amount, final String texture) {
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.texture = texture;
    }
    
    @Override
    public ItemStack getItem(final MenuContext context) {
        final ItemBuilder item = ItemBuilderFactory.of(Material.PLAYER_HEAD);
        if (this.name != null) {
            item.name(Utils.deserialize(this.name, context.view().getPlaceholders(), (Audience)context.player(), true));
        }
        if (this.description != null) {
            item.description((List)Utils.deserialize(this.description, context.view().getPlaceholders(), (Audience)context.player(), true));
        }
        if (this.amount != 0) {
            item.amount(this.amount);
        }
        if (this.texture != null) {
            final PlayerProfile profile = Bukkit.createProfile(UUID.randomUUID(), "");
            profile.setProperty(new ProfileProperty("textures", this.texture));
            item.playerProfile(profile);
        }
        return item.build();
    }
    
    @Override
    public ItemStack getItem(final Placeholders placeholders) {
        final ItemBuilder item = ItemBuilderFactory.of(Material.PLAYER_HEAD);
        if (this.name != null) {
            item.name(Utils.deserialize(this.name, placeholders, null, true));
        }
        if (this.description != null) {
            item.description((List)Utils.deserialize(this.description, placeholders, null, true));
        }
        if (this.amount != 0) {
            item.amount(this.amount);
        }
        if (this.texture != null) {
            final PlayerProfile profile = Bukkit.createProfile(UUID.randomUUID(), "");
            profile.setProperty(new ProfileProperty("textures", this.texture));
            item.playerProfile(profile);
        }
        return item.build();
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setDescription(final List<String> description) {
        this.description = description;
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    public void setTexture(final String texture) {
        this.texture = texture;
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<String> getDescription() {
        return this.description;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public String getTexture() {
        return this.texture;
    }
}
