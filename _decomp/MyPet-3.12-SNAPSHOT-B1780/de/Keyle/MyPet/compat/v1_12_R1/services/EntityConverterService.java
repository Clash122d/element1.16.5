// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.services;

import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import com.google.common.collect.Sets;
import org.bukkit.inventory.HorseInventory;
import de.Keyle.MyPet.util.nbt.TagBase;
import java.util.List;
import de.Keyle.MyPet.util.nbt.TagList;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import java.util.ArrayList;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagInt;
import java.util.Iterator;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.types.MyParrot;
import de.Keyle.MyPet.api.entity.types.MyRabbit;
import de.Keyle.MyPet.api.entity.types.MyLlama;
import org.bukkit.entity.ZombieHorse;
import de.Keyle.MyPet.api.entity.types.MyZombieHorse;
import org.bukkit.entity.SkeletonHorse;
import de.Keyle.MyPet.api.entity.types.MySkeletonHorse;
import org.bukkit.entity.AnimalTamer;
import de.Keyle.MyPet.api.entity.types.MyHorse;
import de.Keyle.MyPet.api.entity.types.MyPigZombie;
import de.Keyle.MyPet.api.entity.types.MySkeleton;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import de.Keyle.MyPet.api.entity.types.MyWitherSkeleton;
import de.Keyle.MyPet.api.entity.types.MyZombieVillager;
import de.Keyle.MyPet.api.entity.types.MySlime;
import de.Keyle.MyPet.api.entity.types.MyWolf;
import org.bukkit.entity.Entity;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.entity.types.MyVillager;
import de.Keyle.MyPet.api.entity.types.MySheep;
import de.Keyle.MyPet.api.entity.types.MyPig;
import de.Keyle.MyPet.api.entity.types.MyOcelot;
import org.bukkit.entity.MagmaCube;
import de.Keyle.MyPet.api.entity.types.MyMagmaCube;
import org.bukkit.entity.IronGolem;
import de.Keyle.MyPet.api.entity.types.MyIronGolem;
import org.bukkit.material.MaterialData;
import de.Keyle.MyPet.api.entity.types.MyEnderman;
import de.Keyle.MyPet.api.entity.types.MyCreeper;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Parrot;
import org.bukkit.entity.Llama;
import org.bukkit.entity.Rabbit;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.Enderman;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.entity.Zombie;
import org.bukkit.entity.ZombieVillager;
import org.bukkit.entity.ChestedHorse;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Slime;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Villager;
import org.bukkit.entity.Sheep;
import org.bukkit.entity.Wolf;
import org.bukkit.entity.Ocelot;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_12_R1")
public class EntityConverterService extends de.Keyle.MyPet.api.util.service.types.EntityConverterService
{
    @Override
    public TagCompound convertEntity(final LivingEntity entity) {
        final TagCompound properties = new TagCompound();
        switch (entity.getType()) {
            case OCELOT: {
                this.convertOcelot((Ocelot)entity, properties);
                break;
            }
            case WOLF: {
                this.convertWolf((Wolf)entity, properties);
                break;
            }
            case SHEEP: {
                this.convertSheep((Sheep)entity, properties);
                break;
            }
            case VILLAGER: {
                this.convertVillager((Villager)entity, properties);
                break;
            }
            case PIG: {
                this.convertPig((Pig)entity, properties);
                break;
            }
            case MAGMA_CUBE:
            case SLIME: {
                this.convertSlime((Slime)entity, properties);
                break;
            }
            case CREEPER: {
                this.convertCreeper((Creeper)entity, properties);
                break;
            }
            case HORSE: {
                this.convertHorse((Horse)entity, properties);
            }
            case SKELETON_HORSE:
            case ZOMBIE_HORSE: {
                this.convertSaddledHorse((AbstractHorse)entity, properties);
                break;
            }
            case MULE:
            case DONKEY: {
                this.convertChestedHorse((ChestedHorse)entity, properties);
                break;
            }
            case ZOMBIE_VILLAGER: {
                this.convertZombieVillager((ZombieVillager)entity, properties);
            }
            case HUSK:
            case ZOMBIE:
            case PIG_ZOMBIE: {
                this.convertZombie((Zombie)entity, properties);
                if (Configuration.Misc.RETAIN_EQUIPMENT_ON_TAME) {
                    this.convertEquipable(entity, properties);
                    break;
                }
                break;
            }
            case ENDERMAN: {
                this.convertEnderman((Enderman)entity, properties);
                break;
            }
            case STRAY:
            case WITHER_SKELETON:
            case SKELETON: {
                this.convertSkeleton((Skeleton)entity, properties);
                if (Configuration.Misc.RETAIN_EQUIPMENT_ON_TAME) {
                    this.convertEquipable(entity, properties);
                    break;
                }
                break;
            }
            case RABBIT: {
                this.convertRabbit((Rabbit)entity, properties);
                break;
            }
            case LLAMA: {
                this.convertLlama((Llama)entity, properties);
                break;
            }
            case PARROT: {
                this.convertParrot((Parrot)entity, properties);
                break;
            }
        }
        if (entity instanceof Ageable) {
            this.convertAgable((Ageable)entity, properties);
        }
        return properties;
    }
    
