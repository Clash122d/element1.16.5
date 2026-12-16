// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.dev.lone.fastnbt.nms.nbt.NList;
import org.bukkit.attribute.Attribute;
import lonelibs.dev.lone.fastnbt.nms.nbt.NBTType;
import java.util.UUID;
import org.bukkit.attribute.AttributeModifier$Operation;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import lonelibs.net.kyori.adventure.text.Component;
import dev.lone.LoneLibs.chat.Comp;
import org.apache.commons.lang.StringUtils;
import org.bukkit.ChatColor;
import lonelibs.dev.lone.fastnbt.nms.nbt.NCompound;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import dev.lone.itemsadder.Main;
import org.bukkit.entity.Player;
import java.util.Iterator;
import org.bukkit.inventory.ItemFlag;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Map;
import java.util.Collection;
import java.time.LocalDateTime;
import org.bukkit.Material;
import java.util.HashMap;
import com.google.common.collect.ImmutableMap;
import org.bukkit.enchantments.Enchantment;
import java.util.ArrayList;
import java.time.LocalTime;
import java.util.List;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.inventory.ItemStack;

public class eL extends ItemStack implements eV
{
    private static final double ul = -1.0;
    private static final double um = -4.0;
    protected NItem un;
    private String il;
    private String uo;
    private List<String> up;
    private boolean uq;
    private final rd ur;
    private re us;
    public final do ut;
    public final dn uu;
    public boolean uv;
    public String uw;
    public final String ux;
    public final String uy;
    public final String uz;
    public final int uA;
    private final LocalTime uB;
    public String uC;
    public ArrayList<Enchantment> uD;
    public boolean uE;
    ImmutableMap<Enchantment, Integer> uF;
    public long uG;
    public String uH;
    private HashMap<String, String> uI;
    private int uJ;
    private int uK;
    private boolean uL;
    private String uM;
    private final boolean uN;
    private fe uO;
    static final int uP = 43520;
    static final eR uQ;
    static final eR uR;
    static final eR uS;
    static final eR uT;
    static final eR uU;
    static final eR uV;
    static final eR uW;
    static final eR uX;
    static final eR uY;
    public static final eR uZ;
    
    public eL(final boolean uv, final rd ur, final String ux, final String uy, final Material material) {
        super(material);
        this.uF = (ImmutableMap<Enchantment, Integer>)ImmutableMap.of();
        this.uG = -1L;
        this.uJ = -1;
        this.uK = -1;
        this.uB = LocalDateTime.now().toLocalTime();
        this.uv = uv;
        this.ur = ur;
        this.uy = uy;
        this.ux = ux;
        this.uz = ux + ":" + uy;
        this.uA = this.uz.hashCode();
        this.un = new NItem((ItemStack)this);
        this.gB();
        this.ut = new do(this);
        this.uu = new dn(this);
        this.uN = rm.ab(material);
    }
    
    eL(final boolean uv, final rd ur, final String ux, final String uy, final int ua, final Material material) {
        super(material);
        this.uF = (ImmutableMap<Enchantment, Integer>)ImmutableMap.of();
        this.uG = -1L;
        this.uJ = -1;
        this.uK = -1;
        this.uA = ua;
        this.uB = LocalDateTime.now().toLocalTime();
        this.uv = uv;
        this.ur = ur;
        this.uy = uy;
        this.ux = ux;
        this.uz = ux + ":" + uy;
        this.un = new NItem((ItemStack)this);
        this.gB();
        this.ut = new do(this);
        this.uu = new dn(this);
        this.uN = rm.ab(material);
    }
    
    private void gB() {
        this.un.getOrAddCompound("itemsadder").setString("namespace", this.ux);
        this.un.getOrAddCompound("itemsadder").setString("id", this.uy);
        this.un.save();
    }
    
    public void b(final G g, final eL el) {
        if (!el.getItemMeta().hasLore()) {
            rm.b(el, this);
        }
        this.uu.a(g, el);
        this.ut.c(el);
        if (el.uC == null || el.uC.isEmpty()) {
            el.uC = this.uC;
        }
        if (el.uJ == -1) {
            el.r(this.uJ);
            el.q(this.uK);
        }
        if (this.uD != null) {
            (el.uD = new ArrayList<Enchantment>()).addAll(this.uD);
        }
        el.uE = this.uE;
        if (this.uI != null) {
            (el.uI = new HashMap<String, String>()).putAll(this.uI);
        }
        if (this.getItemMeta().hasEnchants()) {
            final ItemMeta itemMeta = el.getItemMeta();
            if (!itemMeta.hasEnchants()) {
                this.getItemMeta().getEnchants().forEach((enchantment, n) -> itemMeta2.addEnchant(enchantment, (int)n, true));
                el.setItemMeta(itemMeta);
            }
        }
        if (this.un.hasKey("AttributeModifiers")) {
            el.un.getOrAddCompound("AttributeModifiers").merge(this.un.getCompound("AttributeModifiers"));
            el.un.save();
            if (R.dp) {
                d(el, eQ.MAINHAND);
                b(el, eQ.MAINHAND);
            }
        }
    }
    
