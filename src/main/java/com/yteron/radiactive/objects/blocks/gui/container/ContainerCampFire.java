package com.yteron.radiactive.objects.blocks.gui.container;

import com.yteron.radiactive.objects.blocks.gui.recipes.CampFireRecipes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.*;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ContainerCampFire extends Container {
    private final IInventory campFire;
    private int cookTime;
    private int totalCookTime;
    private int furnaceBurnTime;
    private int currentItemBurnTime;

    public ContainerCampFire(InventoryPlayer p_i45794_1_, IInventory p_i45794_2_) {
        this.campFire = p_i45794_2_;
        this.addSlotToContainer(new Slot(p_i45794_2_, 0, 34, 17));
        this.addSlotToContainer(new Slot(p_i45794_2_, 0, 56, 17));
        this.addSlotToContainer(new Slot(p_i45794_2_, 0, 78, 17));
        this.addSlotToContainer(new SlotFurnaceFuel(p_i45794_2_, 1, 56, 53));
        this.addSlotToContainer(new SlotFurnaceOutput(p_i45794_1_.player, p_i45794_2_, 2, 134, 35));

        for(int lvt_3_1_ = 0; lvt_3_1_ < 3; ++lvt_3_1_) {
            for(int lvt_4_1_ = 0; lvt_4_1_ < 9; ++lvt_4_1_) {
                this.addSlotToContainer(new Slot(p_i45794_1_, lvt_4_1_ + lvt_3_1_ * 9 + 9, 8 + lvt_4_1_ * 18, 84 + lvt_3_1_ * 18));
            }
        }

        for(int lvt_3_2_ = 0; lvt_3_2_ < 9; ++lvt_3_2_) {
            this.addSlotToContainer(new Slot(p_i45794_1_, lvt_3_2_, 8 + lvt_3_2_ * 18, 142));
        }

    }

    public void addListener(IContainerListener p_75132_1_) {
        super.addListener(p_75132_1_);
        p_75132_1_.sendAllWindowProperties(this, this.campFire);
    }

    public void detectAndSendChanges() {
        super.detectAndSendChanges();

        for(int lvt_1_1_ = 0; lvt_1_1_ < this.listeners.size(); ++lvt_1_1_) {
            IContainerListener lvt_2_1_ = (IContainerListener)this.listeners.get(lvt_1_1_);
            if (this.cookTime != this.campFire.getField(2)) {
                lvt_2_1_.sendWindowProperty(this, 2, this.campFire.getField(2));
            }

            if (this.furnaceBurnTime != this.campFire.getField(0)) {
                lvt_2_1_.sendWindowProperty(this, 0, this.campFire.getField(0));
            }

            if (this.currentItemBurnTime != this.campFire.getField(1)) {
                lvt_2_1_.sendWindowProperty(this, 1, this.campFire.getField(1));
            }

            if (this.totalCookTime != this.campFire.getField(3)) {
                lvt_2_1_.sendWindowProperty(this, 3, this.campFire.getField(3));
            }
        }

        this.cookTime = this.campFire.getField(2);
        this.furnaceBurnTime = this.campFire.getField(0);
        this.currentItemBurnTime = this.campFire.getField(1);
        this.totalCookTime = this.campFire.getField(3);
    }

    @SideOnly(Side.CLIENT)
    public void updateProgressBar(int p_75137_1_, int p_75137_2_) {
        this.campFire.setField(p_75137_1_, p_75137_2_);
    }

    public boolean canInteractWith(EntityPlayer p_75145_1_) {
        return this.campFire.isUsableByPlayer(p_75145_1_);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        ItemStack ret = ItemStack.EMPTY;
        Slot slot = this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack()) {
            ItemStack itemStack = slot.getStack();
            ret = itemStack.copy();

            if (index == 4) {
                // Пытаемся переместить в инвентарь игрока (слоты 3-38)
                if (!this.mergeItemStack(itemStack, 5, 41, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (index == 3) {
                if (!this.mergeItemStack(itemStack, 5, 41, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (index < 3) {
                if (!this.mergeItemStack(itemStack, 5, 41, false)) {
                    return ItemStack.EMPTY;
                }
            }else {
                if (TileEntityFurnace.isItemFuel(itemStack)){
                    if (!this.mergeItemStack(itemStack, 3, 4, false))
                    {
                        return ItemStack.EMPTY;
                    }
                }else {
                    if (!this.mergeItemStack(itemStack, 0, 2, false))
                    {
                        return ItemStack.EMPTY;
                    }
                }
            }

            // Обновляем состояние слота после перемещения
            if (itemStack.isEmpty()) {
                slot.putStack(ItemStack.EMPTY);
            } else {
                slot.onSlotChanged();
            }

            // Если количество не изменилось — перемещение не удалось
            if (itemStack.getCount() == ret.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, itemStack);
        }

        return ret;
    }
}