    @Override
    public void convertEntity(final MyPet myPet, final LivingEntity normalEntity) {
        if (myPet instanceof MyCreeper) {
            if (((MyCreeper)myPet).isPowered()) {
                ((Creeper)normalEntity).setPowered(true);
            }
        }
        else if (myPet instanceof MyEnderman) {
            if (((MyEnderman)myPet).hasBlock()) {
                final MaterialData materialData = new MaterialData(((MyEnderman)myPet).getBlock().getType(), ((MyEnderman)myPet).getBlock().getData().getData());
                ((Enderman)normalEntity).setCarriedMaterial(materialData);
            }
        }
        else if (myPet instanceof MyIronGolem) {
            ((IronGolem)normalEntity).setPlayerCreated(true);
        }
        else if (myPet instanceof MyMagmaCube) {
            ((MagmaCube)normalEntity).setSize(((MyMagmaCube)myPet).getSize());
        }
        else if (myPet instanceof MyOcelot) {
            ((Ocelot)normalEntity).setCatType(Ocelot.Type.WILD_OCELOT);
            ((Ocelot)normalEntity).setTamed(false);
        }
        else if (myPet instanceof MyPig) {
            ((Pig)normalEntity).setSaddle(((MyPig)myPet).hasSaddle());
        }
        else if (myPet instanceof MySheep) {
            ((Sheep)normalEntity).setSheared(((MySheep)myPet).isSheared());
            ((Sheep)normalEntity).setColor(((MySheep)myPet).getColor());
        }
        else if (myPet instanceof MyVillager) {
            final MyVillager villagerPet = (MyVillager)myPet;
            final Villager.Profession profession = Villager.Profession.values()[villagerPet.getProfession() + 1];
            ((Villager)normalEntity).setProfession(profession);
            if (villagerPet.hasOriginalData()) {
                final TagCompound villagerTag = MyPetApi.getPlatformHelper().entityToTag((Entity)normalEntity);
                for (final String key : villagerPet.getOriginalData().getCompoundData().keySet()) {
                    villagerTag.put(key, villagerPet.getOriginalData().get(key));
                }
                MyPetApi.getPlatformHelper().applyTagToEntity(villagerTag, (Entity)normalEntity);
            }
        }
        else if (myPet instanceof MyWolf) {
            ((Wolf)normalEntity).setTamed(false);
        }
        else if (myPet instanceof MySlime) {
            ((Slime)normalEntity).setSize(((MySlime)myPet).getSize());
        }
        else if (myPet instanceof MyZombieVillager) {
            final Villager.Profession profession2 = Villager.Profession.values()[((MyZombieVillager)myPet).getProfession()];
            ((ZombieVillager)normalEntity).setVillagerProfession(profession2);
        }
        else if (myPet instanceof MyWitherSkeleton) {
            normalEntity.getEquipment().setItemInMainHand(new ItemStack(Material.STONE_SWORD));
        }
        else if (myPet instanceof MySkeleton) {
            normalEntity.getEquipment().setItemInMainHand(new ItemStack(Material.BOW));
        }
        else if (myPet instanceof MyPigZombie) {
            normalEntity.getEquipment().setItemInMainHand(new ItemStack(Material.GOLD_SWORD));
        }
        else if (myPet instanceof MyHorse) {
            final Horse.Style style = Horse.Style.values()[((MyHorse)myPet).getVariant() >>> 8];
            final Horse.Color color = Horse.Color.values()[((MyHorse)myPet).getVariant() & 0xFF];
            ((Horse)normalEntity).setColor(color);
            ((Horse)normalEntity).setStyle(style);
            if (((MyHorse)myPet).hasSaddle()) {
                ((Horse)normalEntity).getInventory().setSaddle(((MyHorse)myPet).getSaddle().clone());
            }
            if (((MyHorse)myPet).hasArmor()) {
                ((Horse)normalEntity).getInventory().setArmor(((MyHorse)myPet).getArmor().clone());
            }
            ((Horse)normalEntity).setOwner((AnimalTamer)myPet.getOwner().getPlayer());
        }
        else if (myPet instanceof MySkeletonHorse) {
            ((SkeletonHorse)normalEntity).setOwner((AnimalTamer)myPet.getOwner().getPlayer());
        }
        else if (myPet instanceof MyZombieHorse) {
            ((ZombieHorse)normalEntity).setOwner((AnimalTamer)myPet.getOwner().getPlayer());
        }
        else if (myPet instanceof MyLlama) {
            ((Llama)normalEntity).setColor(Llama.Color.values()[Math.max(0, Math.min(3, ((MyLlama)myPet).getVariant()))]);
            ((Llama)normalEntity).setCarryingChest(((MyLlama)myPet).hasChest());
            if (((MyLlama)myPet).hasDecor()) {
                ((Llama)normalEntity).getInventory().setDecor(((MyLlama)myPet).getDecor());
            }
            ((Llama)normalEntity).setOwner((AnimalTamer)myPet.getOwner().getPlayer());
        }
        else if (myPet instanceof MyRabbit) {
            ((Rabbit)normalEntity).setRabbitType(((MyRabbit)myPet).getVariant().getBukkitType());
        }
        else if (myPet instanceof MyParrot) {
            ((Parrot)normalEntity).setVariant(Parrot.Variant.values()[((MyParrot)myPet).getVariant()]);
        }
        if (myPet instanceof MyPetBaby && normalEntity instanceof Ageable) {
            if (((MyPetBaby)myPet).isBaby()) {
                ((Ageable)normalEntity).setBaby();
            }
            else {
                ((Ageable)normalEntity).setAdult();
            }
        }
    }
    