    public boolean setItemMeta(@Nullable final ItemMeta itemMeta) {
        final boolean setItemMeta = super.setItemMeta(itemMeta);
        if (!setItemMeta) {
            return false;
        }
        this.gO();
        return setItemMeta;
    }
    
    public void p(final ItemStack itemStack) {
        this.un.merge(new NItem(itemStack));
        this.un.save();
        this.gO();
    }
    
    public void aU(final String s) {
        this.un.merge(s);
        this.un.save();
        this.gO();
    }
    
    public eL gC() {
        final eL el = new eL(this.uv, this.ur, this.ux, this.uy, this.uA, this.getType());
        el.setItemMeta(this.getItemMeta());
        el.bc(this.gU());
        return el;
    }
    
    public ItemStack gD() {
        return new ItemStack((ItemStack)this);
    }
    
    public static boolean isCustomItem(final ItemStack itemStack) {
        return itemStack != null && itemStack.getType() != Material.AIR && NItem.hasNBT(itemStack) && new NItem(itemStack).hasKey("itemsadder");
    }
    
    public static boolean q(final ItemStack itemStack) {
        return itemStack != null && NItem.hasNBT(itemStack) && new NItem(itemStack).hasKey("itemsadder");
    }
    
    public static String r(final ItemStack itemStack) {
        final NItem nItem = new NItem(itemStack);
        return a(nItem, "namespace") + ":" + a(nItem, "id");
    }
    
    public static Integer s(final ItemStack itemStack) {
        final eL c = G.k().c(itemStack);
        if (c != null) {
            return c.uA;
        }
        return null;
    }
    
    @Deprecated
    public static String t(final ItemStack itemStack) {
        return a(new NItem(itemStack), "namespace");
    }
    
    @Deprecated
    public static String u(final ItemStack itemStack) {
        return a(new NItem(itemStack), "id");
    }
    
    public NItem gE() {
        return this.un;
    }
    
    public void a(final Set<ItemFlag> set) {
        if (set.isEmpty()) {
            return;
        }
        int int1 = this.gE().getInt("HideFlags");
        final Iterator iterator = set.iterator();
        while (iterator.hasNext()) {
            int1 |= (byte)(1 << ((ItemFlag)iterator.next()).ordinal());
        }
        this.gE().setInt("HideFlags", int1);
        this.gP();
    }
    
    public boolean bR() {
        return this.il != null && !this.il.isEmpty() && !this.il.equals(" ");
    }
    
    public String getModelPath() {
        return this.b(false, false);
    }
    
    public String b(final boolean b, final boolean b2) {
        if (!this.bR()) {
            return (b2 ? this.getNamespace() : "") + "ia_auto_gen/" + this.getId() + (b ? ".json" : "");
        }
        if (this.il.contains(":")) {
            return this.il;
        }
        return (b2 ? this.getNamespace() : "") + this.il;
    }
    
    public void aV(String replace) {
        if (replace == null) {
            this.il = null;
            return;
        }
        if (replace.endsWith(".json")) {
            replace = replace.replace(".json", "");
        }
        this.il = replace;
    }
    
    public void aW(final String uo) {
        this.uo = uo;
    }
    
    public String gF() {
        return this.uo;
    }
    
    public List<String> getTextures() {
        return this.up;
    }
    
    public void g(final List<String> up) {
        for (int i = 0; i < up.size(); ++i) {
            if (!((String)up.get(i)).contains(":")) {
                up.set(i, this.ux + ":" + (String)up.get(i));
            }
        }
        this.up = up;
    }
    
    public boolean bU() {
        return this.uq;
    }
    
    public void E(final boolean uq) {
        this.uq = uq;
    }
    
    public void a(final ArrayList<Enchantment> ud) {
        this.uD = ud;
    }
    
    public ArrayList<Enchantment> gG() {
        return this.uD;
    }
    
    public boolean isBlockAllEnchants() {
        return this.uE;
    }
    
    public void F(final boolean ue) {
        this.uE = ue;
    }
    
    public void a(final ImmutableMap<Enchantment, Integer> uf) {
        this.uF = uf;
    }
    
    public void a(final Map<Enchantment, Integer> map) {
        this.a((ImmutableMap<Enchantment, Integer>)ImmutableMap.copyOf((Map)map));
    }
    
    public ImmutableMap<Enchantment, Integer> gH() {
        return this.uF;
    }
    
    public static void a(final eL el, final ItemStack itemStack) {
        itemStack.addUnsafeEnchantments((Map)el.gH());
    }
    
    public long gI() {
        return (long)(this.uG / 20.0f * 1000.0f);
    }
    
