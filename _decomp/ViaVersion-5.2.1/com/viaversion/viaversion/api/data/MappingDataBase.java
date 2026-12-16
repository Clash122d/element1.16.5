// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.data;

import java.util.logging.Logger;
import java.util.Iterator;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.tag.Tag;
import java.util.ArrayList;
import com.viaversion.nbt.tag.CompoundTag;
import java.util.EnumMap;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.TagData;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import java.util.Map;

public class MappingDataBase implements MappingData
{
    protected final String unmappedVersion;
    protected final String mappedVersion;
    protected FullMappings argumentTypeMappings;
    protected FullMappings entityMappings;
    protected FullMappings recipeSerializerMappings;
    protected FullMappings itemDataSerializerMappings;
    protected FullMappings attributeMappings;
    protected ParticleMappings particleMappings;
    protected BiMappings itemMappings;
    protected BiMappings blockMappings;
    protected Mappings blockStateMappings;
    protected Mappings blockEntityMappings;
    protected Mappings soundMappings;
    protected Mappings statisticsMappings;
    protected Mappings enchantmentMappings;
    protected Mappings paintingMappings;
    protected Mappings menuMappings;
    protected Map<RegistryType, List<TagData>> tags;
    
    public MappingDataBase(final String unmappedVersion, final String mappedVersion) {
        this.unmappedVersion = unmappedVersion;
        this.mappedVersion = mappedVersion;
    }
    
    @Override
    public void load() {
        if (Via.getManager().isDebug()) {
            this.getLogger().info("Loading " + this.unmappedVersion + " -> " + this.mappedVersion + " mappings...");
        }
        final CompoundTag data = this.readMappingsFile("mappings-" + this.unmappedVersion + "to" + this.mappedVersion + ".nbt");
        this.blockMappings = this.loadBiMappings(data, "blocks");
        this.blockStateMappings = this.loadMappings(data, "blockstates");
        this.blockEntityMappings = this.loadMappings(data, "blockentities");
        this.soundMappings = this.loadMappings(data, "sounds");
        this.statisticsMappings = this.loadMappings(data, "statistics");
        this.menuMappings = this.loadMappings(data, "menus");
        this.enchantmentMappings = this.loadMappings(data, "enchantments");
        this.paintingMappings = this.loadMappings(data, "paintings");
        final CompoundTag unmappedIdentifierData = this.readUnmappedIdentifiersFile("identifiers-" + this.unmappedVersion + ".nbt");
        final CompoundTag mappedIdentifierData = this.readMappedIdentifiersFile("identifiers-" + this.mappedVersion + ".nbt");
        if (unmappedIdentifierData != null && mappedIdentifierData != null) {
            this.itemMappings = this.loadFullMappings(data, unmappedIdentifierData, mappedIdentifierData, "items");
            this.entityMappings = this.loadFullMappings(data, unmappedIdentifierData, mappedIdentifierData, "entities");
            this.argumentTypeMappings = this.loadFullMappings(data, unmappedIdentifierData, mappedIdentifierData, "argumenttypes");
            this.recipeSerializerMappings = this.loadFullMappings(data, unmappedIdentifierData, mappedIdentifierData, "recipe_serializers");
            this.itemDataSerializerMappings = this.loadFullMappings(data, unmappedIdentifierData, mappedIdentifierData, "data_component_type");
            this.attributeMappings = this.loadFullMappings(data, unmappedIdentifierData, mappedIdentifierData, "attributes");
            final List<String> unmappedParticles = this.identifiersFromGlobalIds(unmappedIdentifierData, "particles");
            final List<String> mappedParticles = this.identifiersFromGlobalIds(mappedIdentifierData, "particles");
            if (unmappedParticles != null && mappedParticles != null) {
                Mappings particleMappings = this.loadMappings(data, "particles");
                if (particleMappings == null) {
                    particleMappings = new IdentityMappings(unmappedParticles.size(), mappedParticles.size());
                }
                this.particleMappings = new ParticleMappings(unmappedParticles, mappedParticles, particleMappings);
            }
        }
        else {
            this.itemMappings = this.loadBiMappings(data, "items");
        }
        final CompoundTag tagsTag = data.getCompoundTag("tags");
        if (tagsTag != null) {
            this.tags = new EnumMap<RegistryType, List<TagData>>(RegistryType.class);
            this.loadTags(RegistryType.ITEM, tagsTag);
            this.loadTags(RegistryType.BLOCK, tagsTag);
            this.loadTags(RegistryType.ENTITY, tagsTag);
        }
        this.loadExtras(data);
    }
    
    protected List<String> identifiersFromGlobalIds(final CompoundTag mappingsTag, final String key) {
        return MappingDataLoader.INSTANCE.identifiersFromGlobalIds(mappingsTag, key);
    }
    
    protected CompoundTag readMappingsFile(final String name) {
        return MappingDataLoader.INSTANCE.loadNBT(name);
    }
    
    protected CompoundTag readUnmappedIdentifiersFile(final String name) {
        return MappingDataLoader.INSTANCE.loadNBT(name, true);
    }
    
    protected CompoundTag readMappedIdentifiersFile(final String name) {
        return MappingDataLoader.INSTANCE.loadNBT(name, true);
    }
    
    protected Mappings loadMappings(final CompoundTag data, final String key) {
        return MappingDataLoader.INSTANCE.loadMappings(data, key);
    }
    
