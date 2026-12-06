package com.insti.rellenar;

/** Estado del numerito de stacks restantes que se muestra en la hotbar. */
public final class HudState {
	public static int slot = -1;
	public static int stacks = 0;
	public static long expira = 0;

	private HudState() {}

	public static void mostrar(int slot, int stacks) {
		HudState.slot = slot;
		HudState.stacks = stacks;
		HudState.expira = System.currentTimeMillis() + 10_000;
	}

	public static boolean activo() {
		return slot >= 0 && System.currentTimeMillis() < expira;
	}
}