    public void a(final long ug) {
        this.uG = ug;
    }
    
    public boolean gJ() {
        return this.uG != -1L;
    }
    
    public void aX(final String uh) {
        this.uH = uh;
    }
    
    public boolean gK() {
        return this.uH != null;
    }
    
    public void n(final String key, final String value) {
        if (this.uI == null) {
            this.uI = new HashMap<String, String>();
        }
        this.uI.put(key, value);
    }
    
    public boolean gL() {
        return this.uL;
    }
    
    public void G(final boolean ul) {
        this.uL = ul;
    }
    
    public String gM() {
        return this.uM;
    }
    
    public void aY(final String um) {
        this.uM = um;
    }
    
    public boolean am(final Player player) {
        if (this.uI == null) {
            return true;
        }
        for (final Map.Entry<String, V> entry : this.uI.entrySet()) {
            final float b = G.k().aV.b(player, entry.getKey(), 0.0f);
            final char char1 = ((String)entry.getValue()).charAt(0);
            final float float1 = Float.parseFloat(((String)entry.getValue()).substring(1));
            if (char1 == '>') {
                if (b > float1) {
                    continue;
                }
            }
            else if (char1 == '<') {
                if (b < float1) {
                    continue;
                }
            }
            else if (char1 == '=' && b == float1) {
                continue;
            }
            player.sendTitle(" ", Main.Ax.dR("player-stat-value-insufficient").replace("{stat}", entry.getKey()).replace("{rule}", (CharSequence)entry.getValue()), 3, 40, 5);
            return false;
        }
        return true;
    }
    
    public List<ei> a(final Entity entity, final bw bw) {
        return this.ut.a(entity, bw);
    }
    
    public <T extends Event> void a(final Entity entity, final bw bw, final eo<ei> eo) {
        this.ut.a(entity, bw, eo);
    }
    
    public void a(final bw bw, final PlayerInteractEvent playerInteractEvent, final ItemStack itemStack) {
        this.a((Entity)playerInteractEvent.getPlayer(), bw, ei -> ei.i(playerInteractEvent2, this, itemStack2));
    }
    
    public static void v(final ItemStack itemStack) {
        final NItem nItem = new NItem(itemStack);
        final NCompound compound = nItem.getCompound("itemsadder");
        if (compound != null && compound.hasKey("max_usages")) {
            compound.setInt("usages", compound.getInt("max_usages"));
            nItem.save();
        }
    }
    
    public static boolean w(final ItemStack itemStack) {
        final NCompound compound = new NItem(itemStack).getCompound("itemsadder");
        return compound != null && compound.hasKey("usages");
    }
    
    public static void a(final ItemStack itemStack, final int n) {
        final NItem nItem = new NItem(itemStack);
        nItem.getOrAddCompound("itemsadder").setInt("usages", n);
        nItem.save();
    }
    
    public static void b(final ItemStack itemStack, final int n) {
        final NItem nItem = new NItem(itemStack);
        nItem.getOrAddCompound("itemsadder").setInt("usages", nItem.getOrAddCompound("itemsadder").getInt("usages") - n);
        nItem.save();
    }
    
    public static Integer x(final ItemStack itemStack) {
        return new NItem(itemStack).getCompound("itemsadder").getInt("usages");
    }
    
    public static void y(final ItemStack itemStack) {
        final int c = c(new NItem(itemStack), "usages");
        final ItemMeta itemMeta = itemStack.getItemMeta();
        List lore = new ArrayList();
        if (itemMeta.hasLore()) {
            lore = itemMeta.getLore();
        }
        boolean b = false;
        for (int i = 0; i < lore.size(); ++i) {
            if (ChatColor.stripColor((String)lore.get(i)).startsWith(StringUtils.replace(Main.Ax.cU("lore-usages"), "{value}", ""))) {
                lore.set(i, StringUtils.replace(Main.Ax.dR("lore-usages"), "{value}", "" + c));
                b = true;
            }
        }
        if (!b) {
            lore.add(StringUtils.replace(Main.Ax.dR("lore-usages"), "{value}", "" + c));
        }
        itemMeta.setLore(lore);
        itemStack.setItemMeta(itemMeta);
    }
    
    public void gN() {
        y(this);
        this.gO();
    }
    
    public static void c(final ItemStack itemStack, final String s) {
        final NItem nItem = new NItem(itemStack);
        nItem.getOrAddCompound("itemsadder").setString("owner", s);
        nItem.save();
    }
    
    public static String z(final ItemStack itemStack) {
        final NCompound compound = new NItem(itemStack).getCompound("itemsadder");
        if (compound == null) {
            return null;
        }
        if (compound.hasKey("owner")) {
            return compound.getString("owner");
        }
        return null;
    }
    
    public void gO() {
        this.un.refreshCopy();
    }
    
