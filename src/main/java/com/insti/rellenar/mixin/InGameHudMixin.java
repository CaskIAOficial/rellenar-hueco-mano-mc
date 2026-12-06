package com.insti.rellenar.mixin;

import com.insti.rellenar.HudState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {

	/**
	 * Dibuja sobre el slot de la hotbar (arriba a la derecha, a mitad de tamano
	 * que los numeros normales) cuantos stacks del objeto quedan en el inventario.
	 * Desaparece a los 10 segundos. Un 0 rojo avisa de que no queda ninguno.
	 */
	@Inject(method = "renderHotbar", at = @At("TAIL"))
	private void rellenar$numerito(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
		if (!HudState.activo()) {
			return;
		}
		MinecraftClient client = MinecraftClient.getInstance();
		if (client.player == null) {
			return;
		}
		ItemStack enSlot = client.player.getInventory().getStack(HudState.slot);
		if (enSlot.isEmpty()) {
			return;
		}

		TextRenderer tr = client.textRenderer;
		String txt = String.valueOf(HudState.stacks);
		int color = HudState.stacks > 0 ? 0xFFFFFFFF : 0xFFFF5555;

		int slotX = context.getScaledWindowWidth() / 2 - 91 + HudState.slot * 20;
		int slotY = context.getScaledWindowHeight() - 22;

		context.getMatrices().push();
		context.getMatrices().translate(0.0f, 0.0f, 200.0f); // por encima del icono, como los contadores vanilla
		context.getMatrices().scale(0.5f, 0.5f, 1.0f);
		int sx = (slotX + 19) * 2 - tr.getWidth(txt) - 2;
		int sy = (slotY + 3) * 2;
		context.drawText(tr, txt, sx, sy, color, true);
		context.getMatrices().pop();
	}
}
