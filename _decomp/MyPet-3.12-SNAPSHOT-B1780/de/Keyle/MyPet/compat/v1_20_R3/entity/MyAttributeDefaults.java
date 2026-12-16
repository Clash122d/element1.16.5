// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity;

import java.util.HashMap;
import net.minecraft.world.entity.monster.EntityPigZombie;
import net.minecraft.world.entity.monster.EntityZombieVillager;
import net.minecraft.world.entity.animal.horse.EntityHorseZombie;
import net.minecraft.world.entity.monster.EntityZombie;
import net.minecraft.world.entity.monster.EntityZoglin;
import net.minecraft.world.entity.animal.EntityWolf;
import net.minecraft.world.entity.monster.EntitySkeletonWither;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.entity.monster.EntityWitch;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.npc.EntityVillagerTrader;
import net.minecraft.world.entity.monster.EntityVindicator;
import net.minecraft.world.entity.npc.EntityVillager;
import net.minecraft.world.entity.monster.EntityVex;
import net.minecraft.world.entity.animal.EntityTurtle;
import net.minecraft.world.entity.animal.EntityTropicalFish;
import net.minecraft.world.entity.animal.horse.EntityLlamaTrader;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.entity.monster.EntityStrider;
import net.minecraft.world.entity.monster.EntitySkeletonStray;
import net.minecraft.world.entity.animal.EntitySquid;
import net.minecraft.world.entity.monster.EntitySpider;
import net.minecraft.world.entity.animal.EntitySnowman;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.animal.horse.EntityHorseSkeleton;
import net.minecraft.world.entity.monster.EntitySkeleton;
import net.minecraft.world.entity.monster.EntitySilverfish;
import net.minecraft.world.entity.monster.EntityShulker;
import net.minecraft.world.entity.animal.EntitySheep;
import net.minecraft.world.entity.animal.EntitySalmon;
import net.minecraft.world.entity.monster.EntityRavager;
import net.minecraft.world.entity.animal.EntityRabbit;
import net.minecraft.world.entity.animal.EntityPufferFish;
import net.minecraft.world.entity.animal.EntityPolarBear;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.monster.EntityPillager;
import net.minecraft.world.entity.monster.piglin.EntityPiglinBrute;
import net.minecraft.world.entity.monster.piglin.EntityPiglin;
import net.minecraft.world.entity.animal.EntityPig;
import net.minecraft.world.entity.monster.EntityPhantom;
import net.minecraft.world.entity.animal.EntityParrot;
import net.minecraft.world.entity.animal.EntityPanda;
import net.minecraft.world.entity.animal.EntityOcelot;
import net.minecraft.world.entity.animal.horse.EntityHorseMule;
import net.minecraft.world.entity.animal.EntityMushroomCow;
import net.minecraft.world.entity.monster.EntityMagmaCube;
import net.minecraft.world.entity.animal.horse.EntityLlama;
import net.minecraft.world.entity.animal.EntityIronGolem;
import net.minecraft.world.entity.monster.EntityIllagerIllusioner;
import net.minecraft.world.entity.monster.EntityZombieHusk;
import net.minecraft.world.entity.animal.horse.EntityHorse;
import net.minecraft.world.entity.monster.hoglin.EntityHoglin;
import net.minecraft.world.entity.GlowSquid;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.monster.EntityGuardian;
import net.minecraft.world.entity.monster.EntityGiantZombie;
import net.minecraft.world.entity.monster.EntityGhast;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.EntityFox;
import net.minecraft.world.entity.monster.EntityEvoker;
import net.minecraft.world.entity.boss.enderdragon.EntityEnderDragon;
import net.minecraft.world.entity.monster.EntityEndermite;
import net.minecraft.world.entity.monster.EntityEnderman;
import net.minecraft.world.entity.monster.EntityGuardianElder;
import net.minecraft.world.entity.monster.EntityDrowned;
import net.minecraft.world.entity.animal.horse.EntityHorseDonkey;
import net.minecraft.world.entity.animal.EntityDolphin;
import net.minecraft.world.entity.monster.EntityCreeper;
import net.minecraft.world.entity.animal.EntityCow;
import net.minecraft.world.entity.animal.EntityCod;
import net.minecraft.world.entity.animal.EntityChicken;
import net.minecraft.world.entity.monster.EntityCaveSpider;
import net.minecraft.world.entity.animal.EntityCat;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.monster.EntityBlaze;
import net.minecraft.world.entity.animal.EntityBee;
import net.minecraft.world.entity.ambient.EntityBat;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.entity.ai.attributes.AttributeProvider;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;

