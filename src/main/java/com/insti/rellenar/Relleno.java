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
	 * Tras rellenar, muestra 10 segundos cuantos stacks quedan en el inventario.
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
		if (player.currentScreenHandler != handler) {
			return;
		}
		if (!handler.getCursorStack().isEmpty()) {
			return;
		}

		int handSlot = hand == Hand.MAIN_HAND ? 36 + player.getInventory().selectedSlot : 45;
		boolean cambiado = false;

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

			client.interactionManager.clickSlot(handler.syncId, screenSlot, 0, SlotActionType.PICKUP, player);
			client.interactionManager.clickSlot(handler.syncId, handSlot, 0, SlotActionType.PICKUP, player);
			if (!handler.getCursorStack().isEmpty()) {
				client.interactionManager.clickSlot(handler.syncId, screenSlot, 0, SlotActionType.PICKUP, player);
			}
			cambiado = true;
		}

		if (cambiado && hand == Hand.MAIN_HAND) {
			ItemStack heldNow = player.getStackInHand(hand);
			int stacks = 0;
			for (int i = 0; i < 36; i++) {
				int screenSlot = i < 9 ? 36 + i : i;
				if (screenSlot == handSlot) {
					continue;
				}
				ItemStack inv = player.getInventory().getStack(i);
				if (!inv.isEmpty() && ItemStack.areItemsAndComponentsEqual(heldNow, inv)) {
					stacks++; // Cuenta cada stack, completo o incompleto
				}
			}
			HudState.mostrar(player.getInventory().selectedSlot, stacks);
			RellenarObjetosMod.LOGGER.info("[Rellenar objetos en la mano] Rellenado; quedan {} stacks en el inventario.", stacks);
		}
	}
}