    public void gP() {
        this.un.save();
    }
    
    public eL o(final String s, final String s2) {
        this.un.getOrAddCompound("itemsadder").setString(s, s2);
        this.un.save();
        return this;
    }
    
    public static void a(final NItem nItem, final String s, final String s2) {
        nItem.getOrAddCompound("itemsadder").setString(s, s2);
        nItem.save();
    }
    
    public static String a(final NItem nItem, final String s) {
        final NCompound compound = nItem.getCompound("itemsadder");
        if (compound == null) {
            return null;
        }
        return compound.getString(s);
    }
    
    public static boolean b(final NItem nItem, final String s) {
        final NCompound compound = nItem.getCompound("itemsadder");
        return compound != null && compound.hasKey(s);
    }
    
    public static int c(final NItem nItem, final String s) {
        final NCompound compound = nItem.getCompound("itemsadder");
        if (compound == null) {
            return 0;
        }
        return compound.getInt(s);
    }
    
    public int aZ(final String s) {
        return this.un.getCompound("itemsadder").getInt(s);
    }
    
    public eL f(final String s, final int n) {
        this.un.getOrAddCompound("itemsadder").setInt(s, n);
        this.un.save();
        return this;
    }
    
    public eL a(final String s, final double n) {
        this.un.getOrAddCompound("itemsadder").setDouble(s, n);
        this.un.save();
        return this;
    }
    
    public rd gQ() {
        return this.ur;
    }
    
    public eL ba(final String s) {
        return this.b(Comp.text(s));
    }
    
    public eL b(final Component component) {
        this.un.getOrAddCompound("display").setString("Name", Comp.componentToJson(component));
        this.un.save();
        return this;
    }
    
    public String getDisplayName() {
        return this.getItemMeta().getDisplayName();
    }
    
    public eL p(final int n) {
        this.un.setInt("CustomModelData", n);
        this.un.save();
        return this;
    }
    
    public static ItemStack c(final ItemStack itemStack, final int n) {
        final NItem nItem = new NItem(itemStack);
        nItem.setInt("CustomModelData", n);
        nItem.save();
        return itemStack;
    }
    
    public int bS() {
        return this.un.getInt("CustomModelData");
    }
    
    public boolean gR() {
        return this.un.hasKey("CustomModelData");
    }
    
    public static int A(final ItemStack itemStack) {
        return new NItem(itemStack).getInt("CustomModelData");
    }
    
    public String getId() {
        return this.uy;
    }
    
    public String getNamespace() {
        return this.ux;
    }
    
    public String getNamespacedID() {
        return this.uz;
    }
    
    public eL bb(final String s) {
        this.o("id", s);
        return this;
    }
    
    public eL q(final int uk) {
        this.f("max_usages", uk);
        this.uK = uk;
        return this;
    }
    
    public int gS() {
        return this.aZ("max_usages");
    }
    
    public eL r(final int uj) {
        this.f("usages", uj);
        this.uJ = uj;
        return this;
    }
    
    public int getUsages() {
        return this.aZ("usages");
    }
    
    public String gT() {
        return "items." + this.getId();
    }
    
    public void bc(final String uc) {
        if (uc != null && (uc.isEmpty() || uc.equals(" "))) {
            this.uC = null;
        }
        else {
            this.uC = uc;
        }
    }
    
    public String gU() {
        return this.uC;
    }
    
    public boolean hasPermission() {
        return this.uC != null;
    }
    
    public boolean g(final eL el) {
        return el != null && this.uA == el.uA;
    }
    
    public boolean B(final ItemStack itemStack) {
        if (!isCustomItem(itemStack)) {
            return false;
        }
        final eL c = G.k().c(itemStack);
        return c != null && this.uA == c.uA;
    }
    
    @Deprecated
    public static boolean a(final ItemStack itemStack, final ItemStack itemStack2) {
        return isCustomItem(itemStack) && isCustomItem(itemStack2) && (itemStack == itemStack2 || r(itemStack).equals(r(itemStack2)));
    }
    
    @Deprecated
    public static boolean b(final eL el, final ItemStack itemStack) {
        if (el == itemStack) {
            return true;
        }
        final Integer s = s(itemStack);
        return s != null && el.uA == s;
    }
    
    public static boolean a(final eL el, final eL el2) {
        return el == el2 || (el != null && el2 != null && el.uA == el2.uA);
    }
    
    @Deprecated
    public static boolean d(final ItemStack itemStack, final String anObject) {
        return isCustomItem(itemStack) && r(itemStack).equals(anObject);
    }
    
    public static boolean a(final Integer n, final ItemStack itemStack) {
        final eL c = G.k().c(itemStack);
        return c != null && n == c.uA;
    }
    