public class MyAttributeDefaults
{
    private static final FastMap<EntityTypes<? extends EntityLiving>, AttributeProvider> defaultAttribute;
    
    public static AttributeProvider getAttribute(final EntityTypes<?> types) {
        return MyAttributeDefaults.defaultAttribute.get(types);
    }
    
    public static void registerCustomEntityType(final EntityTypes<? extends EntityLiving> customType, final EntityTypes<? extends EntityLiving> rootType) {
        MyAttributeDefaults.defaultAttribute.put(customType, getAttribute(rootType));
    }
    
    static {
        defaultAttribute = new FastMap<EntityTypes<? extends EntityLiving>, AttributeProvider>();
        MyAttributeDefaults.defaultAttribute.putFast((EntityTypes<? extends EntityLiving>)EntityTypes.d, EntityArmorStand.dQ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.b, Allay.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.f, Axolotl.gl().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.g, EntityBat.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.h, EntityBee.gq().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.i, EntityBlaze.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.m, Camel.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.n, EntityCat.gq().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.o, EntityCaveSpider.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.r, EntityChicken.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.s, EntityCod.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.u, EntityCow.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.v, EntityCreeper.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.w, EntityDolphin.ge().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.x, EntityHorseDonkey.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.z, EntityDrowned.gi().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.B, EntityGuardianElder.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.F, EntityEnderman.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.G, EntityEndermite.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.D, EntityEnderDragon.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.H, EntityEvoker.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.O, EntityFox.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.P, Frog.ge().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.R, EntityGhast.A().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.S, EntityGiantZombie.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.W, EntityGuardian.ge().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.V, Goat.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.U, GlowSquid.ge().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.X, EntityHoglin.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Z, EntityHorse.gE().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aa, EntityZombieHusk.gi().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ab, EntityIllagerIllusioner.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ad, EntityIronGolem.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ak, EntityLlama.gp().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.am, EntityMagmaCube.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ap, EntityMushroomCow.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aq, EntityHorseMule.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ar, EntityOcelot.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.at, EntityPanda.gp().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.au, EntityParrot.gk().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.av, EntityPhantom.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aw, EntityPig.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ax, EntityPiglin.gl().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ay, EntityPiglinBrute.A().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.az, EntityPillager.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bv, EntityHuman.fH().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aA, EntityPolarBear.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aC, EntityPufferFish.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aD, EntityRabbit.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aE, EntityRavager.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aF, EntitySalmon.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aG, EntitySheep.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aH, EntityShulker.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aJ, EntitySilverfish.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aK, EntitySkeleton.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aL, EntityHorseSkeleton.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aM, EntitySlime.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aO, Sniffer.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aP, EntitySnowman.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aT, EntitySpider.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aU, EntitySquid.ge().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aV, EntitySkeletonStray.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aW, EntityStrider.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aX, Tadpole.gg().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bb, EntityLlamaTrader.gp().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bd, EntityTropicalFish.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.be, EntityTurtle.A().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bf, EntityVex.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bg, EntityVillager.gn().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bh, EntityVindicator.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bi, EntityVillagerTrader.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bj, Warden.C().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bl, EntityWitch.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bm, EntityWither.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bn, EntitySkeletonWither.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bp, EntityWolf.gk().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bq, EntityZoglin.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.br, EntityZombie.gi().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bs, EntityHorseZombie.u().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bt, EntityZombieVillager.gi().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bu, EntityPigZombie.go().a());
    }
    
    static class FastMap<K, V> extends HashMap<K, V>
    {
        public FastMap<K, V> putFast(final K key, final V value) {
            this.put(key, value);
            return this;
        }
    }
}
