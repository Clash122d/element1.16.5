// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import com.google.common.base.Charsets;
import com.google.common.io.BaseEncoding;
import com.google.common.base.Preconditions;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import net.citizensnpcs.api.util.DataKey;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Placeholders;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("skintrait")
public class SkinTrait extends Trait
{
    @Persist
    private boolean fetchDefaultSkin;
    private String filledPlaceholder;
    @Persist
    private String signature;
    @Persist
    private String skinName;
    @Persist
    private String textureRaw;
    private int timer;
    @Persist
    private boolean updateSkins;
    
    public SkinTrait() {
        super("skintrait");
        this.fetchDefaultSkin = true;
        this.updateSkins = Settings.Setting.NPC_SKIN_USE_LATEST.asBoolean();
    }
    
    private void checkPlaceholder(final boolean update) {
        if (this.skinName == null) {
            return;
        }
        final String filled = ChatColor.stripColor(Placeholders.replace(this.skinName, null, this.npc).toLowerCase());
        if (!filled.equalsIgnoreCase(this.skinName) && !filled.equalsIgnoreCase(this.filledPlaceholder)) {
            this.filledPlaceholder = filled;
            if (update) {
                this.onSkinChange(true);
            }
        }
    }
    
    public void clearTexture() {
        this.textureRaw = null;
        this.signature = null;
        this.skinName = null;
    }
    
    public boolean fetchDefaultSkin() {
        return this.fetchDefaultSkin;
    }
    
    public String getSignature() {
        return this.signature;
    }
    
    public String getSkinName() {
        return (this.filledPlaceholder != null && this.skinName != null) ? this.filledPlaceholder : ((this.skinName == null) ? this.skinName : this.skinName.toLowerCase());
    }
    
    public String getTexture() {
        return this.textureRaw;
    }
    
    @Override
    public void load(final DataKey key) {
        this.checkPlaceholder(false);
    }
    
    private void onSkinChange(final boolean forceUpdate) {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof SkinnableEntity) {
            ((SkinnableEntity)this.npc.getEntity()).getSkinTracker().notifySkinChange(forceUpdate);
        }
    }
    
    @Override
    public void run() {
        if (this.timer-- > 0) {
            return;
        }
        this.timer = Settings.Setting.PLACEHOLDER_SKIN_UPDATE_FREQUENCY.asTicks();
        this.checkPlaceholder(true);
    }
    
    public void setFetchDefaultSkin(final boolean fetch) {
        this.fetchDefaultSkin = fetch;
    }
    
    public void setShouldUpdateSkins(final boolean update) {
        this.updateSkins = update;
    }
    
    public void setSkinName(final String name) {
        this.setSkinName(name, false);
    }
    
    public void setSkinName(final String name, final boolean forceUpdate) {
        Preconditions.checkNotNull((Object)name);
        this.setSkinNameInternal(name);
        this.onSkinChange(forceUpdate);
    }
    
    private void setSkinNameInternal(final String name) {
        this.skinName = ChatColor.stripColor(name);
        this.checkPlaceholder(false);
    }
    
    public void setSkinPersistent(final String skinName, final String signature, final String data) {
        Preconditions.checkNotNull((Object)skinName);
        Preconditions.checkNotNull((Object)signature);
        Preconditions.checkNotNull((Object)data);
        this.setSkinNameInternal(skinName);
        final String json = new String(BaseEncoding.base64().decode((CharSequence)data), Charsets.UTF_8);
        if (!json.contains("textures")) {
            throw new IllegalArgumentException("Invalid texture data");
        }
        this.signature = signature;
        this.textureRaw = data;
        this.updateSkins = false;
        this.npc.data().setPersistent("cached-skin-uuid-name", skinName.toLowerCase());
        this.onSkinChange(false);
    }
    
    public void setTexture(final String value, final String signature) {
        this.textureRaw = value;
        this.signature = signature;
    }
    
    public boolean shouldUpdateSkins() {
        return this.updateSkins;
    }
}
