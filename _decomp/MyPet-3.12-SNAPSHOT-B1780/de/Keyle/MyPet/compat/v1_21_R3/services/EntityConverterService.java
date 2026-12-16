// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.services;

import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.util.nbt.TagString;
import org.bukkit.inventory.HorseInventory;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import com.google.common.collect.Sets;
import java.util.List;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import java.util.ArrayList;
import java.lang.reflect.Method;
import java.util.Iterator;
import net.minecraft.world.entity.monster.EntityZombieVillager;
import com.mojang.serialization.DataResult;
import net.minecraft.world.entity.npc.EntityVillager;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.types.MyWolf;
import de.Keyle.MyPet.compat.v1_21_R3.util.VariantConverter;
import de.Keyle.MyPet.api.entity.types.MyFrog;
import de.Keyle.MyPet.api.entity.types.MyFox;
import de.Keyle.MyPet.api.entity.types.MyBee;
import org.bukkit.entity.Entity;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.entity.types.MyWanderingTrader;
import de.Keyle.MyPet.api.entity.types.MyPanda;
import de.Keyle.MyPet.api.entity.types.MyMooshroom;
import de.Keyle.MyPet.api.entity.types.MyCat;
import de.Keyle.MyPet.api.entity.types.MyPhantom;
import de.Keyle.MyPet.api.entity.types.MyPufferfish;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftTropicalFish;
import de.Keyle.MyPet.api.entity.types.MyTropicalFish;
import de.Keyle.MyPet.api.entity.types.MyAxolotl;
import de.Keyle.MyPet.api.entity.types.MyParrot;
import de.Keyle.MyPet.api.entity.types.MyRabbit;
import de.Keyle.MyPet.api.entity.types.MyTraderLlama;
import de.Keyle.MyPet.api.entity.types.MyLlama;
import org.bukkit.entity.ZombieHorse;
import de.Keyle.MyPet.api.entity.types.MyZombieHorse;
import org.bukkit.entity.SkeletonHorse;
import de.Keyle.MyPet.api.entity.types.MySkeletonHorse;
import org.bukkit.entity.AnimalTamer;
import de.Keyle.MyPet.api.entity.types.MyHorse;
import de.Keyle.MyPet.api.entity.types.MySkeleton;
import org.bukkit.Material;
import de.Keyle.MyPet.api.entity.types.MyWitherSkeleton;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.resources.MinecraftKey;
import java.util.Locale;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.npc.VillagerType;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftVillagerZombie;
import de.Keyle.MyPet.api.entity.types.MyZombieVillager;
import de.Keyle.MyPet.api.entity.types.MySlime;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagLong;
import com.mojang.serialization.Dynamic;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import de.Keyle.MyPet.util.nbt.TagByte;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_21_R3.inventory.CraftItemStack;
import net.minecraft.nbt.NBTTagList;
import de.Keyle.MyPet.util.nbt.TagList;
import com.mojang.serialization.DynamicOps;
import net.minecraft.nbt.DynamicOpsNBT;
import net.minecraft.world.item.trading.MerchantRecipeList;
import de.Keyle.MyPet.util.nbt.TagBase;
import de.Keyle.MyPet.compat.v1_21_R3.util.inventory.ItemStackNBTConverter;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftVillager;
import de.Keyle.MyPet.api.entity.types.MyVillager;
import de.Keyle.MyPet.api.entity.types.MySheep;
import de.Keyle.MyPet.api.entity.types.MyPig;
import org.bukkit.entity.MagmaCube;
import de.Keyle.MyPet.api.entity.types.MyMagmaCube;
import org.bukkit.entity.IronGolem;
import de.Keyle.MyPet.api.entity.types.MyIronGolem;
import de.Keyle.MyPet.api.entity.types.MyEnderman;
import de.Keyle.MyPet.api.entity.types.MyGoat;
import de.Keyle.MyPet.api.entity.types.MyCreeper;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.TraderLlama;
import org.bukkit.entity.Bee;
import org.bukkit.entity.WanderingTrader;
import org.bukkit.entity.Panda;
import org.bukkit.entity.Frog;
import org.bukkit.entity.Fox;
import org.bukkit.entity.MushroomCow;
import org.bukkit.entity.Cat;
import org.bukkit.entity.Phantom;
import org.bukkit.entity.PufferFish;
import org.bukkit.entity.TropicalFish;
import org.bukkit.entity.Parrot;
import org.bukkit.entity.Goat;
import org.bukkit.entity.Axolotl;
import org.bukkit.entity.Llama;
import org.bukkit.entity.Rabbit;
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
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_21_R3")
public class EntityConverterService extends de.Keyle.MyPet.api.util.service.types.EntityConverterService
{
    @Override
    public TagCompound convertEntity(final LivingEntity entity) {
        final TagCompound properties = new TagCompound();
        switch (entity.getType()) {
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
            case ZOMBIFIED_PIGLIN:
            case DROWNED: {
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
            case RABBIT: {
                this.convertRabbit((Rabbit)entity, properties);
                break;
            }
            case LLAMA: {
                this.convertLlama((Llama)entity, properties);
                break;
            }
            case AXOLOTL: {
                this.convertAxolotl((Axolotl)entity, properties);
                break;
            }
            case GOAT: {
                this.convertGoat((Goat)entity, properties);
                break;
            }
            case PARROT: {
                this.convertParrot((Parrot)entity, properties);
                break;
            }
            case TROPICAL_FISH: {
                this.convertTropicalFish((TropicalFish)entity, properties);
                break;
            }
            case PUFFERFISH: {
                this.convertPufferFish((PufferFish)entity, properties);
                break;
            }
            case PHANTOM: {
                this.convertPhantom((Phantom)entity, properties);
                break;
            }
            case CAT: {
                this.convertCat((Cat)entity, properties);
                break;
            }
            case MOOSHROOM: {
                this.convertMushroomCow((MushroomCow)entity, properties);
                break;
            }
            case FOX: {
                this.convertFox((Fox)entity, properties);
                break;
            }
            case FROG: {
                this.convertFrog((Frog)entity, properties);
                break;
            }
            case PANDA: {
                this.convertPanda((Panda)entity, properties);
                break;
            }
            case WANDERING_TRADER: {
                this.convertWanderingTrader((WanderingTrader)entity, properties);
                break;
            }
            case BEE: {
                this.convertBee((Bee)entity, properties);
                break;
            }
            case TRADER_LLAMA: {
                this.convertTraderLlama((TraderLlama)entity, properties);
                break;
            }
        }
        if (entity instanceof final Ageable ageable) {
            this.convertAgable(ageable, properties);
        }
        return properties;
    }
    
    @Override
    public void convertEntity(final MyPet myPet, final LivingEntity normalEntity) {
        if (myPet instanceof final MyCreeper myCreeper) {
            if (myCreeper.isPowered()) {
                ((Creeper)normalEntity).setPowered(true);
            }
        }
        else if (myPet instanceof final MyGoat myGoat) {
            if (myGoat.isScreaming()) {
                ((Goat)normalEntity).setScreaming(true);
            }
            if (!((MyGoat)myPet).hasLeftHorn()) {
                ((Goat)normalEntity).setLeftHorn(false);
            }
            if (!((MyGoat)myPet).hasRightHorn()) {
                ((Goat)normalEntity).setRightHorn(false);
            }
        }
        else if (myPet instanceof final MyEnderman myEnderman) {
            if (myEnderman.hasBlock()) {
                ((Enderman)normalEntity).setCarriedMaterial(myEnderman.getBlock().getData());
            }
        }
        else if (myPet instanceof MyIronGolem) {
            ((IronGolem)normalEntity).setPlayerCreated(true);
        }
        else if (myPet instanceof final MyMagmaCube myMagmaCube) {
            ((MagmaCube)normalEntity).setSize(myMagmaCube.getSize());
        }
        else if (myPet instanceof final MyPig myPig) {
            ((Pig)normalEntity).setSaddle(myPig.hasSaddle());
        }
        else if (myPet instanceof final MySheep mySheep) {
            ((Sheep)normalEntity).setSheared(mySheep.isSheared());
            ((Sheep)normalEntity).setColor(((MySheep)myPet).getColor());
        }
        else if (myPet instanceof final MyVillager villagerPet) {
            final Villager villagerEntity = (Villager)normalEntity;
            final Villager.Profession profession = Villager.Profession.values()[villagerPet.getProfession()];
            final Villager.Type type = Villager.Type.values()[villagerPet.getType().ordinal()];
            villagerEntity.setVillagerType(type);
            villagerEntity.setProfession(profession);
            villagerEntity.setVillagerLevel(villagerPet.getVillagerLevel());
            if (villagerPet.hasOriginalData()) {
                final TagCompound villagerTag = villagerPet.getOriginalData();
                final EntityVillager entityVillager = ((CraftVillager)villagerEntity).getHandle();
                try {
                    if (villagerTag.containsKey("Offers")) {
                        final TagCompound offersTag = villagerTag.get("Offers");
                        final NBTTagCompound vanillaNBT = (NBTTagCompound)ItemStackNBTConverter.compoundToVanillaCompound(offersTag);
                        final DataResult<MerchantRecipeList> dataresult = (DataResult<MerchantRecipeList>)MerchantRecipeList.a.parse((DynamicOps)entityVillager.dX().a((DynamicOps)DynamicOpsNBT.a), (Object)vanillaNBT.c("Offers"));
                        if (dataresult.hasResultOrPartial() && dataresult.resultOrPartial().isPresent()) {
                            entityVillager.b((MerchantRecipeList)dataresult.resultOrPartial().get());
                        }
                    }
                    if (villagerTag.containsKey("Inventory")) {
                        final TagList inventoryTag = villagerTag.get("Inventory");
                        final NBTTagList vanillaNBT2 = (NBTTagList)ItemStackNBTConverter.compoundToVanillaCompound(inventoryTag);
                        for (int i = 0; i < vanillaNBT2.size(); ++i) {
                            final net.minecraft.world.item.ItemStack itemstack = ItemStackNBTConverter.vanillaCompoundToItemStack(vanillaNBT2.a(i));
                            final ItemStack item = (ItemStack)CraftItemStack.asCraftMirror(itemstack);
                            if (!itemstack.f()) {
                                final Villager vill = (Villager)Bukkit.getServer().getEntity(normalEntity.getUniqueId());
                                vill.getInventory().addItem(new ItemStack[] { item });
                            }
                        }
                    }
                    if (villagerTag.containsKey("FoodLevel")) {
                        final byte foodLevel = villagerTag.getAs("FoodLevel", TagByte.class).getByteData();
                        ReflectionUtil.setFieldValue("cr", entityVillager, foodLevel);
                    }
                    if (villagerTag.containsKey("Gossips")) {
                        final TagList inventoryTag = villagerTag.get("Gossips");
                        final NBTTagList vanillaNBT2 = (NBTTagList)ItemStackNBTConverter.compoundToVanillaCompound(inventoryTag);
                        entityVillager.gM().a(new Dynamic((DynamicOps)DynamicOpsNBT.a, (Object)vanillaNBT2));
                    }
                    if (villagerTag.containsKey("LastRestock")) {
                        final long lastRestock = villagerTag.getAs("LastRestock", TagLong.class).getLongData();
                        ReflectionUtil.setFieldValue("cw", entityVillager, lastRestock);
                    }
                    if (villagerTag.containsKey("LastGossipDecay")) {
                        final long lastGossipDecay = villagerTag.getAs("LastGossipDecay", TagLong.class).getLongData();
                        ReflectionUtil.setFieldValue("cu", entityVillager, lastGossipDecay);
                    }
                    if (villagerTag.containsKey("RestocksToday")) {
                        final int restocksToday = villagerTag.getAs("RestocksToday", TagInt.class).getIntData();
                        ReflectionUtil.setFieldValue("cx", entityVillager, restocksToday);
                    }
                    ReflectionUtil.setFieldValue("cz", entityVillager, true);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
                if (villagerTag.containsKey("Xp")) {
                    final int xp = villagerTag.getAs("Xp", TagInt.class).getIntData();
                    entityVillager.t(xp);
                }
            }
        }
        else if (myPet instanceof final MySlime mySlime) {
            ((Slime)normalEntity).setSize(mySlime.getSize());
        }
        else if (myPet instanceof final MyZombieVillager myZombieVillager) {
            final Villager.Profession profession2 = Villager.Profession.values()[myZombieVillager.getProfession()];
            final EntityZombieVillager nmsEntity = ((CraftVillagerZombie)normalEntity).getHandle();
            nmsEntity.a(nmsEntity.gC().a((VillagerType)BuiltInRegistries.w.c(MinecraftKey.c(((MyZombieVillager)myPet).getType().name().toLowerCase(Locale.ROOT))).get().a()).a(((MyZombieVillager)myPet).getTradingLevel()).a((VillagerProfession)BuiltInRegistries.x.c(MinecraftKey.c(profession2.name().toLowerCase(Locale.ROOT))).get().a()));
        }
        else if (myPet instanceof MyWitherSkeleton) {
            normalEntity.getEquipment().setItemInMainHand(new ItemStack(Material.STONE_SWORD));
        }
        else if (myPet instanceof MySkeleton) {
            normalEntity.getEquipment().setItemInMainHand(new ItemStack(Material.BOW));
        }
        else if (myPet instanceof final MyHorse myHorse) {
            final Horse.Style style = Horse.Style.values()[myHorse.getVariant() >>> 8];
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
        else if (myPet instanceof final MyLlama myLlama) {
            ((Llama)normalEntity).setColor(Llama.Color.values()[Math.max(0, Math.min(3, myLlama.getVariant()))]);
            ((Llama)normalEntity).setCarryingChest(((MyLlama)myPet).hasChest());
            if (((MyLlama)myPet).hasDecor()) {
                ((Llama)normalEntity).getInventory().setDecor(((MyLlama)myPet).getDecor());
            }
            ((Llama)normalEntity).setOwner((AnimalTamer)myPet.getOwner().getPlayer());
        }
        else if (myPet instanceof final MyTraderLlama myTraderLlama) {
            ((TraderLlama)normalEntity).setColor(Llama.Color.values()[Math.max(0, Math.min(3, myTraderLlama.getVariant()))]);
            ((TraderLlama)normalEntity).setOwner((AnimalTamer)myPet.getOwner().getPlayer());
        }
        else if (myPet instanceof final MyRabbit myRabbit) {
            ((Rabbit)normalEntity).setRabbitType(myRabbit.getVariant().getBukkitType());
        }
        else if (myPet instanceof final MyParrot myParrot) {
            ((Parrot)normalEntity).setVariant(Parrot.Variant.values()[myParrot.getVariant()]);
        }
        else if (myPet instanceof final MyAxolotl myAxolotl) {
            ((Axolotl)normalEntity).setVariant(Axolotl.Variant.values()[myAxolotl.getVariant()]);
        }
        else if (myPet instanceof final MyTropicalFish myTropicalFish) {
            ((CraftTropicalFish)normalEntity).getHandle().u(myTropicalFish.getVariant());
        }
        else if (myPet instanceof final MyPufferfish myPufferfish) {
            ((PufferFish)normalEntity).setPuffState(myPufferfish.getPuffState().ordinal());
        }
        else if (myPet instanceof final MyPhantom myPhantom) {
            ((Phantom)normalEntity).setSize(myPhantom.getSize());
        }
        else if (myPet instanceof final MyCat myCat) {
            ((Cat)normalEntity).setCatType(myCat.getCatType());
            ((Cat)normalEntity).setCollarColor(((MyCat)myPet).getCollarColor());
        }
        else if (myPet instanceof final MyMooshroom myMooshroom) {
            ((MushroomCow)normalEntity).setVariant(MushroomCow.Variant.values()[myMooshroom.getType().ordinal()]);
        }
        else if (myPet instanceof final MyPanda myPanda) {
            ((Panda)normalEntity).setMainGene(myPanda.getMainGene());
            ((Panda)normalEntity).setHiddenGene(((MyPanda)myPet).getHiddenGene());
        }
        else if (myPet instanceof WanderingTrader) {
            final MyWanderingTrader traderPet = (MyWanderingTrader)myPet;
            if (traderPet.hasOriginalData()) {
                final TagCompound villagerTag2 = MyPetApi.getPlatformHelper().entityToTag((Entity)normalEntity);
                for (final String key : traderPet.getOriginalData().getCompoundData().keySet()) {
                    villagerTag2.put(key, traderPet.getOriginalData().get(key));
                }
                MyPetApi.getPlatformHelper().applyTagToEntity(villagerTag2, (Entity)normalEntity);
            }
        }
        else if (myPet instanceof final MyBee myBee) {
            ((Bee)normalEntity).setHasNectar(myBee.hasNectar());
            ((Bee)normalEntity).setHasStung(((MyBee)myPet).hasStung());
        }
        else if (myPet instanceof final MyFox myFox) {
            ((Fox)normalEntity).setFoxType(myFox.getFoxType());
        }
        else if (myPet instanceof final MyFrog myFrog) {
            ((Frog)normalEntity).setVariant(VariantConverter.getBukkitFrogVariant(myFrog.getFrogVariant()));
        }
        else if (myPet instanceof MyWolf) {
            final Method getVariant = ReflectionUtil.getMethod(Wolf.Variant.class, "getVariant", String.class);
            try {
                final Wolf.Variant leVariant = (Wolf.Variant)getVariant.invoke(null, ((MyWolf)myPet).getVariant());
                ((Wolf)normalEntity).setVariant(leVariant);
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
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
    
    private void convertTraderLlama(final TraderLlama tLlama, final TagCompound properties) {
        properties.getCompoundData().put("Variant", new TagInt(tLlama.getColor().ordinal()));
    }
    
    private void convertAxolotl(final Axolotl axolotl, final TagCompound properties) {
        properties.getCompoundData().put("Variant", new TagInt(axolotl.getVariant().ordinal()));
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
    
    public void convertEnderman(final Enderman enderman, final TagCompound properties) {
        if (enderman.getCarriedBlock() != null) {
            final ItemStack block = enderman.getCarriedMaterial().toItemStack(1);
            properties.getCompoundData().put("Block", MyPetApi.getPlatformHelper().itemStackToCompund(block));
        }
    }
    
    public void convertZombieVillager(final ZombieVillager zombie, final TagCompound properties) {
        properties.getCompoundData().put("Profession", new TagInt(zombie.getVillagerProfession().ordinal()));
        final TagCompound villagerTag = MyPetApi.getPlatformHelper().entityToTag((Entity)zombie);
        final Set<String> allowedTags = Sets.newHashSet((Object[])new String[] { "VillagerData" });
        final Set<String> keys = new HashSet<String>(villagerTag.getCompoundData().keySet());
        for (final String key : keys) {
            if (allowedTags.contains(key)) {
                continue;
            }
            villagerTag.remove(key);
        }
        properties.getCompoundData().put("VillagerData", villagerTag);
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
        if (horse.getInventory() instanceof HorseInventory && horse.getInventory().getSaddle() != null) {
            final TagCompound saddle = MyPetApi.getPlatformHelper().itemStackToCompund(horse.getInventory().getSaddle());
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
        final int profession = villager.getProfession().ordinal();
        properties.getCompoundData().put("Profession", new TagInt(profession));
        final int type = villager.getVillagerType().ordinal();
        properties.getCompoundData().put("VillagerType", new TagInt(type));
        final int level = villager.getVillagerLevel();
        properties.getCompoundData().put("VillagerLevel", new TagInt(level));
        final TagCompound villagerTag = MyPetApi.getPlatformHelper().entityToTag((Entity)villager);
        final Set<String> allowedTags = Sets.newHashSet((Object[])new String[] { "RestocksToday", "FoodLevel", "Gossips", "Offers", "LastRestock", "Inventory", "Xp" });
        final Set<String> keys = new HashSet<String>(villagerTag.getCompoundData().keySet());
        for (final String key : keys) {
            if (allowedTags.contains(key)) {
                continue;
            }
            villagerTag.remove(key);
        }
        properties.getCompoundData().put("OriginalData", villagerTag);
    }
    
    public void convertWanderingTrader(final WanderingTrader wanderingTrader, final TagCompound properties) {
        final TagCompound traderTag = MyPetApi.getPlatformHelper().entityToTag((Entity)wanderingTrader);
        final Set<String> allowedTags = Sets.newHashSet((Object[])new String[] { "DespawnDelay", "WanderTarget", "Offers", "Inventory" });
        final Set<String> keys = new HashSet<String>(traderTag.getCompoundData().keySet());
        for (final String key : keys) {
            if (allowedTags.contains(key)) {
                continue;
            }
            traderTag.remove(key);
        }
        properties.getCompoundData().put("OriginalData", traderTag);
    }
    
    public void convertSheep(final Sheep sheep, final TagCompound properties) {
        properties.getCompoundData().put("Color", new TagInt(sheep.getColor().getDyeData()));
        properties.getCompoundData().put("Sheared", new TagByte(sheep.isSheared()));
    }
    
    public void convertWolf(final Wolf wolf, final TagCompound properties) {
        properties.getCompoundData().put("Tamed", new TagByte(wolf.isTamed()));
        properties.getCompoundData().put("CollarColor", new TagByte(wolf.getCollarColor().ordinal()));
        properties.getCompoundData().put("Variant", new TagString(wolf.getVariant().getKey().getKey()));
    }
    
    public void convertTropicalFish(final TropicalFish tropicalFish, final TagCompound properties) {
        final CraftTropicalFish fish = (CraftTropicalFish)tropicalFish;
        properties.getCompoundData().put("Variant", new TagInt(fish.getHandle().gD()));
    }
    
    public void convertPufferFish(final PufferFish pufferFish, final TagCompound properties) {
        properties.getCompoundData().put("PuffState", new TagInt(Util.clamp(pufferFish.getPuffState(), 0, 2)));
    }
    
    public void convertPhantom(final Phantom phantom, final TagCompound properties) {
        properties.getCompoundData().put("Size", new TagInt(phantom.getSize()));
    }
    
    public void convertCat(final Cat cat, final TagCompound properties) {
        properties.getCompoundData().put("CollarColor", new TagInt(cat.getCollarColor().ordinal()));
        properties.getCompoundData().put("CatType", new TagInt(cat.getCatType().ordinal()));
    }
    
    public void convertMushroomCow(final MushroomCow mushroomCow, final TagCompound properties) {
        properties.getCompoundData().put("CowType", new TagInt(mushroomCow.getVariant().ordinal()));
    }
    
    public void convertFox(final Fox fox, final TagCompound properties) {
        properties.getCompoundData().put("FoxType", new TagInt(fox.getFoxType().ordinal()));
    }
    
    public void convertFrog(final Frog frog, final TagCompound properties) {
        properties.getCompoundData().put("FrogType", new TagInt(frog.getVariant().ordinal()));
    }
    
    public void convertPanda(final Panda panda, final TagCompound properties) {
        properties.getCompoundData().put("MainGene", new TagInt(panda.getMainGene().ordinal()));
        properties.getCompoundData().put("HiddenGene", new TagInt(panda.getHiddenGene().ordinal()));
    }
    
    public void convertBee(final Bee bee, final TagCompound properties) {
        properties.getCompoundData().put("Angry", new TagByte(bee.getAnger() > 1));
        properties.getCompoundData().put("HasStung", new TagByte(bee.hasStung()));
        properties.getCompoundData().put("HasNectar", new TagByte(bee.hasNectar()));
    }
    
    public void convertGoat(final Goat goat, final TagCompound properties) {
        properties.getCompoundData().put("screaming", new TagByte(goat.isScreaming()));
        properties.getCompoundData().put("LeftHorn", new TagByte(goat.hasLeftHorn()));
        properties.getCompoundData().put("RightHorn", new TagByte(goat.hasRightHorn()));
    }
}
