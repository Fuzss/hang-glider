package fuzs.hangglider.common.client.handler;

import com.mojang.blaze3d.vertex.PoseStack;
import fuzs.hangglider.common.HangGlider;
import fuzs.hangglider.common.attachment.Gliding;
import fuzs.hangglider.common.config.ClientConfig;
import fuzs.hangglider.common.init.ModRegistry;
import fuzs.puzzleslib.common.api.client.renderer.v2.RenderStateExtraData;
import fuzs.puzzleslib.common.api.event.v1.core.EventResult;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class GlidingCameraHandler {
    private static CameraType oldCameraType;

    public static void onEndClientTick(Minecraft minecraft) {
        if (minecraft.player != null) {
            if (HangGlider.CONFIG.get(ClientConfig.class).autoThirdPersonGliding) {
                setThirdPersonGliding(minecraft.player, minecraft.options);
            }
        }
    }

    private static void setThirdPersonGliding(Player player, Options options) {
        if (ModRegistry.GLIDING_ATTACHMENT_TYPE.getOrDefault(player, Gliding.EMPTY).gliding()) {
            if (oldCameraType == null) {
                oldCameraType = options.getCameraType();
                if (options.getCameraType() == CameraType.FIRST_PERSON) {
                    options.setCameraType(CameraType.THIRD_PERSON_BACK);
                }
            }
        } else if (oldCameraType != null) {
            if (options.getCameraType() == CameraType.THIRD_PERSON_BACK) {
                options.setCameraType(oldCameraType);
            }

            oldCameraType = null;
        }
    }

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
