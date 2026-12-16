// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class gv extends fN
{
    public final gu za;
    public final gu zb;
    public final boolean zc;
    public final boolean zd;
    public final boolean ze;
    public final boolean zf;
    public final boolean zg;
    
    public gv(final rd rd, final String s, final String s2, final ItemStack itemStack, final gu za, final gu zb, final boolean zc, final boolean zd, final boolean ze, final boolean zf, final boolean zg) {
        super(rd, s, s2, itemStack);
        this.za = za;
        this.zb = zb;
        this.zc = zc;
        this.zd = zd;
        this.ze = ze;
        this.zf = zf;
        this.zg = zg;
        this.xK = 1;
    }
    
    @Override
    public boolean io() {
        return this.za != null && this.za.item.getType() != Material.AIR && this.zb != null && this.zb.item.getType() != Material.AIR;
    }
    
    public ItemStack ab(final ItemStack itemStack) {
        final ItemStack clone = this.xI.clone();
        if (this.zg) {
            final NItem nItem = new NItem(clone);
            nItem.merge(new NItem(itemStack));
            nItem.save();
            if (!this.zc) {
                rm.aK(clone);
            }
            if (!this.zd) {
                eT.P(clone);
                eT.R(clone);
            }
            if (!this.ze) {
                rm.n(clone, rm.A(this.xI));
            }
            if (!this.zf) {
                clone.setType(this.xI.getType());
            }
        }
        else {
            if (this.zc) {
                rm.f(itemStack, clone);
            }
            if (this.zd) {
                int n;
                if (eT.I(itemStack)) {
                    n = eT.G(itemStack);
                }
                else {
                    n = rm.ax(itemStack);
                }
                if (eT.I(clone)) {
                    if (n <= eT.F(clone)) {
                        eT.e(clone, n);
                        eT.R(clone);
                        eT.O(clone);
                    }
                }
                else if (n <= clone.getType().getMaxDurability()) {
                    rm.l(clone, n);
                }
            }
            if (this.ze) {
                rm.g(itemStack, clone);
            }
            if (this.zf) {
                clone.setType(itemStack.getType());
            }
        }
        return clone;
    }
    
    public boolean d(final ItemStack itemStack, final ItemStack itemStack2) {
        return this.a(this.za, itemStack) && this.a(this.zb, itemStack2);
    }
    
    private boolean a(final gu gu, final ItemStack itemStack) {
        if ((itemStack == null || itemStack.getType() == Material.AIR) && gu.getItem() != null && gu.getItem().getType() != Material.AIR) {
            return false;
        }
        final boolean customItem = eL.isCustomItem(itemStack);
        if (gu.iP()) {
            return customItem && gu.br(eL.r(itemStack));
        }
        return !customItem && gu.getItem().getType() == itemStack.getType();
    }
}
