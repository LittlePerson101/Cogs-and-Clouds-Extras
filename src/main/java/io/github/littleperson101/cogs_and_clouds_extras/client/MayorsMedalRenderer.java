package io.github.littleperson101.cogs_and_clouds_extras.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public class MayorsMedalRenderer implements ICurioRenderer {
    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(
            ItemStack stack,
            SlotContext slotContext,
            PoseStack matrixStack,
            RenderLayerParent<T, M> renderLayerParent,
            MultiBufferSource renderTypeBuffer,
            int light,
            float limbSwing,
            float limbSwingAmount,
            float partialTicks,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {

        matrixStack.pushPose();

        LivingEntity entity = slotContext.entity();
        ICurioRenderer.translateIfSneaking(matrixStack, entity);
        ICurioRenderer.followBodyRotations(entity, (HumanoidModel<LivingEntity>) renderLayerParent.getModel());

        // Check if a chestplate is equipped to push the medal forward and prevent clipping
        boolean hasChestplate = !entity.getItemBySlot(EquipmentSlot.CHEST).isEmpty();
        float zOffset = hasChestplate ? -0.22F : -0.15F;

        // Position on the chest/neck area
        matrixStack.translate(0.0F, 0.25F, zOffset);
        matrixStack.scale(0.5F, 0.5F, 0.5F);
        matrixStack.mulPose(Axis.XP.rotationDegrees(180.0F));

        Minecraft.getInstance().getItemRenderer().renderStatic(
                stack,
                ItemDisplayContext.FIXED,
                light,
                OverlayTexture.NO_OVERLAY,
                matrixStack,
                renderTypeBuffer,
                entity.level(),
                entity.getId()
        );

        matrixStack.popPose();
    }
}