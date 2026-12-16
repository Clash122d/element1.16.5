// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import java.util.HashMap;
import org.bukkit.Location;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Material;
import org.bukkit.material.PistonExtensionMaterial;
import org.bukkit.material.PistonBaseMaterial;
import org.bukkit.material.Observer;
import org.bukkit.material.Banner;
import org.bukkit.material.Gate;
import org.bukkit.material.Door;
import org.bukkit.material.Skull;
import org.bukkit.material.Sign;
import org.bukkit.material.TripwireHook;
import org.bukkit.material.Lever;
import org.bukkit.material.Hopper;
import org.bukkit.material.Dispenser;
import org.bukkit.material.Diode;
import org.bukkit.material.Comparator;
import org.bukkit.block.data.Rotatable;
import org.bukkit.block.data.Directional;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.type.Stairs;
import org.bukkit.block.data.type.Bed;
import org.bukkit.block.data.Orientable;
import org.bukkit.Axis;
import org.bukkit.block.data.Attachable;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Bisected;
import net.Zrips.CMILib.Items.CMIMaterial;
import org.bukkit.block.data.Waterlogged;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.block.Block;

public class CMIBlock
{
    private Block block;
    private Integer data;
    private Object blockd;
    
    public CMIBlock(final Block block) {
        this.data = null;
        this.blockd = null;
        this.block = block;
    }
    
