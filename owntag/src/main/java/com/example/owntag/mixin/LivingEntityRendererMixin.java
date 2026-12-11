package com.example.owntag.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Vanilla never draws the name tag of the entity the camera is attached to.
 * In third person (F5) that is still you, so your own tag is hidden.
 *
 * This forces the label to render for the local player whenever the camera
 * is NOT in first person. The label text comes from the player's normal
 * display name (team prefix/suffix included), so any icon the server adds
 * shows up exactly like it does for other players.
 */
@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {

	@Inject(method = "hasLabel(Lnet/minecraft/entity/LivingEntity;D)Z", at = @At("HEAD"), cancellable = true)
	private void owntag$showOwnLabel(LivingEntity entity, double squaredDistanceToCamera, CallbackInfoReturnable<Boolean> cir) {
		MinecraftClient client = MinecraftClient.getInstance();
		ClientPlayerEntity self = client.player;

		if (self == null || entity != self) {
			return;
		}

		// First person: leave vanilla behavior alone (you don't see your own tag).
		if (client.options.getPerspective().isFirstPerson()) {
			return;
		}

		// Respect F1 (hidden HUD) and invisibility like vanilla does.
		if (!MinecraftClient.isHudEnabled() || self.isInvisible()) {
			return;
		}

		cir.setReturnValue(true);
	}
}