    public static boolean c(final ItemStack itemStack, final ItemStack itemStack2) {
        if (!isCustomItem(itemStack) || !isCustomItem(itemStack2)) {
            return false;
        }
        if (itemStack == itemStack2) {
            return true;
        }
        if (!r(itemStack).equals(r(itemStack2))) {
            return false;
        }
        final List lore = itemStack.getItemMeta().getLore();
        final List lore2 = itemStack2.getItemMeta().getLore();
        if (lore.size() != lore2.size()) {
            return false;
        }
        for (int i = 0; i < lore.size(); ++i) {
            if (!((String)lore.get(i)).equals(lore2.get(i))) {
                return false;
            }
        }
        return true;
    }
    
    public void H(final boolean uv) {
        this.uv = uv;
    }
    
    public void bd(final String uw) {
        this.uw = uw;
    }
    
    public boolean gV() {
        return this.uN;
    }
    
    public void a(final String s, final String s2, final double n, final String s3) {
        a(this, this.un, this.getNamespacedID(), this.gQ().oV(), s, s2, n, s3);
        this.gO();
    }
    
    public static void a(final ItemStack itemStack, final NItem nItem, final String s, final String s2, final String s3, String lowerCase, double n, final String s4) {
        String lowerCase2 = new String(s3.getBytes());
        if (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_16_R1.getVersionId()) {
            lowerCase2 = lowerCase2.replace("minecraft:", "").replaceAll("(.)(\\p{Upper})", "$1_$2").toLowerCase();
        }
        if (!lowerCase2.contains(".") && !lowerCase2.startsWith("generic")) {
            lowerCase2 = "generic." + lowerCase2;
        }
        lowerCase = lowerCase.toLowerCase();
        if (eQ.bf(lowerCase) == null) {
            ru.dU("Unknown slot: '" + lowerCase + "' for item " + s);
            return;
        }
        if (s4.equals("add") && rm.T(itemStack.getType())) {
            if (lowerCase2.equals("generic.attackDamage") || lowerCase2.equals("generic.attack_damage")) {
                --n;
            }
            else if (lowerCase2.equals("generic.attackSpeed") || lowerCase2.equals("generic.attack_speed")) {
                n -= 4.0;
            }
        }
        if (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_16_R1.getVersionId()) {
            AttributeModifier$Operation attributeModifier$Operation = AttributeModifier$Operation.ADD_NUMBER;
            if (s4.equals("multiply_base")) {
                attributeModifier$Operation = AttributeModifier$Operation.ADD_SCALAR;
            }
            else if (s4.equals("multiply")) {
                attributeModifier$Operation = AttributeModifier$Operation.MULTIPLY_SCALAR_1;
            }
            final Attribute be = be(lowerCase2);
            if (be == null) {
                ru.dU("&cUnknown attribute modifier '&e" + lowerCase2 + "&c' for item &e'" + s + "'&c. File " + s2);
                return;
            }
            final UUID nameUUIDFromBytes = UUID.nameUUIDFromBytes((be + attributeModifier$Operation.name() + n + lowerCase).getBytes());
            NList list = nItem.getList("AttributeModifiers", NBTType.Compound);
            if (list != null) {
                for (int i = 0; i < list.size(); ++i) {
                    final NCompound compound = list.getCompound(i);
                    if (nameUUIDFromBytes.equals(new UUID(compound.getLong("UUIDMost"), compound.getLong("UUIDLeast")))) {
                        ru.dU("&cDuplicate attribute modifier '&e" + lowerCase2 + "&c' slot '&e" + lowerCase + "&c' operation '&e" + attributeModifier$Operation.name() + "&c' value '&e" + n + "&c' for item &e'" + s + "'&c. File &7" + s2);
                        return;
                    }
                }
            }
            else {
                list = nItem.addList("AttributeModifiers", NBTType.Compound);
            }
            a(list, lowerCase2, attributeModifier$Operation.ordinal(), nameUUIDFromBytes, n, "itemsadder", lowerCase);
            nItem.save();
        }
        else {
            final NList orAddList = nItem.getOrAddList("AttributeModifiers", NBTType.Compound);
            final NCompound orAddCompound = orAddList.getOrAddCompound(0);
            orAddCompound.setString("AttributeName", lowerCase2);
            int n2 = 0;
            if (s4.equals("multiply_base")) {
                n2 = 1;
            }
            else if (s4.equals("multiply")) {
                n2 = 2;
            }
            orAddCompound.setInt("Operation", n2);
            orAddCompound.setInt("UUIDLeast", eQ.bf(lowerCase).gZ());
            orAddCompound.setInt("UUIDMost", eQ.bf(lowerCase).gZ());
            orAddCompound.setDouble("Amount", n);
            orAddCompound.setString("Name", "itemsadder");
            orAddCompound.setString("Slot", lowerCase);
            orAddList.addCompound(0, orAddCompound);
            nItem.save();
        }
    }
    
