package com.addie.core;

import com.addie.core.Items.LongSwordItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;

import java.util.*;
import java.util.function.BiConsumer;


public class VerdaniumItems {
    public static void registerItems(BiConsumer<Item, ResourceLocation> r) {
        for (var e : ITEMS.entrySet()) {
            r.accept(e.getValue(), e.getKey());
        }
    }

    private static final Map<ResourceLocation, Item> ITEMS = new LinkedHashMap<>();

    public static final Item LONG_SWORD = make("long_sword", new LongSwordItem(unstackable().rarity(Rarity.EPIC).durability(500)));

    public static Item.Properties props() {
        return new Item.Properties();
    }

    public static Item.Properties unstackable() {
        return props().stacksTo(1);
    }

    private static <T extends Item> T make(String id, T item) {
        return make(ResourceLocation.parse("verdanium:" + id), item);
    }

    private static <T extends Item> T make(ResourceLocation id, T item) {
        var old = ITEMS.put(id, item);
        if (old != null) throw new IllegalArgumentException("Duplicate id " + id);
        return item;
    }
}