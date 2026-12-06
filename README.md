# Rellenar objetos en la mano

Mod de Minecraft **1.21.1 (Fabric)** que rellena el stack que tienes en la mano hasta 64 usando unidades iguales de tu inventario, solo cuando tu lo pides.

## Que hace

- **Al pulsar la ruleta del raton** (clic central) sobre un bloque u objeto: despues de elegirlo, si el stack de la mano no esta lleno, se rellena hasta 64 con los objetos iguales que tengas en el inventario. Funciona igual con el clic derecho mantenido mientras colocas.
- **Al colocar bloques el stack se gasta con normalidad**: el mod no rellena nada por si solo, solo cuando pulsas la ruleta.
- Si no quedan objetos iguales en el inventario, no pasa nada.

No actua en creativo ni espectador, ni con una pantalla o cofre abierto, ni mientras arrastras un objeto con el cursor.

## Instalacion

1. Instala [Fabric Loader](https://fabricmc.net/) para Minecraft 1.21.1.
2. Mete el archivo `rellenar-objetos-en-la-mano-x.y.z.jar` en la carpeta `.minecraft/mods`.
3. No necesita Fabric API.

## Compilar desde el codigo

Necesitas Java 21:

```
./gradlew build
```

El jar queda en `build/libs/`.

## Como funciona por dentro

Un mixin cliente sobre `MinecraftClient.doItemPick` (la ruleta) detecta cuando el stack de la mano esta incompleto y usa clicks de slot normales (`clickSlot` con `PICKUP`) para juntar los objetos del inventario con los de la mano. Al ser clicks legitimos, el servidor los procesa igual que si los hicieras tu: no hay desincronizacion ni trampas.