    private static void a(final NList list, final String s, final int n, final UUID uuid, final double n2, final String s2, final String s3) {
        final NCompound addCompound = list.addCompound();
        addCompound.setString("AttributeName", s);
        addCompound.setInt("Operation", n);
        addCompound.setLong("UUIDLeast", uuid.getLeastSignificantBits());
        addCompound.setLong("UUIDMost", uuid.getMostSignificantBits());
        addCompound.setDouble("Amount", n2);
        addCompound.setString("Name", s2);
        addCompound.setString("Slot", s3);
    }
    
    private static Attribute be(String s) {
        final String replace;
        s = (replace = s.replace("minecraft:", ""));
        switch (replace) {
            case "generic.max_health": {
                return Attribute.GENERIC_MAX_HEALTH;
            }
            case "generic.follow_range": {
                return Attribute.GENERIC_FOLLOW_RANGE;
            }
            case "generic.knockback_resistance": {
                return Attribute.GENERIC_KNOCKBACK_RESISTANCE;
            }
            case "generic.movement_speed": {
                return Attribute.GENERIC_MOVEMENT_SPEED;
            }
            case "generic.flying_speed": {
                return Attribute.GENERIC_FLYING_SPEED;
            }
            case "generic.attack_damage": {
                return Attribute.GENERIC_ATTACK_DAMAGE;
            }
            case "generic.attack_knockback": {
                return Attribute.GENERIC_ATTACK_KNOCKBACK;
            }
            case "generic.attack_speed": {
                return Attribute.GENERIC_ATTACK_SPEED;
            }
            case "generic.armor": {
                return Attribute.GENERIC_ARMOR;
            }
            case "generic.armor_toughness": {
                return Attribute.GENERIC_ARMOR_TOUGHNESS;
            }
            case "generic.luck": {
                return Attribute.GENERIC_LUCK;
            }
            case "zombie.spawn_reinforcements": {
                return Attribute.ZOMBIE_SPAWN_REINFORCEMENTS;
            }
            case "horse.jump_strength": {
                return Attribute.HORSE_JUMP_STRENGTH;
            }
            default: {
                return null;
            }
        }
    }
    
    public static NList a(final NItem nItem, final eQ eq) {
        final NList list = nItem.getList("AttributeModifiers", NBTType.Compound);
        if (list == null) {
            return null;
        }
        for (int i = 0; i < list.size(); ++i) {
            final NCompound orAddCompound = list.getOrAddCompound(i);
            final String string = orAddCompound.getString("Slot");
            if (string != null && string.equals(eq.name)) {
                final String string2 = orAddCompound.getString("AttributeName");
                if (string2.equals("generic.attackDamage") || string2.equals("minecraft:generic.attack_damage") || string2.equals("generic.attackSpeed") || string2.equals("minecraft:generic.attack_speed")) {
                    return list;
                }
            }
        }
        return null;
    }
    
    public static double a(final ItemStack itemStack, final double n, final eQ eq) {
        final NList list = new NItem(itemStack).getList("AttributeModifiers", NBTType.Compound);
        if (list == null) {
            return 1.0;
        }
        double ag = rm.ag(itemStack.getType());
        for (int i = 0; i < list.size(); ++i) {
            final NCompound orAddCompound = list.getOrAddCompound(i);
            final String string = orAddCompound.getString("Slot");
            if (string != null && string.equals(eq.name)) {
                final String string2 = orAddCompound.getString("AttributeName");
                if (string2.equals("generic.attackDamage") || string2.equals("minecraft:generic.attack_damage")) {
                    ag = orAddCompound.getDouble("Amount") - n;
                    break;
                }
            }
        }
        if (itemStack.containsEnchantment(Enchantment.DAMAGE_ALL)) {
            float n2 = 1.0f;
            if (itemStack.getEnchantmentLevel(Enchantment.DAMAGE_ALL) > 1) {
                n2 += (itemStack.getEnchantmentLevel(Enchantment.DAMAGE_ALL) - 1) * 0.5f;
            }
            ag += n2;
        }
        return ag;
    }
    
    public static double a(final ItemStack itemStack, final NItem nItem, final NList list, final double n, final eQ eq) {
        double ag = rm.ag(itemStack.getType());
        for (int i = 0; i < list.size(); ++i) {
            final NCompound orAddCompound = list.getOrAddCompound(i);
            final String string = orAddCompound.getString("Slot");
            if (string != null && string.equals(eq.name)) {
                final String string2 = orAddCompound.getString("AttributeName");
                if (string2.equals("generic.attackDamage") || string2.equals("minecraft:generic.attack_damage")) {
                    ag = orAddCompound.getDouble("Amount") - n;
                    break;
                }
            }
        }
        final NList list2 = nItem.getList("Enchantments", NBTType.Compound);
        if (list2 != null) {
            for (int j = 0; j < list2.size(); ++j) {
                if (list2.getOrAddCompound(j).getString("id").equals("minecraft:sharpness")) {
                    float n2 = 1.0f;
                    if (itemStack.getEnchantmentLevel(Enchantment.DAMAGE_ALL) > 1) {
                        n2 += (itemStack.getEnchantmentLevel(Enchantment.DAMAGE_ALL) - 1) * 0.5f;
                    }
                    ag += n2;
                    break;
                }
            }
        }
        return ag;
    }
    
