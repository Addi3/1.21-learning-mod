package com.addie;

import com.addie.core.VerdaniumItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import org.intellij.lang.annotations.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.BiConsumer;

public class Verdanium implements ModInitializer {
	public static final String MOD_ID = "verdanium";

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {

		VerdaniumItems.registerItems(bind(BuiltInRegistries.ITEM));
	}

	private <T> BiConsumer<T, ResourceLocation> bind(Registry<T> registry) {
		return (t, id) -> Registry.register(registry, id, t);
	}
}