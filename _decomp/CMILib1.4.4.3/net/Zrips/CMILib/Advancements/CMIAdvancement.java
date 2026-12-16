// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Advancements;

import java.util.Iterator;
import java.util.Collection;
import org.bukkit.advancement.Advancement;
import org.bukkit.plugin.Plugin;
import com.Zrips.CMI.CMI;
import org.bukkit.Bukkit;
import net.Zrips.CMILib.CMILib;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.Version.Version;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import com.google.gson.GsonBuilder;
import net.Zrips.CMILib.Items.CMIMaterial;
import org.bukkit.NamespacedKey;
import com.google.gson.Gson;

public class CMIAdvancement
{
    public static final String identificator = "CMITOAST";
    private static final Gson gson;
    private NamespacedKey id;
    private String parent;
    private String icon;
    private AdvancementBackground background;
    private String title;
    private String description;
    private int data;
    private int customModelData;
    private AdvancementFrameType frame;
    private boolean announce;
    private boolean toast;
    private boolean hidden;
    
    public CMIAdvancement() {
        this.title = "";
        this.customModelData = 0;
        this.announce = true;
        this.toast = true;
        this.hidden = true;
    }
    
    public CMIAdvancement setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public CMIAdvancement setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public CMIAdvancement setId(final NamespacedKey id) {
        this.id = id;
        return this;
    }
    
    public CMIAdvancement setParent(final String parent) {
        this.parent = parent;
        return this;
    }
    
    public CMIAdvancement setIcon(final String icon) {
        this.icon = icon;
        return this;
    }
    
    public CMIAdvancement setIcon(final CMIMaterial mat) {
        if (mat.isValidAsItemStack()) {
            this.icon = "minecraft:" + mat.toString().replace(" ", "_").toLowerCase();
        }
        else {
            this.icon = "minecraft:stone";
        }
        return this;
    }
    
    public CMIAdvancement setData(final int data) {
        this.data = data;
        return this;
    }
    
    public CMIAdvancement setBackground(final AdvancementBackground background) {
        this.background = background;
        return this;
    }
    
    public CMIAdvancement setFrame(final AdvancementFrameType frame) {
        this.frame = frame;
        return this;
    }
    
    public CMIAdvancement setAnnounce(final boolean announce) {
        this.announce = announce;
        return this;
    }
    
    public CMIAdvancement setToast(final boolean toast) {
        this.toast = toast;
        return this;
    }
    
    public CMIAdvancement setCustomModelData(final int modelData) {
        this.customModelData = modelData;
        return this;
    }
    
    public CMIAdvancement setHidden(final boolean hidden) {
        this.hidden = hidden;
        return this;
    }
    
