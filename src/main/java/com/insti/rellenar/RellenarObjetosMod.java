package com.insti.rellenar;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RellenarObjetosMod implements ClientModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("rellenar-objetos-en-la-mano");

	@Override
	public void onInitializeClient() {
		LOGGER.info("[Rellenar objetos en la mano] Mod cargado.");
	}
}
