// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity;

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
        MyAttributeDefaults.defaultAttribute.putFast((EntityTypes<? extends EntityLiving>)EntityTypes.d, EntityArmorStand.dM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.b, Allay.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.f, Axolotl.gf().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.g, EntityBat.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.h, EntityBee.gk().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.i, EntityBlaze.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.l, Camel.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.m, EntityCat.gk().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.n, EntityCaveSpider.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.q, EntityChicken.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.r, EntityCod.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.t, EntityCow.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.u, EntityCreeper.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.v, EntityDolphin.fY().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.w, EntityHorseDonkey.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.y, EntityDrowned.gc().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.A, EntityGuardianElder.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.E, EntityEnderman.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.F, EntityEndermite.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.C, EntityEnderDragon.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.G, EntityEvoker.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.N, EntityFox.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.O, Frog.fY().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Q, EntityGhast.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.R, EntityGiantZombie.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.V, EntityGuardian.fY().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.U, Goat.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.T, GlowSquid.fY().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.W, EntityHoglin.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Y, EntityHorse.gy().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Z, EntityZombieHusk.gc().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aa, EntityIllagerIllusioner.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ac, EntityIronGolem.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aj, EntityLlama.gj().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.al, EntityMagmaCube.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ao, EntityMushroomCow.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ap, EntityHorseMule.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aq, EntityOcelot.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.as, EntityPanda.gj().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.at, EntityParrot.ge().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.au, EntityPhantom.y().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.av, EntityPig.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aw, EntityPiglin.gf().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ax, EntityPiglinBrute.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ay, EntityPillager.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bt, EntityHuman.fC().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.az, EntityPolarBear.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aB, EntityPufferFish.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aC, EntityRabbit.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aD, EntityRavager.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aE, EntitySalmon.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aF, EntitySheep.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aG, EntityShulker.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aI, EntitySilverfish.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aJ, EntitySkeleton.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aK, EntityHorseSkeleton.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aL, EntitySlime.y().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aN, Sniffer.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aO, EntitySnowman.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aS, EntitySpider.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aT, EntitySquid.fY().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aU, EntitySkeletonStray.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aV, EntityStrider.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aW, Tadpole.ga().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ba, EntityLlamaTrader.gj().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bc, EntityTropicalFish.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bd, EntityTurtle.w().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.be, EntityVex.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bf, EntityVillager.gh().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bg, EntityVindicator.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bh, EntityVillagerTrader.y().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bi, Warden.y().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bj, EntityWitch.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bk, EntityWither.r().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bl, EntitySkeletonWither.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bn, EntityWolf.ge().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bo, EntityZoglin.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bp, EntityZombie.gc().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bq, EntityHorseZombie.q().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.br, EntityZombieVillager.gc().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bs, EntityPigZombie.gi().a());
    }
    
    static class FastMap<K, V> extends HashMap<K, V>
    {
        public FastMap<K, V> putFast(final K key, final V value) {
            this.put(key, value);
            return this;
        }
    }
}
