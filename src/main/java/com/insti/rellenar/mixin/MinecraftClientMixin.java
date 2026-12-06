package com.insti.rellenar.mixin;

import com.insti.rellenar.Relleno;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {

	/**
	 * doItemUse se ejecuta en cada tick mientras se mantiene el clic derecho:
	 * cubre tanto la colocacion continua como los clics sueltos.
	 */
	@Inject(method = "doItemUse", at = @At("RETURN"))
	private void rellenar$trasUsar(CallbackInfo ci) {
		ClientPlayerEntity player = ((MinecraftClient) (Object) this).player;
		if (player == null) {
			return;
		}
		Relleno.rellenarMano(player, Hand.MAIN_HAND);
		Relleno.rellenarMano(player, Hand.OFF_HAND);
	}

	/**
	 * doItemPick es el clic central (ruleta): tras elegir el objeto,
	 * se rellena la mano hasta 64 con los del inventario.
	 */
	@Inject(method = "doItemPick", at = @At("RETURN"))
	private void rellenar$trasElegirObjeto(CallbackInfo ci) {
		ClientPlayerEntity player = ((MinecraftClient) (Object) this).player;
		if (player == null) {
			return;
		}
		Relleno.rellenarMano(player, Hand.MAIN_HAND);
	}
}
