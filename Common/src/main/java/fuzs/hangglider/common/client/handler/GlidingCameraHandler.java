package fuzs.hangglider.common.client.handler;

import com.mojang.blaze3d.vertex.PoseStack;
import fuzs.puzzleslib.common.api.client.renderer.v2.RenderStateExtraData;
import fuzs.puzzleslib.common.api.event.v1.core.EventResult;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.item.ItemStack;

public class GlidingCameraHandler {

    public static EventResult onRenderHand(FirstPersonHandsAndItemsRenderer handsAndItemsRenderer, PlayerRenderState playerState, FirstPersonHandsAndItemsRenderState state, float partialTicks, float xRot, InteractionHand hand, float attack, ItemStack itemStack, float inverseArmHeight, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords) {
        if (playerState.avatarRenderState != null && RenderStateExtraData.getOrDefault(playerState.avatarRenderState,
                GliderRenderHandler.IS_GLIDING_KEY,
                false)) {
            return EventResult.INTERRUPT;
        } else {
            return EventResult.PASS;
        }
    }
}