    public static double a(final ItemStack itemStack, final eQ eq) {
        return a(itemStack, -1.0, eq);
    }
    
    public void a(final re us) {
        this.us = us;
    }
    
    public re gW() {
        return this.us;
    }
    
    public static eN a(final NList list, final eQ eq) {
        final eN en = new eN();
        for (int i = 0; i < list.size(); ++i) {
            final NCompound orAddCompound = list.getOrAddCompound(i);
            final String string = orAddCompound.getString("Slot");
            if (string != null && string.equals(eq.name)) {
                final String string2 = orAddCompound.getString("AttributeName");
                if (en.vb == null && (string2.equals("generic.attackDamage") || string2.equals("minecraft:generic.attack_damage"))) {
                    en.vb = orAddCompound.getDouble("Amount") + 1.0;
                }
                if (en.vc == null && (string2.equals("generic.attackSpeed") || string2.equals("minecraft:generic.attack_speed"))) {
                    en.vc = orAddCompound.getDouble("Amount") + 4.0;
                }
                if (en.vd == null && (string2.equals("generic.attackKnockback") || string2.equals("minecraft:generic.attack_knockback"))) {
                    en.vd = orAddCompound.getDouble("Amount");
                }
            }
        }
        return en;
    }
    
    public static void b(final ItemStack itemStack, final eQ eq) {
        if (itemStack == null || !itemStack.hasItemMeta()) {
            return;
        }
        final NItem nItem = new NItem(itemStack);
        final NList a = a(nItem, eq);
        if (a == null) {
            return;
        }
        final NList orAddList = nItem.getOrAddCompound("display").getOrAddList("Lore", NBTType.String);
        final boolean a2 = a(orAddList);
        a(nItem, orAddList, eq, a(itemStack, nItem, a, -1.0, eq), eL.uW);
        if (a2) {
            d(itemStack, eq);
        }
    }
    
    private static boolean a(final NList list) {
        boolean b = false;
        if (R.cP && list != null) {
            for (int i = 0; i < list.size(); ++i) {
                final String replaceAll = ChatColor.stripColor(Comp.jsonToLegacy(list.getString(i))).replaceAll("\\d|\\+-|\\.", "");
                if (replaceAll.contains(R.cM) || replaceAll.contains(R.cN)) {
                    list.remove(i);
                    System.out.println("Removed legacy attack lore line " + i);
                    b = true;
                    --i;
                }
                if (replaceAll.contains(R.cO)) {
                    list.remove(i);
                    if (i - 1 >= 0) {
                        list.remove(i - 1);
                        --i;
                    }
                    System.out.println("Removed legacy attribute title lore line " + i);
                    b = true;
                    --i;
                }
            }
        }
        return b;
    }
    
    public static void c(final ItemStack itemStack, final eQ eq) {
        if (itemStack == null || !itemStack.hasItemMeta()) {
            return;
        }
        final NItem nItem = new NItem(itemStack);
        final NList a = a(nItem, eq);
        if (a == null) {
            return;
        }
        final NList orAddList = nItem.getOrAddCompound("display").getOrAddList("Lore", NBTType.String);
        a(nItem, orAddList, eq, a(itemStack, nItem, a, -1.0, eq), eL.uW);
        final eN a2 = a(a, eq);
        a(nItem, orAddList, eq, a2.vc, eL.uX);
        a(nItem, orAddList, eq, a2.vd, eL.uY);
    }
    
    public static void a(final NItem nItem, final NList list, final eQ eq, final Double n, final eR er) {
        if (n == null) {
            return;
        }
        eR er2 = eR.vf;
        switch (eM.va[eq.ordinal()]) {
            case 1: {
                er2 = eL.uQ;
                break;
            }
            case 2: {
                er2 = eL.uR;
                break;
            }
            case 3: {
                er2 = eL.uS;
                break;
            }
            case 4: {
                er2 = eL.uT;
                break;
            }
            case 5: {
                er2 = eL.uU;
                break;
            }
            case 6: {
                er2 = eL.uV;
                break;
            }
        }
        boolean b = false;
        int n2 = 0;
        for (int i = 0; i < list.size(); ++i) {
            if (list.getString(i).equals(er2.vi)) {
                b = true;
                n2 = i;
                break;
            }
        }
        final String componentToJson = Comp.componentToJson(eR.e((Component)Component.text(" " + rL.a(n, false))).append(er.vg));
        if (!b) {
            list.addString("{\"text\":\"\"}");
            list.addString(er2.vi);
            list.addString(componentToJson);
        }
        else {
            int n3 = 0;
            for (int j = n2; j < list.size(); ++j) {
                if (list.getString(j).contains(er.vh)) {
                    list.setString(j, componentToJson);
                    n3 = 1;
                    break;
                }
            }
            if (n3 == 0) {
                for (int k = n2 + 1; k < list.size(); ++k) {
                    final String string = list.getString(k);
                    if (!string.contains("translate.") && !string.contains("attribute.name.")) {
                        list.addString(n2, componentToJson);
                        n3 = 1;
                        break;
                    }
                }
                if (n3 == 0) {
                    list.addString(componentToJson);
                }
            }
        }
        nItem.save();
    }
    
