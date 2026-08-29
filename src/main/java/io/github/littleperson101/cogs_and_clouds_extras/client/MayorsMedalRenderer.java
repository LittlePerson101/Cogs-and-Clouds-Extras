package io.github.littleperson101.cogs_and_clouds_extras.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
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
            RenderLayerParent<T, M> renderModel,
            MultiBufferSource buffer,
            int packedLight,
            float limbSwing,
            float limbSwingAmount,
            float partialTicks,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {

        matrixStack.pushPose();

        ICurioRenderer.translateIfSneaking(matrixStack, slotContext.entity());
        ICurioRenderer.followBodyRotations(slotContext.entity(), (HumanoidModel<LivingEntity>) renderModel.getModel());

        matrixStack.mulPose(com.mojang.math.Axis.XP.rotationDegrees(180.0F));

        // Check if the entity is wearing any item in the chest armor slot
        boolean hasChestplate = !slotContext.entity().getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).isEmpty();

        // Dynamically adjust the forward depth (Z-axis) based on whether a chestplate is present
        float zOffset = hasChestplate ? 0.2F : 0.15F;

        matrixStack.translate(0.0F, -0.35F, zOffset);
        matrixStack.scale(0.75F, 0.75F, 0.75F);

        net.minecraft.client.Minecraft.getInstance().getItemRenderer().renderStatic(
                stack,
                ItemDisplayContext.FIXED,
                packedLight,
                net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY,
                matrixStack,
                buffer,
                slotContext.entity().level(),
                0
        );

        matrixStack.popPose();
    }
}