    private void convertLlama(final Llama llama, final TagCompound properties) {
        properties.getCompoundData().put("Variant", new TagInt(llama.getColor().ordinal()));
        if (llama.getInventory().getDecor() != null && llama.getInventory().getDecor().getType() != Material.AIR) {
            properties.getCompoundData().put("Decor", MyPetApi.getPlatformHelper().itemStackToCompund(llama.getInventory().getDecor()));
        }
        if (llama.isCarryingChest()) {
            properties.getCompoundData().put("Chest", MyPetApi.getPlatformHelper().itemStackToCompund(new ItemStack(Material.CHEST)));
        }
    }
    
    private void convertParrot(final Parrot parrot, final TagCompound properties) {
        properties.getCompoundData().put("Variant", new TagInt(parrot.getVariant().ordinal()));
    }
    
    public void convertRabbit(final Rabbit rabbit, final TagCompound properties) {
        properties.getCompoundData().put("Variant", new TagByte(MyRabbit.RabbitType.getTypeByBukkitEnum(rabbit.getRabbitType()).getId()));
    }
    
    public void convertEquipable(final LivingEntity entity, final TagCompound properties) {
        final List<TagCompound> equipmentList = new ArrayList<TagCompound>();
        if (this.random.nextFloat() <= entity.getEquipment().getChestplateDropChance()) {
            final ItemStack itemStack = entity.getEquipment().getChestplate();
            if (itemStack != null && itemStack.getType() != Material.AIR) {
                final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(itemStack);
                item.getCompoundData().put("Slot", new TagInt(EquipmentSlot.Chestplate.getSlotId()));
                equipmentList.add(item);
            }
        }
        if (this.random.nextFloat() <= entity.getEquipment().getHelmetDropChance()) {
            final ItemStack itemStack = entity.getEquipment().getHelmet();
            if (itemStack != null && itemStack.getType() != Material.AIR) {
                final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(itemStack);
                item.getCompoundData().put("Slot", new TagInt(EquipmentSlot.Helmet.getSlotId()));
                equipmentList.add(item);
            }
        }
        if (this.random.nextFloat() <= entity.getEquipment().getLeggingsDropChance()) {
            final ItemStack itemStack = entity.getEquipment().getLeggings();
            if (itemStack != null && itemStack.getType() != Material.AIR) {
                final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(itemStack);
                item.getCompoundData().put("Slot", new TagInt(EquipmentSlot.Leggins.getSlotId()));
                equipmentList.add(item);
            }
        }
        if (this.random.nextFloat() <= entity.getEquipment().getBootsDropChance()) {
            final ItemStack itemStack = entity.getEquipment().getBoots();
            if (itemStack != null && itemStack.getType() != Material.AIR) {
                final TagCompound item = MyPetApi.getPlatformHelper().itemStackToCompund(itemStack);
                item.getCompoundData().put("Slot", new TagInt(EquipmentSlot.Boots.getSlotId()));
                equipmentList.add(item);
            }
        }
        properties.getCompoundData().put("Equipment", new TagList(equipmentList));
    }
    
    public void convertAgable(final Ageable ageable, final TagCompound properties) {
        properties.getCompoundData().put("Baby", new TagByte(!ageable.isAdult()));
    }
    
    public void convertSkeleton(final Skeleton skeleton, final TagCompound properties) {
        properties.getCompoundData().put("Type", new TagInt(skeleton.getSkeletonType().ordinal()));
    }
    
