package com.insti.rellenar;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public final class Relleno {

	private Relleno() {}

	/**
	 * Si el stack de la mano no esta lleno, lo completa con stacks iguales
	 * del inventario usando clicks de slot normales (los procesa el servidor).
	 */
	public static void rellenarMano(ClientPlayerEntity player, Hand hand) {
		if (player == null || player.isCreative() || player.isSpectator()) {
			return;
		}
		MinecraftClient client = MinecraftClient.getInstance();
		if (client.interactionManager == null) {
			return;
		}

		ItemStack held = player.getStackInHand(hand);
		if (held.isEmpty() || !held.isStackable() || held.getCount() >= held.getMaxCount()) {
			return;
		}

		PlayerScreenHandler handler = player.playerScreenHandler;
		// Solo con la pantalla de inventario normal (sin cofres ni menus abiertos)
		if (player.currentScreenHandler != handler) {
			return;
		}
		// No tocar nada si esta arrastrando un objeto con el cursor
		if (!handler.getCursorStack().isEmpty()) {
			return;
		}

		int handSlot = hand == Hand.MAIN_HAND ? 36 + player.getInventory().selectedSlot : 45;

		for (int i = 0; i < 36; i++) {
			ItemStack nowHeld = player.getStackInHand(hand);
			if (nowHeld.isEmpty() || nowHeld.getCount() >= nowHeld.getMaxCount()) {
				break;
			}
			int screenSlot = i < 9 ? 36 + i : i;
			if (screenSlot == handSlot) {
				continue;
			}
			ItemStack inv = player.getInventory().getStack(i);
			if (inv.isEmpty()) {
				continue;
			}
			if (!ItemStack.areItemsAndComponentsEqual(nowHeld, inv)) {
				continue;
			}

			// 1) Coger el stack del inventario (queda en el cursor)
			client.interactionManager.clickSlot(handler.syncId, screenSlot, 0, SlotActionType.PICKUP, player);
			// 2) Juntarlo con el de la mano (el sobrante queda en el cursor)
			client.interactionManager.clickSlot(handler.syncId, handSlot, 0, SlotActionType.PICKUP, player);
			// 3) Devolver el sobrante a su hueco
			if (!handler.getCursorStack().isEmpty()) {
				client.interactionManager.clickSlot(handler.syncId, screenSlot, 0, SlotActionType.PICKUP, player);
			}

			RellenarObjetosMod.LOGGER.info("[Rellenar objetos en la mano] Stack de la mano rellenado: ahora {} de {}",
					player.getStackInHand(hand).getCount(), nowHeld.getMaxCount());
		}
	}
}
