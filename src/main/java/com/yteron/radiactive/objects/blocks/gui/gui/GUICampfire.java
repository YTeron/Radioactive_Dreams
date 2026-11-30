package com.yteron.radiactive.objects.blocks.gui.gui;

import com.yteron.radiactive.objects.blocks.gui.container.ContainerCampFire;
import com.yteron.radiactive.objects.blocks.gui.tileEntity.TileEntityCampfire;
import com.yteron.radiactive.util.Reference;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerFurnace;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GUICampfire extends GuiContainer {
    private static final ResourceLocation GUI=new ResourceLocation(Reference.MOD_ID+":textures/gui/campfire.png");
    private final InventoryPlayer playerInventory;
    private final IInventory tileCampfire;


    public GUICampfire(InventoryPlayer p_i45501_1_, IInventory p_i45501_2_) {
        super(new ContainerCampFire(p_i45501_1_, p_i45501_2_));
        this.playerInventory = p_i45501_1_;
        this.tileCampfire = p_i45501_2_;
    }

    //рисуем всю сцену
    public void drawScreen(int p_73863_1_, int p_73863_2_, float p_73863_3_) {
        this.drawDefaultBackground();
        super.drawScreen(p_73863_1_, p_73863_2_, p_73863_3_);
        this.renderHoveredToolTip(p_73863_1_, p_73863_2_);
    }
    //рисум поверх сцены названия и тд
    protected void drawGuiContainerForegroundLayer(int p_146979_1_, int p_146979_2_) {
        String lvt_3_1_ = this.tileCampfire.getDisplayName().getUnformattedText();
        this.fontRenderer.drawString(lvt_3_1_, this.xSize / 2 - this.fontRenderer.getStringWidth(lvt_3_1_) / 2, 6, 4210752);
        this.fontRenderer.drawString(this.playerInventory.getDisplayName().getUnformattedText(), 8, this.ySize - 96 + 2, 4210752);
    }
    //рисуем саму текстуру + активные элементы
    protected void drawGuiContainerBackgroundLayer(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(GUI);
        int lvt_4_1_ = (this.width - this.xSize) / 2;
        int lvt_5_1_ = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(lvt_4_1_, lvt_5_1_, 0, 0, this.xSize, this.ySize);

        if (TileEntityFurnace.isBurning(this.tileCampfire)) {
            int lvt_6_1_ = this.getBurnLeftScaled(13);
            this.drawTexturedModalRect(lvt_4_1_ + 56, lvt_5_1_ + 36 + 12 - lvt_6_1_, 176, 12 - lvt_6_1_, 14, lvt_6_1_ + 1);
        }

        int lvt_6_2_ = this.getCookProgressScaled(24);
        this.drawTexturedModalRect(lvt_4_1_ + 97, lvt_5_1_ + 34, 176, 14, lvt_6_2_ + 1, 16);
    }

    //дополнительный элемент для активного элемента взятого с TileEntity
    private int getCookProgressScaled(int p_175381_1_) {
        int lvt_2_1_ = this.tileCampfire.getField(2);
        int lvt_3_1_ = this.tileCampfire.getField(3);
        return lvt_3_1_ != 0 && lvt_2_1_ != 0 ? lvt_2_1_ * p_175381_1_ / lvt_3_1_ : 0;
    }
    //дополнительный элемент для активного элемента взятого с TileEntity
    private int getBurnLeftScaled(int p_175381_1_) {
        int lvt_2_1_ = this.tileCampfire.getField(1);
        if (lvt_2_1_ == 0) {
            lvt_2_1_ = 200;
        }

        return this.tileCampfire.getField(0) * p_175381_1_ / lvt_2_1_;
    }

}
