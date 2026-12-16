// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.inventory.meta;

import de.Keyle.MyPet.util.gson.Gson;
import com.google.common.io.BaseEncoding;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.gson.JsonObject;
import de.Keyle.MyPet.util.nbt.TagList;
import de.Keyle.MyPet.util.nbt.TagBase;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.util.nbt.TagCompound;

public class SkullMeta implements IconMeta
{
    String name;
    String texture;
    
    public SkullMeta() {
        this.name = null;
        this.texture = null;
    }
    
    public String getOwner() {
        return this.name;
    }
    
    public boolean hasOwner() {
        return this.name != null;
    }
    
    public boolean setOwner(final String name) {
        if (name != null && name.length() > 16) {
            return false;
        }
        this.name = name;
        return true;
    }
    
    public String getTexture() {
        return this.texture;
    }
    
    public boolean hasTexture() {
        return this.texture != null;
    }
    
    public boolean setTexture(final String url) {
        if (this.hasOwner()) {
            this.texture = url;
            return true;
        }
        return false;
    }
    
    @Override
    public void applyTo(final TagCompound tag) {
        if (this.hasOwner()) {
            final TagCompound ownerTag = new TagCompound();
            ownerTag.put("Name", new TagString(this.getOwner()));
            if (this.hasTexture()) {
                final TagCompound propertiesTag = new TagCompound();
                final TagList textureList = new TagList();
                final TagCompound textureTag = new TagCompound();
                final JsonObject jsonObject = new JsonObject();
                final JsonObject texturesObject = new JsonObject();
                final JsonObject skinObject = new JsonObject();
                jsonObject.add("textures", texturesObject);
                texturesObject.add("SKIN", skinObject);
                skinObject.addProperty("url", this.getTexture());
                final String base64 = BaseEncoding.base64Url().encode(new Gson().toJson(jsonObject).getBytes());
                textureTag.put("Value", new TagString(base64));
                textureList.addTag(textureTag);
                propertiesTag.put("textures", textureList);
                ownerTag.put("Properties", propertiesTag);
            }
            tag.put("SkullOwner", ownerTag);
        }
    }
    
    @Override
    public SkullMeta clone() {
        final SkullMeta meta = new SkullMeta();
        meta.name = this.name;
        meta.texture = this.texture;
        return meta;
    }
}