    protected FullMappings loadFullMappings(final CompoundTag data, final CompoundTag unmappedIdentifiersTag, final CompoundTag mappedIdentifiersTag, final String key) {
        if (!unmappedIdentifiersTag.contains(key) || !mappedIdentifiersTag.contains(key)) {
            return null;
        }
        final List<String> unmappedIdentifiers = this.identifiersFromGlobalIds(unmappedIdentifiersTag, key);
        final List<String> mappedIdentifiers = this.identifiersFromGlobalIds(mappedIdentifiersTag, key);
        Mappings mappings = this.loadBiMappings(data, key);
        if (mappings == null) {
            mappings = new IdentityMappings(unmappedIdentifiers.size(), mappedIdentifiers.size());
        }
        return new FullMappingsBase(unmappedIdentifiers, mappedIdentifiers, mappings);
    }
    
    protected BiMappings loadBiMappings(final CompoundTag data, final String key) {
        final Mappings mappings = this.loadMappings(data, key);
        return (mappings != null) ? BiMappings.of(mappings) : null;
    }
    
    private void loadTags(final RegistryType type, final CompoundTag data) {
        final CompoundTag tag = data.getCompoundTag(type.resourceLocation());
        if (tag == null) {
            return;
        }
        final List<TagData> tagsList = new ArrayList<TagData>(this.tags.size());
        for (final Map.Entry<String, Tag> entry : tag.entrySet()) {
            final IntArrayTag entries = entry.getValue();
            tagsList.add(new TagData(entry.getKey(), entries.getValue()));
        }
        this.tags.put(type, tagsList);
    }
    
    @Override
    public int getNewBlockStateId(final int id) {
        return this.checkValidity(id, this.blockStateMappings.getNewId(id), "blockstate");
    }
    
    @Override
    public int getNewBlockId(final int id) {
        return this.checkValidity(id, this.blockMappings.getNewId(id), "block");
    }
    
    @Override
    public int getOldBlockId(final int id) {
        return this.blockMappings.inverse().getNewIdOrDefault(id, 1);
    }
    
    @Override
    public int getNewItemId(final int id) {
        return this.checkValidity(id, this.itemMappings.getNewId(id), "item");
    }
    
    @Override
    public int getOldItemId(final int id) {
        return this.itemMappings.inverse().getNewIdOrDefault(id, 1);
    }
    
    @Override
    public int getNewParticleId(final int id) {
        return this.checkValidity(id, this.particleMappings.getNewId(id), "particles");
    }
    
    @Override
    public int getNewAttributeId(final int id) {
        return this.checkValidity(id, this.attributeMappings.getNewId(id), "attributes");
    }
    
    @Override
    public int getNewSoundId(final int id) {
        return this.checkValidity(id, this.soundMappings.getNewId(id), "sound");
    }
    
    @Override
    public int getOldSoundId(final int i) {
        return this.soundMappings.getNewIdOrDefault(i, 0);
    }
    
    @Override
    public List<TagData> getTags(final RegistryType type) {
        return (this.tags != null) ? this.tags.get(type) : null;
    }
    
    @Override
    public BiMappings getItemMappings() {
        return this.itemMappings;
    }
    
    @Override
    public FullMappings getFullItemMappings() {
        if (this.itemMappings instanceof final FullMappings fullMappings) {
            return fullMappings;
        }
        return null;
    }
    
    @Override
    public ParticleMappings getParticleMappings() {
        return this.particleMappings;
    }
    
    @Override
    public Mappings getBlockMappings() {
        return this.blockMappings;
    }
    
    @Override
    public Mappings getBlockEntityMappings() {
        return this.blockEntityMappings;
    }
    
    @Override
    public Mappings getBlockStateMappings() {
        return this.blockStateMappings;
    }
    
    @Override
    public Mappings getSoundMappings() {
        return this.soundMappings;
    }
    
    @Override
    public Mappings getStatisticsMappings() {
        return this.statisticsMappings;
    }
    
    @Override
    public Mappings getMenuMappings() {
        return this.menuMappings;
    }
    
    @Override
    public Mappings getEnchantmentMappings() {
        return this.enchantmentMappings;
    }
    
    @Override
    public FullMappings getAttributeMappings() {
        return this.attributeMappings;
    }
    
    @Override
    public FullMappings getEntityMappings() {
        return this.entityMappings;
    }
    
    @Override
    public FullMappings getArgumentTypeMappings() {
        return this.argumentTypeMappings;
    }
    
    @Override
    public FullMappings getDataComponentSerializerMappings() {
        return this.itemDataSerializerMappings;
    }
    
    @Override
    public Mappings getPaintingMappings() {
        return this.paintingMappings;
    }
    
    @Override
    public FullMappings getRecipeSerializerMappings() {
        return this.recipeSerializerMappings;
    }
    
    protected Logger getLogger() {
        return Via.getPlatform().getLogger();
    }
    
    protected int checkValidity(final int id, final int mappedId, final String type) {
        if (mappedId == -1) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                this.getLogger().warning(String.format("Missing %s %s for %s %s %d", this.mappedVersion, type, this.unmappedVersion, type, id));
            }
            return 0;
        }
        return mappedId;
    }
    
    protected void loadExtras(final CompoundTag data) {
    }
}