    public String getJSON() {
        return new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)this.getJSONObject());
    }
    
    public JsonObject getJSONObject() {
        final JsonObject json = new JsonObject();
        final JsonObject icon = new JsonObject();
        icon.addProperty("item", this.getIcon());
        if (Version.isCurrentLower(Version.v1_13_R1)) {
            icon.addProperty("data", (Number)this.getData());
        }
        if (Version.isCurrentHigher(Version.v1_13_R1) && this.getCustomModelData() > 0) {
            icon.addProperty("nbt", "{CustomModelData:" + this.getCustomModelData() + "}");
        }
        final JsonObject display = new JsonObject();
        display.add("icon", (JsonElement)icon);
        final RawMessage rm = new RawMessage();
        rm.addText(this.getTitle());
        try {
            String text = rm.getRaw();
            final String[] split = text.split("extra\":");
            if (split.length > 1) {
                text = split[1];
            }
            else {
                text = this.getTitle();
            }
            if (text.endsWith("}]")) {
                text = text.substring(0, text.length() - 2);
            }
            display.add("title", (JsonElement)CMIAdvancement.gson.fromJson(text, (Class)JsonElement.class));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            display.add("title", getJsonFromComponent(this.getTitle()));
        }
        display.add("description", getJsonFromComponent(this.getDescription()));
        display.addProperty("background", this.getBackground().getUrl());
        display.addProperty("frame", this.getFrame().toString());
        display.addProperty("announce_to_chat", Boolean.valueOf(this.announce));
        display.addProperty("show_toast", Boolean.valueOf(this.toast));
        display.addProperty("hidden", Boolean.valueOf(this.hidden));
        final JsonObject criteria = new JsonObject();
        final JsonObject triggerObj = new JsonObject();
        triggerObj.addProperty("trigger", "minecraft:impossible");
        criteria.add("CMITOAST", (JsonElement)triggerObj);
        json.add("criteria", (JsonElement)criteria);
        json.add("display", (JsonElement)display);
        return json;
    }
    
    public String getIcon() {
        return this.icon;
    }
    
    public int getData() {
        return this.data;
    }
    
    public int getCustomModelData() {
        return this.customModelData;
    }
    
    public static JsonElement getJsonFromComponent(String textComponent) {
        final StringBuffer sb = new StringBuffer();
        textComponent = textComponent.replace("\\\\n", "XlineBreakX");
        for (int i = 0; i < textComponent.length(); ++i) {
            final char ch = textComponent.charAt(i);
            switch (ch) {
                case '\"': {
                    sb.append("\\\"");
                    break;
                }
                case '\\': {
                    sb.append("\\\\");
                    break;
                }
                case '\b': {
                    sb.append("\\b");
                    break;
                }
                case '\f': {
                    sb.append("\\f");
                    break;
                }
                case '\n': {
                    sb.append("\\n");
                    break;
                }
                case '\r': {
                    sb.append("\\r");
                    break;
                }
                case '\t': {
                    sb.append("\\t");
                    break;
                }
                case '/': {
                    sb.append("\\/");
                    break;
                }
                default: {
                    sb.append(ch);
                    break;
                }
            }
        }
        textComponent = sb.toString();
        textComponent = textComponent.replace("XlineBreakX", "\n");
        return (JsonElement)CMIAdvancement.gson.fromJson("\"" + textComponent + "\"", (Class)JsonElement.class);
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public AdvancementBackground getBackground() {
        return this.background;
    }
    
    public AdvancementFrameType getFrame() {
        return this.frame;
    }
    
    public String getParent() {
        return this.parent;
    }
    
    public CMIAdvancement show(final Player... players) {
        if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
            CMILib.getInstance().getReflectionManager().showToast(this, players);
            return this;
        }
        this.add();
        this.grant(players);
        final CMIAdvancement ad = this;
        Bukkit.getScheduler().runTaskLater((Plugin)CMI.getInstance(), (Runnable)new Runnable() {
            @Override
            public void run() {
                CMIAdvancement.this.revoke(players);
                CMILib.getInstance().getReflectionManager().removeAdvancement(ad);
            }
        }, 20L);
        return this;
    }
    
    public CMIAdvancement add() {
        try {
            CMILib.getInstance().getReflectionManager().loadAdvancement(this, this.getJSON());
        }
        catch (final IllegalArgumentException ex) {}
        return this;
    }
    
    public CMIAdvancement grant(final Player... players) {
        final Advancement advancement = this.getAdvancement();
        for (final Player player : players) {
            if (!player.getAdvancementProgress(advancement).isDone()) {
                final Collection<String> remainingCriteria = player.getAdvancementProgress(advancement).getRemainingCriteria();
                for (final String remainingCriterion : remainingCriteria) {
                    player.getAdvancementProgress(this.getAdvancement()).awardCriteria(remainingCriterion);
                }
            }
        }
        return this;
    }
    
    public CMIAdvancement revoke(final Player... players) {
        final Advancement advancement = this.getAdvancement();
        if (advancement == null) {
            return this;
        }
        for (final Player player : players) {
            if (player.getAdvancementProgress(advancement) != null) {
                if (player.getAdvancementProgress(advancement).isDone()) {
                    final Collection<String> awardedCriteria = player.getAdvancementProgress(advancement).getAwardedCriteria();
                    for (final String awardedCriterion : awardedCriteria) {
                        player.getAdvancementProgress(this.getAdvancement()).revokeCriteria(awardedCriterion);
                    }
                }
            }
        }
        return this;
    }
    
    public Advancement getAdvancement() {
        return Bukkit.getAdvancement(this.id);
    }
    
    public NamespacedKey getId() {
        return this.id;
    }
    
    public boolean isAnnounce() {
        return this.announce;
    }
    
    public boolean isToast() {
        return this.toast;
    }
    
    public boolean isHidden() {
        return this.hidden;
    }
    
    static {
        gson = new Gson();
    }
}