    @Deprecated
    public blockDirection getDirection() {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            return blockDirection.none;
        }
        return (blockDirection.getByDir(this.block.getData()) == null) ? blockDirection.none : blockDirection.getByDir(this.block.getData());
    }
    
    public boolean isWaterlogged() {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1) && this.block.getBlockData() instanceof Waterlogged) {
            final Waterlogged wl = (Waterlogged)this.block.getBlockData();
            return wl.isWaterlogged();
        }
        final CMIMaterial mat = CMIMaterial.get(this.block);
        switch (mat) {
            case WATER:
            case LEGACY_STATIONARY_WATER:
            case BUBBLE_COLUMN:
            case KELP_PLANT:
            case KELP:
            case SEAGRASS:
            case TALL_SEAGRASS: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public Bisect getBisect() {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            final BlockData blockData = this.block.getBlockData();
            if (!(blockData instanceof Bisected)) {
                return null;
            }
            final Bisected half = (Bisected)blockData;
            final String string = half.getHalf().toString();
            switch (string) {
                case "TOP": {
                    return Bisect.TOP;
                }
                case "BOTTOM": {
                    return Bisect.BOTTOM;
                }
            }
        }
        return null;
    }
    
    public boolean isAttached() {
        if (!Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            return false;
        }
        final BlockData blockData = this.block.getBlockData();
        if (!(blockData instanceof Attachable)) {
            return false;
        }
        final Attachable half = (Attachable)blockData;
        return half.isAttached();
    }
    
    public Axis getAxis() {
        if (!Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            return null;
        }
        final BlockData blockData = this.block.getBlockData();
        if (!(blockData instanceof Orientable)) {
            return null;
        }
        final Orientable half = (Orientable)blockData;
        return half.getAxis();
    }
    
    public BedPart getBedPart() {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            final BlockData blockData = this.block.getBlockData();
            if (!(blockData instanceof Bed)) {
                return null;
            }
            final Bed half = (Bed)blockData;
            final String string = half.getPart().toString();
            switch (string) {
                case "FOOT": {
                    return BedPart.FOOT;
                }
                case "HEAD": {
                    return BedPart.HEAD;
                }
            }
        }
        return null;
    }
    
    public StairShape getStairShape() {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            final CMIMaterial cm = CMIMaterial.get(this.block);
            if (cm.isStairs()) {
                final BlockData blockData = this.block.getBlockData();
                final Stairs stair = (Stairs)blockData;
                final Stairs.Shape shape = stair.getShape();
                return StairShape.getByName(shape.toString());
            }
        }
        return null;
    }
    
    public BlockFace getFacing() {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            final BlockData blockData = this.block.getBlockData();
            if (blockData instanceof Directional) {
                final Directional directional = (Directional)((this.blockd == null) ? blockData.clone() : ((Directional)this.blockd));
                return directional.getFacing();
            }
            if (blockData instanceof Rotatable) {
                final Rotatable directional2 = (Rotatable)((this.blockd == null) ? blockData.clone() : ((Rotatable)this.blockd));
                return directional2.getRotation();
            }
        }
        try {
            final CMIMaterial cm = CMIMaterial.get(this.block);
            switch (cm) {
                case COMPARATOR: {
                    final Comparator Comparator2 = (Comparator)this.block.getState().getData();
                    return Comparator2.getFacing();
                }
                case REPEATER: {
                    final Diode diode = (Diode)this.block.getState().getData();
                    return diode.getFacing();
                }
                case DISPENSER: {
                    final Dispenser Dispenser = (Dispenser)this.block.getState().getData();
                    return Dispenser.getFacing();
                }
                case HOPPER: {
                    if (Version.isCurrentEqualOrHigher(Version.v1_9_R1)) {
                        final Hopper Hopper = (Hopper)this.block.getState().getData();
                        return Hopper.getFacing();
                    }
                    return BlockFace.DOWN;
                }
                case LEVER: {
                    final Lever Lever = (Lever)this.block.getState().getData();
                    return Lever.getFacing();
                }
                case TRIPWIRE_HOOK: {
                    final TripwireHook TripwireHook = (TripwireHook)this.block.getState().getData();
                    return TripwireHook.getFacing();
                }
                default: {
                    if (cm.isSign()) {
                        final Sign sign = (Sign)this.block.getState().getData();
                        return sign.getFacing();
                    }
                    if (cm.isSkull()) {
                        final Skull Skull = (Skull)this.block.getState().getData();
                        return Skull.getFacing();
                    }
                    if (cm.isBed()) {
                        final org.bukkit.material.Bed mat = (org.bukkit.material.Bed)this.block.getState().getData();
                        return mat.getFacing();
                    }
                    if (cm.isDoor()) {
                        final Door mat2 = (Door)this.block.getState().getData();
                        return mat2.getFacing();
                    }
                    if (cm.isGate()) {
                        final Gate mat3 = (Gate)this.block.getState().getData();
                        return mat3.getFacing();
                    }
                    final String stringname = this.block.getType().name();
                    if (stringname.contains("_STAIRS")) {
                        final org.bukkit.material.Stairs mat4 = (org.bukkit.material.Stairs)this.block.getState().getData();
                        return mat4.getFacing();
                    }
                    if (stringname.contains("BANNER")) {
                        final Banner Banner2 = (Banner)this.block.getState().getData();
                        return Banner2.getFacing();
                    }
                    if (stringname.contains("OBSERVER")) {
                        final Observer Banner3 = (Observer)this.block.getState().getData();
                        return Banner3.getFacing();
                    }
                    if (stringname.contains("PISTON_BASE")) {
                        final PistonBaseMaterial Banner4 = (PistonBaseMaterial)this.block.getState().getData();
                        return Banner4.getFacing();
                    }
                    if (stringname.contains("PISTON_EXTENSION")) {
                        final PistonExtensionMaterial Banner5 = (PistonExtensionMaterial)this.block.getState().getData();
                        return Banner5.getFacing();
                    }
                    break;
                }
            }
        }
        catch (final Exception ex) {}
        return null;
    }
    
    public CMIBlock flip(final FlipDirection direction, final boolean angle) {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            final CMIMaterial cmat = CMIMaterial.get(this.block);
            final BlockData blockData = this.block.getBlockData().clone();
            switch (direction) {
                case UP_DOWN: {
                    if (!(blockData instanceof Bisected)) {
                        break;
                    }
                    final Bisected half = (Bisected)((this.blockd == null || !(this.blockd instanceof Bisected)) ? blockData.clone() : ((Bisected)this.blockd));
                    if (half == null) {
                        break;
                    }
                    final String string = half.getHalf().toString();
                    switch (string) {
                        case "TOP": {
                            half.setHalf(Bisected.Half.BOTTOM);
                            break;
                        }
                        case "BOTTOM": {
                            half.setHalf(Bisected.Half.TOP);
                            break;
                        }
                    }
                    if (this.blockd == null) {
                        this.blockd = half;
                        break;
                    }
                    break;
                }
            }
            if (blockData instanceof Directional) {
                final Directional directional = (Directional)((this.blockd == null) ? blockData.clone() : ((Directional)this.blockd));
                if (directional != null) {
                    final BlockFace face = directional.getFacing();
                    Label_1131: {
                        switch (direction) {
                            case NORTH_SOUTH: {
                                if (angle) {
                                    final String string2 = face.toString();
                                    switch (string2) {
                                        case "NORTH": {
                                            directional.setFacing(BlockFace.EAST);
                                            break;
                                        }
                                        case "SOUTH": {
                                            directional.setFacing(BlockFace.WEST);
                                            break;
                                        }
                                        case "WEST": {
                                            directional.setFacing(BlockFace.SOUTH);
                                            break;
                                        }
                                        case "EAST": {
                                            directional.setFacing(BlockFace.NORTH);
                                            break;
                                        }
                                    }
                                    break;
                                }
                                final String string3 = face.toString();
                                switch (string3) {
                                    case "NORTH": {
                                        directional.setFacing(BlockFace.SOUTH);
                                        break;
                                    }
                                    case "SOUTH": {
                                        directional.setFacing(BlockFace.NORTH);
                                        break;
                                    }
                                }
                                break;
                            }
                            case WEST_EAST: {
                                if (angle) {
                                    final String string4 = face.toString();
                                    switch (string4) {
                                        case "WEST": {
                                            directional.setFacing(BlockFace.NORTH);
                                            break;
                                        }
                                        case "EAST": {
                                            directional.setFacing(BlockFace.SOUTH);
                                            break;
                                        }
                                        case "NORTH": {
                                            directional.setFacing(BlockFace.WEST);
                                            break;
                                        }
                                        case "SOUTH": {
                                            directional.setFacing(BlockFace.EAST);
                                            break;
                                        }
                                    }
                                    break;
                                }
                                final String string5 = face.toString();
                                switch (string5) {
                                    case "WEST": {
                                        directional.setFacing(BlockFace.EAST);
                                        break;
                                    }
                                    case "EAST": {
                                        directional.setFacing(BlockFace.WEST);
                                        break;
                                    }
                                }
                                break;
                            }
                            case UP_DOWN: {
                                final String string6 = face.toString();
                                switch (string6) {
                                    case "UP": {
                                        directional.setFacing(BlockFace.DOWN);
                                        break Label_1131;
                                    }
                                    case "DOWN": {
                                        directional.setFacing(BlockFace.UP);
                                        break Label_1131;
                                    }
                                }
                                break;
                            }
                        }
                    }
                    if (this.blockd == null) {
                        this.blockd = directional;
                    }
                }
            }
            Label_1413: {
                if (cmat.isStairs()) {
                    final Stairs stair = (Stairs)this.blockd;
                    final Stairs.Shape shape = stair.getShape();
                    final BlockFace face2 = stair.getFacing();
                    switch (direction) {
                        case NORTH_SOUTH:
                        case WEST_EAST: {
                            final String string7 = shape.toString();
                            switch (string7) {
                                case "INNER_LEFT": {
                                    stair.setShape(Stairs.Shape.INNER_RIGHT);
                                    break Label_1413;
                                }
                                case "INNER_RIGHT": {
                                    stair.setShape(Stairs.Shape.INNER_LEFT);
                                    break Label_1413;
                                }
                                case "OUTER_LEFT": {
                                    stair.setShape(Stairs.Shape.OUTER_RIGHT);
                                    break Label_1413;
                                }
                                case "OUTER_RIGHT": {
                                    stair.setShape(Stairs.Shape.OUTER_LEFT);
                                    break Label_1413;
                                }
                            }
                            break;
                        }
                    }
                }
            }
            if (blockData instanceof Rotatable) {
                final Rotatable directional2 = (Rotatable)((this.blockd == null) ? blockData.clone() : ((Rotatable)this.blockd));
                switch (directional2.getRotation()) {
                    case NORTH: {
                        directional2.setRotation(BlockFace.SOUTH);
                        break;
                    }
                    case NORTH_NORTH_EAST: {
                        directional2.setRotation(BlockFace.SOUTH_SOUTH_WEST);
                        break;
                    }
                    case NORTH_EAST: {
                        directional2.setRotation(BlockFace.SOUTH_WEST);
                        break;
                    }
                    case EAST_NORTH_EAST: {
                        directional2.setRotation(BlockFace.WEST_SOUTH_WEST);
                        break;
                    }
                    case EAST: {
                        directional2.setRotation(BlockFace.WEST);
                        break;
                    }
                    case EAST_SOUTH_EAST: {
                        directional2.setRotation(BlockFace.WEST_NORTH_WEST);
                        break;
                    }
                    case SOUTH_EAST: {
                        directional2.setRotation(BlockFace.NORTH_WEST);
                        break;
                    }
                    case SOUTH_SOUTH_EAST: {
                        directional2.setRotation(BlockFace.NORTH_NORTH_WEST);
                        break;
                    }
                    case SOUTH: {
                        directional2.setRotation(BlockFace.NORTH);
                        break;
                    }
                    case SOUTH_SOUTH_WEST: {
                        directional2.setRotation(BlockFace.NORTH_NORTH_EAST);
                        break;
                    }
                    case SOUTH_WEST: {
                        directional2.setRotation(BlockFace.NORTH_EAST);
                        break;
                    }
                    case WEST_SOUTH_WEST: {
                        directional2.setRotation(BlockFace.EAST_NORTH_EAST);
                        break;
                    }
                    case WEST: {
                        directional2.setRotation(BlockFace.EAST);
                        break;
                    }
                    case WEST_NORTH_WEST: {
                        directional2.setRotation(BlockFace.EAST_SOUTH_EAST);
                        break;
                    }
                    case NORTH_WEST: {
                        directional2.setRotation(BlockFace.SOUTH_EAST);
                        break;
                    }
                    case NORTH_NORTH_WEST: {
                        directional2.setRotation(BlockFace.SOUTH_SOUTH_EAST);
                        break;
                    }
                }
                if (this.blockd == null) {
                    this.blockd = directional2;
                }
            }
            if (!cmat.isWall() && !cmat.isGlassPane() && !cmat.isFence() && !cmat.equals(CMIMaterial.IRON_BARS) && this.blockd == null) {
                this.blockd = blockData.clone();
            }
            return this;
        }
        int flipX = 0;
        int flipY = 0;
        int flipZ = 0;
        final Material type = this.block.getType();
        this.data = ((this.data == null) ? this.block.getData() : ((int)this.data));
        final CMIMaterial cmat2 = CMIMaterial.get(this.block);
        try {
            switch (direction) {
                case NORTH_SOUTH: {
                    flipZ = 1;
                    break;
                }
                case WEST_EAST: {
                    flipX = 1;
                    break;
                }
                case UP_DOWN: {
                    flipY = 1;
                    break;
                }
            }
            if (cmat2.isButton()) {
                switch (this.data & 0xFFFFFFF7) {
                    case 1: {
                        this.data += flipX;
                        break;
                    }
                    case 2: {
                        this.data -= flipX;
                        break;
                    }
                    case 3: {
                        this.data += flipZ;
                        break;
                    }
                    case 4: {
                        this.data -= flipZ;
                        break;
                    }
                    case 0:
                    case 5: {
                        this.data ^= flipY * 5;
                        break;
                    }
                }
            }
            else if (cmat2.isSlab()) {
                this.data ^= flipY << 3;
            }
            else if (cmat2.isDoor()) {
                if ((this.data & 0x8) == 0x0) {
                    switch (this.data & 0x3) {
                        case 0: {
                            this.data = this.data + flipX + flipZ * 3;
                            break;
                        }
                        case 1: {
                            this.data = this.data - flipX + flipZ;
                            break;
                        }
                        case 2: {
                            this.data = this.data + flipX - flipZ;
                            break;
                        }
                        case 3: {
                            this.data = this.data - flipX - flipZ * 3;
                            break;
                        }
                    }
                }
            }
            else if (cmat2.isTrapDoor()) {
                switch (this.data & 0x3) {
                    case 0:
                    case 1: {
                        this.data ^= flipZ;
                        break;
                    }
                    case 2:
                    case 3: {
                        this.data ^= flipX;
                        break;
                    }
                }
            }
            else if (cmat2.isBed()) {
                switch (this.data & 0x3) {
                    case 0:
                    case 2: {
                        this.data ^= flipZ << 1;
                        break;
                    }
                    case 1:
                    case 3: {
                        this.data ^= flipX << 1;
                        break;
                    }
                }
            }
            else if (cmat2.isSign()) {
                switch (direction) {
                    case NORTH_SOUTH: {
                        this.data = (16 - this.data & 0xF);
                        break;
                    }
                    case WEST_EAST: {
                        this.data = (8 - this.data & 0xF);
                        break;
                    }
                }
            }
            Label_4172: {
                switch (CMIMaterial.get(this.block)) {
                    case TORCH:
                    case REDSTONE_TORCH: {
                        if (this.data < 1) {
                            break;
                        }
                        if (this.data > 4) {
                            break;
                        }
                        switch (this.data) {
                            case 1: {
                                this.data += flipX;
                                break;
                            }
                            case 2: {
                                this.data -= flipX;
                                break;
                            }
                            case 3: {
                                this.data += flipZ;
                                break;
                            }
                            case 4: {
                                this.data -= flipZ;
                                break;
                            }
                        }
                        break;
                    }
                    case LEVER: {
                        switch (this.data & 0xFFFFFFF7) {
                            case 1: {
                                this.data += flipX;
                                break;
                            }
                            case 2: {
                                this.data -= flipX;
                                break;
                            }
                            case 3: {
                                this.data += flipZ;
                                break;
                            }
                            case 4: {
                                this.data -= flipZ;
                                break;
                            }
                            case 5:
                            case 7: {
                                this.data ^= flipY << 1;
                                break;
                            }
                            case 0:
                            case 6: {
                                this.data ^= flipY * 6;
                                break;
                            }
                        }
                        break;
                    }
                    case RAIL:
                        Label_3149: {
                            switch (this.data) {
                                case 6: {
                                    this.data = this.data + flipX + flipZ * 3;
                                    break Label_3149;
                                }
                                case 7: {
                                    this.data = this.data - flipX + flipZ;
                                    break Label_3149;
                                }
                                case 8: {
                                    this.data = this.data + flipX - flipZ;
                                    break Label_3149;
                                }
                                case 9: {
                                    this.data = this.data - flipX - flipZ * 3;
                                    break Label_3149;
                                }
                            }
                            break;
                        }
                    case POWERED_RAIL:
                    case DETECTOR_RAIL:
                    case ACTIVATOR_RAIL: {
                        switch (this.data & 0x7) {
                            case 0:
                            case 1: {
                                this.data = this.data;
                                break;
                            }
                            case 2:
                            case 3: {
                                this.data ^= flipX;
                                break;
                            }
                            case 4:
                            case 5: {
                                this.data ^= flipZ;
                                break;
                            }
                        }
                        break;
                    }
                    case HOPPER:
                    case LADDER:
                    case WALL_SIGN:
                    case CHEST:
                    case FURNACE:
                    case LEGACY_BURNING_FURNACE:
                    case ENDER_CHEST:
                    case TRAPPED_CHEST: {
                        final int extra = this.data & 0x8;
                        final int withoutFlags = this.data & 0xFFFFFFF7;
                        switch (withoutFlags) {
                            case 2:
                            case 3: {
                                this.data = ((this.data ^ flipZ) | extra);
                                break;
                            }
                            case 4:
                            case 5: {
                                this.data = ((this.data ^ flipX) | extra);
                                break;
                            }
                        }
                        break;
                    }
                    case DISPENSER:
                    case DROPPER: {
                        final int dispPower = this.data & 0x8;
                        switch (this.data & 0xFFFFFFF7) {
                            case 2:
                            case 3: {
                                this.data = ((this.data ^ flipZ) | dispPower);
                                break;
                            }
                            case 4:
                            case 5: {
                                this.data = ((this.data ^ flipX) | dispPower);
                                break;
                            }
                            case 0:
                            case 1: {
                                this.data = ((this.data ^ flipY) | dispPower);
                                break;
                            }
                        }
                        break;
                    }
                    case PUMPKIN:
                    case JACK_O_LANTERN: {
                        if (this.data > 3) {
                            break;
                        }
                    }
                    case COMPARATOR:
                    case REPEATER:
                    case TRIPWIRE_HOOK:
                    case LEGACY_DIODE_BLOCK_OFF:
                    case LEGACY_DIODE_BLOCK_ON:
                    case LEGACY_REDSTONE_COMPARATOR_OFF:
                    case LEGACY_REDSTONE_COMPARATOR_ON:
                    case COCOA: {
                        switch (this.data & 0x3) {
                            case 0:
                            case 2: {
                                this.data ^= flipZ << 1;
                                break;
                            }
                            case 1:
                            case 3: {
                                this.data ^= flipX << 1;
                                break;
                            }
                        }
                        break;
                    }
                    case PISTON_HEAD:
                    case STICKY_PISTON:
                    case MOVING_PISTON: {
                        switch (this.data & 0xFFFFFFF7) {
                            case 0:
                            case 1: {
                                this.data ^= flipY;
                                break;
                            }
                            case 2:
                            case 3: {
                                this.data ^= flipZ;
                                break;
                            }
                            case 4:
                            case 5: {
                                this.data ^= flipX;
                                break;
                            }
                        }
                        break;
                    }
                    case RED_MUSHROOM:
                    case BROWN_MUSHROOM: {
                        switch (this.data) {
                            case 1:
                            case 4:
                            case 7: {
                                this.data += flipX * 2;
                                break;
                            }
                            case 3:
                            case 6:
                            case 9: {
                                this.data -= flipX * 2;
                                break;
                            }
                        }
                        switch (this.data) {
                            case 1:
                            case 2:
                            case 3: {
                                this.data += flipZ * 6;
                                break;
                            }
                            case 7:
                            case 8:
                            case 9: {
                                this.data -= flipZ * 6;
                                break;
                            }
                        }
                        break;
                    }
                    case VINE: {
                        int bit1 = 0;
                        int bit2 = 0;
                        switch (direction) {
                            case NORTH_SOUTH: {
                                bit1 = 2;
                                bit2 = 8;
                                break;
                            }
                            case WEST_EAST: {
                                bit1 = 1;
                                bit2 = 4;
                                break;
                            }
                            default: {
                                this.data = this.data;
                                break;
                            }
                        }
                        int newData = this.data & ~(bit1 | bit2);
                        if ((this.data & bit1) != 0x0) {
                            newData |= bit2;
                        }
                        if ((this.data & bit2) != 0x0) {
                            newData |= bit1;
                        }
                        this.data = newData;
                        break;
                    }
                    case LEGACY_SKULL: {
                        switch (this.data) {
                            case 2:
                            case 3: {
                                this.data ^= flipZ;
                                break;
                            }
                            case 4:
                            case 5: {
                                this.data ^= flipX;
                                break;
                            }
                        }
                        break;
                    }
                    case ANVIL: {
                        switch (this.data & 0x3) {
                            case 0:
                            case 2: {
                                this.data ^= flipZ << 1;
                                break Label_4172;
                            }
                            case 1:
                            case 3: {
                                this.data ^= flipX << 1;
                                break Label_4172;
                            }
                        }
                        break;
                    }
                }
            }
            if (cmat2.isFence()) {
                switch (this.data & 0x3) {
                    case 0:
                    case 2: {
                        this.data ^= flipZ << 1;
                        break;
                    }
                    case 1:
                    case 3: {
                        this.data ^= flipX << 1;
                        break;
                    }
                }
            }
            else if (cmat2.isStairs()) {
                this.data ^= flipY << 2;
                switch (this.data) {
                    case 0:
                    case 1:
                    case 4:
                    case 5: {
                        this.data ^= flipX;
                        break;
                    }
                    case 2:
                    case 3:
                    case 6:
                    case 7: {
                        this.data ^= flipZ;
                        break;
                    }
                }
            }
            if (type.name().contains("TERRACOTTA")) {
                switch (this.data & 0x3) {
                    case 0:
                    case 2: {
                        this.data ^= flipZ << 1;
                        break;
                    }
                    case 1:
                    case 3: {
                        this.data ^= flipX << 1;
                        break;
                    }
                }
            }
        }
        catch (final Exception e) {
            this.data = this.data;
        }
        return this;
    }
    
    public CMIBlock rotate90Reverse() {
        if (!Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            final Material type = this.block.getType();
            this.data = ((this.data == null) ? this.block.getData() : ((int)this.data));
            final CMIMaterial cmat = CMIMaterial.get(this.block);
            try {
                Label_2489: {
                    switch (cmat) {
                        case TORCH:
                        case LEGACY_REDSTONE_TORCH_OFF:
                        case LEGACY_REDSTONE_TORCH_ON:
                            Label_0877: {
                                switch (this.data) {
                                    case 1: {
                                        this.data = 3;
                                        break Label_0877;
                                    }
                                    case 2: {
                                        this.data = 4;
                                        break Label_0877;
                                    }
                                    case 3: {
                                        this.data = 2;
                                        break Label_0877;
                                    }
                                    case 4: {
                                        this.data = 1;
                                        break Label_0877;
                                    }
                                }
                                break;
                            }
                        case RAIL:
                            Label_0961: {
                                switch (this.data) {
                                    case 6: {
                                        this.data = 7;
                                        break Label_0961;
                                    }
                                    case 7: {
                                        this.data = 8;
                                        break Label_0961;
                                    }
                                    case 8: {
                                        this.data = 9;
                                        break Label_0961;
                                    }
                                    case 9: {
                                        this.data = 6;
                                        break Label_0961;
                                    }
                                }
                                break;
                            }
                        case POWERED_RAIL:
                        case DETECTOR_RAIL:
                        case ACTIVATOR_RAIL: {
                            switch (this.data & 0x7) {
                                case 0: {
                                    this.data = (0x1 | (this.data & 0xFFFFFFF8));
                                    break;
                                }
                                case 1: {
                                    this.data = (0x0 | (this.data & 0xFFFFFFF8));
                                    break;
                                }
                                case 2: {
                                    this.data = (0x5 | (this.data & 0xFFFFFFF8));
                                    break;
                                }
                                case 3: {
                                    this.data = (0x4 | (this.data & 0xFFFFFFF8));
                                    break;
                                }
                                case 4: {
                                    this.data = (0x2 | (this.data & 0xFFFFFFF8));
                                    break;
                                }
                                case 5: {
                                    this.data = (0x3 | (this.data & 0xFFFFFFF8));
                                    break;
                                }
                            }
                            break;
                        }
                        case STONE_BUTTON:
                        case OAK_BUTTON: {
                            final int thrown = this.data & 0x8;
                            switch (this.data & 0xFFFFFFF7) {
                                case 1: {
                                    this.data = (0x3 | thrown);
                                    break;
                                }
                                case 2: {
                                    this.data = (0x4 | thrown);
                                    break;
                                }
                                case 3: {
                                    this.data = (0x2 | thrown);
                                    break;
                                }
                                case 4: {
                                    this.data = (0x1 | thrown);
                                    break;
                                }
                            }
                            break;
                        }
                        case LEVER: {
                            final int thrown = this.data & 0x8;
                            switch (this.data & 0xFFFFFFF7) {
                                case 1: {
                                    this.data = (0x3 | thrown);
                                    break;
                                }
                                case 2: {
                                    this.data = (0x4 | thrown);
                                    break;
                                }
                                case 3: {
                                    this.data = (0x2 | thrown);
                                    break;
                                }
                                case 4: {
                                    this.data = (0x1 | thrown);
                                    break;
                                }
                                case 5: {
                                    this.data = (0x6 | thrown);
                                    break;
                                }
                                case 6: {
                                    this.data = (0x5 | thrown);
                                    break;
                                }
                                case 7: {
                                    this.data = (0x0 | thrown);
                                    break;
                                }
                                case 0: {
                                    this.data = (0x7 | thrown);
                                    break;
                                }
                            }
                            break;
                        }
                        case OAK_DOOR:
                        case IRON_DOOR: {
                            if ((this.data & 0x8) != 0x0) {
                                break;
                            }
                        }
                        case TRIPWIRE_HOOK:
                        case COCOA: {
                            final int extra = this.data & 0xFFFFFFFC;
                            final int withoutFlags = this.data & 0x3;
                            switch (withoutFlags) {
                                case 0: {
                                    this.data = (0x1 | extra);
                                    break;
                                }
                                case 1: {
                                    this.data = (0x2 | extra);
                                    break;
                                }
                                case 2: {
                                    this.data = (0x3 | extra);
                                    break;
                                }
                                case 3: {
                                    this.data = (0x0 | extra);
                                    break;
                                }
                            }
                            break;
                        }
                        case LEGACY_SIGN_POST: {
                            this.data = (this.data + 4) % 16;
                            break;
                        }
                        case HOPPER:
                        case LADDER:
                        case WALL_SIGN:
                        case CHEST:
                        case FURNACE:
                        case LEGACY_BURNING_FURNACE:
                        case ENDER_CHEST:
                        case TRAPPED_CHEST: {
                            final int extra = this.data & 0x8;
                            final int withoutFlags = this.data & 0xFFFFFFF7;
                            switch (withoutFlags) {
                                case 2: {
                                    this.data = (0x5 | extra);
                                    break;
                                }
                                case 3: {
                                    this.data = (0x4 | extra);
                                    break;
                                }
                                case 4: {
                                    this.data = (0x2 | extra);
                                    break;
                                }
                                case 5: {
                                    this.data = (0x3 | extra);
                                    break;
                                }
                            }
                            break;
                        }
                        case DISPENSER:
                        case DROPPER: {
                            final int dispPower = this.data & 0x8;
                            switch (this.data & 0xFFFFFFF7) {
                                case 2: {
                                    this.data = (0x5 | dispPower);
                                    break;
                                }
                                case 3: {
                                    this.data = (0x4 | dispPower);
                                    break;
                                }
                                case 4: {
                                    this.data = (0x2 | dispPower);
                                    break;
                                }
                                case 5: {
                                    this.data = (0x3 | dispPower);
                                    break;
                                }
                            }
                            break;
                        }
                        case PUMPKIN:
                        case JACK_O_LANTERN: {
                            switch (this.data) {
                                case 0: {
                                    this.data = 1;
                                    break;
                                }
                                case 1: {
                                    this.data = 2;
                                    break;
                                }
                                case 2: {
                                    this.data = 3;
                                    break;
                                }
                                case 3: {
                                    this.data = 0;
                                    break;
                                }
                            }
                            break;
                        }
                        case HAY_BLOCK:
                        case OAK_LOG:
                        case BIRCH_LOG:
                        case SPRUCE_LOG:
                        case JUNGLE_LOG: {
                            if (this.data >= 4 && this.data <= 11) {
                                this.data ^= 0xC;
                                break;
                            }
                            break;
                        }
                        case LEGACY_DIODE_BLOCK_OFF:
                        case LEGACY_DIODE_BLOCK_ON:
                        case LEGACY_REDSTONE_COMPARATOR_OFF:
                        case LEGACY_REDSTONE_COMPARATOR_ON: {
                            final int dir = this.data & 0x3;
                            final int delay = this.data - dir;
                            switch (dir) {
                                case 0: {
                                    this.data = (0x1 | delay);
                                    break;
                                }
                                case 1: {
                                    this.data = (0x2 | delay);
                                    break;
                                }
                                case 2: {
                                    this.data = (0x3 | delay);
                                    break;
                                }
                                case 3: {
                                    this.data = (0x0 | delay);
                                    break;
                                }
                            }
                            break;
                        }
                        case OAK_TRAPDOOR:
                        case IRON_TRAPDOOR: {
                            final int withoutOrientation = this.data & 0xFFFFFFFC;
                            final int orientation = this.data & 0x3;
                            switch (orientation) {
                                case 0: {
                                    this.data = (0x3 | withoutOrientation);
                                    break;
                                }
                                case 1: {
                                    this.data = (0x2 | withoutOrientation);
                                    break;
                                }
                                case 2: {
                                    this.data = (0x0 | withoutOrientation);
                                    break;
                                }
                                case 3: {
                                    this.data = (0x1 | withoutOrientation);
                                    break;
                                }
                            }
                            break;
                        }
                        case PISTON_HEAD:
                        case STICKY_PISTON:
                        case MOVING_PISTON: {
                            final int rest = this.data & 0xFFFFFFF8;
                            switch (this.data & 0x7) {
                                case 2: {
                                    this.data = (0x5 | rest);
                                    break;
                                }
                                case 3: {
                                    this.data = (0x4 | rest);
                                    break;
                                }
                                case 4: {
                                    this.data = (0x2 | rest);
                                    break;
                                }
                                case 5: {
                                    this.data = (0x3 | rest);
                                    break;
                                }
                            }
                            break;
                        }
                        case RED_MUSHROOM:
                        case BROWN_MUSHROOM: {
                            if (this.data >= 10) {
                                this.data = this.data;
                                break;
                            }
                            this.data = this.data * 3 % 10;
                            break;
                        }
                        case VINE: {
                            this.data = ((this.data << 1 | this.data >> 3) & 0xF);
                            break;
                        }
                        case ANVIL: {
                            final int damage = this.data & 0xFFFFFFFC;
                            switch (this.data & 0x3) {
                                case 0: {
                                    this.data = (0x3 | damage);
                                    break;
                                }
                                case 2: {
                                    this.data = (0x1 | damage);
                                    break;
                                }
                                case 1: {
                                    this.data = (0x0 | damage);
                                    break;
                                }
                                case 3: {
                                    this.data = (0x2 | damage);
                                    break;
                                }
                            }
                            break;
                        }
                        case LEGACY_SKULL: {
                            switch (this.data) {
                                case 2: {
                                    this.data = 5;
                                    break Label_2489;
                                }
                                case 3: {
                                    this.data = 4;
                                    break Label_2489;
                                }
                                case 4: {
                                    this.data = 2;
                                    break Label_2489;
                                }
                                case 5: {
                                    this.data = 3;
                                    break Label_2489;
                                }
                            }
                            break;
                        }
                    }
                }
                if (cmat.isBed()) {
                    this.data = ((this.data & 0xFFFFFFFC) | (this.data + 1 & 0x3));
                }
                else if (cmat.isGate()) {
                    this.data = ((this.data + 1 & 0x3) | (this.data & 0xFFFFFFFC));
                }
                else if (cmat.isStairs()) {
                    switch (this.data) {
                        case 0: {
                            this.data = 2;
                            break;
                        }
                        case 1: {
                            this.data = 3;
                            break;
                        }
                        case 2: {
                            this.data = 1;
                            break;
                        }
                        case 3: {
                            this.data = 0;
                            break;
                        }
                        case 4: {
                            this.data = 6;
                            break;
                        }
                        case 5: {
                            this.data = 7;
                            break;
                        }
                        case 6: {
                            this.data = 5;
                            break;
                        }
                        case 7: {
                            this.data = 4;
                            break;
                        }
                    }
                }
                if (type.name().contains("TERRACOTTA")) {
                    final int extra = this.data & 0xFFFFFFFC;
                    final int withoutFlags = this.data & 0x3;
                    switch (withoutFlags) {
                        case 0: {
                            this.data = (0x1 | extra);
                            break;
                        }
                        case 1: {
                            this.data = (0x2 | extra);
                            break;
                        }
                        case 2: {
                            this.data = (0x3 | extra);
                            break;
                        }
                        case 3: {
                            this.data = (0x0 | extra);
                            break;
                        }
                    }
                }
            }
            catch (final Exception e) {
                this.data = this.data;
            }
            return this;
        }
        final CMIMaterial cmat2 = CMIMaterial.get(this.block);
        final BlockData blockData = this.block.getBlockData();
        if (blockData instanceof Directional) {
            final Directional directional = (Directional)((this.blockd == null) ? blockData.clone() : ((Directional)this.blockd));
            final BlockFace face = directional.getFacing();
            switch (directional.getFacing()) {
                case NORTH: {
                    directional.setFacing(BlockFace.WEST);
                    break;
                }
                case EAST: {
                    directional.setFacing(BlockFace.NORTH);
                    break;
                }
                case SOUTH: {
                    directional.setFacing(BlockFace.EAST);
                    break;
                }
                case WEST: {
                    directional.setFacing(BlockFace.SOUTH);
                    break;
                }
            }
            if (this.blockd == null) {
                this.blockd = directional.clone();
            }
        }
        if (blockData instanceof Rotatable) {
            final Rotatable directional2 = (Rotatable)((this.blockd == null) ? blockData.clone() : ((Rotatable)this.blockd));
            final BlockFace face = directional2.getRotation();
            switch (face) {
                case NORTH: {
                    directional2.setRotation(BlockFace.WEST);
                    break;
                }
                case NORTH_NORTH_EAST: {
                    directional2.setRotation(BlockFace.WEST_NORTH_WEST);
                    break;
                }
                case NORTH_EAST: {
                    directional2.setRotation(BlockFace.NORTH_WEST);
                    break;
                }
                case EAST_NORTH_EAST: {
                    directional2.setRotation(BlockFace.NORTH_NORTH_WEST);
                    break;
                }
                case EAST: {
                    directional2.setRotation(BlockFace.NORTH);
                    break;
                }
                case EAST_SOUTH_EAST: {
                    directional2.setRotation(BlockFace.NORTH_NORTH_EAST);
                    break;
                }
                case SOUTH_EAST: {
                    directional2.setRotation(BlockFace.NORTH_EAST);
                    break;
                }
                case SOUTH_SOUTH_EAST: {
                    directional2.setRotation(BlockFace.EAST_NORTH_EAST);
                    break;
                }
                case SOUTH: {
                    directional2.setRotation(BlockFace.EAST);
                    break;
                }
                case SOUTH_SOUTH_WEST: {
                    directional2.setRotation(BlockFace.EAST_SOUTH_EAST);
                    break;
                }
                case SOUTH_WEST: {
                    directional2.setRotation(BlockFace.SOUTH_EAST);
                    break;
                }
                case WEST_SOUTH_WEST: {
                    directional2.setRotation(BlockFace.SOUTH_SOUTH_EAST);
                    break;
                }
                case WEST: {
                    directional2.setRotation(BlockFace.SOUTH);
                    break;
                }
                case WEST_NORTH_WEST: {
                    directional2.setRotation(BlockFace.SOUTH_SOUTH_WEST);
                    break;
                }
                case NORTH_WEST: {
                    directional2.setRotation(BlockFace.SOUTH_WEST);
                    break;
                }
                case NORTH_NORTH_WEST: {
                    directional2.setRotation(BlockFace.WEST_SOUTH_WEST);
                    break;
                }
            }
            if (this.blockd == null) {
                this.blockd = directional2;
            }
            return this;
        }
        if (this.blockd == null) {
            this.blockd = blockData.clone();
        }
        return this;
    }
    
    public CMIBlock rotate90() {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            final CMIMaterial cmat = CMIMaterial.get(this.block);
            final BlockData blockData = this.block.getBlockData().clone();
            if (blockData instanceof Directional) {
                final Directional directional = (Directional)((this.blockd == null) ? ((Directional)blockData).clone() : ((Directional)this.blockd));
                final BlockFace face = directional.getFacing();
                switch (face) {
                    case NORTH: {
                        directional.setFacing(BlockFace.EAST);
                        break;
                    }
                    case EAST: {
                        directional.setFacing(BlockFace.SOUTH);
                        break;
                    }
                    case SOUTH: {
                        directional.setFacing(BlockFace.WEST);
                        break;
                    }
                    case WEST: {
                        directional.setFacing(BlockFace.NORTH);
                        break;
                    }
                }
                if (this.blockd == null) {
                    this.blockd = directional.clone();
                }
                return this;
            }
            if (!(blockData instanceof Rotatable)) {
                if (this.blockd == null) {
                    this.blockd = blockData.clone();
                }
                return this;
            }
            final Rotatable directional2 = (Rotatable)((this.blockd == null) ? blockData.clone() : ((Rotatable)this.blockd));
            final BlockFace face = directional2.getRotation();
            switch (face) {
                case NORTH: {
                    directional2.setRotation(BlockFace.EAST);
                    break;
                }
                case NORTH_NORTH_EAST: {
                    directional2.setRotation(BlockFace.EAST_SOUTH_EAST);
                    break;
                }
                case NORTH_EAST: {
                    directional2.setRotation(BlockFace.SOUTH_EAST);
                    break;
                }
                case EAST_NORTH_EAST: {
                    directional2.setRotation(BlockFace.SOUTH_SOUTH_EAST);
                    break;
                }
                case EAST: {
                    directional2.setRotation(BlockFace.SOUTH);
                    break;
                }
                case EAST_SOUTH_EAST: {
                    directional2.setRotation(BlockFace.SOUTH_SOUTH_WEST);
                    break;
                }
                case SOUTH_EAST: {
                    directional2.setRotation(BlockFace.SOUTH_WEST);
                    break;
                }
                case SOUTH_SOUTH_EAST: {
                    directional2.setRotation(BlockFace.WEST_SOUTH_WEST);
                    break;
                }
                case SOUTH: {
                    directional2.setRotation(BlockFace.WEST);
                    break;
                }
                case SOUTH_SOUTH_WEST: {
                    directional2.setRotation(BlockFace.WEST_NORTH_WEST);
                    break;
                }
                case SOUTH_WEST: {
                    directional2.setRotation(BlockFace.NORTH_WEST);
                    break;
                }
                case WEST_SOUTH_WEST: {
                    directional2.setRotation(BlockFace.NORTH_NORTH_WEST);
                    break;
                }
                case WEST: {
                    directional2.setRotation(BlockFace.NORTH);
                    break;
                }
                case WEST_NORTH_WEST: {
                    directional2.setRotation(BlockFace.NORTH_NORTH_EAST);
                    break;
                }
                case NORTH_WEST: {
                    directional2.setRotation(BlockFace.NORTH_EAST);
                    break;
                }
                case NORTH_NORTH_WEST: {
                    directional2.setRotation(BlockFace.EAST_NORTH_EAST);
                    break;
                }
            }
            if (this.blockd == null) {
                this.blockd = directional2;
            }
        }
        final Material type = this.block.getType();
        this.data = ((this.data == null) ? this.block.getData() : ((int)this.data));
        final CMIMaterial cmat2 = CMIMaterial.get(this.block);
        try {
            Label_2481: {
                final int withoutOrientation;
                final int orientation;
                switch (cmat2) {
                    case TORCH:
                    case LEGACY_REDSTONE_TORCH_OFF:
                    case LEGACY_REDSTONE_TORCH_ON: {
                        switch (this.data) {
                            case 3: {
                                this.data = 1;
                                break;
                            }
                            case 4: {
                                this.data = 2;
                                break;
                            }
                            case 2: {
                                this.data = 3;
                                break;
                            }
                            case 1: {
                                this.data = 4;
                                break;
                            }
                        }
                        break;
                    }
                    case RAIL:
                        Label_0969: {
                            switch (this.data) {
                                case 7: {
                                    this.data = 6;
                                    break Label_0969;
                                }
                                case 8: {
                                    this.data = 7;
                                    break Label_0969;
                                }
                                case 9: {
                                    this.data = 8;
                                    break Label_0969;
                                }
                                case 6: {
                                    this.data = 9;
                                    break Label_0969;
                                }
                            }
                            break;
                        }
                    case POWERED_RAIL:
                    case DETECTOR_RAIL:
                    case ACTIVATOR_RAIL: {
                        final int power = this.data & 0xFFFFFFF8;
                        switch (this.data & 0x7) {
                            case 1: {
                                this.data = (0x0 | power);
                                break;
                            }
                            case 0: {
                                this.data = (0x1 | power);
                                break;
                            }
                            case 5: {
                                this.data = (0x2 | power);
                                break;
                            }
                            case 4: {
                                this.data = (0x3 | power);
                                break;
                            }
                            case 2: {
                                this.data = (0x4 | power);
                                break;
                            }
                            case 3: {
                                this.data = (0x5 | power);
                                break;
                            }
                        }
                        break;
                    }
                    case STONE_BUTTON:
                    case OAK_BUTTON: {
                        final int thrown = this.data & 0x8;
                        switch (this.data & 0xFFFFFFF7) {
                            case 3: {
                                this.data = (0x1 | thrown);
                                break;
                            }
                            case 4: {
                                this.data = (0x2 | thrown);
                                break;
                            }
                            case 2: {
                                this.data = (0x3 | thrown);
                                break;
                            }
                            case 1: {
                                this.data = (0x4 | thrown);
                                break;
                            }
                        }
                        break;
                    }
                    case LEVER: {
                        final int thrown = this.data & 0x8;
                        switch (this.data & 0xFFFFFFF7) {
                            case 3: {
                                this.data = (0x1 | thrown);
                                break;
                            }
                            case 4: {
                                this.data = (0x2 | thrown);
                                break;
                            }
                            case 2: {
                                this.data = (0x3 | thrown);
                                break;
                            }
                            case 1: {
                                this.data = (0x4 | thrown);
                                break;
                            }
                            case 6: {
                                this.data = (0x5 | thrown);
                                break;
                            }
                            case 5: {
                                this.data = (0x6 | thrown);
                                break;
                            }
                            case 0: {
                                this.data = (0x7 | thrown);
                                break;
                            }
                            case 7: {
                                this.data = (0x0 | thrown);
                                break;
                            }
                        }
                        break;
                    }
                    case OAK_DOOR:
                    case IRON_DOOR: {
                        if ((this.data & 0x8) != 0x0) {
                            break;
                        }
                    }
                    case TRIPWIRE_HOOK:
                    case COCOA: {
                        final int extra = this.data & 0xFFFFFFFC;
                        final int withoutFlags = this.data & 0x3;
                        switch (withoutFlags) {
                            case 1: {
                                this.data = (0x0 | extra);
                                break;
                            }
                            case 2: {
                                this.data = (0x1 | extra);
                                break;
                            }
                            case 3: {
                                this.data = (0x2 | extra);
                                break;
                            }
                            case 0: {
                                this.data = (0x3 | extra);
                                break;
                            }
                        }
                        break;
                    }
                    case SIGN: {
                        this.data = (this.data + 12) % 16;
                        break;
                    }
                    case HOPPER:
                    case LADDER:
                    case WALL_SIGN:
                    case CHEST:
                    case FURNACE:
                    case LEGACY_BURNING_FURNACE:
                    case ENDER_CHEST:
                    case TRAPPED_CHEST: {
                        final int extra = this.data & 0x8;
                        final int withoutFlags = this.data & 0xFFFFFFF7;
                        switch (withoutFlags) {
                            case 5: {
                                this.data = (0x2 | extra);
                                break;
                            }
                            case 4: {
                                this.data = (0x3 | extra);
                                break;
                            }
                            case 2: {
                                this.data = (0x4 | extra);
                                break;
                            }
                            case 3: {
                                this.data = (0x5 | extra);
                                break;
                            }
                        }
                        break;
                    }
                    case DISPENSER:
                    case DROPPER: {
                        final int dispPower = this.data & 0x8;
                        switch (this.data & 0xFFFFFFF7) {
                            case 5: {
                                this.data = (0x2 | dispPower);
                                break;
                            }
                            case 4: {
                                this.data = (0x3 | dispPower);
                                break;
                            }
                            case 2: {
                                this.data = (0x4 | dispPower);
                                break;
                            }
                            case 3: {
                                this.data = (0x5 | dispPower);
                                break;
                            }
                        }
                        break;
                    }
                    case PUMPKIN:
                    case JACK_O_LANTERN: {
                        switch (this.data) {
                            case 1: {
                                this.data = 0;
                                break;
                            }
                            case 2: {
                                this.data = 1;
                                break;
                            }
                            case 3: {
                                this.data = 2;
                                break;
                            }
                            case 0: {
                                this.data = 3;
                                break;
                            }
                        }
                        break;
                    }
                    case HAY_BLOCK:
                    case OAK_LOG:
                    case BIRCH_LOG:
                    case SPRUCE_LOG:
                    case JUNGLE_LOG: {
                        if (this.data >= 4 && this.data <= 11) {
                            this.data ^= 0xC;
                            break;
                        }
                        break;
                    }
                    case LEGACY_DIODE_BLOCK_OFF:
                    case LEGACY_DIODE_BLOCK_ON:
                    case LEGACY_REDSTONE_COMPARATOR_OFF:
                    case LEGACY_REDSTONE_COMPARATOR_ON: {
                        final int dir = this.data & 0x3;
                        final int delay = this.data - dir;
                        switch (dir) {
                            case 1: {
                                this.data = (0x0 | delay);
                                break;
                            }
                            case 2: {
                                this.data = (0x1 | delay);
                                break;
                            }
                            case 3: {
                                this.data = (0x2 | delay);
                                break;
                            }
                            case 0: {
                                this.data = (0x3 | delay);
                                break;
                            }
                        }
                        break;
                    }
                    case OAK_TRAPDOOR:
                    case IRON_TRAPDOOR:
                        Label_2113: {
                            withoutOrientation = (this.data & 0xFFFFFFFC);
                            orientation = (this.data & 0x3);
                            switch (orientation) {
                                case 3: {
                                    this.data = (0x0 | withoutOrientation);
                                    break Label_2113;
                                }
                                case 2: {
                                    this.data = (0x1 | withoutOrientation);
                                    break Label_2113;
                                }
                                case 0: {
                                    this.data = (0x2 | withoutOrientation);
                                    break Label_2113;
                                }
                                case 1: {
                                    this.data = (0x3 | withoutOrientation);
                                    break Label_2113;
                                }
                            }
                            break;
                        }
                    case PISTON_HEAD:
                    case STICKY_PISTON:
                    case MOVING_PISTON: {
                        final int rest = this.data & 0xFFFFFFF8;
                        switch (this.data & 0x7) {
                            case 5: {
                                this.data = (0x2 | rest);
                                break;
                            }
                            case 4: {
                                this.data = (0x3 | rest);
                                break;
                            }
                            case 2: {
                                this.data = (0x4 | rest);
                                break;
                            }
                            case 3: {
                                this.data = (0x5 | rest);
                                break;
                            }
                        }
                        break;
                    }
                    case RED_MUSHROOM:
                    case BROWN_MUSHROOM: {
                        if (this.data >= 10) {
                            this.data = this.data;
                            break;
                        }
                        this.data = this.data * 7 % 10;
                    }
                    case VINE: {
                        this.data = ((this.data >> 1 | this.data << 3) & 0xF);
                        break;
                    }
                    case ANVIL: {
                        final int damage = this.data & 0xFFFFFFFC;
                        switch (this.data & 0x3) {
                            case 0: {
                                this.data = (0x1 | damage);
                                break;
                            }
                            case 2: {
                                this.data = (0x3 | damage);
                                break;
                            }
                            case 1: {
                                this.data = (0x2 | damage);
                                break;
                            }
                            case 3: {
                                this.data = (0x0 | damage);
                                break;
                            }
                        }
                        break;
                    }
                    case LEGACY_SKULL: {
                        switch (this.data) {
                            case 2: {
                                this.data = 4;
                                break Label_2481;
                            }
                            case 3: {
                                this.data = 5;
                                break Label_2481;
                            }
                            case 4: {
                                this.data = 3;
                                break Label_2481;
                            }
                            case 5: {
                                this.data = 2;
                                break Label_2481;
                            }
                        }
                        break;
                    }
                }
            }
            if (cmat2.isBed()) {
                this.data = ((this.data & 0xFFFFFFFC) | (this.data - 1 & 0x3));
            }
            else if (cmat2.isGate()) {
                this.data = ((this.data + 3 & 0x3) | (this.data & 0xFFFFFFFC));
            }
            else if (cmat2.isStairs()) {
                switch (this.data) {
                    case 2: {
                        this.data = 0;
                        break;
                    }
                    case 3: {
                        this.data = 1;
                        break;
                    }
                    case 1: {
                        this.data = 2;
                        break;
                    }
                    case 0: {
                        this.data = 3;
                        break;
                    }
                    case 6: {
                        this.data = 4;
                        break;
                    }
                    case 7: {
                        this.data = 5;
                        break;
                    }
                    case 5: {
                        this.data = 6;
                        break;
                    }
                    case 4: {
                        this.data = 7;
                        break;
                    }
                }
            }
            if (type.name().contains("TERRACOTTA")) {
                final int extra2 = this.data & 0xFFFFFFFC;
                final int withoutFlags2 = this.data & 0x3;
                switch (withoutFlags2) {
                    case 1: {
                        this.data = (0x0 | extra2);
                        break;
                    }
                    case 2: {
                        this.data = (0x1 | extra2);
                        break;
                    }
                    case 3: {
                        this.data = (0x2 | extra2);
                        break;
                    }
                    case 0: {
                        this.data = (0x3 | extra2);
                        break;
                    }
                }
            }
        }
        catch (final Exception e) {
            this.data = this.data;
        }
        return this;
    }
    
    public Object getData() {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            return (this.blockd == null) ? this.block.getBlockData().clone() : this.blockd;
        }
        if (this.data == null) {
            return this.block.getData();
        }
        return this.data.byteValue();
    }
    
    public CMIBlock setData(final Object data) {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            if (data != null) {
                final BlockData blockData = (BlockData)data;
                this.blockd = blockData.clone();
            }
            else {
                this.blockd = data;
            }
        }
        else {
            try {
                this.data = (int)data;
            }
            catch (final ClassCastException ex) {}
        }
        return this;
    }
    
    public boolean hasInventory() {
        return this.block.getState() instanceof InventoryHolder;
    }
    
    public Inventory getInventory() {
        if (this.block.getState() instanceof InventoryHolder) {
            try {
                this.block.getChunk().load(false);
                this.block.getChunk().setForceLoaded(true);
            }
            catch (final Throwable t) {}
            final InventoryHolder holder = (InventoryHolder)this.block.getState();
            return holder.getInventory();
        }
        return null;
    }
    
    public Block getSecondaryBedBlock() {
        if (this.block == null || !CMIMaterial.isBed(this.block.getType())) {
            return null;
        }
        final BlockFace facing = this.getFacing();
        final BedPart part = this.getBedPart();
        if (facing == null || part == null) {
            return null;
        }
        final Location loc = this.block.getLocation().clone();
        Label_0348: {
            switch (facing) {
                case WEST: {
                    switch (part) {
                        case FOOT: {
                            return loc.add(-1.0, 0.0, 0.0).getBlock();
                        }
                        case HEAD: {
                            return loc.add(1.0, 0.0, 0.0).getBlock();
                        }
                        default: {
                            break Label_0348;
                        }
                    }
                    break;
                }
                case EAST: {
                    switch (part) {
                        case FOOT: {
                            return loc.add(1.0, 0.0, 0.0).getBlock();
                        }
                        case HEAD: {
                            return loc.add(-1.0, 0.0, 0.0).getBlock();
                        }
                        default: {
                            break Label_0348;
                        }
                    }
                    break;
                }
                case NORTH: {
                    switch (part) {
                        case FOOT: {
                            return loc.add(0.0, 0.0, -1.0).getBlock();
                        }
                        case HEAD: {
                            return loc.add(0.0, 0.0, 1.0).getBlock();
                        }
                        default: {
                            break Label_0348;
                        }
                    }
                    break;
                }
                case SOUTH: {
                    switch (part) {
                        case FOOT: {
                            return loc.add(0.0, 0.0, 1.0).getBlock();
                        }
                        case HEAD: {
                            return loc.add(0.0, 0.0, -1.0).getBlock();
                        }
                        default: {
                            break Label_0348;
                        }
                    }
                    break;
                }
            }
        }
        return null;
    }
    
    public Block getBedFootBlock() {
        if (this.block == null || !CMIMaterial.isBed(this.block.getType())) {
            return null;
        }
        final Block sec = this.getSecondaryBedBlock();
        final Location loc = this.block.getLocation();
        if (this.getBedPart() != null) {
            if (this.getBedPart() == BedPart.FOOT) {
                return this.block;
            }
            if (sec != null) {
                final CMIBlock cbs = new CMIBlock(sec);
                if (cbs.getBedPart() != null && cbs.getBedPart() == BedPart.FOOT) {
                    return sec;
                }
            }
        }
        return null;
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    public static HashMap<BlockStateType, String> getBlockStates(final Block block) {
        final HashMap<BlockStateType, String> map = new HashMap<BlockStateType, String>();
        if (!Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            return map;
        }
        try {
            final String blockData = block.getBlockData().getAsString();
            if (blockData.contains("[")) {
                String part = blockData.split("\\[", 2)[1];
                part = part.substring(0, part.length() - 1);
                for (final String one : part.split(",")) {
                    final String[] sp = one.split("=", 2);
                    final BlockStateType type = BlockStateType.getByName(sp[0]);
                    if (type != null) {
                        map.put(type, sp[1]);
                    }
                }
            }
        }
        catch (final Throwable t) {}
        return map;
    }
    
    public enum blockDirection
    {
        none(-1), 
        upWest(0), 
        upEast(1), 
        upNorth(2), 
        upSouth(3), 
        downWest(4), 
        downEast(5), 
        downNorth(6), 
        downSouth(7);
        
        private int dir;
        
        private blockDirection(final int dir) {
            this.dir = dir;
        }
        
        public int getDir() {
            return this.dir;
        }
        
        public static blockDirection getByDir(final int dir) {
            for (final blockDirection one : values()) {
                if (one.getDir() == dir) {
                    return one;
                }
            }
            return null;
        }
    }
    
    public enum FlipDirection
    {
        NORTH_SOUTH, 
        WEST_EAST, 
        UP_DOWN;
    }
    
    public enum Bisect
    {
        TOP, 
        BOTTOM;
    }
    
    public enum BedPart
    {
        HEAD, 
        FOOT;
    }
    
    public enum SignSide
    {
        FRONT, 
        BACK;
    }
    
    public enum StairShape
    {
        INNER_LEFT, 
        INNER_RIGHT, 
        OUTER_LEFT, 
        OUTER_RIGHT, 
        STRAIGHT;
        
        public static StairShape getByName(final String name) {
            for (final StairShape one : values()) {
                if (one.toString().equalsIgnoreCase(name)) {
                    return one;
                }
            }
            return null;
        }
    }
}
