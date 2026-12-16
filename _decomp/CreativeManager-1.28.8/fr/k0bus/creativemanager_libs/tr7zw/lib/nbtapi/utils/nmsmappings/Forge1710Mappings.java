// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings;

import java.util.HashMap;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.NbtApiException;
import java.lang.reflect.Method;
import java.util.Map;

public class Forge1710Mappings
{
    private static Map<String, String> classMap;
    private static Map<String, String> methodMap;
    private static Method crucible_toString;
    
    public static Map<String, String> getClassMappings() {
        return Forge1710Mappings.classMap;
    }
    
    public static Map<String, String> getMethodMapping() {
        return Forge1710Mappings.methodMap;
    }
    
    public static String toString(final Object nbtTagCompound) {
        if (Forge1710Mappings.crucible_toString == null) {
            throw new NbtApiException("Method not loaded! 'Forge1710Mappings.crucible_toString' ");
        }
        try {
            return (String)Forge1710Mappings.crucible_toString.invoke(nbtTagCompound, new Object[0]);
        }
        catch (final Exception ex) {
            throw new NbtApiException("Error while calling the method 'crucible_toString', from Forge1710Mappings. Passed Class: " + Forge1710Mappings.class, ex);
        }
    }
    
    static {
        Forge1710Mappings.classMap = new HashMap<String, String>();
        Forge1710Mappings.methodMap = new HashMap<String, String>();
        Forge1710Mappings.classMap.put("NMS_NBTBASE", "net.minecraft.nbt.NBTBase");
        Forge1710Mappings.classMap.put("NMS_NBTTAGSTRING", "net.minecraft.nbt.NBTTagString");
        Forge1710Mappings.classMap.put("NMS_NBTTAGINT", "net.minecraft.nbt.NBTTagInt");
        Forge1710Mappings.classMap.put("NMS_NBTTAGINTARRAY", "net.minecraft.nbt.NBTTagIntArray");
        Forge1710Mappings.classMap.put("NMS_NBTTAGFLOAT", "net.minecraft.nbt.NBTTagFloat");
        Forge1710Mappings.classMap.put("NMS_NBTTAGDOUBLE", "net.minecraft.nbt.NBTTagDouble");
        Forge1710Mappings.classMap.put("NMS_NBTTAGLONG", "net.minecraft.nbt.NBTTagLong");
        Forge1710Mappings.classMap.put("NMS_ITEMSTACK", "net.minecraft.item.ItemStack");
        Forge1710Mappings.classMap.put("NMS_NBTTAGCOMPOUND", "net.minecraft.nbt.NBTTagCompound");
        Forge1710Mappings.classMap.put("NMS_NBTTAGLIST", "net.minecraft.nbt.NBTTagList");
        Forge1710Mappings.classMap.put("NMS_NBTCOMPRESSEDSTREAMTOOLS", "net.minecraft.nbt.CompressedStreamTools");
        Forge1710Mappings.classMap.put("NMS_MOJANGSONPARSER", "io.github.crucible.nbt.Crucible_JsonToNBT");
        Forge1710Mappings.classMap.put("NMS_TILEENTITY", "net.minecraft.tileentity.TileEntity");
        Forge1710Mappings.classMap.put("NMS_WORLDSERVER", "net.minecraft.world.WorldServer");
        Forge1710Mappings.classMap.put("NMS_MINECRAFTSERVER", "net.minecraft.server.MinecraftServer");
        Forge1710Mappings.classMap.put("NMS_WORLD", "net.minecraft.world.World");
        Forge1710Mappings.classMap.put("NMS_ENTITY", "net.minecraft.entity.Entity");
        Forge1710Mappings.classMap.put("NMS_ENTITYTYPES", "net.minecraft.entity.EntityList");
        Forge1710Mappings.classMap.put("NMS_REGISTRYMATERIALS", "net.minecraft.util.RegistryNamespaced");
        Forge1710Mappings.classMap.put("NMS_GAMEPROFILESERIALIZER", "net.minecraft.nbt.NBTUtil");
        Forge1710Mappings.classMap.put("NMS_IREGISTRY", "net.minecraft.util.IRegistry");
        Forge1710Mappings.methodMap.put("COMPOUND_SET_FLOAT", "func_74776_a");
        Forge1710Mappings.methodMap.put("COMPOUND_SET_STRING", "func_74778_a");
        Forge1710Mappings.methodMap.put("COMPOUND_SET_INT", "func_74768_a");
        Forge1710Mappings.methodMap.put("COMPOUND_SET_BYTEARRAY", "func_74773_a");
        Forge1710Mappings.methodMap.put("COMPOUND_SET_INTARRAY", "func_74783_a");
        Forge1710Mappings.methodMap.put("COMPOUND_SET_LONG", "func_74772_a");
        Forge1710Mappings.methodMap.put("COMPOUND_SET_SHORT", "func_74777_a");
        Forge1710Mappings.methodMap.put("COMPOUND_SET_BYTE", "func_74774_a");
        Forge1710Mappings.methodMap.put("COMPOUND_SET_DOUBLE", "func_74780_a");
        Forge1710Mappings.methodMap.put("COMPOUND_SET_BOOLEAN", "func_74757_a");
        Forge1710Mappings.methodMap.put("COMPOUND_MERGE", "merge");
        Forge1710Mappings.methodMap.put("COMPOUND_SET", "func_74782_a");
        Forge1710Mappings.methodMap.put("COMPOUND_GET", "func_74781_a");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_LIST", "func_150295_c");
        Forge1710Mappings.methodMap.put("COMPOUND_OWN_TYPE", "func_74732_a");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_FLOAT", "func_74760_g");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_STRING", "func_74779_i");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_INT", "func_74762_e");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_BYTEARRAY", "func_74770_j");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_INTARRAY", "func_74759_k");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_LONG", "func_74763_f");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_SHORT", "func_74765_d");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_BYTE", "func_74771_c");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_DOUBLE", "func_74769_h");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_BOOLEAN", "func_74767_n");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_COMPOUND", "func_74775_l");
        Forge1710Mappings.methodMap.put("COMPOUND_REMOVE_KEY", "func_82580_o");
        Forge1710Mappings.methodMap.put("COMPOUND_HAS_KEY", "func_74764_b");
        Forge1710Mappings.methodMap.put("COMPOUND_GET_KEYS", "func_150296_c");
        Forge1710Mappings.methodMap.put("LISTCOMPOUND_GET_KEYS", "func_150296_c");
        Forge1710Mappings.methodMap.put("NMSITEM_GETTAG", "func_77978_p");
        Forge1710Mappings.methodMap.put("NMSITEM_SAVE", "func_77955_b");
        Forge1710Mappings.methodMap.put("NMSITEM_CREATESTACK", "func_77949_a");
        Forge1710Mappings.methodMap.put("ITEMSTACK_SET_TAG", "func_77982_d");
        Forge1710Mappings.methodMap.put("LIST_SIZE", "func_74745_c");
        Forge1710Mappings.methodMap.put("LEGACY_LIST_ADD", "func_74742_a");
        Forge1710Mappings.methodMap.put("LIST_GET_STRING", "func_150307_f");
        Forge1710Mappings.methodMap.put("LIST_GET_COMPOUND", "func_150305_b");
        Forge1710Mappings.methodMap.put("LIST_GET", "func_150305_b");
        Forge1710Mappings.methodMap.put("NMS_WORLD_GET_TILEENTITY_1_7_10", "func_147438_o");
        Forge1710Mappings.methodMap.put("TILEENTITY_GET_NBT", "func_145841_b");
        Forge1710Mappings.methodMap.put("TILEENTITY_SET_NBT", "func_145839_a");
        Forge1710Mappings.methodMap.put("TILEENTITY_SET_NBT_LEGACY1151", "func_145839_a");
        Forge1710Mappings.methodMap.put("NMS_ENTITY_GET_NBT", "func_70109_d");
        Forge1710Mappings.methodMap.put("NMS_ENTITY_SET_NBT", "func_70020_e");
        Forge1710Mappings.methodMap.put("NBTFILE_READ", "func_74796_a");
        Forge1710Mappings.methodMap.put("NBTFILE_WRITE", "func_74799_a");
        Forge1710Mappings.methodMap.put("PARSE_NBT", "getTagFromJson");
        Forge1710Mappings.methodMap.put("GAMEPROFILE_DESERIALIZE", "func_152459_a");
        try {
            Forge1710Mappings.crucible_toString = Class.forName("net.minecraft.nbt.NBTTagCompound").getDeclaredMethod("crucible_toString", (Class<?>[])new Class[0]);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