    public void convertEnderman(final Enderman enderman, final TagCompound properties) {
        if (enderman.getCarriedMaterial().getItemType() != Material.AIR) {
            final ItemStack block = enderman.getCarriedMaterial().toItemStack(1);
            properties.getCompoundData().put("Block", MyPetApi.getPlatformHelper().itemStackToCompund(block));
        }
    }
    
    public void convertZombieVillager(final ZombieVillager zombie, final TagCompound properties) {
        properties.getCompoundData().put("Profession", new TagInt(zombie.getVillagerProfession().ordinal()));
    }
    
    public void convertZombie(final Zombie zombie, final TagCompound properties) {
        properties.getCompoundData().put("Baby", new TagByte(zombie.isBaby()));
    }
    
    public void convertCreeper(final Creeper creeper, final TagCompound properties) {
        properties.getCompoundData().put("Powered", new TagByte(creeper.isPowered()));
    }
    
    public void convertHorse(final Horse horse, final TagCompound properties) {
        final int style = horse.getStyle().ordinal();
        final int color = horse.getColor().ordinal();
        final int variant = (color & 0xFF) | style << 8;
        if (horse.getInventory().getArmor() != null) {
            final TagCompound armor = MyPetApi.getPlatformHelper().itemStackToCompund(horse.getInventory().getArmor());
            properties.getCompoundData().put("Armor", armor);
        }
        properties.getCompoundData().put("Variant", new TagInt(variant));
        if (horse.isCarryingChest()) {
            final ItemStack[] contents = horse.getInventory().getContents();
            for (int i = 2; i < contents.length; ++i) {
                final ItemStack item = contents[i];
                if (item != null) {
                    horse.getWorld().dropItem(horse.getLocation(), item);
                }
            }
        }
    }
    
    public void convertSaddledHorse(final AbstractHorse horse, final TagCompound properties) {
        if (horse.getInventory() instanceof HorseInventory && ((HorseInventory)horse.getInventory()).getSaddle() != null) {
            final TagCompound saddle = MyPetApi.getPlatformHelper().itemStackToCompund(((HorseInventory)horse.getInventory()).getSaddle());
            properties.getCompoundData().put("Saddle", saddle);
        }
    }
    
    public void convertChestedHorse(final ChestedHorse horse, final TagCompound properties) {
        properties.getCompoundData().put("Chest", new TagByte(horse.isCarryingChest()));
        if (horse.isCarryingChest()) {
            final ItemStack[] contents = horse.getInventory().getContents();
            for (int i = 2; i < contents.length; ++i) {
                final ItemStack item = contents[i];
                if (item != null) {
                    horse.getWorld().dropItem(horse.getLocation(), item);
                }
            }
        }
    }
    
    public void convertSlime(final Slime slime, final TagCompound properties) {
        properties.getCompoundData().put("Size", new TagInt(slime.getSize()));
    }
    
    public void convertPig(final Pig pig, final TagCompound properties) {
        properties.getCompoundData().put("Saddle", new TagByte(pig.hasSaddle()));
    }
    
    public void convertVillager(final Villager villager, final TagCompound properties) {
        final int profession = villager.getProfession().ordinal() - 1;
        properties.getCompoundData().put("Profession", new TagInt(profession));
        final TagCompound villagerTag = MyPetApi.getPlatformHelper().entityToTag((Entity)villager);
        final Set<String> allowedTags = Sets.newHashSet((Object[])new String[] { "Riches", "Career", "CareerLevel", "Willing", "Inventory", "Offers" });
        final Set<String> keys = new HashSet<String>(villagerTag.getCompoundData().keySet());
        for (final String key : keys) {
            if (allowedTags.contains(key)) {
                continue;
            }
            villagerTag.remove(key);
        }
        properties.getCompoundData().put("OriginalData", villagerTag);
    }
    
    public void convertSheep(final Sheep sheep, final TagCompound properties) {
        properties.getCompoundData().put("Color", new TagInt(sheep.getColor().getDyeData()));
        properties.getCompoundData().put("Sheared", new TagByte(sheep.isSheared()));
    }
    
    public void convertOcelot(final Ocelot ocelot, final TagCompound properties) {
        properties.getCompoundData().put("CatType", new TagInt(ocelot.getCatType().getId()));
        properties.getCompoundData().put("Sitting", new TagByte(ocelot.isSitting()));
    }
    
    public void convertWolf(final Wolf wolf, final TagCompound properties) {
        properties.getCompoundData().put("Sitting", new TagByte(wolf.isSitting()));
        properties.getCompoundData().put("Tamed", new TagByte(wolf.isTamed()));
        properties.getCompoundData().put("CollarColor", new TagByte(wolf.getCollarColor().getWoolData()));
    }
}