    public static void d(final ItemStack itemStack, final eQ eq) {
        final NItem nItem = new NItem(itemStack);
        final NList a = a(nItem, eq);
        if (a == null) {
            return;
        }
        final NList orAddList = nItem.getOrAddCompound("display").getOrAddList("Lore", NBTType.String);
        final eN a2 = a(a, eq);
        a(nItem, orAddList, eq, a2.vc, eL.uX);
        a(nItem, orAddList, eq, a2.vd, eL.uY);
    }
    
    public static void e(final ItemStack itemStack, final eQ eq) {
        String anObject = "";
        switch (eM.va[eq.ordinal()]) {
            case 1: {
                anObject = Main.Ax.dR("attribute-when-on-head");
                break;
            }
            case 2: {
                anObject = Main.Ax.dR("attribute-when-on-body");
                break;
            }
            case 3: {
                anObject = Main.Ax.dR("attribute-when-on-legs");
                break;
            }
            case 4: {
                anObject = Main.Ax.dR("attribute-when-on-feet");
                break;
            }
            case 5: {
                anObject = Main.Ax.dR("attribute-when-in-main-hand");
                break;
            }
            case 6: {
                anObject = Main.Ax.dR("attribute-when-in-off-hand");
                break;
            }
        }
        if (itemStack.getItemMeta().getLore() != null) {
            final Iterator iterator = itemStack.getItemMeta().getLore().iterator();
            while (iterator.hasNext()) {
                if (((String)iterator.next()).equals(anObject)) {
                    return;
                }
            }
        }
        rm.aq(itemStack);
        rm.j(itemStack, anObject);
    }
    
    public void a(final fe uo) {
        this.uO = uo;
    }
    
    public fe gX() {
        return this.uO;
    }
    
    public fg gY() {
        if (this.uO == null) {
            return null;
        }
        return this.uO.vT;
    }
    
    public static void a(final eL el, final eO eo) {
        a(el, eo, eo);
    }
    
    public static void a(final eL el, final eO eo, final eO eo2) {
        el.gO();
        if (el.gE().hasKey("display") && a(eo, eo2, el.gE().getCompound("display"))) {
            el.gE().save();
            el.gO();
        }
    }
    
    public static void a(final ItemStack itemStack, final eO eo, final eO eo2) {
        final NItem nItem = new NItem(itemStack);
        final NCompound compound = nItem.getCompound("display");
        if (compound != null && a(eo, eo2, compound)) {
            nItem.save();
        }
    }
    
    private static boolean a(final eO eo, final eO eo2, final NCompound nCompound) {
        boolean b = false;
        if (nCompound.hasKey("Name")) {
            final eP run = eo.run(Comp.jsonToComponent(nCompound.getString("Name")));
            if (run.ve) {
                nCompound.setString("Name", Comp.componentToJson(run.component));
                b = true;
            }
        }
        if (nCompound.hasKey("Lore")) {
            final NList list = nCompound.getList("Lore", NBTType.String);
            for (int i = 0; i < list.size(); ++i) {
                final eP run2 = eo2.run(Comp.jsonToComponent(list.getString(i)));
                if (run2.ve) {
                    list.setString(i, Comp.componentToJson(run2.component));
                    b = true;
                }
            }
        }
        return b;
    }
    
    public static void h(final eL el) {
        a(el, component -> new eP(Comp.optimize(component)));
    }
    
    public static void C(final ItemStack itemStack) {
        a(itemStack, eL::c, eL::c);
    }
    
    private static eP c(final Component component) {
        return new eP(Comp.optimize(component));
    }
    
    static {
        uQ = new eR("item.modifiers.head");
        uR = new eR("item.modifiers.chest");
        uS = new eR("item.modifiers.legs");
        uT = new eR("item.modifiers.feet");
        uU = new eR("item.modifiers.mainhand");
        uV = new eR("item.modifiers.offhand");
        uW = new eR("attribute.name.generic.attack_damage", 43520);
        uX = new eR("attribute.name.generic.attack_speed", 43520);
        uY = new eR("attribute.name.generic.attack_knockback", 43520);
        uZ = new eR("item.durability");
    }
}
