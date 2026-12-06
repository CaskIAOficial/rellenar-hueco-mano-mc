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
	 * doItemPick es el clic central (ruleta): tras elegir el objeto,
	 * si el stack de la mano quedo incompleto, se rellena hasta 64
	 * con unidades iguales del inventario. Al colocar bloques el stack
	 * se gasta con normalidad; el relleno solo ocurre con la ruleta.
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
