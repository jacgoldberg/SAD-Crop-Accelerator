package com.TickingClockWork.sadbettersprinklers;

import com.possible_triangle.sliceanddice.block.sprinkler.SprinkleBehaviour;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(SADBetterSprinklersMod.MOD_ID)
public class SADBetterSprinklersMod {

    public static final String MOD_ID = "sadbettersprinklers";

    private static final TagKey<Fluid> WATER_TAG = TagKey.create(
            Registries.FLUID,
            ResourceLocation.fromNamespaceAndPath("minecraft", "water")
    );

    private static final TagKey<Fluid> LAVA_TAG = TagKey.create(
            Registries.FLUID,
            ResourceLocation.fromNamespaceAndPath("minecraft", "lava")
    );

    public SADBetterSprinklersMod(IEventBus modEventBus) {
        modEventBus.addListener(this::setup);
    }

    private void setup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            SprinkleBehaviour.Companion.register(WATER_TAG, WaterGrowthBehaviour.INSTANCE, 0);
            SprinkleBehaviour.Companion.register(LAVA_TAG, LavaGrowthBehaviour.INSTANCE, 0);
        });
    }
}
