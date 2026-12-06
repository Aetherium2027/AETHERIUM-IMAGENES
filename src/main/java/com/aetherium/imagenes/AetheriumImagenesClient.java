package com.aetherium.imagenes;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/** Client entry point; navigation, screens, assets and protocol handlers are staged modules. */
public final class AetheriumImagenesClient implements ClientModInitializer {
 public static final String MOD_ID="aetherium_imagenes";
 public static final Logger LOGGER=LoggerFactory.getLogger(MOD_ID);
 @Override public void onInitializeClient(){ LOGGER.info("AETHERIUM Imagenes client foundation initialized."); }
}
